package br.com.infnet.coffeecatalog.service;

import br.com.infnet.coffeecatalog.model.Cafe;
import br.com.infnet.coffeecatalog.repository.CafeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CafeService {
    private final CafeRepository cafeRepository;

    private final List<Cafe> cafes = new ArrayList<>();
    private Long proximoId = 1L;

    public CafeService(CafeRepository cafeRepository) {
        this.cafeRepository = cafeRepository;
        cadastrar(new Cafe(null, "Bourbon Amarelo", "Fazenda Horizonte", "Cerrado Mineiro",
                "Média", "Chocolate ao leite, caramelo e castanhas", 86.5,
                new BigDecimal("42.90"), true));
        cadastrar(new Cafe(null, "Catuaí Vermelho", "Sítio Boa Vista", "Sul de Minas",
                "Média-clara", "Mel, frutas amarelas e baunilha", 87.0,
                new BigDecimal("47.50"), true));
        cadastrar(new Cafe(null, "Arara", "Fazenda Pedra Menina", "Caparaó",
                "Clara", "Frutas vermelhas, floral e melaço", 89.0,
                new BigDecimal("56.90"), true));
        cadastrar(new Cafe(null, "Mundo Novo", "Fazenda Santa Clara", "Mogiana Paulista",
                "Média", "Chocolate amargo, amêndoas e rapadura", 85.5,
                new BigDecimal("39.90"), false));
        cadastrar(new Cafe(null, "Topázio", "Sítio Diamante", "Chapada Diamantina",
                "Média-clara", "Jasmim, limão-siciliano e açúcar mascavo", 88.0,
                new BigDecimal("52.00"), true));
    }

    public Cafe cadastrar(Cafe cafe) {
        cafe.setId(null);
        cafeRepository.save(cafe);
        return cafe;
    }

    public List<Cafe> listarTodos() {
        return cafeRepository.findAll();
    }

    public Cafe buscarPorId(Long id) {
        return cafeRepository.findById(id).orElse(null);
        //[EMPTY,CAFE]
        //Optional
    }

    public Cafe atualizar(Long id, Cafe cafeAtualizado) {
        for (int indice = 0; indice < cafes.size(); indice++) {
            Cafe cafe = cafes.get(indice);
            if (cafe.getId().equals(id)) {
                cafeAtualizado.setId(id);
                cafes.set(indice, cafeAtualizado);
                return cafeAtualizado;
            }
        }
        return null;
        //TODO PARA FAZER CASA!
    }

    public boolean excluir(Long id) {
        boolean exists = cafeRepository.existsById(id);
        if(!exists) {return false;}
        cafeRepository.deleteById(id);
        return true;

    }

    public List<Cafe> buscarPorNome(String nome) {
        return cafeRepository.findByNomeAndDisponivel(nome,true);

    }
}
