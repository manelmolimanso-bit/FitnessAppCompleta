# FitnessApp B

Aquesta aplicació mòbil de Fitness s'ha desenvolupat com a projecte conjunt per a les següents assignatures:

- **Programació multimèdia i dispositius mòbils**
- **Desenvolupament d'interfícies**

---


## Activitat: llistat infinit d'exercicis

La pantalla **Entrenament** utilitza `LazyColumn` i consulta ExerciseDB amb Retrofit. Quan els últims tres elements de la pàgina carregada són visibles, es demana la següent pàgina mitjançant el cursor de l'API. Es mantenen els elements anteriors i s'eviten peticions simultànies i identificadors duplicats. La cerca continua filtrant els exercicis carregats; es pot esborrar el filtre per continuar la paginació.

Les imatges es carreguen amb Coil, amb suport per a GIF. Si la URL és nul·la, buida o es produeix un error, es mostra el recurs local `ic_exercise_unavailable`. El recompte indica quants exercicis s'han carregat. Si falla la petició de dades, hi ha un botó per tornar-ho a intentar.

### Demostració (vídeo de menys d'un minut)

1. Executar l'aplicació en mode debug i entrar a Entrenament amb Internet activat.
2. Mostrar les imatges originals i el recompte inicial.
3. Baixar pel llistat fins que es carreguin més exercicis; mostrar que augmenta el recompte.
4. Prémer **Prova: imatge no disponible**. Aquest control només apareix en mode debug i simula una URL absent en un exercici visible, sense modificar les dades de l'API. Mostrar el recurs local i prémer **Restaurar imatge (prova)**.

La càrrega real depèn de la disponibilitat de l'API i del CDN externs.

## Activitat: proves unitàries i d'integració

Es conserven les proves existents. Hi ha 14 mètodes de prova del càlcul de l'IMC, en dues classes de JUnit, amb dades fictícies, i el test unitari d'exemple. Les dues proves d'integració comproven l'actualització del resultat des de la pantalla de seguiment i l'escriptura/lectura de preferències Android. També es conserva el test instrumentat d'exemple.

- `app/src/test/.../CalculadoraIMCUnitTest.kt`
- `app/src/test/.../CalculadoraIMCActivitatTest.kt`
- `app/src/androidTest/.../WeightTrackingIntegrationTest.kt`
- `app/src/androidTest/.../PreferencesIntegrationTest.kt`

### Execució a Windows (terminal d'Android Studio)

```powershell
.\gradlew.bat testDebugUnitTest
.\gradlew.bat connectedDebugAndroidTest
```

Cal tenir un emulador o dispositiu connectat per a la segona ordre. Els tests s'han de validar a Android Studio abans del lliurament. No s'ha pogut compilar l'aplicació en l'entorn de revisió, perquè no hi ha SDK Android i la descàrrega de Gradle ha fallat.
