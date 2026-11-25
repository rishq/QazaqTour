package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gsb {
    public static final gsb Loop;
    public static final gsb OutAndBack;
    public static final gsb PointToPoint;
    public static final gsb Unknown;
    public static final /* synthetic */ gsb[] b;
    public static final /* synthetic */ yra c;

    static {
        gsb gsbVar = new gsb("OutAndBack", 0);
        OutAndBack = gsbVar;
        gsb gsbVar2 = new gsb("Loop", 1);
        Loop = gsbVar2;
        gsb gsbVar3 = new gsb("PointToPoint", 2);
        PointToPoint = gsbVar3;
        gsb gsbVar4 = new gsb("Unknown", 3);
        Unknown = gsbVar4;
        gsb[] gsbVarArr = {gsbVar, gsbVar2, gsbVar3, gsbVar4};
        b = gsbVarArr;
        c = new yra(gsbVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static gsb valueOf(String str) {
        return (gsb) Enum.valueOf(gsb.class, str);
    }

    public static gsb[] values() {
        return (gsb[]) b.clone();
    }
}
