
package com.example.footballapi;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.*;
import java.util.*;

@RestController
@RequestMapping("/stadium")
public class StadiumController {

private final StadiumRepository r;
public StadiumController(StadiumRepository r){this.r=r;}

@GetMapping
public Page<Stadium> all(Pageable p){return r.findAll(p);}

@GetMapping("/{id}")
public Stadium one(@PathVariable Long id){return r.findById(id).orElse(null);}

@PostMapping
public Stadium create(@RequestBody Stadium t){return r.save(t);}

@PutMapping("/{id}")
public Stadium update(@PathVariable Long id,@RequestBody Stadium t){t.setId(id);return r.save(t);}

@DeleteMapping("/{id}")
public void delete(@PathVariable Long id){r.deleteById(id);}

@GetMapping("/search")
public List<Stadium> search(@RequestParam String name){return r.findByNameContaining(name);}

}
