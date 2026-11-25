package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sxv {
    public static final sxv INDIVIDUALLY;
    public static final sxv SIMULTANEOUSLY;
    public static final /* synthetic */ sxv[] b;

    static {
        sxv sxvVar = new sxv("SIMULTANEOUSLY", 0);
        SIMULTANEOUSLY = sxvVar;
        sxv sxvVar2 = new sxv("INDIVIDUALLY", 1);
        INDIVIDUALLY = sxvVar2;
        b = new sxv[]{sxvVar, sxvVar2};
    }

    public static sxv forId(int i) {
        if (i == 1) {
            return SIMULTANEOUSLY;
        }
        if (i == 2) {
            return INDIVIDUALLY;
        }
        k530.l(fbu.f(i, "Unknown trim path type "));
        return null;
    }

    public static sxv valueOf(String str) {
        return (sxv) Enum.valueOf(sxv.class, str);
    }

    public static sxv[] values() {
        return (sxv[]) b.clone();
    }
}
