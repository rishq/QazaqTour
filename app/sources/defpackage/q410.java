package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class q410 {
    public static final q410 COMMON;
    public static final q410 SUPERTYPE;
    public static final /* synthetic */ q410[] b;

    static {
        q410 q410Var = new q410("SUPERTYPE", 0);
        SUPERTYPE = q410Var;
        q410 q410Var2 = new q410("COMMON", 1);
        COMMON = q410Var2;
        b = new q410[]{q410Var, q410Var2};
    }

    public static q410 valueOf(String str) {
        return (q410) Enum.valueOf(q410.class, str);
    }

    public static q410[] values() {
        return (q410[]) b.clone();
    }
}
