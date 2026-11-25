package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tk9 {
    public static final tk9 CENTER;
    public static final tk9 LEFT_ALIGN;
    public static final tk9 RIGHT_ALIGN;
    public static final /* synthetic */ tk9[] b;

    static {
        tk9 tk9Var = new tk9("LEFT_ALIGN", 0);
        LEFT_ALIGN = tk9Var;
        tk9 tk9Var2 = new tk9("RIGHT_ALIGN", 1);
        RIGHT_ALIGN = tk9Var2;
        tk9 tk9Var3 = new tk9("CENTER", 2);
        CENTER = tk9Var3;
        b = new tk9[]{tk9Var, tk9Var2, tk9Var3};
    }

    public static tk9 valueOf(String str) {
        return (tk9) Enum.valueOf(tk9.class, str);
    }

    public static tk9[] values() {
        return (tk9[]) b.clone();
    }
}
