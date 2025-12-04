package net.engineeringedigest.Jourlapp.controller;

import net.engineeringedigest.Jourlapp.jounalentry.Jounalentry;
import org.springframework.data.mongodb.repository.Update;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/jounal")

public class jounalentrycontroller {



    private Map<Long, Jounalentry> journalentries=new HashMap<>();

    @GetMapping("/abc")
    public List<Jounalentry>getAll(){
        return new ArrayList<>(journalentries.values());


    }
    @GetMapping("/sss")
    public List<Jounalentry>gedetAll(){
        return new ArrayList<>(journalentries.values());

    }

    @PostMapping
    public boolean createentry(@RequestBody Jounalentry myentry){
        journalentries.put(myentry.getId(),myentry);
        return true;
    }
    @GetMapping("id/{myid}")
    public Jounalentry getjounalentrygetbyid(@PathVariable Long myid){
         return journalentries.get(myid);
    }

    @DeleteMapping("id/{myid}")
    public Jounalentry deletejounalentrybyid(@PathVariable Long myid){
        return journalentries.remove(myid);
    }
    @PutMapping("/id/{id}")
    public Jounalentry updatejounalentrybyid(@PathVariable Long id,@RequestBody Jounalentry myentry){
        return  journalentries.put(id,myentry);
    }

}
