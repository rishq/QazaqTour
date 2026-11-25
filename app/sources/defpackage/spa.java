package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class spa {
    public static final spa DsGroundReport;
    public static final spa UserGroundReport;
    public static final /* synthetic */ spa[] b;
    public static final /* synthetic */ yra c;

    static {
        spa spaVar = new spa("UserGroundReport", 0);
        UserGroundReport = spaVar;
        spa spaVar2 = new spa("DsGroundReport", 1);
        DsGroundReport = spaVar2;
        spa[] spaVarArr = {spaVar, spaVar2};
        b = spaVarArr;
        c = new yra(spaVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static spa valueOf(String str) {
        return (spa) Enum.valueOf(spa.class, str);
    }

    public static spa[] values() {
        return (spa[]) b.clone();
    }
}
