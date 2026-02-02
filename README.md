# 📘 Lab 5 — Récursion : Calculer la factorielle

## 📚 Cours
Fondamentaux de la programmation en Kotlin

---

## 🎯 Objectifs
- Comprendre le principe de la récursion
- Identifier le **cas de base** d’une fonction récursive
- Implémenter la factorielle :
  - avec une boucle (approche itérative)
  - avec une fonction récursive
- Suivre l’exécution des appels récursifs pas à pas


---

## 🧮 Contexte — La factorielle
En mathématiques :

- 1! = 1  
- 2! = 2  
- 3! = 6  
- 4! = 24  
- 5! = 120  

Relation récursive :
````
factorial(n) = factorial(n - 1) × n
````

---

## 🔁 Task 1 — Factorielle itérative
- Calcul de la factorielle avec une boucle `for`
- Utilisation d’un accumulateur
- Compréhension étape par étape du calcul

---

## 🔂 Task 2 — Logique récursive
- Décomposition du problème :
  - petit cas → retour direct
  - grand cas → appel de la fonction sur `n - 1`

---

## 🔄 Task 3 — Factorielle récursive
- Implémentation d’une fonction récursive
- Utilisation d’un cas de base pour éviter une récursion infinie
- Comparaison avec la version itérative

---

## 🔍 Task 4 — Suivi des appels récursifs
- Analyse de la pile d’appels
- Compréhension de la phase de descente et de remontée

---

## 🖨️ Task 5 — Tracer la récursion
- Ajout de `println()` pour visualiser :
  - les appels
  - les retours
- Meilleure compréhension du fonctionnement interne

---
## Résultat
<div align="center"> <img src="image/image1.jpeg" alt="Résultat image 1" width="1000"/> <p><em>Figure 1</em></p> </div>
<div align="center"> <img src="image/image2.jpeg" alt="Résultat image 2" width="1000"/> <p><em>Figure 2</em></p> </div>
<div align="center"> <img src="image/image3.jpeg" alt="Résultat image 3" width="1000"/> <p><em>Figure 3</em></p> </div>
<div align="center"> <img src="image/image4.jpeg" alt="Résultat image 4" width="1000"/> <p><em>Figure 4</em></p> </div>
<div align="center"> <img src="image/image5.jpeg" alt="Résultat image 5" width="1000"/> <p><em>Figure 5</em></p> </div>
