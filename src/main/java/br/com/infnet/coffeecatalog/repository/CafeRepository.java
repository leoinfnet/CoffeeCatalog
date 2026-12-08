package br.com.infnet.coffeecatalog.repository;

import br.com.infnet.coffeecatalog.model.Cafe;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CafeRepository extends JpaRepository<Cafe,Long> {
    List<Cafe> findByNomeIgnoreCase(String nome);
    List<Cafe>  findByNomeContainingIgnoreCase(String nome);
    List<Cafe> findByNomeAndDisponivel(String nome, boolean disponivel);
}


//Generics
/*
   CALCULADORA<T>
      SOMA(T a,T b){
        return a + b;
      }
            SOMA(int a,int b){
        return a + b;
      }
    new Calculadora();
    soma(3, 3)
    new Calculadora<INT>()
    SOMA INT, FLOAT, DOUBLE

 */