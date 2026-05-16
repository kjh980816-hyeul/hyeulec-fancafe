package com.fancafe.domain.vshingyo;

import com.fancafe.domain.vshingyo.model.Vshingyo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vshingyo")
@RequiredArgsConstructor
public class VshingyoController {

    private final VshingyoService service;

    @GetMapping("/all")
    public Vshingyo.All getAll() {
        return service.findAll();
    }

    // ========= Trainee =========
    @PostMapping("/trainee")
    public Vshingyo.Trainee upsertTrainee(@RequestBody Vshingyo.Trainee t) {
        return service.upsertTrainee(t);
    }

    @GetMapping("/trainee/{chzzk}")
    public ResponseEntity<Vshingyo.Trainee> getTrainee(@PathVariable String chzzk) {
        Vshingyo.Trainee t = service.findTrainee(chzzk);
        return t == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(t);
    }

    @GetMapping("/platoon/{platoon}/trainees")
    public List<Vshingyo.Trainee> getTraineesByPlatoon(@PathVariable int platoon) {
        return service.findTraineesByPlatoon(platoon);
    }

    @GetMapping("/platoon/{platoon}/squad/{squad}/trainees")
    public List<Vshingyo.Trainee> getTraineesByPlatoonSquad(@PathVariable int platoon, @PathVariable int squad) {
        return service.findTraineesByPlatoonAndSquad(platoon, squad);
    }

    @DeleteMapping("/trainee/{chzzk}")
    public ResponseEntity<Void> deleteTrainee(@PathVariable String chzzk) {
        service.deleteTrainee(chzzk);
        return ResponseEntity.noContent().build();
    }

    // ========= Instructor =========
    @PostMapping("/instructor")
    public Vshingyo.Instructor upsertInstructor(@RequestBody Vshingyo.Instructor i) {
        return service.upsertInstructor(i);
    }

    @GetMapping("/instructor/{chzzk}")
    public ResponseEntity<Vshingyo.Instructor> getInstructor(@PathVariable String chzzk) {
        Vshingyo.Instructor i = service.findInstructor(chzzk);
        return i == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(i);
    }

    @DeleteMapping("/instructor/platoon/{platoon}/squad/{squad}")
    public ResponseEntity<Void> deleteInstructorByPlatoonSquad(@PathVariable int platoon, @PathVariable int squad) {
        service.deleteInstructorByPlatoonSquad(platoon, squad);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/instructor/{chzzk}")
    public ResponseEntity<Void> deleteInstructor(@PathVariable String chzzk) {
        service.deleteInstructorByChzzk(chzzk);
        return ResponseEntity.noContent().build();
    }

    // ========= Officer =========
    @PostMapping("/officer")
    public Vshingyo.Officer upsertOfficer(@RequestBody Vshingyo.Officer o) {
        return service.upsertOfficer(o);
    }

    @GetMapping("/officer/{chzzk}")
    public ResponseEntity<Vshingyo.Officer> getOfficer(@PathVariable String chzzk) {
        Vshingyo.Officer o = service.findOfficer(chzzk);
        return o == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(o);
    }

    @DeleteMapping("/officer/{chzzk}")
    public ResponseEntity<Void> deleteOfficer(@PathVariable String chzzk) {
        service.deleteOfficer(chzzk);
        return ResponseEntity.noContent().build();
    }
}
