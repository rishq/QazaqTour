package defpackage;

import android.os.Build;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hnh {
    public static final hnh ADD;
    public static final hnh COLOR;
    public static final hnh COLOR_BURN;
    public static final hnh COLOR_DODGE;
    public static final hnh DARKEN;
    public static final hnh DIFFERENCE;
    public static final hnh EXCLUSION;
    public static final hnh HARD_LIGHT;
    public static final hnh HARD_MIX;
    public static final hnh HUE;
    public static final hnh LIGHTEN;
    public static final hnh LUMINOSITY;
    public static final hnh MULTIPLY;
    public static final hnh NORMAL;
    public static final hnh OVERLAY;
    public static final hnh SATURATION;
    public static final hnh SCREEN;
    public static final hnh SOFT_LIGHT;
    public static final /* synthetic */ hnh[] b;

    static {
        hnh hnhVar = new hnh("NORMAL", 0);
        NORMAL = hnhVar;
        hnh hnhVar2 = new hnh("MULTIPLY", 1);
        MULTIPLY = hnhVar2;
        hnh hnhVar3 = new hnh("SCREEN", 2);
        SCREEN = hnhVar3;
        hnh hnhVar4 = new hnh("OVERLAY", 3);
        OVERLAY = hnhVar4;
        hnh hnhVar5 = new hnh("DARKEN", 4);
        DARKEN = hnhVar5;
        hnh hnhVar6 = new hnh("LIGHTEN", 5);
        LIGHTEN = hnhVar6;
        hnh hnhVar7 = new hnh("COLOR_DODGE", 6);
        COLOR_DODGE = hnhVar7;
        hnh hnhVar8 = new hnh("COLOR_BURN", 7);
        COLOR_BURN = hnhVar8;
        hnh hnhVar9 = new hnh("HARD_LIGHT", 8);
        HARD_LIGHT = hnhVar9;
        hnh hnhVar10 = new hnh("SOFT_LIGHT", 9);
        SOFT_LIGHT = hnhVar10;
        hnh hnhVar11 = new hnh("DIFFERENCE", 10);
        DIFFERENCE = hnhVar11;
        hnh hnhVar12 = new hnh("EXCLUSION", 11);
        EXCLUSION = hnhVar12;
        hnh hnhVar13 = new hnh("HUE", 12);
        HUE = hnhVar13;
        hnh hnhVar14 = new hnh("SATURATION", 13);
        SATURATION = hnhVar14;
        hnh hnhVar15 = new hnh("COLOR", 14);
        COLOR = hnhVar15;
        hnh hnhVar16 = new hnh("LUMINOSITY", 15);
        LUMINOSITY = hnhVar16;
        hnh hnhVar17 = new hnh("ADD", 16);
        ADD = hnhVar17;
        hnh hnhVar18 = new hnh("HARD_MIX", 17);
        HARD_MIX = hnhVar18;
        b = new hnh[]{hnhVar, hnhVar2, hnhVar3, hnhVar4, hnhVar5, hnhVar6, hnhVar7, hnhVar8, hnhVar9, hnhVar10, hnhVar11, hnhVar12, hnhVar13, hnhVar14, hnhVar15, hnhVar16, hnhVar17, hnhVar18};
    }

    public static hnh valueOf(String str) {
        return (hnh) Enum.valueOf(hnh.class, str);
    }

    public static hnh[] values() {
        return (hnh[]) b.clone();
    }

    public ge3 toNativeBlendMode() {
        switch (gnh.a[ordinal()]) {
            case 2:
                return Build.VERSION.SDK_INT >= 29 ? ge3.MULTIPLY : ge3.MODULATE;
            case 3:
                return ge3.SCREEN;
            case 4:
                return ge3.OVERLAY;
            case 5:
                return ge3.DARKEN;
            case 6:
                return ge3.LIGHTEN;
            case 7:
                return ge3.PLUS;
            default:
                return null;
        }
    }
}
