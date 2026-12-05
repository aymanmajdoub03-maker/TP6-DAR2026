# TP6 : Service Banque en CORBA

## Informations générales

- **Étudiant :** Majdoub Ayman
- **Classe :** LSI 3 Groupe: 3.2
- **Matière :** Développement d’applications réparties
- **Année universitaire :** 2026-2027

## Objectifs

- Créer un service bancaire distribué avec Java et CORBA.
- Permettre la création, la consultation, le versement et le retrait sur un compte.
- Convertir un montant en euros en dinars tunisiens.

## Étape 1 : Serveur et annuaire

L’interface `Banque.idl` définit le compte et les opérations distantes. Le serveur publie le service `BanqueService` dans l’annuaire CORBA, sur le port `900`.

### Logs du serveur

```text
Serveur bancaire prêt et enregistré dans l'annuaire sur le port 900.
Compte créé : numéro 1001, solde initial 500.0 DT.
Versement effectué. Nouveau solde du compte 1001 : 650.0 DT.
Retrait effectué. Nouveau solde du compte 1001 : 600.0 DT.
```

## Étape 2 : Client bancaire

Le client crée un compte, consulte son solde, effectue un versement et un retrait, puis affiche la liste des comptes.

### Résultat obtenu

```text
Compte 1001 : 500.0 DT.
Compte 1001 : 600.0 DT.
Liste des comptes :
Compte 1001 : 600.0 DT.
100.0 EUR correspondent à 330.0 DT.
```

## Conversion

Le taux utilisé dans cet exemple est de **1 EUR = 3,3 DT**.

![Conversion de 100 euros en dinars tunisiens](pic/100eur_330dt.png)

## Exécution

Avec le JDK 8, lancer les programmes dans cet ordre :

1. `tnameserv -ORBInitialPort 900`
2. `BanqueServer`
3. `BanqueClient`

## Synthèse

Ce TP met en pratique la communication client-serveur avec CORBA. L’IDL décrit les données et les opérations du service ; les classes générées permettent au client d’appeler le serveur à distance. Les comptes restent en mémoire et sont réinitialisés au redémarrage du serveur.
