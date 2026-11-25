package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pyg {
    public static final pyg Medium;
    public static final /* synthetic */ pyg[] b;
    public static final /* synthetic */ yra c;

    static {
        pyg pygVar = new pyg("Medium", 0);
        Medium = pygVar;
        pyg[] pygVarArr = {pygVar};
        b = pygVarArr;
        c = new yra(pygVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static pyg valueOf(String str) {
        return (pyg) Enum.valueOf(pyg.class, str);
    }

    public static pyg[] values() {
        return (pyg[]) b.clone();
    }
}
