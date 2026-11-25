package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nq2 {
    public static final nq2 NONE;
    public static final nq2 ON_BACKGROUND;
    public static final /* synthetic */ nq2[] b;
    public static final /* synthetic */ yra c;

    static {
        nq2 nq2Var = new nq2("NONE", 0);
        NONE = nq2Var;
        nq2 nq2Var2 = new nq2("ON_BACKGROUND", 1);
        ON_BACKGROUND = nq2Var2;
        nq2[] nq2VarArr = {nq2Var, nq2Var2};
        b = nq2VarArr;
        c = new yra(nq2VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static nq2 valueOf(String str) {
        return (nq2) Enum.valueOf(nq2.class, str);
    }

    public static nq2[] values() {
        return (nq2[]) b.clone();
    }
}
