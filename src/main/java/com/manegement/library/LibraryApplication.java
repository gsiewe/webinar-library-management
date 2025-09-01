package com.manegement.library;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LibraryApplication {

	public static void main(String[] args) {
		SpringApplication.run(LibraryApplication.class, args);
	}

    // de quitter directement du probleme au code
    // les etapes de developpement dune application spring boot
    // 1. comprendre le domaine et les exigences
    // 2. identifier les cas d'utilisation et les scénarios
    // 3. identifier les entités (composantes, acteurs) et les relations entre elles. les relations permettent d'identifier le flow d'information et les interactions
    // une technique courante pour modeliser une application est l'utilisation du Domain Driven Design (DDD)

    // le cas cetait une application de gestion de bibliothèque
    // les entités principales sont : Livre, Membre (User), Emprunt, Réservation, Gérant, Administrateur, Amende

    // emprunter un livre : je me pose la question, qui peut emprunter un livre ? un membre; un membre emprunte un livre ; entité membre -> action emprunter -> entité livre
    // un aggregat est une racine d'entité qui regroupe plusieurs entités liées. Par exemple, un emprunt peut être une agrégat qui regroupe les entités membre et livre


    // Aggregate: Emprunt (Emprunt), Inventaire (Livre), Amende (Amende), Membre, Gérant


    // reserver un livre : qui peut reserver un livre ? un membre
    // gérer les livres : qui peut gérer les livres ? un gérant ou un administrateur
    // retourner un livre : qui peut retourner un livre ? un membre
    // payer une amende : qui peut payer une amende ? un membre
    // generer une amende: qui peut generer une amende ? un gérant ou un administrateur
    // ajouter un livre : qui peut ajouter un livre ? un gérant ou un administrateur
    // supprimer un livre
    // mettre à jour les informations d'un livre
    // gérer les membres
    // ....


    // 4. concevoir l'architecture de l'application en utilisant des principes de conception tels que la séparation des préoccupations, l'inversion de contrôle et l'injection de dépendances
    // 5. coder l'application en suivant les meilleures pratiques de codage et en utilisant des frameworks appropriés : UML
    // 6. tester l'application pour s'assurer qu'elle répond aux exigences et fonctionne correctement
    // 7. déployer l'application dans un environnement de production et assurer sa maintenance continue


    // microservices et chacun a son repository
    // monolithe modulaire : une seule application avec des modules bien définis

    // architecture hexagonale (ports et adaptateurs) :

    // architure en couches (layered architecture) :
    // contrôleur (controller) : gérer les requêtes HTTP et les réponses
    // service : logique métier
    // repository : accès aux données


    // la logique métier doit être indépendante de la technologie (base de données, framework, etc.)

}
