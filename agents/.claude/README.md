# Additional project context

Additional project context is located in `.claude/reference`


# Use these agents globally

Copy this to user directory:

    cp -r . ~

# Project specific decisions

Besides what is already in repository, each project should also include decisions.md file. This file includes all decisions that the team made in their meetings. Decisions regarding infrastructure, dependencies, business logic.

# Navodila za AI

Definiraj namen, cilj, output format


Kreiraj osnutek rešitve (proof of concept): Minimalni produkt, brez detajlov in olepšav.

Iz omenjenega osnutka naredi skill, ki se kreira vsakič, ko uporabnik omeni. 

Za specialne skile vrni več variacij rezultatov.

Definiraj handlanje napak - za vsako napako naj AI zapiše popravek v skill: Vzrok napake in pravilo, da se ne bo več ponovila.

Definiraj zanko in število iteracij. Če workflow faila, popravi korak in poizkusi še enkrat. Število poizkusov je definirano v skilu. 

Definiraj obliko izpisa - html ali artifakti. Za izpis natančno definiraj obseg podatkov.

Uporabljaj sub skille.

dodaj: be ambitious

Piši navodila kot briefanje novih team memberjev. Dodaj kontekst. Opiši job, zakaj je pomembno, pravila pri izvajanju, kaj pomeni job končan. Idealno je podati primer uspešnega rezultata.

Naredi vsak output visual.

Potrebno je vzdrževati Claude setup. Brisanje connectorjev, skilov, ki se ne uporabljajo. Uporabi detox skill.

Context rot: uporabi context compact (z ali brez specifičnim znanjem). Alternativno uporabi subagente. 

Uporabi Claude projects - vsak task v ločenem threadu in ločen main thread.

Naredi skile:

Naredi reverse engeneering iz uspešnih outputov (kreiraj skil iz teh rezultatov)

Naredi task iz obstoječega procesa

Naredi recording skilla 