package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pw6 {
    public static final pw6 CAMERA;
    public static final pw6 GALLERY;
    public static final /* synthetic */ pw6[] b;

    static {
        pw6 pw6Var = new pw6("CAMERA", 0);
        CAMERA = pw6Var;
        pw6 pw6Var2 = new pw6("GALLERY", 1);
        GALLERY = pw6Var2;
        b = new pw6[]{pw6Var, pw6Var2};
    }

    public static pw6 valueOf(String str) {
        return (pw6) Enum.valueOf(pw6.class, str);
    }

    public static pw6[] values() {
        return (pw6[]) b.clone();
    }
}
