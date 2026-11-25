package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qu20 {
    public static final qu20 Map;
    public static final qu20 Unknown;
    public static final qu20 UserGlobal;
    public static final /* synthetic */ qu20[] b;
    public static final /* synthetic */ yra c;

    static {
        qu20 qu20Var = new qu20("Map", 0);
        Map = qu20Var;
        qu20 qu20Var2 = new qu20("UserGlobal", 1);
        UserGlobal = qu20Var2;
        qu20 qu20Var3 = new qu20("Unknown", 2);
        Unknown = qu20Var3;
        qu20[] qu20VarArr = {qu20Var, qu20Var2, qu20Var3};
        b = qu20VarArr;
        c = new yra(qu20VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static qu20 valueOf(String str) {
        return (qu20) Enum.valueOf(qu20.class, str);
    }

    public static qu20[] values() {
        return (qu20[]) b.clone();
    }
}
