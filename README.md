# Pokémon

Šis ir Java OOP projekts, kurā izveidota Pokémonu spēle. Programmā iespējams veidot dažādu tipu Pokémonus, pārvaldīt to īpašības un piedalīties turnīros.

![Project banner](https://thumb.wikimedia.org/wikipedia/commons/thumb/9/98/International_Pok%C3%A9mon_logo.svg/1280px-International_Pok%C3%A9mon_logo.svg.png?utm_source=en.wikipedia.org&utm_campaign=index&utm_content=thumbnail)
## Programmas iespējas

- Izveidot elektriskos un ūdens Pokémonus.
- Apskatīt izveidotos Pokémonus un to atribūtus.
- Dziedēt Pokémonus.
- Attīstīt Pokémonus un paaugstināt to līmeni.
- Piedalīties Pokémonu turnīrā.
- Uzbrukt, izvairīties un padoties turnīra laikā.
- Izmantot Pokémonu īpašās spējas.
- Saglabāt un ielādēt spēles progresu.
- Sākt spēli no jauna.
- Atskaņot skaņas efektus un fona mūziku.

## Programmas klases

**Pokedatnis** - galvenā klase, kurā atrodas programmas izvēlne, Pokémonu izveide un pārvaldība.

**Pokemons** - abstraktā klase, kurā atrodas kopīgie Pokémonu atribūti un metodes.

**ElektriskaisP** - klase, kas manto `Pokemons` klasi. Tai ir elektriskā tipa uzbrukums un iespēja paralizēt pretinieku.

**UdensP** - klase, kas manto `Pokemons` klasi. Tai ir ūdens tipa uzbrukums un iespēja atjaunot dzīvību.

**Turnirs** - klase, kas nodrošina Pokémonu cīņu norisi un rezultātu noteikšanu.

**PokemonuAtteli** - klase, kas ielādē un attēlo Pokémonu attēlus.

**Skana** - klase, kas nodrošina skaņas efektu un fona mūzikas atskaņošanu.

**Saglabasana** - klase, kas nodrošina spēles progresa saglabāšanu, ielādēšanu un dzēšanu.

## Datu saglabāšana

Spēles dati tiek saglabāti teksta datnē `saglabajums.txt`. Saglabāšanai un ielādēšanai izmanto `Saglabasana` klasi. Saglabājumā tiek ierakstīta informācija par Pokémoniem, to līmeni, dzīvību, spēku un citiem atribūtiem.

Ja saglabājuma fails eksistē, spēles progress tiek automātiski ielādēts, palaižot programmu.

## Programmas palaišana

Programmu var palaist Eclipse vidē, atverot `Pokedatnis.java` failu un izvēloties **Run As → Java Application**.

Programmu iespējams palaist arī, atverot izveidoto `.jar` failu.
