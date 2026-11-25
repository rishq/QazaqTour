package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pj10 implements lzq {
    public static final pj10 ShowUpsellDebugToast;
    public static final /* synthetic */ pj10[] b;
    public static final /* synthetic */ yra c;

    static {
        pj10 pj10Var = new pj10("ShowUpsellDebugToast", 0);
        ShowUpsellDebugToast = pj10Var;
        pj10[] pj10VarArr = {pj10Var};
        b = pj10VarArr;
        c = new yra(pj10VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static pj10 valueOf(String str) {
        return (pj10) Enum.valueOf(pj10.class, str);
    }

    public static pj10[] values() {
        return (pj10[]) b.clone();
    }

    @Override // defpackage.lzq
    public /* bridge */ /* synthetic */ String getName() {
        return name();
    }
}
