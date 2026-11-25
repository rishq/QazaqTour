package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yw00 {
    public static final yw00 Easy;
    public static final yw00 Hard;
    public static final yw00 Moderate;
    public static final /* synthetic */ yw00[] b;
    public static final /* synthetic */ yra c;

    static {
        yw00 yw00Var = new yw00("Easy", 0);
        Easy = yw00Var;
        yw00 yw00Var2 = new yw00("Moderate", 1);
        Moderate = yw00Var2;
        yw00 yw00Var3 = new yw00("Hard", 2);
        Hard = yw00Var3;
        yw00[] yw00VarArr = {yw00Var, yw00Var2, yw00Var3};
        b = yw00VarArr;
        c = new yra(yw00VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static yw00 valueOf(String str) {
        return (yw00) Enum.valueOf(yw00.class, str);
    }

    public static yw00[] values() {
        return (yw00[]) b.clone();
    }
}
