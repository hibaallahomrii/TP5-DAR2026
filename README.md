# TP5 – Invocation de méthodes sur des objets distants avec Java RMI

**Matière :** Développement d'Applications Réparties – LSI3 – FSS (2026/2027)  
**Responsable du cours :** Amal ABID – **Enseignante TP :** Zeineb DAOUD

Ce dépôt contient les deux activités du TP5 :

| Dossier | Activité | Description |
|---|---|---|
| `Activite-1/` | 5-1 | Service de conversion de devises (EUR → TND) avec RMI |
| `Activite-2/` | 5-2 | Service de banque avec RMI puis RMI + JNDI |
| `capture/` | — | Captures d'écran des exécutions |

---

## Structure du dépôt

```
TP5-DAR2026/
├── README.md
├── capture/
├── Activite-1/
│   ├── conversionClient.jar              ← interface IConversion exportée
│   ├── RMIConversion_Server/
│   │   └── src/
│   │       ├── rmiService/  IConversion.java, ConversionImpl.java
│   │       └── rmiServer/   ConversionServer.java
│   └── RMIConversion_Client/
│       ├── lib/conversionClient.jar
│       └── src/rmiClient/   ConversionClient.java
└── Activite-2/
    ├── banqueClient.jar                  ← IBanque + Compte exportés
    ├── RMIBanque_Server/
    │   └── src/
    │       ├── jndi.properties
    │       ├── metier/      Compte.java
    │       ├── rmiService/  IBanque.java, BanqueImpl.java
    │       └── rmiServer/   BanqueServerRMI.java (étape 4), BanqueServer.java (étape 5 – JNDI)
    └── RMIBanque_Client/
        ├── lib/banqueClient.jar
        └── src/
            ├── jndi.properties
            └── rmiClient/   BanqueClientRMI.java (étape 4), BanqueClient.java (étape 5 – JNDI)
```

Chaque projet contient ses fichiers `.project` et `.classpath` : il peut être importé directement dans Eclipse  
(**File → Import → Existing Projects into Workspace**). Le `.jar` du client est déjà référencé dans le Build Path (`lib/`).

---

## Activité 5-1 : Service de conversion de devises

### Serveur – `RMIConversion_Server`
- **`rmiService.IConversion`** : interface distante qui étend `Remote` et déclare  
  `double convertirMontant(double mt) throws RemoteException`.
- **`rmiService.ConversionImpl`** : implémentation qui hérite de `UnicastRemoteObject` (taux utilisé : 1 EUR = 3,4 TND).
- **`rmiServer.ConversionServer`** :
  1. active l'annuaire avec `LocateRegistry.createRegistry(1099)` ;
  2. crée une instance de `ConversionImpl` ;
  3. publie la référence avec `Naming.rebind("rmi://localhost:1099/ConversionService", od)`.

### Client – `RMIConversion_Client`
- L'interface `IConversion` (seule, sans `ConversionImpl`) a été exportée dans **`conversionClient.jar`** puis ajoutée au Classpath du client.
- **`rmiClient.ConversionClient`** récupère le stub par `Naming.lookup(...)` et appelle `convertirMontant(500)`.

### Captures

Structure des projets :

![Structure Activité 1](capture/A1_1_structure_projets.png)

Exécution du serveur :

![Serveur conversion](capture/A1_2_execution_serveur.png)

Exécution du client (500 EUR = 1700 TND) :

![Client conversion](capture/A1_3_execution_client.png)

---

## Activité 5-2 : Service de banque avec RMI et JNDI

### Serveur – `RMIBanque_Server`
- **`metier.Compte`** : classe `Serializable` (code `int`, solde `double`, dateCreation `Date`). Elle est transmise **par valeur** entre client et serveur.
- **`rmiService.IBanque`** : interface distante avec
  - `String creerCompte(Compte c)` : crée le compte seulement si le code n'existe pas déjà ;
  - `String getInfoCompte(int code)` : consulte un compte.
