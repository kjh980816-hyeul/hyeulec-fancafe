package com.fancafe.domain.vshingyo;

import com.fancafe.domain.vshingyo.model.Vshingyo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface VshingyoMapper {

    // ========= Trainee =========
    List<Vshingyo.Trainee> findAllTrainees();
    List<Vshingyo.Trainee> findTraineesByPlatoon(@Param("platoon") int platoon);
    List<Vshingyo.Trainee> findTraineesByPlatoonAndSquad(@Param("platoon") int platoon, @Param("squad") int squad);
    Vshingyo.Trainee findTraineeByChzzk(@Param("chzzk") String chzzk);
    void insertTrainee(Vshingyo.Trainee t);
    void updateTraineeByChzzk(Vshingyo.Trainee t);
    void deleteTraineeByChzzk(@Param("chzzk") String chzzk);

    // ========= Instructor =========
    List<Vshingyo.Instructor> findAllInstructors();
    Vshingyo.Instructor findInstructorByPlatoonSquad(@Param("platoon") int platoon, @Param("squad") int squad);
    Vshingyo.Instructor findInstructorByChzzk(@Param("chzzk") String chzzk);
    void insertInstructor(Vshingyo.Instructor i);
    void updateInstructorByPlatoonSquad(Vshingyo.Instructor i);
    void deleteInstructorByPlatoonSquad(@Param("platoon") int platoon, @Param("squad") int squad);
    void deleteInstructorByChzzk(@Param("chzzk") String chzzk);

    // ========= Officer =========
    List<Vshingyo.Officer> findAllOfficers();
    Vshingyo.Officer findOfficerByChzzk(@Param("chzzk") String chzzk);
    void insertOfficer(Vshingyo.Officer o);
    void updateOfficerByChzzk(Vshingyo.Officer o);
    void deleteOfficerByChzzk(@Param("chzzk") String chzzk);
}
