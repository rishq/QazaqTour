package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class oc20 {
    public static final oc20 ARRAY;
    public static final oc20 BOOLEAN;
    public static final oc20 BYTES;
    public static final oc20 DOUBLE;
    public static final oc20 EMPTY;
    public static final oc20 KEY_VALUE_LIST;
    public static final oc20 LONG;
    public static final oc20 STRING;
    public static final /* synthetic */ oc20[] b;

    static {
        oc20 oc20Var = new oc20("STRING", 0);
        STRING = oc20Var;
        oc20 oc20Var2 = new oc20("BOOLEAN", 1);
        BOOLEAN = oc20Var2;
        oc20 oc20Var3 = new oc20("LONG", 2);
        LONG = oc20Var3;
        oc20 oc20Var4 = new oc20("DOUBLE", 3);
        DOUBLE = oc20Var4;
        oc20 oc20Var5 = new oc20("ARRAY", 4);
        ARRAY = oc20Var5;
        oc20 oc20Var6 = new oc20("KEY_VALUE_LIST", 5);
        KEY_VALUE_LIST = oc20Var6;
        oc20 oc20Var7 = new oc20("BYTES", 6);
        BYTES = oc20Var7;
        oc20 oc20Var8 = new oc20("EMPTY", 7);
        EMPTY = oc20Var8;
        b = new oc20[]{oc20Var, oc20Var2, oc20Var3, oc20Var4, oc20Var5, oc20Var6, oc20Var7, oc20Var8};
    }

    public static oc20 valueOf(String str) {
        return (oc20) Enum.valueOf(oc20.class, str);
    }

    public static oc20[] values() {
        return (oc20[]) b.clone();
    }
}
