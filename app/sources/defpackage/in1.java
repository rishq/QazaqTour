package defpackage;

import java.util.Arrays;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class in1 {
    public static final in1 CUSTOM;
    public static final hn1 Companion;
    public static final in1 MOBILE_APP_INSTALL;
    public static final in1 OTHER;
    public static final /* synthetic */ in1[] b;

    static {
        in1 in1Var = new in1("MOBILE_APP_INSTALL", 0);
        MOBILE_APP_INSTALL = in1Var;
        in1 in1Var2 = new in1("CUSTOM", 1);
        CUSTOM = in1Var2;
        in1 in1Var3 = new in1("OTHER", 2);
        OTHER = in1Var3;
        b = new in1[]{in1Var, in1Var2, in1Var3};
        Companion = new hn1();
    }

    public static in1 valueOf(String str) {
        str.getClass();
        return (in1) Enum.valueOf(in1.class, str);
    }

    public static in1[] values() {
        return (in1[]) Arrays.copyOf(b, 3);
    }
}
