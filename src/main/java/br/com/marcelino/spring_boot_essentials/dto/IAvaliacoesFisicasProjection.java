package br.com.marcelino.spring_boot_essentials.dto;

import java.math.BigDecimal;

public interface IAvaliacoesFisicasProjection {
    Integer getIdAluno();
    String getNomeAluno();
    Integer getIdAvaliacao();
    BigDecimal getPeso();
    BigDecimal getAltura();
    BigDecimal getPercentualGorduralCorporal();
}
