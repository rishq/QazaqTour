package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bc10 {
    public static final bc10 DOUBLE_PLACE;
    public static final bc10 SINGLE_PLACE;
    public static final bc10 WHOLE_NUMBER;
    public static final /* synthetic */ bc10[] b;
    public static final /* synthetic */ yra c;

    static {
        bc10 bc10Var = new bc10("WHOLE_NUMBER", 0);
        WHOLE_NUMBER = bc10Var;
        bc10 bc10Var2 = new bc10("SINGLE_PLACE", 1);
        SINGLE_PLACE = bc10Var2;
        bc10 bc10Var3 = new bc10("DOUBLE_PLACE", 2);
        DOUBLE_PLACE = bc10Var3;
        bc10[] bc10VarArr = {bc10Var, bc10Var2, bc10Var3};
        b = bc10VarArr;
        c = new yra(bc10VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static bc10 valueOf(String str) {
        return (bc10) Enum.valueOf(bc10.class, str);
    }

    public static bc10[] values() {
        return (bc10[]) b.clone();
    }
}
