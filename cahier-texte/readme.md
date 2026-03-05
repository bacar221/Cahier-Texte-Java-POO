# Application de Gestion du Cahier de Texte Numérique

## Description
Application JavaFX de dématérialisation du cahier de texte permettant le suivi pédagogique, 
la validation des séances et la génération de rapports PDF.

## Technologies utilisées
- Langage : Java 17+
- Interface : JavaFX
- Base de données : MySQL
- Gestion de projet : Maven
- Bibliothèque PDF : iText

## Installation
1. Importer la base de données `gestion_cahier_texte.sql` dans MySQL (XAMPP).
2. Configurer les accès dans `src/main/java/com/ecole/utils/Database.java`.
3. Lancer la compilation avec `mvn clean install`.
4. Lancer l'application via la classe `Launcher.java`.

## Identifiants de test
- Chef : moussa@ecole.sn / 1234
- Enseignant : amina@ecole.sn / 1234
- Responsable : oumar@ecole.sn / 1234