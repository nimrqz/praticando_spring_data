package br.com.marcelino.spring_boot_essentials.controller;

import br.com.marcelino.spring_boot_essentials.dto.AvaliacaoFisicaDTO;
import br.com.marcelino.spring_boot_essentials.dto.IAvaliacoesFisicasProjection;
import br.com.marcelino.spring_boot_essentials.exception.BadRequestException;
import br.com.marcelino.spring_boot_essentials.exception.NotFoundException;
import br.com.marcelino.spring_boot_essentials.service.AvaliacaoFisicaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/avaliacoes")
@RequiredArgsConstructor
public class AvaliacoesFisicasController {

    private final AvaliacaoFisicaService avaliacaoFisicaService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void criarAvaliacaoFisica(@Valid @RequestBody AvaliacaoFisicaDTO avaliacaoFisicaDTO) throws NotFoundException, BadRequestException {
        avaliacaoFisicaService.criarAvaliacaoFisica(avaliacaoFisicaDTO);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<IAvaliacoesFisicasProjection> getAllAvaliacoes(){
        return avaliacaoFisicaService.getAllAvaliacoes();
    }

    @GetMapping("/page/{page}/size/{size}")
    @ResponseStatus(HttpStatus.OK)
    public Page<IAvaliacoesFisicasProjection> getAllAvaliacoesPageable(@Valid @PathVariable Integer page,
                                                                       @PathVariable Integer size){
        return avaliacaoFisicaService.getAllAvaliacoesPageable(page, size);
    }

}
