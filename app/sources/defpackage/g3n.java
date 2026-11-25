package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g3n {
    public static final g3n Completed;
    public static final g3n Failed;
    public static final g3n Pending;
    public static final g3n Running;
    public static final /* synthetic */ g3n[] b;
    public static final /* synthetic */ yra c;

    static {
        g3n g3nVar = new g3n("Pending", 0);
        Pending = g3nVar;
        g3n g3nVar2 = new g3n("Running", 1);
        Running = g3nVar2;
        g3n g3nVar3 = new g3n("Completed", 2);
        Completed = g3nVar3;
        g3n g3nVar4 = new g3n("Failed", 3);
        Failed = g3nVar4;
        g3n[] g3nVarArr = {g3nVar, g3nVar2, g3nVar3, g3nVar4};
        b = g3nVarArr;
        c = new yra(g3nVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static g3n valueOf(String str) {
        return (g3n) Enum.valueOf(g3n.class, str);
    }

    public static g3n[] values() {
        return (g3n[]) b.clone();
    }
}
