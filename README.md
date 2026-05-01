# Exercice 4 - BankManager (Héritage et Polymorphisme)

## Présentation
Ce projet Java met en œuvre un système simple de gestion de comptes bancaires en utilisant les concepts d’héritage et de polymorphisme.

## Structure du projet
- BankAccount : classe parent contenant les informations de base (compte, solde)
- CheckingAccount : compte courant avec une limite
- SavingsAccount : compte épargne avec un taux d’intérêt
- COD : certificat de dépôt avec une durée
- Main : classe principale pour tester le programme

## Concepts utilisés
- Héritage (extends)
- Constructeurs avec super
- Redéfinition de méthode (@Override)
- Polymorphisme
- Encapsulation des données

## Fonctionnement
Chaque type de compte hérite de la classe BankAccount et ajoute ses propres caractéristiques.  
La méthode displayInfo() est redéfinie dans chaque classe afin d’afficher des informations spécifiques.

## Exécution
Lancer la classe Main dans IntelliJ IDEA pour afficher les informations des différents comptes.

## Exemple de sortie
=== COMPTE COURANT ===  
Compte : C001  
Solde : 50000  
Limite : 10000

=== COMPTE EPARGNE ===  
Compte : S001  
Solde : 80000  
Taux : 4.5%

=== CERTIFICAT DEPOT ===  
Compte : D001  
Solde : 150000  
Durée : 12 mois  