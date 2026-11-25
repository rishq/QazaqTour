package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class i3n {
    public static final h3n Companion;
    public static final i3n Completed;
    public static final i3n Failed;
    public static final i3n Pending;
    public static final i3n Running;
    public static final xvh b;
    public static final /* synthetic */ i3n[] c;
    public static final /* synthetic */ yra d;

    static {
        i3n i3nVar = new i3n("Pending", 0);
        Pending = i3nVar;
        i3n i3nVar2 = new i3n("Running", 1);
        Running = i3nVar2;
        i3n i3nVar3 = new i3n("Completed", 2);
        Completed = i3nVar3;
        i3n i3nVar4 = new i3n("Failed", 3);
        Failed = i3nVar4;
        i3n[] i3nVarArr = {i3nVar, i3nVar2, i3nVar3, i3nVar4};
        c = i3nVarArr;
        d = new yra(i3nVarArr);
        Companion = new h3n();
        b = myh.a(f2i.PUBLICATION, new c3n((byte) 1));
    }

    public static wra getEntries() {
        return d;
    }

    public static i3n valueOf(String str) {
        return (i3n) Enum.valueOf(i3n.class, str);
    }

    public static i3n[] values() {
        return (i3n[]) c.clone();
    }
}
