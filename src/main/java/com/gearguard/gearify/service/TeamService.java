package com.gearguard.gearify.service;

import com.gearguard.gearify.dto.team.TeamRequestDto;
import com.gearguard.gearify.dto.team.TeamResponseDto;

import java.util.List;

public interface TeamService {

    TeamResponseDto createTeam(TeamRequestDto dto);

    List<TeamResponseDto> getAllTeams();

    void addUserToTeam(Long teamId, Long userId);
}