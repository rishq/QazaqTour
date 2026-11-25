package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lm00 {
    public static final lm00 Far;
    public static final lm00 Near;
    public static final /* synthetic */ lm00[] b;
    public static final /* synthetic */ yra c;

    static {
        lm00 lm00Var = new lm00("Near", 0);
        Near = lm00Var;
        lm00 lm00Var2 = new lm00("Far", 1);
        Far = lm00Var2;
        lm00[] lm00VarArr = {lm00Var, lm00Var2};
        b = lm00VarArr;
        c = new yra(lm00VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static lm00 valueOf(String str) {
        return (lm00) Enum.valueOf(lm00.class, str);
    }

    public static lm00[] values() {
        return (lm00[]) b.clone();
    }
}
