package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class r410 {
    public static final r410 COMMON;
    public static final r410 SUPERTYPE;
    public static final /* synthetic */ r410[] b;

    static {
        r410 r410Var = new r410("SUPERTYPE", 0);
        SUPERTYPE = r410Var;
        r410 r410Var2 = new r410("COMMON", 1);
        COMMON = r410Var2;
        b = new r410[]{r410Var, r410Var2};
    }

    public static r410 valueOf(String str) {
        return (r410) Enum.valueOf(r410.class, str);
    }

    public static r410[] values() {
        return (r410[]) b.clone();
    }
}
