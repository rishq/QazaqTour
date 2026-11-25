package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class s47 {
    public static final s47 Cancelled;
    public static final s47 None;
    public static final s47 RedirectCancelled;
    public static final s47 Redirected;
    public static final /* synthetic */ s47[] b;
    public static final /* synthetic */ yra c;

    static {
        s47 s47Var = new s47("None", 0);
        None = s47Var;
        s47 s47Var2 = new s47("Cancelled", 1);
        Cancelled = s47Var2;
        s47 s47Var3 = new s47("Redirected", 2);
        Redirected = s47Var3;
        s47 s47Var4 = new s47("RedirectCancelled", 3);
        RedirectCancelled = s47Var4;
        s47[] s47VarArr = {s47Var, s47Var2, s47Var3, s47Var4};
        b = s47VarArr;
        c = new yra(s47VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static s47 valueOf(String str) {
        return (s47) Enum.valueOf(s47.class, str);
    }

    public static s47[] values() {
        return (s47[]) b.clone();
    }
}
