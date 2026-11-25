package defpackage;

import android.graphics.Paint;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pxv {
    public static final pxv BEVEL;
    public static final pxv MITER;
    public static final pxv ROUND;
    public static final /* synthetic */ pxv[] b;

    static {
        pxv pxvVar = new pxv("MITER", 0);
        MITER = pxvVar;
        pxv pxvVar2 = new pxv("ROUND", 1);
        ROUND = pxvVar2;
        pxv pxvVar3 = new pxv("BEVEL", 2);
        BEVEL = pxvVar3;
        b = new pxv[]{pxvVar, pxvVar2, pxvVar3};
    }

    public static pxv valueOf(String str) {
        return (pxv) Enum.valueOf(pxv.class, str);
    }

    public static pxv[] values() {
        return (pxv[]) b.clone();
    }

    public Paint.Join toPaintJoin() {
        int i = nxv.b[ordinal()];
        if (i == 1) {
            return Paint.Join.BEVEL;
        }
        if (i == 2) {
            return Paint.Join.MITER;
        }
        if (i != 3) {
            return null;
        }
        return Paint.Join.ROUND;
    }
}
