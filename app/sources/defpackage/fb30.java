package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fb30 {
    public static final fb30 ASCENDING;
    public static final fb30 DESCENDING;
    public static final /* synthetic */ fb30[] b;

    static {
        fb30 fb30Var = new fb30("ASCENDING", 0);
        ASCENDING = fb30Var;
        fb30 fb30Var2 = new fb30("DESCENDING", 1);
        DESCENDING = fb30Var2;
        b = new fb30[]{fb30Var, fb30Var2};
    }

    public static fb30 valueOf(String str) {
        return (fb30) Enum.valueOf(fb30.class, str);
    }

    public static fb30[] values() {
        return (fb30[]) b.clone();
    }
}
