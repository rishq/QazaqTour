package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y0t {
    public static final y0t Error;
    public static final y0t None;
    public static final y0t Offline;
    public static final /* synthetic */ y0t[] b;
    public static final /* synthetic */ yra c;

    static {
        y0t y0tVar = new y0t("None", 0);
        None = y0tVar;
        y0t y0tVar2 = new y0t("Offline", 1);
        Offline = y0tVar2;
        y0t y0tVar3 = new y0t("Error", 2);
        Error = y0tVar3;
        y0t[] y0tVarArr = {y0tVar, y0tVar2, y0tVar3};
        b = y0tVarArr;
        c = new yra(y0tVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static y0t valueOf(String str) {
        return (y0t) Enum.valueOf(y0t.class, str);
    }

    public static y0t[] values() {
        return (y0t[]) b.clone();
    }
}
