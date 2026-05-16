package com.fancafe.domain.tournament;

import com.fancafe.domain.tournament.model.Tournament;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TournamentMapper {

    // ========= Tournament =========
    Tournament.Info findActiveTournament();
    Tournament.Info findTournamentById(@Param("id") Long id);
    void insertTournament(Tournament.Info t);
    void updateTournament(Tournament.Info t);
    void deleteTournament(@Param("id") Long id);

    // ========= Team =========
    List<Tournament.Team> findTeamsByTournament(@Param("tournamentId") Long tournamentId);
    Tournament.Team findTeamById(@Param("id") Long id);
    Tournament.Team findTeamByNumber(@Param("tournamentId") Long tournamentId, @Param("teamNumber") int teamNumber);
    void insertTeam(Tournament.Team team);
    void updateTeam(Tournament.Team team);
    void deleteTeam(@Param("id") Long id);
    void deleteTeamsByTournament(@Param("tournamentId") Long tournamentId);

    // ========= Player =========
    List<Tournament.Player> findPlayersByTournament(@Param("tournamentId") Long tournamentId);
    List<Tournament.Player> findPlayersByTeam(@Param("teamId") Long teamId);
    Tournament.Player findPlayerById(@Param("id") Long id);
    Tournament.Player findPlayerByPubgNick(@Param("tournamentId") Long tournamentId, @Param("pubgNick") String pubgNick);
    void insertPlayer(Tournament.Player player);
    void updatePlayer(Tournament.Player player);
    void deletePlayer(@Param("id") Long id);
    void deletePlayersByTeam(@Param("teamId") Long teamId);
    void deletePlayersByTournament(@Param("tournamentId") Long tournamentId);
}
