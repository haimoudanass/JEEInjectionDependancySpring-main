# JEEInjectionDependancySpring

Projet Java / Spring illustrant l'injection de dépendances (IoC) : injection manuelle, configuration par fichier, Spring XML et annotations.

## Prérequis

- Java 21+
- Maven 3.9+

## Compilation

```bash
mvn compile
```

## Exécution

Depuis IntelliJ : exécuter une classe `anass.pres.Pres*` (Pres1, Pres2, PresSpringXML, PresSpringAnnotations).

En ligne de commande (après `mvn compile` et génération du classpath) :

```bash
mvn "-Dmdep.outputFile=target/classpath.txt" dependency:build-classpath
java -cp "target/classes;$(cat target/classpath.txt)" anass.pres.PresSpringXML
```

## Structure

- `anass.dao` — accès aux données
- `anass.metier` — logique métier
- `anass.pres` — couches de présentation / démos
- `config.txt` / `config.xml` — configuration IoC

## Auteur

Anass
