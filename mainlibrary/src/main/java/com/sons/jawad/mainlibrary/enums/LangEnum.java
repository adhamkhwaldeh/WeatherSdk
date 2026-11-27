package com.sons.jawad.mainlibrary.enums;

public enum LangEnum {
    ENGLISH("en"), ARABIC("ar");

    public String Lan;

    LangEnum(String Lan) {
        this.Lan = Lan;
    }

    public static LangEnum getEnum(String Lan) {
        if (ENGLISH.Lan.equalsIgnoreCase(Lan))
            return ENGLISH;
        if (ARABIC.Lan.equalsIgnoreCase(Lan))
            return ARABIC;
        return ENGLISH;
    }
}
