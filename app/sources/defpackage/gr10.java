package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gr10 implements mr10 {
    public static final gr10 Accept;
    public static final gr10 Block;
    public static final gr10 Deny;
    public static final gr10 Dismiss;
    public static final gr10 RemoveFollower;
    public static final gr10 RequestFollow;
    public static final gr10 RequestFollowBack;
    public static final gr10 Retract;
    public static final gr10 Unblock;
    public static final gr10 Unfollow;
    public static final /* synthetic */ gr10[] b;
    public static final /* synthetic */ yra c;

    static {
        gr10 gr10Var = new gr10("Dismiss", 0);
        Dismiss = gr10Var;
        gr10 gr10Var2 = new gr10("RequestFollow", 1);
        RequestFollow = gr10Var2;
        gr10 gr10Var3 = new gr10("RequestFollowBack", 2);
        RequestFollowBack = gr10Var3;
        gr10 gr10Var4 = new gr10("Block", 3);
        Block = gr10Var4;
        gr10 gr10Var5 = new gr10("Unblock", 4);
        Unblock = gr10Var5;
        gr10 gr10Var6 = new gr10("Unfollow", 5);
        Unfollow = gr10Var6;
        gr10 gr10Var7 = new gr10("Retract", 6);
        Retract = gr10Var7;
        gr10 gr10Var8 = new gr10("Accept", 7);
        Accept = gr10Var8;
        gr10 gr10Var9 = new gr10("Deny", 8);
        Deny = gr10Var9;
        gr10 gr10Var10 = new gr10("RemoveFollower", 9);
        RemoveFollower = gr10Var10;
        gr10[] gr10VarArr = {gr10Var, gr10Var2, gr10Var3, gr10Var4, gr10Var5, gr10Var6, gr10Var7, gr10Var8, gr10Var9, gr10Var10};
        b = gr10VarArr;
        c = new yra(gr10VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static gr10 valueOf(String str) {
        return (gr10) Enum.valueOf(gr10.class, str);
    }

    public static gr10[] values() {
        return (gr10[]) b.clone();
    }
}
