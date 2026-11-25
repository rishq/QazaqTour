package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bi6 {
    public static final bi6 ChallengeUi;
    public static final bi6 ListsUi;
    public static final bi6 Partner;
    public static final /* synthetic */ bi6[] b;
    public static final /* synthetic */ yra c;

    static {
        bi6 bi6Var = new bi6("Partner", 0);
        Partner = bi6Var;
        bi6 bi6Var2 = new bi6("ListsUi", 1);
        ListsUi = bi6Var2;
        bi6 bi6Var3 = new bi6("ChallengeUi", 2);
        ChallengeUi = bi6Var3;
        bi6[] bi6VarArr = {bi6Var, bi6Var2, bi6Var3};
        b = bi6VarArr;
        c = new yra(bi6VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static bi6 valueOf(String str) {
        return (bi6) Enum.valueOf(bi6.class, str);
    }

    public static bi6[] values() {
        return (bi6[]) b.clone();
    }
}
