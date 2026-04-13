
package com.example.footballapi;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.*;
import java.util.*;

@RestController
@RequestMapping("/league")
public class LeagueController {

private final LeagueRepository r;
public LeagueController(LeagueRepository r){this.r=r;}

@GetMapping
public Page<League> all(Pageable p){return r.findAll(p);}

@GetMapping("/{id}")
public League one(@PathVariable Long id){return r.findById(id).orElse(null);}

@PostMapping
public League create(@RequestBody League t){return r.save(t);}

@PutMapping("/{id}")
public League update(@PathVariable Long id,@RequestBody League t){t.setId(id);return r.save(t);}

@DeleteMapping("/{id}")
public void delete(@PathVariable Long id){r.deleteById(id);}

@GetMapping("/search")
public List<League> search(@RequestParam String name){return r.findByNameContaining(name);}

}
