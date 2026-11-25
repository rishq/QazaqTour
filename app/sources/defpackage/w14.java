package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class w14 {
    public static final w14 INACTIVE;
    public static final w14 LOCKED_FOCUSED;
    public static final w14 LOCKED_NOT_FOCUSED;
    public static final w14 PASSIVE_FOCUSED;
    public static final w14 PASSIVE_NOT_FOCUSED;
    public static final w14 SCANNING;
    public static final w14 UNKNOWN;
    public static final /* synthetic */ w14[] b;

    static {
        w14 w14Var = new w14("UNKNOWN", 0);
        UNKNOWN = w14Var;
        w14 w14Var2 = new w14("INACTIVE", 1);
        INACTIVE = w14Var2;
        w14 w14Var3 = new w14("SCANNING", 2);
        SCANNING = w14Var3;
        w14 w14Var4 = new w14("PASSIVE_FOCUSED", 3);
        PASSIVE_FOCUSED = w14Var4;
        w14 w14Var5 = new w14("PASSIVE_NOT_FOCUSED", 4);
        PASSIVE_NOT_FOCUSED = w14Var5;
        w14 w14Var6 = new w14("LOCKED_FOCUSED", 5);
        LOCKED_FOCUSED = w14Var6;
        w14 w14Var7 = new w14("LOCKED_NOT_FOCUSED", 6);
        LOCKED_NOT_FOCUSED = w14Var7;
        b = new w14[]{w14Var, w14Var2, w14Var3, w14Var4, w14Var5, w14Var6, w14Var7};
    }

    public static w14 valueOf(String str) {
        return (w14) Enum.valueOf(w14.class, str);
    }

    public static w14[] values() {
        return (w14[]) b.clone();
    }
}
