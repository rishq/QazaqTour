package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f2t {
    public static final f2t DeepLink;
    public static final f2t DisablingAutoRenew;
    public static final f2t Explore;
    public static final f2t ForYou;
    public static final f2t ReiAnnualOptIn;
    public static final /* synthetic */ f2t[] b;
    public static final /* synthetic */ yra c;

    static {
        f2t f2tVar = new f2t("Explore", 0);
        Explore = f2tVar;
        f2t f2tVar2 = new f2t("ForYou", 1);
        ForYou = f2tVar2;
        f2t f2tVar3 = new f2t("DisablingAutoRenew", 2);
        DisablingAutoRenew = f2tVar3;
        f2t f2tVar4 = new f2t("ReiAnnualOptIn", 3);
        ReiAnnualOptIn = f2tVar4;
        f2t f2tVar5 = new f2t("DeepLink", 4);
        DeepLink = f2tVar5;
        f2t[] f2tVarArr = {f2tVar, f2tVar2, f2tVar3, f2tVar4, f2tVar5};
        b = f2tVarArr;
        c = new yra(f2tVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static f2t valueOf(String str) {
        return (f2t) Enum.valueOf(f2t.class, str);
    }

    public static f2t[] values() {
        return (f2t[]) b.clone();
    }
}
