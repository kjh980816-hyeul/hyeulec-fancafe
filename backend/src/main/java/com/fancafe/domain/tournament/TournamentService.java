package com.fancafe.domain.tournament;

import com.fancafe.domain.tournament.model.Tournament;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TournamentService {

    private final TournamentMapper mapper;
    private static final SecureRandom RNG = new SecureRandom();

    // ========= Tournament =========
    public Tournament.Info getActive() {
        return mapper.findActiveTournament();
    }

    public Tournament.Bundle getBundle(Long id) {
        Tournament.Info info = mapper.findTournamentById(id);
        if (info == null) return null;
        return new Tournament.Bundle(
                info,
                mapper.findTeamsByTournament(id),
                mapper.findPlayersByTournament(id)
        );
    }

    @Transactional
    public Tournament.Info upsertTournament(Tournament.Info t) {
        if (t.getStatus() == null || t.getStatus().isBlank()) t.setStatus("ready");
        if (t.getId() == null) {
            // 동시 1개만 운영: 기존 활성 대회 있으면 done 처리
            Tournament.Info active = mapper.findActiveTournament();
            if (active != null && !"done".equals(active.getStatus())) {
                active.setStatus("done");
                mapper.updateTournament(active);
            }
            t.setOcrToken(generateToken());
            mapper.insertTournament(t);
        } else {
            mapper.updateTournament(t);
        }
        return mapper.findTournamentById(t.getId());
    }

    @Transactional
    public void deleteTournament(Long id) {
        mapper.deletePlayersByTournament(id);
        mapper.deleteTeamsByTournament(id);
        mapper.deleteTournament(id);
    }

    // ========= Team =========
    public List<Tournament.Team> getTeams(Long tournamentId) {
        return mapper.findTeamsByTournament(tournamentId);
    }

    @Transactional
    public Tournament.Team upsertTeam(Tournament.Team team) {
        if (team.getColor() == null || team.getColor().isBlank()) team.setColor("#c084ff");
        if (team.getId() == null) {
            Tournament.Team existing = mapper.findTeamByNumber(team.getTournamentId(), team.getTeamNumber());
            if (existing != null) {
                team.setId(existing.getId());
                mapper.updateTeam(team);
            } else {
                mapper.insertTeam(team);
            }
        } else {
            mapper.updateTeam(team);
        }
        return mapper.findTeamById(team.getId());
    }

    @Transactional
    public void deleteTeam(Long teamId) {
        mapper.deletePlayersByTeam(teamId);
        mapper.deleteTeam(teamId);
    }

    // ========= Player =========
    public List<Tournament.Player> getPlayers(Long tournamentId) {
        return mapper.findPlayersByTournament(tournamentId);
    }

    @Transactional
    public Tournament.Player upsertPlayer(Tournament.Player p) {
        if (p.getId() == null) {
            Tournament.Player existing = mapper.findPlayerByPubgNick(p.getTournamentId(), p.getPubgNick());
            if (existing != null) {
                p.setId(existing.getId());
                mapper.updatePlayer(p);
            } else {
                mapper.insertPlayer(p);
            }
        } else {
            mapper.updatePlayer(p);
        }
        return mapper.findPlayerById(p.getId());
    }

    @Transactional
    public void deletePlayer(Long playerId) {
        mapper.deletePlayer(playerId);
    }

    // OCR 클라이언트용: pubg_nick -> player+team 매핑 조회
    public Tournament.Player findPlayerForMapping(Long tournamentId, String pubgNick) {
        return mapper.findPlayerByPubgNick(tournamentId, pubgNick);
    }

    // OCR 토큰 검증
    public boolean verifyOcrToken(Long tournamentId, String token) {
        Tournament.Info info = mapper.findTournamentById(tournamentId);
        return info != null && info.getOcrToken() != null && info.getOcrToken().equals(token);
    }

    private String generateToken() {
        byte[] bytes = new byte[32];
        RNG.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }
}
