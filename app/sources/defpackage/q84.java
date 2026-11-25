package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q84 {
    public static final q84 FOR_INCORPORATION;
    public static final q84 FOR_SUBTYPING;
    public static final q84 FROM_EXPRESSION;
    public static final /* synthetic */ q84[] b;

    static {
        q84 q84Var = new q84("FOR_SUBTYPING", 0);
        FOR_SUBTYPING = q84Var;
        q84 q84Var2 = new q84("FOR_INCORPORATION", 1);
        FOR_INCORPORATION = q84Var2;
        q84 q84Var3 = new q84("FROM_EXPRESSION", 2);
        FROM_EXPRESSION = q84Var3;
        b = new q84[]{q84Var, q84Var2, q84Var3};
    }

    public static q84 valueOf(String str) {
        return (q84) Enum.valueOf(q84.class, str);
    }

    public static q84[] values() {
        return (q84[]) b.clone();
    }
}
