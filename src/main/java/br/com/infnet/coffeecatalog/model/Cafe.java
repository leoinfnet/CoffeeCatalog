package br.com.infnet.coffeecatalog.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Cafe {

    private Long id;
    private String nome;
    private String produtor;
    private String origem;
    private String torra;
    private String notasSensoriais;
    private Double pontuacao;
    private BigDecimal preco;
    private boolean disponivel;
}
