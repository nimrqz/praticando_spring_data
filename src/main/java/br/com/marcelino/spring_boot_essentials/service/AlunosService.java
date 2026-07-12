package br.com.marcelino.spring_boot_essentials.service;

import br.com.marcelino.spring_boot_essentials.database.model.AlunosEntity;
import br.com.marcelino.spring_boot_essentials.database.model.AvaliacoesFisicasEntity;
import br.com.marcelino.spring_boot_essentials.database.model.TreinosEntity;
import br.com.marcelino.spring_boot_essentials.database.repository.IAlunosRepository;
import br.com.marcelino.spring_boot_essentials.database.repository.IAvaliacoesFisicasRepository;
import br.com.marcelino.spring_boot_essentials.database.repository.ITreinosRepository;
import br.com.marcelino.spring_boot_essentials.dto.AlunosDTO;
import br.com.marcelino.spring_boot_essentials.exception.BadRequestException;
import br.com.marcelino.spring_boot_essentials.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AlunosService {

    private final IAvaliacoesFisicasRepository avaliacoesFisicasRepository;
    private final ITreinosRepository treinosRepository;
    private final IAlunosRepository alunosRepository;

    public void criarAluno(AlunosDTO alunosDTO) throws BadRequestException{
        AlunosEntity aluno = alunosRepository.findByEmail(alunosDTO.getEmail())
                .orElse(null);

        if (aluno != null) {
            throw new BadRequestException("Email já cadastrado");
        }

        alunosRepository.save(AlunosEntity.builder()
                .nome(alunosDTO.getNome())
                .email(alunosDTO.getEmail())
                .build());

    }

    public AvaliacoesFisicasEntity getAlunoAvaliacao(Integer alunoId) throws NotFoundException {
        AlunosEntity aluno = alunosRepository.findByIdFetch(alunoId)
                .orElseThrow(() -> new NotFoundException("Aluno não encontrado"));

        AvaliacoesFisicasEntity avaliacao = aluno.getAvaliacoesFisicas();
        if (avaliacao == null) {
            throw new NotFoundException("Avaliação física não encontrada para este aluno");
        }

        return avaliacao;
    }

    @Transactional
    public void deletarAluno(Integer alunoId) throws NotFoundException{
        AlunosEntity aluno = alunosRepository.findByIdFetch(alunoId)
                .orElseThrow(() -> new NotFoundException("Aluno não encontrado"));

        List<Integer> treinosAlunoIds = aluno.getTreinos().stream()
                .map(TreinosEntity::getId)
                .toList();

        treinosRepository.deleteById(treinosAlunoIds);

        alunosRepository.deleteById(alunoId);

        avaliacoesFisicasRepository.deleteById(aluno.getAvaliacoesFisicas().getId());

    }
}
