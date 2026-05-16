package com.fancafe.domain.tournament.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

public class Tournament {

    @Data @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Info {
        private Long id;
        private String name;
        private String status;       // ready | live | done
        private String ocrToken;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
    }

    @Data @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Team {
        private Long id;
        private Long tournamentId;
        private Integer teamNumber;
        private String name;
        private String logoUrl;
        private String color;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
    }

    @Data @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Player {
        private Long id;
        private Long tournamentId;
        private Long teamId;
        private String pubgNick;
        private String chzzkNick;
        private String chzzkUrl;
        private String profileImg;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
    }

    @Data @AllArgsConstructor @NoArgsConstructor
    public static class Bundle {
        private Info info;
        private List<Team> teams;
        private List<Player> players;
    }
}
