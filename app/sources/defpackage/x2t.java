package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class x2t {
    public static final x2t Repeat;
    public static final x2t ResetAndPause;
    public static final /* synthetic */ x2t[] b;
    public static final /* synthetic */ yra c;

    static {
        x2t x2tVar = new x2t("Repeat", 0);
        Repeat = x2tVar;
        x2t x2tVar2 = new x2t("ResetAndPause", 1);
        ResetAndPause = x2tVar2;
        x2t[] x2tVarArr = {x2tVar, x2tVar2};
        b = x2tVarArr;
        c = new yra(x2tVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static x2t valueOf(String str) {
        return (x2t) Enum.valueOf(x2t.class, str);
    }

    public static x2t[] values() {
        return (x2t[]) b.clone();
    }
}
