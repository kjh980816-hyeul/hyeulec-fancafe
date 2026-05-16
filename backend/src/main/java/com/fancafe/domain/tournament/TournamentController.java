package com.fancafe.domain.tournament;

import com.fancafe.domain.tournament.model.Tournament;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tournament")
@RequiredArgsConstructor
public class TournamentController {

    private final TournamentService service;

    // ========= Tournament =========
    @GetMapping("/active")
    public ResponseEntity<Tournament.Info> getActive() {
        Tournament.Info info = service.getActive();
        return info == null ? ResponseEntity.noContent().build() : ResponseEntity.ok(info);
    }

    @GetMapping("/{id}/bundle")
    public ResponseEntity<Tournament.Bundle> getBundle(@PathVariable Long id) {
        Tournament.Bundle b = service.getBundle(id);
        return b == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(b);
    }

    @PostMapping
    public Tournament.Info upsert(@RequestBody Tournament.Info t) {
        return service.upsertTournament(t);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteTournament(id);
        return ResponseEntity.noContent().build();
    }

    // ========= Team =========
    @GetMapping("/{tournamentId}/teams")
    public List<Tournament.Team> getTeams(@PathVariable Long tournamentId) {
        return service.getTeams(tournamentId);
    }

    @PostMapping("/team")
    public Tournament.Team upsertTeam(@RequestBody Tournament.Team team) {
        return service.upsertTeam(team);
    }

    @DeleteMapping("/team/{teamId}")
    public ResponseEntity<Void> deleteTeam(@PathVariable Long teamId) {
        service.deleteTeam(teamId);
        return ResponseEntity.noContent().build();
    }

    // ========= Player =========
    @GetMapping("/{tournamentId}/players")
    public List<Tournament.Player> getPlayers(@PathVariable Long tournamentId) {
        return service.getPlayers(tournamentId);
    }

    @PostMapping("/player")
    public Tournament.Player upsertPlayer(@RequestBody Tournament.Player p) {
        return service.upsertPlayer(p);
    }

    @DeleteMapping("/player/{playerId}")
    public ResponseEntity<Void> deletePlayer(@PathVariable Long playerId) {
        service.deletePlayer(playerId);
        return ResponseEntity.noContent().build();
    }

    // ========= 매핑 조회 (OCR 클라이언트/오버레이에서 사용) =========
    @GetMapping("/{tournamentId}/lookup/player")
    public ResponseEntity<Tournament.Player> lookupPlayer(
            @PathVariable Long tournamentId,
            @RequestParam("pubg") String pubgNick) {
        Tournament.Player p = service.findPlayerForMapping(tournamentId, pubgNick);
        return p == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(p);
    }
}
