package com.fancafe.domain.vshingyo;

import com.fancafe.domain.vshingyo.model.Vshingyo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VshingyoService {

    private final VshingyoMapper mapper;

    // ========= 조회 =========
    public Vshingyo.All findAll() {
        return new Vshingyo.All(
                mapper.findAllTrainees(),
                mapper.findAllInstructors(),
                mapper.findAllOfficers()
        );
    }

    public List<Vshingyo.Trainee> findTraineesByPlatoon(int platoon) {
        return mapper.findTraineesByPlatoon(platoon);
    }

    public List<Vshingyo.Trainee> findTraineesByPlatoonAndSquad(int platoon, int squad) {
        return mapper.findTraineesByPlatoonAndSquad(platoon, squad);
    }

    public Vshingyo.Trainee findTrainee(String chzzk) {
        return mapper.findTraineeByChzzk(chzzk);
    }

    public Vshingyo.Instructor findInstructor(String chzzk) {
        return mapper.findInstructorByChzzk(chzzk);
    }

    public Vshingyo.Officer findOfficer(String chzzk) {
        return mapper.findOfficerByChzzk(chzzk);
    }

    // ========= Trainee upsert =========
    @Transactional
    public Vshingyo.Trainee upsertTrainee(Vshingyo.Trainee t) {
        if (t.getScale() == null) t.setScale(BigDecimal.ONE);
        if (t.getRank() == null || t.getRank().isBlank()) t.setRank("훈련병");
        if (t.getSquad() == null) t.setSquad(1);
        Vshingyo.Trainee existing = mapper.findTraineeByChzzk(t.getChzzk());
        if (existing == null) {
            mapper.insertTrainee(t);
        } else {
            mapper.updateTraineeByChzzk(t);
        }
        return mapper.findTraineeByChzzk(t.getChzzk());
    }

    @Transactional
    public void deleteTrainee(String chzzk) {
        mapper.deleteTraineeByChzzk(chzzk);
    }

    // ========= Instructor upsert (by platoon + squad) =========
    @Transactional
    public Vshingyo.Instructor upsertInstructor(Vshingyo.Instructor i) {
        if (i.getScale() == null) i.setScale(BigDecimal.ONE);
        if (i.getSquad() == null) i.setSquad(1);
        Vshingyo.Instructor existing = mapper.findInstructorByPlatoonSquad(i.getPlatoon(), i.getSquad());
        if (existing == null) {
            mapper.insertInstructor(i);
        } else {
            mapper.updateInstructorByPlatoonSquad(i);
        }
        return mapper.findInstructorByPlatoonSquad(i.getPlatoon(), i.getSquad());
    }

    @Transactional
    public void deleteInstructorByPlatoonSquad(int platoon, int squad) {
        mapper.deleteInstructorByPlatoonSquad(platoon, squad);
    }

    @Transactional
    public void deleteInstructorByChzzk(String chzzk) {
        mapper.deleteInstructorByChzzk(chzzk);
    }

    // ========= Officer upsert (by chzzk) =========
    @Transactional
    public Vshingyo.Officer upsertOfficer(Vshingyo.Officer o) {
        if (o.getScale() == null) o.setScale(BigDecimal.ONE);
        Vshingyo.Officer existing = mapper.findOfficerByChzzk(o.getChzzk());
        if (existing == null) {
            mapper.insertOfficer(o);
        } else {
            mapper.updateOfficerByChzzk(o);
        }
        return mapper.findOfficerByChzzk(o.getChzzk());
    }

    @Transactional
    public void deleteOfficer(String chzzk) {
        mapper.deleteOfficerByChzzk(chzzk);
    }
}
