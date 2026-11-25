package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class u210 {
    public static final u210 CHECK_ONLY_LOWER;
    public static final u210 CHECK_SUBTYPE_AND_LOWER;
    public static final u210 SKIP_LOWER;
    public static final /* synthetic */ u210[] b;

    static {
        u210 u210Var = new u210("CHECK_ONLY_LOWER", 0);
        CHECK_ONLY_LOWER = u210Var;
        u210 u210Var2 = new u210("CHECK_SUBTYPE_AND_LOWER", 1);
        CHECK_SUBTYPE_AND_LOWER = u210Var2;
        u210 u210Var3 = new u210("SKIP_LOWER", 2);
        SKIP_LOWER = u210Var3;
        b = new u210[]{u210Var, u210Var2, u210Var3};
    }

    public static u210 valueOf(String str) {
        return (u210) Enum.valueOf(u210.class, str);
    }

    public static u210[] values() {
        return (u210[]) b.clone();
    }
}
