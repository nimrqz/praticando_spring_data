package br.com.marcelino.spring_boot_essentials.service;

import br.com.marcelino.spring_boot_essentials.database.model.ExerciciosEntity;
import br.com.marcelino.spring_boot_essentials.database.repository.IExerciciosRepository;
import br.com.marcelino.spring_boot_essentials.dto.ExerciciosDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ExerciciosService {

    private final IExerciciosRepository exerciciosRepository;

    public List<ExerciciosEntity> findAll() {
        return exerciciosRepository.findAll();
    }

    public void save(ExerciciosDTO exerciciosDto){
        ExerciciosEntity exercicio = ExerciciosEntity.builder()
                    .nome(exerciciosDto.getNome())
                    .grupoMuscular(exerciciosDto.getGrupoMuscular())
                    .build();

        exerciciosRepository.save(exercicio);
    }

    public List<ExerciciosEntity> getExerciciosByGrupoMuscular(String grupoMuscular) {
        return exerciciosRepository.findAllByGrupoMuscular(grupoMuscular);
    }

}
