package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ff00 {
    public static final ff00 Closed;
    public static final ff00 Completed;
    public static final ff00 Default;
    public static final ff00 Saved;
    public static final /* synthetic */ ff00[] b;
    public static final /* synthetic */ yra c;

    static {
        ff00 ff00Var = new ff00("Default", 0);
        Default = ff00Var;
        ff00 ff00Var2 = new ff00("Completed", 1);
        Completed = ff00Var2;
        ff00 ff00Var3 = new ff00("Closed", 2);
        Closed = ff00Var3;
        ff00 ff00Var4 = new ff00("Saved", 3);
        Saved = ff00Var4;
        ff00[] ff00VarArr = {ff00Var, ff00Var2, ff00Var3, ff00Var4};
        b = ff00VarArr;
        c = new yra(ff00VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ff00 valueOf(String str) {
        return (ff00) Enum.valueOf(ff00.class, str);
    }

    public static ff00[] values() {
        return (ff00[]) b.clone();
    }
}
