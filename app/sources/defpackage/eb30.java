package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class eb30 {
    public static final eb30 ASCENDING;
    public static final eb30 DESCENDING;
    public static final /* synthetic */ eb30[] b;

    static {
        eb30 eb30Var = new eb30("ASCENDING", 0);
        ASCENDING = eb30Var;
        eb30 eb30Var2 = new eb30("DESCENDING", 1);
        DESCENDING = eb30Var2;
        b = new eb30[]{eb30Var, eb30Var2};
    }

    public static eb30 valueOf(String str) {
        return (eb30) Enum.valueOf(eb30.class, str);
    }

    public static eb30[] values() {
        return (eb30[]) b.clone();
    }
}
