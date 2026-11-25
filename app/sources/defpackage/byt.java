package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class byt {
    public static final byt RouteSummary;
    public static final byt SplitRoute;
    public static final /* synthetic */ byt[] b;
    public static final /* synthetic */ yra c;

    static {
        byt bytVar = new byt("SplitRoute", 0);
        SplitRoute = bytVar;
        byt bytVar2 = new byt("RouteSummary", 1);
        RouteSummary = bytVar2;
        byt[] bytVarArr = {bytVar, bytVar2};
        b = bytVarArr;
        c = new yra(bytVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static byt valueOf(String str) {
        return (byt) Enum.valueOf(byt.class, str);
    }

    public static byt[] values() {
        return (byt[]) b.clone();
    }
}
