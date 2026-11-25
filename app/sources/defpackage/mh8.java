package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mh8 {
    public static final mh8 DEFAULT;
    public static final mh8 PREFER_ARGB_8888;
    public static final mh8 PREFER_RGB_565;
    public static final /* synthetic */ mh8[] b;

    static {
        mh8 mh8Var = new mh8("PREFER_ARGB_8888", 0);
        PREFER_ARGB_8888 = mh8Var;
        mh8 mh8Var2 = new mh8("PREFER_RGB_565", 1);
        PREFER_RGB_565 = mh8Var2;
        b = new mh8[]{mh8Var, mh8Var2};
        DEFAULT = mh8Var;
    }

    public static mh8 valueOf(String str) {
        return (mh8) Enum.valueOf(mh8.class, str);
    }

    public static mh8[] values() {
        return (mh8[]) b.clone();
    }
}
