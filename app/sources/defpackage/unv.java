package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class unv {
    public static final unv EU;
    public static final unv US;
    public static final /* synthetic */ unv[] b;

    static {
        unv unvVar = new unv("US", 0);
        US = unvVar;
        unv unvVar2 = new unv("EU", 1);
        EU = unvVar2;
        b = new unv[]{unvVar, unvVar2};
    }

    public static unv valueOf(String str) {
        return (unv) Enum.valueOf(unv.class, str);
    }

    public static unv[] values() {
        return (unv[]) b.clone();
    }
}
