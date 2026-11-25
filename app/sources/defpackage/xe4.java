package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class xe4 {
    public static final we4 Companion;
    public static final xe4 Completed;
    public static final xe4 Joined;
    public static final xe4 Left;
    public static final xe4 NotJoined;
    public static final xvh b;
    public static final /* synthetic */ xe4[] c;
    public static final /* synthetic */ yra d;

    static {
        xe4 xe4Var = new xe4("NotJoined", 0);
        NotJoined = xe4Var;
        xe4 xe4Var2 = new xe4("Joined", 1);
        Joined = xe4Var2;
        xe4 xe4Var3 = new xe4("Completed", 2);
        Completed = xe4Var3;
        xe4 xe4Var4 = new xe4("Left", 3);
        Left = xe4Var4;
        xe4[] xe4VarArr = {xe4Var, xe4Var2, xe4Var3, xe4Var4};
        c = xe4VarArr;
        d = new yra(xe4VarArr);
        Companion = new we4();
        b = myh.a(f2i.PUBLICATION, new te4((byte) 1));
    }

    public static wra getEntries() {
        return d;
    }

    public static xe4 valueOf(String str) {
        return (xe4) Enum.valueOf(xe4.class, str);
    }

    public static xe4[] values() {
        return (xe4[]) c.clone();
    }
}
