package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jr10 {
    public static final jr10 BlockedBy;
    public static final jr10 Blocking;
    public static final jr10 ContactOf;
    public static final jr10 Dismissed;
    public static final jr10 FollowRequested;
    public static final jr10 FollowRequestedBy;
    public static final jr10 FollowedBy;
    public static final jr10 Following;
    public static final jr10 IsContactOf;
    public static final jr10 SuggestedFollow;
    public static final /* synthetic */ jr10[] b;
    public static final /* synthetic */ yra c;

    static {
        jr10 jr10Var = new jr10("BlockedBy", 0);
        BlockedBy = jr10Var;
        jr10 jr10Var2 = new jr10("Blocking", 1);
        Blocking = jr10Var2;
        jr10 jr10Var3 = new jr10("ContactOf", 2);
        ContactOf = jr10Var3;
        jr10 jr10Var4 = new jr10("IsContactOf", 3);
        IsContactOf = jr10Var4;
        jr10 jr10Var5 = new jr10("FollowRequested", 4);
        FollowRequested = jr10Var5;
        jr10 jr10Var6 = new jr10("FollowRequestedBy", 5);
        FollowRequestedBy = jr10Var6;
        jr10 jr10Var7 = new jr10("Following", 6);
        Following = jr10Var7;
        jr10 jr10Var8 = new jr10("SuggestedFollow", 7);
        SuggestedFollow = jr10Var8;
        jr10 jr10Var9 = new jr10("FollowedBy", 8);
        FollowedBy = jr10Var9;
        jr10 jr10Var10 = new jr10("Dismissed", 9);
        Dismissed = jr10Var10;
        jr10[] jr10VarArr = {jr10Var, jr10Var2, jr10Var3, jr10Var4, jr10Var5, jr10Var6, jr10Var7, jr10Var8, jr10Var9, jr10Var10};
        b = jr10VarArr;
        c = new yra(jr10VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static jr10 valueOf(String str) {
        return (jr10) Enum.valueOf(jr10.class, str);
    }

    public static jr10[] values() {
        return (jr10[]) b.clone();
    }
}
