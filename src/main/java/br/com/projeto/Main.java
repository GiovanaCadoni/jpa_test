package br.com.projeto;

import br.com.projeto.domain.Produto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("ProdutoPU");

        EntityManager em = emf.createEntityManager();

        Produto produto = new Produto(
                "Notebook",
                new BigDecimal("3500.00"),
                5
        );

        em.getTransaction().begin();

        em.persist(produto);

        em.getTransaction().commit();

        em.close();
        emf.close();

        System.out.println("Produto salvo com sucesso!");
    }
}