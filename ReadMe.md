# Pizza bestillingssystem

## Formål

I skal refaktorere et eksisterende Java-program, så det i højere grad følger principperne bag clean architecture.

Programmet er et konsolbaseret pizza bestillingssystem, hvor brugeren kan:

- se menuen
- oprette en ordre
- tilføje pizzaer til ordren
- tilføje ekstra toppings
- beregne samlet pris
- gemme ordren i en fil
- se tidligere ordrer

Den nuværende løsning virker, men koden er med vilje skrevet som spaghetti-kode.

## Jeres opgave

I skal analysere den eksisterende kode og refaktorere den, så den får en mere tydelig struktur.

## Det forventes at I arbejder med

- opdeling af ansvar
- bedre navngivning
- færre lange metoder
- færre statiske variabler og metoder
- mindre dubleret kode
- bedre indkapsling
- tydelig adskillelse mellem:
    - domæne
    - use cases
    - input og output
    - dataadgang

## Clean architecture

Målet er ikke bare at få pænere kode, men at gøre løsningen lettere at:

- forstå
- teste
- udvide
- vedligeholde

I bør derfor overveje en struktur med fx:

- domain
- usecase
- infrastructure
- ui

## Spørgsmål I kan bruge i jeres analyse

- Hvor er forretningslogikken placeret
- Er UI og logik blandet sammen
- Er der klasser eller metoder med for mange ansvar
- Er der hårdkodede værdier, som burde flyttes
- Hvor er der dubleret kode
- Hvor er koden svær at teste
- Hvor er koblingen mellem klasser for tæt

## Minimumskrav

Jeres refaktorering skal som minimum:

- bevare programmets centrale funktionalitet
- gøre strukturen mere overskuelig
- adskille konsol-UI fra forretningslogik
- reducere mængden af spaghetti-kode
- gøre det tydeligere, hvor data, regler og brugerinteraktion hører hjemme

## Ekstra udfordringer

Hvis I bliver færdige, kan I overveje at:

- indføre interfaces
- lave en repository-abstraktion
- forbedre validering
- gøre prisberegning mere fleksibel
- gøre løsningen lettere at unit-teste

## Aflevering

I skal aflevere:

- den refaktorerede kode
- en kort forklaring af jeres arkitektur
- en kort beskrivelse af de vigtigste forbedringer, I har lavet