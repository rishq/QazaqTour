package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vo10 implements j3z {
    public static final vo10 ClearLocalTimerPreviews;
    public static final vo10 ClearOneTimeLocalPreviews;
    public static final vo10 ClearServerAuthorizedPreviews;
    public static final /* synthetic */ vo10[] b;
    public static final /* synthetic */ yra c;

    static {
        vo10 vo10Var = new vo10("ClearLocalTimerPreviews", 0);
        ClearLocalTimerPreviews = vo10Var;
        vo10 vo10Var2 = new vo10("ClearOneTimeLocalPreviews", 1);
        ClearOneTimeLocalPreviews = vo10Var2;
        vo10 vo10Var3 = new vo10("ClearServerAuthorizedPreviews", 2);
        ClearServerAuthorizedPreviews = vo10Var3;
        vo10[] vo10VarArr = {vo10Var, vo10Var2, vo10Var3};
        b = vo10VarArr;
        c = new yra(vo10VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static vo10 valueOf(String str) {
        return (vo10) Enum.valueOf(vo10.class, str);
    }

    public static vo10[] values() {
        return (vo10[]) b.clone();
    }

    @Override // defpackage.j3z
    public /* bridge */ /* synthetic */ String getName() {
        return name();
    }
}
