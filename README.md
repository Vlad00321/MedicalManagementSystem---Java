# Medical Management System

O aplicație desktop Java pentru gestionarea pacienților și a programărilor medicale, dezvoltată folosind **JavaFX**.

## 🚀 Funcționalități Principale
* **Gestiune CRUD**: Administrarea completă a pacienților și programărilor.
* **Validare Inteligentă**: Sistem de prevenire a conflictelor (limită de 30 minute între programări pentru același pacient).
* **Undo/Redo**: Suport complet pentru anularea și refacerea acțiunilor prin intermediul unui `ActionManager`.
* **Filtrare Dinamică**: Căutarea pacienților și programărilor după criterii specifice.

## 🛠️ Detalii Tehnice
* **Arhitectură**: Layered Architecture (Domain, Repository, Service, GUI).
* **Interfață**: Creată cu **JavaFX** și **FXML** pentru o separare clară a design-ului de logică.
* **Design Patterns**: Repository Pattern, Service Layer, Command Pattern (pentru Undo/Redo).

## 💾 Persistența Datelor (Multi-Storage Support)
Proiectul este configurabil și suportă diverse metode de stocare a datelor, demonstrând utilizarea avansată a Interfețelor și a Genericelor:
* **SQL/Databases**: Integrare cu baze de date pentru stocare robustă.
* **JSON & CSV**: Suport pentru formate de fișiere standard industriale, ideale pentru interoperabilitate.
* **Binary Serialization**: Eficiență în salvarea stării obiectelor Java.
* **Configurabilitate**: Alegerea tipului de repository se face prin fișierul `repositorysettings`, fără a modifica codul sursă.

## 📂 Structura Proiectului
* `src/domain`: Modelele de date (`Patient`, `Appointment`).
* `src/repository`: Gestionarea stocării datelor (în memorie și binar).
* `src/service`: Logica de business a aplicației.
* `src/gui`: Interfața grafică și controllerele FXML.
