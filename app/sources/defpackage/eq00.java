package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class eq00 {
    public static final eq00 Enter;
    public static final eq00 Exit;
    public static final /* synthetic */ eq00[] b;
    public static final /* synthetic */ yra c;

    static {
        eq00 eq00Var = new eq00("Enter", 0);
        Enter = eq00Var;
        eq00 eq00Var2 = new eq00("Exit", 1);
        Exit = eq00Var2;
        eq00[] eq00VarArr = {eq00Var, eq00Var2};
        b = eq00VarArr;
        c = new yra(eq00VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static eq00 valueOf(String str) {
        return (eq00) Enum.valueOf(eq00.class, str);
    }

    public static eq00[] values() {
        return (eq00[]) b.clone();
    }
}
