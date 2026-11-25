package defpackage;

import java.util.Arrays;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tn1 {
    public static final tn1 ARRAY;
    public static final tn1 BOOL;
    public static final sn1 Companion;
    public static final tn1 INT;
    public static final /* synthetic */ tn1[] b;

    static {
        tn1 tn1Var = new tn1("ARRAY", 0);
        ARRAY = tn1Var;
        tn1 tn1Var2 = new tn1("BOOL", 1);
        BOOL = tn1Var2;
        tn1 tn1Var3 = new tn1("INT", 2);
        INT = tn1Var3;
        b = new tn1[]{tn1Var, tn1Var2, tn1Var3};
        Companion = new sn1();
    }

    public static tn1 valueOf(String str) {
        str.getClass();
        return (tn1) Enum.valueOf(tn1.class, str);
    }

    public static tn1[] values() {
        return (tn1[]) Arrays.copyOf(b, 3);
    }
}
