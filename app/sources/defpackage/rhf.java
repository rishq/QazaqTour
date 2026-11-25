package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rhf {
    public static final rhf Cursor;
    public static final rhf None;
    public static final rhf Selection;
    public static final /* synthetic */ rhf[] b;
    public static final /* synthetic */ yra c;

    static {
        rhf rhfVar = new rhf("None", 0);
        None = rhfVar;
        rhf rhfVar2 = new rhf("Selection", 1);
        Selection = rhfVar2;
        rhf rhfVar3 = new rhf("Cursor", 2);
        Cursor = rhfVar3;
        rhf[] rhfVarArr = {rhfVar, rhfVar2, rhfVar3};
        b = rhfVarArr;
        c = new yra(rhfVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static rhf valueOf(String str) {
        return (rhf) Enum.valueOf(rhf.class, str);
    }

    public static rhf[] values() {
        return (rhf[]) b.clone();
    }
}
