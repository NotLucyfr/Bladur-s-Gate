package net.lucyfuru.bladursgate.npcs;

import net.minecraft.util.StringRepresentable;

public enum SkinTones implements StringRepresentable {
    PALE("pale"),
    FAIR("fair"),
    TAN("tan"),
    OLIVE("olive"),
    BROWN("brown"),
    DARK_BROWN("dark_brown"),
    RED("red"),
    PURPLE("purple"),
    BLUE("blue"),
    GREEN("green"),
    PINK("pink"),
    BLACK("black"),
    ASH_GREY("ash_grey"),
    OBSIDIAN("obsidian");

    public static final EnumCodec<SkinTones> CODEC = StringRepresentable.fromEnum(SkinTones::values);

    private final String id;

    SkinTones(String id) {
        this.id = id;
    }

    @Override
    public String getSerializedName() {
        return this.id;
    }
}
