package net.lucyfuru.bladursgate.npcs;

import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;

import java.util.List;

public enum races implements StringRepresentable {
    // Formato: RAZA("id", altMin, altMax, anchMin, anchMax, velocidad, idiomaNativo, listaColoresPiel)

    HUMAN("human", 0.90f, 1.05f, 0.75f, 1.10f, 1.00f, Languages.COMMON,
            List.of(SkinTones.PALE, SkinTones.FAIR, SkinTones.TAN, SkinTones.OLIVE, SkinTones.BROWN, SkinTones.DARK_BROWN)),

    ELF("elf", 0.90f, 1.10f, 0.90f, 1.05f, 1.15f, Languages.ELVISH,
            List.of(SkinTones.PALE, SkinTones.FAIR, SkinTones.TAN, SkinTones.OLIVE, SkinTones.BROWN, SkinTones.DARK_BROWN)),

    TIEFLING("tiefling", 0.95f, 1.05f, 0.95f, 1.10f, 1.00f, Languages.COMMON,
            List.of(SkinTones.PALE, SkinTones.FAIR, SkinTones.TAN, SkinTones.OLIVE, SkinTones.BROWN, SkinTones.DARK_BROWN,
                    SkinTones.RED, SkinTones.PURPLE)),

    DWARF("dwarf", 0.65f, 0.80f, 0.95f, 1.20f, 0.90f, Languages.DWARVISH,
            List.of(SkinTones.PALE, SkinTones.FAIR, SkinTones.TAN, SkinTones.OLIVE, SkinTones.BROWN, SkinTones.DARK_BROWN)),

    DRAGONBORN("dragonborn", 0.90f, 1.05f, 1.02f, 1.10f, 1.08f, Languages.DRACONIAN,
            List.of(SkinTones.RED, SkinTones.BLUE, SkinTones.GREEN, SkinTones.PINK, SkinTones.BLACK)),

    DROW("drow", 0.90f, 1.05f, 0.90f, 1.00f, 1.00f, Languages.ELVISH,
            List.of(SkinTones.ASH_GREY, SkinTones.OBSIDIAN, SkinTones.PURPLE)),

    MERMAID("mermaid", 0.90f, 1.00f, 0.92f, 1.10f, 1.00f, Languages.AQUAN,
            List.of(SkinTones.RED, SkinTones.BLUE, SkinTones.GREEN, SkinTones.PINK, SkinTones.BLACK));

    public static final EnumCodec<races> CODEC = StringRepresentable.fromEnum(races::values);

    private final String id;
    private final float minHeight;
    private final float maxHeight;
    private final float minWidth;
    private final float maxWidth;
    private final float speedMultiplier;
    private final Languages nativeLanguage;
    private final List<SkinTones> allowedSkinTones;

    races(String id, float minHeight, float maxHeight, float minWidth, float maxWidth,
          float speedMultiplier, Languages nativeLanguage, List<SkinTones> allowedSkinTones) {
        this.id = id;
        this.minHeight = minHeight;
        this.maxHeight = maxHeight;
        this.minWidth = minWidth;
        this.maxWidth = maxWidth;
        this.speedMultiplier = speedMultiplier;
        this.nativeLanguage = nativeLanguage;
        this.allowedSkinTones = allowedSkinTones;
    }

    // --- MÉTODOS DE GENERACIÓN ALEATORIA (Para cuando aparezcan NPCs) ---
    public float getRandomHeight(RandomSource random) {
        return Mth.nextFloat(random, this.minHeight, this.maxHeight);
    }

    public float getRandomWidth(RandomSource random) {
        return Mth.nextFloat(random, this.minWidth, this.maxWidth);
    }

    public SkinTones getRandomSkinTone(RandomSource random) {
        int index = random.nextInt(this.allowedSkinTones.size());
        return this.allowedSkinTones.get(index);
    }

    // --- GETTERS NORMALES (Para consultar desde la UI o las habilidades) ---
    public float getMinHeight() { return minHeight; }
    public float getMaxHeight() { return maxHeight; }
    public float getMinWidth() { return minWidth; }
    public float getMaxWidth() { return maxWidth; }
    public float getSpeedMultiplier() { return speedMultiplier; }
    public Languages getNativeLanguage() { return nativeLanguage; }
    public List<SkinTones> getAllowedSkinTones() { return allowedSkinTones; }

    @Override
    public String getSerializedName() {
        return this.id;
    }
}