package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nq3 {
    public static final nq3 Fill;
    public static final nq3 Wrap;
    public static final /* synthetic */ nq3[] b;
    public static final /* synthetic */ yra c;

    static {
        nq3 nq3Var = new nq3("Fill", 0);
        Fill = nq3Var;
        nq3 nq3Var2 = new nq3("Wrap", 1);
        Wrap = nq3Var2;
        nq3[] nq3VarArr = {nq3Var, nq3Var2};
        b = nq3VarArr;
        c = new yra(nq3VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static nq3 valueOf(String str) {
        return (nq3) Enum.valueOf(nq3.class, str);
    }

    public static nq3[] values() {
        return (nq3[]) b.clone();
    }
}
