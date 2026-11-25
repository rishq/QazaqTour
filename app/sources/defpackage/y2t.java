package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class y2t {
    public static final y2t Restart;
    public static final y2t Reverse;
    public static final /* synthetic */ y2t[] b;
    public static final /* synthetic */ yra c;

    static {
        y2t y2tVar = new y2t("Restart", 0);
        Restart = y2tVar;
        y2t y2tVar2 = new y2t("Reverse", 1);
        Reverse = y2tVar2;
        y2t[] y2tVarArr = {y2tVar, y2tVar2};
        b = y2tVarArr;
        c = new yra(y2tVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static y2t valueOf(String str) {
        return (y2t) Enum.valueOf(y2t.class, str);
    }

    public static y2t[] values() {
        return (y2t[]) b.clone();
    }
}
