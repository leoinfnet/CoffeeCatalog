package br.com.infnet.coffeecatalog.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "TBL_CAFES")
public class Cafe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String produtor;
    @Column(name = "origem_cafe")
    private String origem;
    private String torra;
    @Column(length = 1000)
    private String notasSensoriais;
    private Double pontuacao;
    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal preco;
    private boolean disponivel;
}
//Entidade -> Entity
/*
    POJO -> PLain Old Java Object
    Construtor Defatult -> publico ou protected
    > Metodo Get e Set para todos os atributos.
 */