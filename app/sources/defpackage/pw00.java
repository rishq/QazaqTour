package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pw00 {
    public static final pw00 AwaitingView;
    public static final pw00 Logged;
    public static final pw00 SkipPassThrough;
    public static final /* synthetic */ pw00[] b;
    public static final /* synthetic */ yra c;

    static {
        pw00 pw00Var = new pw00("SkipPassThrough", 0);
        SkipPassThrough = pw00Var;
        pw00 pw00Var2 = new pw00("AwaitingView", 1);
        AwaitingView = pw00Var2;
        pw00 pw00Var3 = new pw00("Logged", 2);
        Logged = pw00Var3;
        pw00[] pw00VarArr = {pw00Var, pw00Var2, pw00Var3};
        b = pw00VarArr;
        c = new yra(pw00VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static pw00 valueOf(String str) {
        return (pw00) Enum.valueOf(pw00.class, str);
    }

    public static pw00[] values() {
        return (pw00[]) b.clone();
    }
}
