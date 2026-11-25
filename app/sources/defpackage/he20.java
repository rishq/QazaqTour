package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class he20 {
    public static final he20 Impulse;
    public static final he20 Lsq2;
    public static final /* synthetic */ he20[] b;
    public static final /* synthetic */ yra c;

    static {
        he20 he20Var = new he20("Lsq2", 0);
        Lsq2 = he20Var;
        he20 he20Var2 = new he20("Impulse", 1);
        Impulse = he20Var2;
        he20[] he20VarArr = {he20Var, he20Var2};
        b = he20VarArr;
        c = new yra(he20VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static he20 valueOf(String str) {
        return (he20) Enum.valueOf(he20.class, str);
    }

    public static he20[] values() {
        return (he20[]) b.clone();
    }
}
