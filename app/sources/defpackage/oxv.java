package defpackage;

import android.graphics.Paint;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class oxv {
    public static final oxv BUTT;
    public static final oxv ROUND;
    public static final oxv UNKNOWN;
    public static final /* synthetic */ oxv[] b;

    static {
        oxv oxvVar = new oxv("BUTT", 0);
        BUTT = oxvVar;
        oxv oxvVar2 = new oxv("ROUND", 1);
        ROUND = oxvVar2;
        oxv oxvVar3 = new oxv("UNKNOWN", 2);
        UNKNOWN = oxvVar3;
        b = new oxv[]{oxvVar, oxvVar2, oxvVar3};
    }

    public static oxv valueOf(String str) {
        return (oxv) Enum.valueOf(oxv.class, str);
    }

    public static oxv[] values() {
        return (oxv[]) b.clone();
    }

    public Paint.Cap toPaintCap() {
        int i = nxv.a[ordinal()];
        if (i != 1) {
            return i != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND;
        }
        return Paint.Cap.BUTT;
    }
}
