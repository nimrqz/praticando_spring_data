package br.com.marcelino.spring_boot_essentials.service;

import br.com.marcelino.spring_boot_essentials.database.model.AlunosEntity;
import br.com.marcelino.spring_boot_essentials.database.model.AvaliacoesFisicasEntity;
import br.com.marcelino.spring_boot_essentials.database.repository.IAlunosRepository;
import br.com.marcelino.spring_boot_essentials.database.repository.IAvaliacoesFisicasRepository;
import br.com.marcelino.spring_boot_essentials.dto.AvaliacaoFisicaDTO;
import br.com.marcelino.spring_boot_essentials.dto.IAvaliacoesFisicasProjection;
import br.com.marcelino.spring_boot_essentials.exception.BadRequestException;
import br.com.marcelino.spring_boot_essentials.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AvaliacaoFisicaService {

    private final IAlunosRepository alunosRepository;
    private final IAvaliacoesFisicasRepository avaliacoesFisicasRepository;

    public void criarAvaliacaoFisica(AvaliacaoFisicaDTO avaliacaoFisicaDTO) throws NotFoundException, BadRequestException {
        AlunosEntity aluno = alunosRepository.findById(avaliacaoFisicaDTO.getAlunoId())
                .orElseThrow(() -> new NotFoundException("Aluno não encontrado"));

        AvaliacoesFisicasEntity avaliacaoFisica = aluno.getAvaliacoesFisicas();
        if (avaliacaoFisica != null) {
            throw new BadRequestException("Avalição física já cadastrada para este aluno");
        }

        avaliacaoFisica = AvaliacoesFisicasEntity.builder()
                .peso(avaliacaoFisicaDTO.getPeso())
                .altura(avaliacaoFisicaDTO.getAltura())
                .porcentagemGorduraCorporal(avaliacaoFisicaDTO.getPorcentagemGorduraCorporal())
                .build();

        aluno.setAvaliacoesFisicas(avaliacaoFisica);
        alunosRepository.save(aluno);

    }

    public List<IAvaliacoesFisicasProjection> getAllAvaliacoes(){
        return avaliacoesFisicasRepository.getAllAvaliacoes();
    }

    public Page<IAvaliacoesFisicasProjection> getAllAvaliacoesPageable(Integer page, Integer size){
        return avaliacoesFisicasRepository.getAllAvaliacoesPage(PageRequest.of(page, size));
    }

}
