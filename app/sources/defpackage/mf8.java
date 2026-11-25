package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mf8 {
    public static final mf8 AMPLITUDE;
    public static final mf8 TOGGLE_OFF;
    public static final mf8 TOGGLE_ON;
    public static final /* synthetic */ mf8[] b;
    public static final /* synthetic */ yra c;

    static {
        mf8 mf8Var = new mf8("TOGGLE_ON", 0);
        TOGGLE_ON = mf8Var;
        mf8 mf8Var2 = new mf8("TOGGLE_OFF", 1);
        TOGGLE_OFF = mf8Var2;
        mf8 mf8Var3 = new mf8("AMPLITUDE", 2);
        AMPLITUDE = mf8Var3;
        mf8[] mf8VarArr = {mf8Var, mf8Var2, mf8Var3};
        b = mf8VarArr;
        c = new yra(mf8VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static mf8 valueOf(String str) {
        return (mf8) Enum.valueOf(mf8.class, str);
    }

    public static mf8[] values() {
        return (mf8[]) b.clone();
    }
}
