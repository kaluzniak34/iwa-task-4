package pl.lodz.p.edu.springbootjsp_2026.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.lodz.p.edu.springbootjsp_2026.model.Team;
import pl.lodz.p.edu.springbootjsp_2026.repository.TeamRepository;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/teams")
public class TeamRESTController {
    private TeamRepository teamRepository;

    @Autowired
    public TeamRESTController(TeamRepository teamRepository){
        this.teamRepository = teamRepository;
    }

    @GetMapping
    public List<Team> findAllTeams(){return teamRepository.findAll();}

    @GetMapping("/{id}")
    public Optional<Team> findTeamById(@PathVariable long id){return teamRepository.findById(id);}

    @PostMapping
    public ResponseEntity<Team> addTeam(@RequestBody Team team) {
        teamRepository.save(team);
        return new ResponseEntity<>(team, HttpStatus.CREATED);
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteAllTeams() {
        teamRepository.deleteAll();
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Team> deleteTeam(@PathVariable long id) {
        Optional<Team> team = teamRepository.findById(id);
        if(team.isEmpty()){
            System.out.println("Team not found");
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        teamRepository.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping
    public ResponseEntity<Void> replaceTeamCollection(@RequestBody List<Team> teams) {
        teamRepository.deleteAll();
        teamRepository.saveAll(teams);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Team> updateTeam(@RequestBody Team team,
                                                 @PathVariable long id) {

        Optional<Team> optionalTeam = teamRepository.findById(id);

        if (optionalTeam.isPresent()) {
            Team existingTeam = optionalTeam.get();
            existingTeam.setTeamName(team.getTeamName());
            teamRepository.save(existingTeam);

            return new ResponseEntity<>(existingTeam, HttpStatus.OK);
        } else {
            teamRepository.save(team);

            return new ResponseEntity<>(team, HttpStatus.CREATED);
        }
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Team> updatePartOfTeam(@RequestBody Map<String, Object> updates, @PathVariable long id) {
        Optional<Team> optionalTeam = teamRepository.findById(id);
        if(optionalTeam.isEmpty()){
            System.out.println("Team not found");
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Team existingTeam = optionalTeam.get();
        partialUpdate(existingTeam,updates);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    private void partialUpdate(Team team, Map<String, Object> updates) {
        if(updates.containsKey("teamName")) {
            team.setTeamName((String) updates.get("teamName"));
        }
        teamRepository.save(team);
    }
}
