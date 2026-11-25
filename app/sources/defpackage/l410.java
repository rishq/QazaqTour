package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class l410 {
    public static final l410 IN_IN_OUT_POSITION;
    public static final l410 NO_CONFLICT;
    public static final l410 OUT_IN_IN_POSITION;
    public static final /* synthetic */ l410[] b;

    static {
        l410 l410Var = new l410("NO_CONFLICT", 0);
        NO_CONFLICT = l410Var;
        l410 l410Var2 = new l410("IN_IN_OUT_POSITION", 1);
        IN_IN_OUT_POSITION = l410Var2;
        l410 l410Var3 = new l410("OUT_IN_IN_POSITION", 2);
        OUT_IN_IN_POSITION = l410Var3;
        b = new l410[]{l410Var, l410Var2, l410Var3};
    }

    public static l410 valueOf(String str) {
        return (l410) Enum.valueOf(l410.class, str);
    }

    public static l410[] values() {
        return (l410[]) b.clone();
    }
}
