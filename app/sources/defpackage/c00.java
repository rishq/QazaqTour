package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class c00 {
    public static final c00 QazaqTour;
    public static final c00 Satellite;
    public static final /* synthetic */ c00[] b;
    public static final /* synthetic */ yra c;

    static {
        c00 c00Var = new c00("QazaqTour", 0);
        QazaqTour = c00Var;
        c00 c00Var2 = new c00("Satellite", 1);
        Satellite = c00Var2;
        c00[] c00VarArr = {c00Var, c00Var2};
        b = c00VarArr;
        c = new yra(c00VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static c00 valueOf(String str) {
        return (c00) Enum.valueOf(c00.class, str);
    }

    public static c00[] values() {
        return (c00[]) b.clone();
    }
}
