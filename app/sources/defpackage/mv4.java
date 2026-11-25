package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mv4 {
    public static final mv4 Invite;
    public static final mv4 None;
    public static final mv4 Share;
    public static final /* synthetic */ mv4[] b;
    public static final /* synthetic */ yra c;

    static {
        mv4 mv4Var = new mv4("Invite", 0);
        Invite = mv4Var;
        mv4 mv4Var2 = new mv4("Share", 1);
        Share = mv4Var2;
        mv4 mv4Var3 = new mv4("None", 2);
        None = mv4Var3;
        mv4[] mv4VarArr = {mv4Var, mv4Var2, mv4Var3};
        b = mv4VarArr;
        c = new yra(mv4VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static mv4 valueOf(String str) {
        return (mv4) Enum.valueOf(mv4.class, str);
    }

    public static mv4[] values() {
        return (mv4[]) b.clone();
    }
}
