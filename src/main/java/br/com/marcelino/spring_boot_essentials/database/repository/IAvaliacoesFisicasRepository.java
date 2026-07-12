package br.com.marcelino.spring_boot_essentials.database.repository;

import br.com.marcelino.spring_boot_essentials.database.model.AvaliacoesFisicasEntity;
import br.com.marcelino.spring_boot_essentials.dto.IAvaliacoesFisicasProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;

import java.util.List;

public interface IAvaliacoesFisicasRepository extends JpaRepository<AvaliacoesFisicasEntity, Integer> {

    @NativeQuery(value = """
        SELECT  a.id                            idAluno,
                a.nome                          nomeAluno,
                af.id                           idAvaliacao,
                af.peso                         peso,
                af.altura                       altura,
                af.percentual_gordura_corporal  percentualGorduralCorporal
        FROM avaliacao_fisicas af
        INNER JOIN alunos a
        ON a.avaliacao_fisica_id = af.id
        """)
    List<IAvaliacoesFisicasProjection> getAllAvaliacoes();

    @NativeQuery(value = """
        SELECT  a.id                            idAluno,
                a.nome                          nomeAluno,
                af.id                           idAvaliacao,
                af.peso                         peso,
                af.altura                       altura,
                af.percentual_gordura_corporal  percentualGorduralCorporal
        FROM avaliacao_fisicas af
        INNER JOIN alunos a
        ON a.avaliacao_fisica_id = af.id
        """,
    countQuery = """
        SELECT  count(*)
        FROM avaliacao_fisicas af
        INNER JOIN alunos a 
        ON a.avaliacao_fisica_id = af.id
        """)
    Page<IAvaliacoesFisicasProjection> getAllAvaliacoesPage(Pageable pageable);
}
