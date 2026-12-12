package net.lucyfuru.bladursgate.npcs;

import net.minecraft.util.StringRepresentable;

import java.util.List;

public enum Traits implements StringRepresentable {
    // Formato: RASGO("id", elegiblePorJugador, esSexualidad)

    // --- RASGOS COMPARTIDOS: FÍSICOS (Puedes tener todos los que quieras) ---
    DWARFISM("dwarfism", true, false),
    ALBINISM("albinism", true, false),
    HETEROCHROMIA("heterochromia", true, false),

    // --- RASGOS COMPARTIDOS: SEXUALIDAD (Solo puedes tener uno) ---
    HETEROSEXUAL("heterosexual", true, true),
    BISEXUAL("bisexual", true, true),
    GAY("gay", true, true),

    // --- RASGOS DE PERSONALIDAD Y FÍSICOS (Exclusivos de los NPCs) ---
    HYPERACTIVE("hyperactive", false, false),
    ADHD("adhd", false, false),               // TDA
    STRONG("strong", false, false),           // Más daño
    LAZY("lazy", false, false),               // Más lento
    FUNNY("funny", false, false),             // Cómica
    INTROVERTED("introverted", false, false), // No le gustan los temas personales
    FRIENDLY("friendly", false, false),       // Amigable
    CURIOUS("curious", false, false),         // Curiosa
    FLIRTY("flirty", false, false),           // Flirteadora
    SENSITIVE("sensitive", false, false),     // Pierde más afinidad por mala interacción
    WEAK("weak", false, false),               // Menos corazones de vida
    NEET("neet", false, false);               // Nini (no quiere trabajar)

    public static final EnumCodec<Traits> CODEC = StringRepresentable.fromEnum(Traits::values);

    private final String id;
    private final boolean playerSelectable;
    private final boolean sexuality;

    Traits(String id, boolean playerSelectable, boolean sexuality) {
        this.id = id;
        this.playerSelectable = playerSelectable;
        this.sexuality = sexuality;
    }

    public boolean isSexuality() {
        return this.sexuality;
    }

    // 1. Filtro por raza (prohíbe enanismo a los enanos)
    public boolean isAllowedFor(races race) {
        if (this == DWARFISM && race == races.DWARF) {
            return false;
        }
        return true;
    }

    // 2. Filtro para saber qué botones mostrar al Jugador
    public boolean canPlayerSelect(races race) {
        return this.playerSelectable && this.isAllowedFor(race);
    }

    // 3. Comprueba si se puede añadir este rasgo a una lista que ya tiene otros rasgos
    public boolean canBeAddedWith(List<Traits> currentTraits, races race) {
        if (!this.isAllowedFor(race)) {
            return false;
        }
        // Si este rasgo es una sexualidad, revisa uno por uno los rasgos que ya tiene
        if (this.sexuality) {
            for (Traits existing : currentTraits) {
                if (existing.isSexuality()) {
                    return false; // Como ya tiene una sexualidad, no deja añadir otra
                }
            }
        }
        return true; // Si no es sexualidad, te deja acumular tantos como quieras
    }

    @Override
    public String getSerializedName() {
        return this.id;
    }
}