- **`rmiService.BanqueImpl`** : stocke les comptes dans une `ConcurrentHashMap<Integer, Compte>` (`putIfAbsent` empêche les doublons).
- **`rmiServer.BanqueServerRMI`** (étape 4) : `LocateRegistry` + `Naming.rebind`.
- **`rmiServer.BanqueServer`** (étape 5) : enregistrement via **JNDI** (`new InitialContext().rebind("BanqueService", od)`).

### Client – `RMIBanque_Client`
- `IBanque` et `Compte` (sans `BanqueImpl`) sont exportés dans **`banqueClient.jar`**, ajouté au Classpath.
- **`rmiClient.BanqueClientRMI`** (étape 4) : `Naming.lookup(...)`.
- **`rmiClient.BanqueClient`** (étape 5) : `new InitialContext().lookup("BanqueService")`.

### Configuration JNDI – `src/jndi.properties` (serveur et client)

```properties
java.naming.factory.initial=com.sun.jndi.rmi.registry.RegistryContextFactory
java.naming.provider.url=rmi://localhost:1099
```

### Scénario de test
Le client crée les comptes 1 et 2, tente de recréer le compte 1 (refusé), puis consulte les comptes 1, 2 et 99 (inexistant).

### Captures

Structure des projets :

![Structure Activité 2](capture/A2_1_structure_projets.png)

Étape 4 – RMI classique (`BanqueServerRMI` / `BanqueClientRMI`) :

![RMI classique](capture/A2_2_execution_rmi.png)

Étape 5 – RMI + JNDI (`BanqueServer` / `BanqueClient`) :

![RMI JNDI](capture/A2_3_execution_jndi.png)

---

## Exécution

**Dans Eclipse :** lancer d'abord la classe serveur (*Run As → Java Application*), puis la classe client.

| Activité | Serveur | Client |
|---|---|---|
| 5-1 | `rmiServer.ConversionServer` | `rmiClient.ConversionClient` |
| 5-2 étape 4 | `rmiServer.BanqueServerRMI` | `rmiClient.BanqueClientRMI` |
| 5-2 étape 5 | `rmiServer.BanqueServer` | `rmiClient.BanqueClient` |

> Un seul serveur à la fois : ils utilisent tous le port 1099.

**En ligne de commande (exemple Activité 5-1) :**
```bash
cd Activite-1
javac -d RMIConversion_Server/bin $(find RMIConversion_Server/src -name "*.java")
javac -cp conversionClient.jar -d RMIConversion_Client/bin $(find RMIConversion_Client/src -name "*.java")
java -cp RMIConversion_Server/bin rmiServer.ConversionServer          # terminal 1
java -cp RMIConversion_Client/bin:conversionClient.jar rmiClient.ConversionClient   # terminal 2
```
(Sous Windows, remplacer `:` par `;` dans le classpath.)

---

## Synthèse

- **RMI** permet à un client d'appeler une méthode sur un objet situé dans une autre JVM comme s'il était local. Le client manipule un **stub** (proxy) qui sérialise les paramètres, les envoie au serveur et renvoie le résultat.
- Le **cycle de vie** d'un service distant suit quatre phases : **définition** de l'interface (`extends Remote`, `throws RemoteException`), **implémentation** (`UnicastRemoteObject`), **enregistrement** dans l'annuaire (`rmiregistry`, port 1099), puis **invocation** par le client après un `lookup`.
- Le client n'a besoin que de l'**interface** (et des classes échangées comme `Compte`) : c'est pourquoi on exporte un `.jar` sans l'implémentation. Le code métier reste sur le serveur.
- Les objets passés en paramètre ou en retour (comme `Compte`) doivent être **`Serializable`** : ils sont copiés par valeur, alors que l'objet distant (`BanqueImpl`) est référencé par stub.
- **JNDI** ajoute une couche d'abstraction au-dessus du registre RMI : le code utilise l'API standard `InitialContext` (`bind`/`rebind`/`lookup`), et l'emplacement de l'annuaire est déplacé dans `jndi.properties`. On peut ainsi changer de serveur ou de technologie d'annuaire sans modifier le code Java.
- Les tests montrent que la communication fonctionne de la même manière avec `Naming` et avec JNDI : création de comptes, refus d'un code en double et consultation d'un compte inexistant.
