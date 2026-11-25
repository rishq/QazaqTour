package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class k0v {
    public static final k0v Graph;
    public static final k0v IndicatorLine;
    public static final k0v Tooltip;
    public static final /* synthetic */ k0v[] b;
    public static final /* synthetic */ yra c;

    static {
        k0v k0vVar = new k0v("Graph", 0);
        Graph = k0vVar;
        k0v k0vVar2 = new k0v("Tooltip", 1);
        Tooltip = k0vVar2;
        k0v k0vVar3 = new k0v("IndicatorLine", 2);
        IndicatorLine = k0vVar3;
        k0v[] k0vVarArr = {k0vVar, k0vVar2, k0vVar3};
        b = k0vVarArr;
        c = new yra(k0vVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static k0v valueOf(String str) {
        return (k0v) Enum.valueOf(k0v.class, str);
    }

    public static k0v[] values() {
        return (k0v[]) b.clone();
    }
}
