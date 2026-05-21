# Exercice 5 - Deplacement de la Reine (Queen)

## Description
Exercice 5 du Chapitre 6 - Programmation Orientee Objet en Java.
Remplacement de la methode `isValidMove` dans la classe `Queen` (Reine) 
pour valider les deplacements specifiques de la reine aux echecs.

## Structure du projet

```
src/
  Position.java   - Coordonnees sur l'echiquier (ligne, colonne)
  Piece.java      - Classe parente avec validation du plateau (1-8)
  Rock.java       - Tour : deplacement horizontal/vertical
  Bishop.java     - Fou : deplacement diagonal
  Queen.java      - Reine : deplacement horizontal, vertical OU diagonal
```

## Regles de la Reine
La Reine combine les mouvements de la Tour et du Fou :
- **Horizontal** : meme ligne
- **Vertical** : meme colonne
- **Diagonal** : |difference ligne| == |difference colonne|

## Compilation
```bash
cd src
javac *.java
```
