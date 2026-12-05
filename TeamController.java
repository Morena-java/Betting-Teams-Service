package betservices.rest.betservices.controller;

import betservices.rest.betservices.model.BettingTeams;
import betservices.rest.betservices.repository.TeamRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TeamController {

    @Autowired
    TeamRepo teamrepo;


    //how to create database in mongo and store values from class

    @PostMapping("/createTeam")
    public void createTeams(@RequestBody BettingTeams bettingTeams){
        teamrepo.save(bettingTeams);

    }


    // how to access database, mongo with stored name/id

    @GetMapping("/getTeams/{name}")
    public BettingTeams getTeams(@PathVariable String name) {
       return teamrepo.findById(name).orElse(null);

    }


// how to fetch data from mongo
    @GetMapping("/fetchTeams")
    public List<BettingTeams> fetchTeams(){
        return teamrepo.findAll();
    }


    // update

    @PutMapping("/updateTeams")
    public void updateTeams(@RequestBody BettingTeams bettingTeams){
        teamrepo.save(bettingTeams);


        // fetch teams using name
        BettingTeams data = teamrepo.findById(bettingTeams.getName()).orElse(null);
        System.out.println(data);


        // check if null


        //update requested data


    }


    // delete

    @DeleteMapping("/deleteTeams{name}")
    public void deleteTeams(@PathVariable String name){
        teamrepo.deleteById(name);
    }

}