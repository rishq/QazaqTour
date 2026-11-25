package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ik6 {
    public static final ik6 NoTint;
    public static final ik6 Tint;
    public static final /* synthetic */ ik6[] b;
    public static final /* synthetic */ yra c;

    static {
        ik6 ik6Var = new ik6("Tint", 0);
        Tint = ik6Var;
        ik6 ik6Var2 = new ik6("NoTint", 1);
        NoTint = ik6Var2;
        ik6[] ik6VarArr = {ik6Var, ik6Var2};
        b = ik6VarArr;
        c = new yra(ik6VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ik6 valueOf(String str) {
        return (ik6) Enum.valueOf(ik6.class, str);
    }

    public static ik6[] values() {
        return (ik6[]) b.clone();
    }
}
