package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ghx {
    public static final ghx Measure;
    public static final ghx Placement;
    public static final /* synthetic */ ghx[] b;
    public static final /* synthetic */ yra c;

    static {
        ghx ghxVar = new ghx("Measure", 0);
        Measure = ghxVar;
        ghx ghxVar2 = new ghx("Placement", 1);
        Placement = ghxVar2;
        ghx[] ghxVarArr = {ghxVar, ghxVar2};
        b = ghxVarArr;
        c = new yra(ghxVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ghx valueOf(String str) {
        return (ghx) Enum.valueOf(ghx.class, str);
    }

    public static ghx[] values() {
        return (ghx[]) b.clone();
    }
}
