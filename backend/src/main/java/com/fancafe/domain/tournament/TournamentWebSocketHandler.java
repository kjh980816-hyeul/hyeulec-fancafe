package com.fancafe.domain.tournament;

import com.fancafe.domain.tournament.model.Tournament;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.net.URI;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/**
 * /ws/tournament/{id}/ocr?token=XXX     → OCR 클라이언트 (Send)
 * /ws/tournament/{id}/overlay           → OBS 오버레이 (Receive)
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class TournamentWebSocketHandler extends TextWebSocketHandler {

    private final TournamentService service;

    private static final String ATTR_ROLE = "role";
    private static final String ATTR_TID = "tid";

    private final Map<Long, Set<WebSocketSession>> overlayRooms = new ConcurrentHashMap<>();

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        URI uri = session.getUri();
        if (uri == null) { session.close(CloseStatus.BAD_DATA); return; }

        String path = uri.getPath();
        String query = uri.getQuery();

        String[] parts = path.split("/");
        if (parts.length < 5) { session.close(CloseStatus.BAD_DATA); return; }
        long tid;
        try { tid = Long.parseLong(parts[3]); }
        catch (NumberFormatException e) { session.close(CloseStatus.BAD_DATA); return; }
        String role = parts[4];

        if ("ocr".equals(role)) {
            String token = extractToken(query);
            if (token == null || !service.verifyOcrToken(tid, token)) {
                session.close(CloseStatus.POLICY_VIOLATION);
                return;
            }
        } else if (!"overlay".equals(role)) {
            session.close(CloseStatus.BAD_DATA);
            return;
        }

        session.getAttributes().put(ATTR_ROLE, role);
        session.getAttributes().put(ATTR_TID, tid);

        if ("overlay".equals(role)) {
            overlayRooms.computeIfAbsent(tid, k -> new CopyOnWriteArraySet<>()).add(session);
            log.info("[TournamentWS] overlay joined tid={} total={}", tid, overlayRooms.get(tid).size());
        } else {
            log.info("[TournamentWS] ocr client joined tid={}", tid);
        }
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        String role = (String) session.getAttributes().get(ATTR_ROLE);
        Long tid = (Long) session.getAttributes().get(ATTR_TID);
        if (role == null || tid == null) return;

        if ("overlay".equals(role)) return;

        // OCR → overlay 브로드캐스트
        Set<WebSocketSession> room = overlayRooms.get(tid);
        if (room == null || room.isEmpty()) return;

        TextMessage out = new TextMessage(message.getPayload());
        for (WebSocketSession s : room) {
            if (!s.isOpen()) continue;
            try {
                synchronized (s) { s.sendMessage(out); }
            } catch (Exception e) {
                log.warn("[TournamentWS] send failed: {}", e.getMessage());
            }
        }
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        String role = (String) session.getAttributes().get(ATTR_ROLE);
        Long tid = (Long) session.getAttributes().get(ATTR_TID);
        if (tid == null) return;
        if ("overlay".equals(role)) {
            Set<WebSocketSession> room = overlayRooms.get(tid);
            if (room != null) {
                room.remove(session);
                if (room.isEmpty()) overlayRooms.remove(tid);
            }
            log.info("[TournamentWS] overlay left tid={}", tid);
        } else if ("ocr".equals(role)) {
            log.info("[TournamentWS] ocr client left tid={}", tid);
        }
    }

    private String extractToken(String query) {
        if (query == null) return null;
        for (String kv : query.split("&")) {
            int eq = kv.indexOf('=');
            if (eq < 0) continue;
            if ("token".equals(kv.substring(0, eq))) {
                return kv.substring(eq + 1);
            }
        }
        return null;
    }
}
