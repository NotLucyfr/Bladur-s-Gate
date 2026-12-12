package net.lucyfuru.bladursgate.npcs;

import net.minecraft.util.StringRepresentable;

public enum Languages implements StringRepresentable {
    COMMON("common"),
    ELVISH("elvish"),
    DWARVISH("dwarvish"),
    DRACONIAN("draconian"),
    AQUAN("aquan");

    public static final EnumCodec<Languages> CODEC = StringRepresentable.fromEnum(Languages::values);

    private final String id;

    Languages(String id) {
        this.id = id;
    }

    @Override
    public String getSerializedName() {
        return this.id;
    }
}