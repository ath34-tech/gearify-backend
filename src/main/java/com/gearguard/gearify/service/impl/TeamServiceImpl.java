package com.gearguard.gearify.service.impl;

import com.gearguard.gearify.dto.team.TeamRequestDto;
import com.gearguard.gearify.dto.team.TeamResponseDto;
import com.gearguard.gearify.model.Company;
import com.gearguard.gearify.model.Team;
import com.gearguard.gearify.model.User;
import com.gearguard.gearify.repository.CompanyRepository;
import com.gearguard.gearify.repository.TeamRepository;
import com.gearguard.gearify.repository.UserRepository;
import com.gearguard.gearify.service.TeamService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeamServiceImpl implements TeamService {

    private final TeamRepository teamRepository;
    private final CompanyRepository companyRepository;
    private final UserRepository userRepository;

    // ================= CREATE =================

    @Override
    public TeamResponseDto createTeam(TeamRequestDto dto) {

        User currentUser = getCurrentUser();

        // ❌ company users cannot create teams for other companies
        if (!isSuperAdmin(currentUser)
                && !dto.getCompanyId().equals(currentUser.getCompany().getId())) {
            throw new AccessDeniedException("Cannot create team for another company");
        }

        Company company = companyRepository.findById(dto.getCompanyId())
                .orElseThrow(() -> new RuntimeException("Company not found"));

        Team team = Team.builder()
                .name(dto.getName())
                .company(company)
                .build();

        return mapToDto(teamRepository.save(team));
    }

    // ================= READ ALL =================

    @Override
    public List<TeamResponseDto> getAllTeams() {

        User currentUser = getCurrentUser();

        List<Team> teams;

        if (isSuperAdmin(currentUser)) {
            // ✅ SUPER ADMIN → ALL TEAMS
            teams = teamRepository.findAll();
        } else {
            // ✅ COMPANY USERS → ONLY THEIR COMPANY
            teams = teamRepository.findByCompanyId(
                    currentUser.getCompany().getId()
            );
        }

        return teams.stream()
                .map(this::mapToDto)
                .toList();
    }

    // ================= ADD USER TO TEAM =================

    @Override
    public void addUserToTeam(Long teamId, Long userId) {

        User currentUser = getCurrentUser();

        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new RuntimeException("Team not found"));

        // ❌ prevent cross-company team access
        if (!isSuperAdmin(currentUser)
                && !team.getCompany().getId().equals(currentUser.getCompany().getId())) {
            throw new AccessDeniedException("Access denied to this team");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // ❌ prevent adding users from other companies
        if (!user.getCompany().getId().equals(team.getCompany().getId())) {
            throw new AccessDeniedException("User belongs to a different company");
        }

        team.getMembers().add(user);
        user.getTeams().add(team);

        teamRepository.save(team);
    }

    // ================= HELPERS =================

    private TeamResponseDto mapToDto(Team team) {
        return new TeamResponseDto(
                team.getId(),
                team.getName(),
                team.getCompany().getId()
        );
    }

    private User getCurrentUser() {
        return (User) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();
    }

    private boolean isSuperAdmin(User user) {
        return user.getRoles().stream()
                .anyMatch(role -> role.getName().equals("SUPER_ADMIN"));
    }
}
