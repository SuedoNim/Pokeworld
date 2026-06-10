```flatbuffers
// schemas/pokemon_data.fbs

namespace game.data;

table PokemonSpecies {
  nationalDexId: ushort;
  baseHP: ubyte;
  baseAttack: ubyte;
  baseDefense: ubyte;
  baseSpAtk: ubyte;
  baseSpDef: ubyte;
  baseSpeed: ubyte;
  type1: ubyte;
  type2: ubyte;
  ability1: ubyte;
  ability2: ubyte;
  hiddenAbility: ubyte;
  catchRate: ubyte;
  baseExp: ubyte;
  growthRate: ubyte;
  movePoolIds: [ushort];
}

table PokemonDatabase {
  species: [PokemonSpecies];
}

root_type PokemonDatabase;
```

```flatbuffers
// schemas/moves.fbs

namespace game.data;

table Move {
  moveId: ushort;
  name: string;
  type: ubyte;
  category: ubyte;     // 0=Physical, 1=Special, 2=Status
  power: ubyte;
  accuracy: ubyte;
  pp: ubyte;
  priority: byte;
  effect: ubyte;
  effectChance: ubyte;
}

table MoveDatabase {
  moves: [Move];
}

root_type MoveDatabase;
```
