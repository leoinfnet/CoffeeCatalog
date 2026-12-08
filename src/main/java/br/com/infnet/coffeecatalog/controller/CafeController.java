package br.com.infnet.coffeecatalog.controller;

import br.com.infnet.coffeecatalog.model.Cafe;
import br.com.infnet.coffeecatalog.service.CafeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/cafes")
@RequiredArgsConstructor
public class CafeController {

    private final CafeService cafeService;

    @PostMapping
    public ResponseEntity<Cafe> cadastrar(@RequestBody Cafe cafe) {
        Cafe cafeCriado = cafeService.cadastrar(cafe);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(cafeCriado.getId())
                .toUri();

        return ResponseEntity.created(location).body(cafeCriado);
    }

    @GetMapping
    public ResponseEntity<List<Cafe>> listarTodos() {
        return ResponseEntity.ok(cafeService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cafe> buscarPorId(@PathVariable Long id) {
        Cafe cafe = cafeService.buscarPorId(id);
        if (cafe == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(cafe);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cafe> atualizar(@PathVariable Long id, @RequestBody Cafe cafe) {
        Cafe cafeAtualizado = cafeService.atualizar(id, cafe);
        if (cafeAtualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(cafeAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        if (!cafeService.excluir(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/busca")
    public ResponseEntity<List<Cafe>> buscarPorNome(@RequestParam String nome) {
        return ResponseEntity.ok(cafeService.buscarPorNome(nome));
    }
}
