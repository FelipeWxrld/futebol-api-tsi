
package com.example.footballapi;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.*;
import java.util.*;

@RestController
@RequestMapping("/team")
public class TeamController {

private final TeamRepository r;
public TeamController(TeamRepository r){this.r=r;}

@GetMapping
public Page<Team> all(Pageable p){return r.findAll(p);}

@GetMapping("/{id}")
public Team one(@PathVariable Long id){return r.findById(id).orElse(null);}

@PostMapping
public Team create(@RequestBody Team t){return r.save(t);}

@PutMapping("/{id}")
public Team update(@PathVariable Long id,@RequestBody Team t){t.setId(id);return r.save(t);}

@DeleteMapping("/{id}")
public void delete(@PathVariable Long id){r.deleteById(id);}

@GetMapping("/search")
public List<Team> search(@RequestParam String name){return r.findByNameContaining(name);}

}
