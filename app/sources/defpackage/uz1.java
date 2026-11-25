package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uz1 {
    public static final uz1 MultiPolygon;
    public static final uz1 Polygon;
    public static final /* synthetic */ uz1[] b;
    public static final /* synthetic */ yra c;

    static {
        uz1 uz1Var = new uz1("Polygon", 0);
        Polygon = uz1Var;
        uz1 uz1Var2 = new uz1("MultiPolygon", 1);
        MultiPolygon = uz1Var2;
        uz1[] uz1VarArr = {uz1Var, uz1Var2};
        b = uz1VarArr;
        c = new yra(uz1VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static uz1 valueOf(String str) {
        return (uz1) Enum.valueOf(uz1.class, str);
    }

    public static uz1[] values() {
        return (uz1[]) b.clone();
    }
}
