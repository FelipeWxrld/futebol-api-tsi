
package com.example.footballapi;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.*;
import java.util.*;

@RestController
@RequestMapping("/player")
public class PlayerController {

private final PlayerRepository r;
public PlayerController(PlayerRepository r){this.r=r;}

@GetMapping
public Page<Player> all(Pageable p){return r.findAll(p);}

@GetMapping("/{id}")
public Player one(@PathVariable Long id){return r.findById(id).orElse(null);}

@PostMapping
public Player create(@RequestBody Player t){return r.save(t);}

@PutMapping("/{id}")
public Player update(@PathVariable Long id,@RequestBody Player t){t.setId(id);return r.save(t);}

@DeleteMapping("/{id}")
public void delete(@PathVariable Long id){r.deleteById(id);}

@GetMapping("/search")
public List<Player> search(@RequestParam String name){return r.findByNameContaining(name);}

}
