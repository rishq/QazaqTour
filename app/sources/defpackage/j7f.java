package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class j7f {
    public static final i7f Companion;
    public static final j7f DsGroundReport;
    public static final j7f GroundReport;
    public static final xvh b;
    public static final /* synthetic */ j7f[] c;
    public static final /* synthetic */ yra d;

    static {
        j7f j7fVar = new j7f("GroundReport", 0);
        GroundReport = j7fVar;
        j7f j7fVar2 = new j7f("DsGroundReport", 1);
        DsGroundReport = j7fVar2;
        j7f[] j7fVarArr = {j7fVar, j7fVar2};
        c = j7fVarArr;
        d = new yra(j7fVarArr);
        Companion = new i7f();
        b = myh.a(f2i.PUBLICATION, new a7f((byte) 3));
    }

    public static wra getEntries() {
        return d;
    }

    public static j7f valueOf(String str) {
        return (j7f) Enum.valueOf(j7f.class, str);
    }

    public static j7f[] values() {
        return (j7f[]) c.clone();
    }
}
