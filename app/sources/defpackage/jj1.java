package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class jj1 {
    public static final ij1 Companion;
    public static final jj1 DeepLink;
    public static final jj1 DisablingAutoRenew;
    public static final jj1 ExplorePage;
    public static final jj1 ForYouPage;
    public static final jj1 ReiAnnualOptIn;
    public static final xvh b;
    public static final /* synthetic */ jj1[] c;
    public static final /* synthetic */ yra d;

    static {
        jj1 jj1Var = new jj1("ExplorePage", 0);
        ExplorePage = jj1Var;
        jj1 jj1Var2 = new jj1("ForYouPage", 1);
        ForYouPage = jj1Var2;
        jj1 jj1Var3 = new jj1("DisablingAutoRenew", 2);
        DisablingAutoRenew = jj1Var3;
        jj1 jj1Var4 = new jj1("ReiAnnualOptIn", 3);
        ReiAnnualOptIn = jj1Var4;
        jj1 jj1Var5 = new jj1("DeepLink", 4);
        DeepLink = jj1Var5;
        jj1[] jj1VarArr = {jj1Var, jj1Var2, jj1Var3, jj1Var4, jj1Var5};
        c = jj1VarArr;
        d = new yra(jj1VarArr);
        Companion = new ij1();
        b = myh.a(f2i.PUBLICATION, new u6((byte) 26));
    }

    public static wra getEntries() {
        return d;
    }

    public static jj1 valueOf(String str) {
        return (jj1) Enum.valueOf(jj1.class, str);
    }

    public static jj1[] values() {
        return (jj1[]) c.clone();
    }
}
