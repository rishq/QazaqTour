package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mj2 {
    public static final lj2 Companion;
    public static final mj2 Invalid;
    public static final mj2 Unknown;
    public static final mj2 Valid;
    public static final /* synthetic */ mj2[] b;
    public static final /* synthetic */ yra c;

    static {
        mj2 mj2Var = new mj2("Unknown", 0);
        Unknown = mj2Var;
        mj2 mj2Var2 = new mj2("Valid", 1);
        Valid = mj2Var2;
        mj2 mj2Var3 = new mj2("Invalid", 2);
        Invalid = mj2Var3;
        mj2[] mj2VarArr = {mj2Var, mj2Var2, mj2Var3};
        b = mj2VarArr;
        c = new yra(mj2VarArr);
        Companion = new lj2();
    }

    public static wra getEntries() {
        return c;
    }

    public static mj2 valueOf(String str) {
        return (mj2) Enum.valueOf(mj2.class, str);
    }

    public static mj2[] values() {
        return (mj2[]) b.clone();
    }
}
