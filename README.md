# Predstavitev MPAndroidChart

Za vizualizacijo podatkov v mobilni aplikaciji Android sem izbral odprtokodno knjižnico MPAndroidChart. Knjižnica omogoča enostavno, hitro in visoko prilagodljivo izrisovanje različnih vrst grafov (črtni, stolpični, tortni...) neposredno v uporabniškem vmesniku Androida. Ker standardni Android SDK ne ponuja vgrajenih naprednih komponent za izris grafov, je uporaba knjižnice najbolj smiselna rešitev za pregledno predstavitev podatkov uporabniku.

Povezava do repozitorija: https://github.com/philjay/mpandroidchart

### Prednosti
- širok nabor grafov (črtni, stolpični, tortni, "svečnik", "radar"...)
- interaktivnost (zoom, panning, highlighting)
- določanje stilov (osi, legende, barve...)
- zmogljivost (avtor navaja, da se 30.000 točk izrisuje brez težav)

### Slabosti
- zaradi velike prilagodljivosti (nastavitev) lahko koda nepregledna
- le 2D vizualizacija

### Licenca
Apache License, Version 2.0., Copyright 2014-2026 Philipp Jahoda

Omogočena je prosta uporaba, spreminjanje, distribucija, tudi za komercialne projekte. (treba je ohraniti obvestilo o avtorskih pravicah in licenca)

### Število uporabnikov
Ena bolj priljubljenih knjižnic za izris grafov.
Stanje na dan 13. 12. 2026 na GitHub:
- okoli 38.200 stars
- okoli 9.000 forkov

### Časovna in prostorska zahtevnost

Vir (na dan 13. 12. 2026): https://philjay.cc/mpandroidchart/docs/performance/

Opombe: izrisuje (draw) se le vidne točke.
Ena točka pri črtnem grafu "košta" 0,76 mikrosekund, pri stolpičnem (bar) pa okoli 3,1 mikrosekunde.
Primeri:
- 1.000 točk: črtni (1,7 ms), stolpični (4,3 ms)
- 50.000 točk: črtni (39,8 ms), stolpični (156,6 ms)

chart.isDecimationEnabled = true [če imamo več točk kot pa pikslov na ekranu]

V kontekstu izrisa 10.000 oz. 50.000 točk s črtnim in stolpičnim diagramom je hitrejša napram drugim knjižnicam, kot so KoalaPlot, Vico in YCharts

Časovna zahtevnost:
- iskanje min in max (linearna zahtevnost)
- iskanje prve in zadnje vidne točke na zaslonu z binarnim iskanjem (logaritemska zahtevnost), sledi izris (linearna zahtevnost)
  - [binarno iskanje v že urejenem seznamu: razpolavljamo območje iskanja - začnemo na sredini in eno polovico seznama lahko takoj zavržemo, nato na preostalem delu začnemo na sredini, ponovno se zavrže del, v katerem vemo, da ne bo vrednosti in to ponavljamo, dokler ne najdemo iskane vrednosti]

Prostorska zahtevnost:
- vsaka točka je shranjena v seznamu (naraščanje je linearno)

Več: https://github.com/PhilJay/MPAndroidChart/blob/master/MPChartLib/src/main/kotlin/com/github/mikephil/charting/data/DataSet.kt

### Vzdrževanje
Na dan 13. 12. 2026 je navedenih 68 sodelavcev repozitorija (contributors), zadnji commit pa je bil izveden pred 2 mesecema.

### Scenariji uporabe
- Finance: mesečni prihodki, odhodki s stolpičnim grafom
- Volitve: število glasov ZA/PROTI s tortnim diagramom
- Vrednost neke valute: s črtnim diagramom
- Temperatura v stanovanju čez dan: s črtim diagramom (npr. koleracija z zunanjo temperaturo)
- Trgovanje na borzi: graf s svečniki (candlestick chart):
  - cena ob začetku trgovanja
  - cena ob koncu trgovanja
  - najnižja cena v tem dnevu
  - najvišja cena v tem dnevu

## Navodila za uporabo

Prenesti projekt, odpreti v Android Studio in sinhronizirati Gradle.

Po zagonu aplikacije lahko med različnimi grafi preklapljamo z izbiro grafa s pritiskom na gumb na vrhu zaslona.

## Primeri delovanja

### 1. Finance (Stolpični graf)
![Finance](readme_images/finance.jpg)

### 2. Volitve (Tortni diagram)
![Volitve](readme_images/volitve.jpg)

### 3. Valuta (Črtni graf)
![Valuta](readme_images/valuta.jpg)

### 4. Temperatura (Dvojni črtni graf)
![Temperatura](readme_images/temperatura.jpg)

### 5. Borza (Graf svečnikov)
![Borza](readme_images/delnica.jpg)

## Uporaba knjižnice pri nalogi iz vaj
V nadaljevanju je prikazan primer uporabe knjižnice pri 1. sklopu vaj pri tem predmetu. Gre za prikaz grafa, ki za podatke uporablja analitiko, pri kateri smo zbirali podatke o številu odpiranj posamezne od treh aktivnosti.

![Analitika](readme_images/analitika.jpg)

## Primeri izjem
- Ne podamo podatkov (prazen seznam podatkov)
- Združevanje stolpcev (klic groupBars z manj kot dvema nizoma podatkov)
- V primeru, da podamo seznam, kjer Entry-ji niso sortirani po x-u, to privede do napačnega binarnega sortiranja
