package defpackage;

import java.util.Arrays;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zn1 {
    public static final zn1 AUTO;
    public static final zn1 EXPLICIT_ONLY;
    public static final /* synthetic */ zn1[] b;

    static {
        zn1 zn1Var = new zn1("AUTO", 0);
        AUTO = zn1Var;
        zn1 zn1Var2 = new zn1("EXPLICIT_ONLY", 1);
        EXPLICIT_ONLY = zn1Var2;
        b = new zn1[]{zn1Var, zn1Var2};
    }

    public static zn1 valueOf(String str) {
        str.getClass();
        return (zn1) Enum.valueOf(zn1.class, str);
    }

    public static zn1[] values() {
        return (zn1[]) Arrays.copyOf(b, 2);
    }
}
