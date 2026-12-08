package br.com.infnet.coffeecatalog.service;

import br.com.infnet.coffeecatalog.model.Cafe;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class CafeService {

    private final List<Cafe> cafes = new ArrayList<>();
    private Long proximoId = 1L;

    public CafeService() {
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
        cafe.setId(proximoId);
        proximoId++;
        cafes.add(cafe);
        return cafe;
    }

    public List<Cafe> listarTodos() {
        return cafes;
    }

    public Cafe buscarPorId(Long id) {
        for (Cafe cafe : cafes) {
            if (cafe.getId().equals(id)) {
                return cafe;
            }
        }
        return null;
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
    }

    public boolean excluir(Long id) {
        for (Cafe cafe : cafes) {
            if (cafe.getId().equals(id)) {
                cafes.remove(cafe);
                return true;
            }
        }
        return false;
    }

    public List<Cafe> buscarPorNome(String nome) {
        List<Cafe> cafesEncontrados = new ArrayList<>();

        for (Cafe cafe : cafes) {
            if (cafe.getNome().toLowerCase().contains(nome.toLowerCase())) {
                cafesEncontrados.add(cafe);
            }
        }

        return cafesEncontrados;
    }
}
