package org.example;

import org.example.service.DataInitService;
import org.example.service.PerformanceTestService;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class App {
    public static void main(String[] args) {
        // Création de l'EntityManagerFactory
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hibernate-performance");

        try {
            // Initialisation des données
            DataInitService dIs = new DataInitService(emf);
            dIs.initData();

            // Service de test de performance
            PerformanceTestService performanceTestService = new PerformanceTestService(emf);

            // Test 1: Problème N+1 sans optimisation
            System.out.println("\n\n---- TEST 1: Problème  n+1 sans optimisation ----");
            performanceTestService.testN1Problem();

            // Test 2: Résolution du problème N+1 avec JOIN FETCH
            System.out.println("\n\n---- TEST 2: Résolution  avec JOIN FETCH ----");
            performanceTestService.testJoinFetch();

            // Test 3: Résolution du problème N+1 avec Entity Graphs
            System.out.println("\n\n---- TEST 3: Résolution  avec ENTITY GRAPHS ----");
            performanceTestService.testEntityGraph();

            // Test 4: Test du cache de second niveau
            System.out.println("\n\n---- TEST 4: Cache de Second Niveau ----");
            performanceTestService.testSecondLevelCache();

            // Test 5: Comparaison des performances avec et sans cache
            System.out.println("\n\n---- TEST 5: Comparaison des performances ----");
            performanceTestService.testPerformanceComparison();

        }
        finally {
              // Fermeture de l'EntityManagerFactory
            emf.close();
        }
    }
}