package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ru10 {
    public static final ru10 Default;
    public static final ru10 GlobalNullState;
    public static final ru10 UserIsBlocked;
    public static final ru10 UserIsBlockingYou;
    public static final /* synthetic */ ru10[] b;
    public static final /* synthetic */ yra c;

    static {
        ru10 ru10Var = new ru10("GlobalNullState", 0);
        GlobalNullState = ru10Var;
        ru10 ru10Var2 = new ru10("UserIsBlocked", 1);
        UserIsBlocked = ru10Var2;
        ru10 ru10Var3 = new ru10("UserIsBlockingYou", 2);
        UserIsBlockingYou = ru10Var3;
        ru10 ru10Var4 = new ru10("Default", 3);
        Default = ru10Var4;
        ru10[] ru10VarArr = {ru10Var, ru10Var2, ru10Var3, ru10Var4};
        b = ru10VarArr;
        c = new yra(ru10VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ru10 valueOf(String str) {
        return (ru10) Enum.valueOf(ru10.class, str);
    }

    public static ru10[] values() {
        return (ru10[]) b.clone();
    }
}
