# Hibernate Second-Level Cache (Ehcache) 

Ce projet est une démonstration technique de l'implémentation du **cache de second niveau** avec **Hibernate** et **Ehcache**. L'objectif principal est d'optimiser les performances d'une application Java en réduisant le nombre de requêtes directes vers la base de données MySQL.

##  Technologies Utilisées
* **Java** (JDK 17+)
* **Hibernate ORM** * **Ehcache** (Fournisseur de cache)
* **MySQL** (Base de données)
* **Maven** (Gestionnaire de dépendances)

##  Concepts Clés
* **Premier Niveau (L1) :** Activé par défaut (Scope : Session).
* **Second Niveau (L2) :** Partagé entre toutes les sessions (Scope : SessionFactory).
* **Cache de Requêtes :** Permet de stocker les résultats des requêtes JPQL/HQL.
## Structure du Projet

<img width="501" height="531" alt="Structure_projet_ drawio" src="https://github.com/user-attachments/assets/dfcddaec-859c-47c7-929b-e8853da09537" />

## Video Demo

https://github.com/user-attachments/assets/59805ca6-b756-405c-b2fd-9a269a4e8e0b

## Conclusion

Ce projet illustre l'utilisation du Second Level Cache avec Hibernate afin d'améliorer les performances d'une application Java utilisant JPA.
Grâce à ce mécanisme de cache, il est possible de réduire le nombre d'accès à la base de données et d'optimiser le temps de réponse de l'application.

Ce projet permet également de mieux comprendre la configuration du cache, le fonctionnement d'Hibernate ainsi que les bonnes pratiques pour développer des applications Java plus performantes.


