package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class s1t {
    public static final s1t AUTOMATIC;
    public static final s1t HARDWARE;
    public static final s1t SOFTWARE;
    public static final /* synthetic */ s1t[] b;

    static {
        s1t s1tVar = new s1t("AUTOMATIC", 0);
        AUTOMATIC = s1tVar;
        s1t s1tVar2 = new s1t("HARDWARE", 1);
        HARDWARE = s1tVar2;
        s1t s1tVar3 = new s1t("SOFTWARE", 2);
        SOFTWARE = s1tVar3;
        b = new s1t[]{s1tVar, s1tVar2, s1tVar3};
    }

    public static s1t valueOf(String str) {
        return (s1t) Enum.valueOf(s1t.class, str);
    }

    public static s1t[] values() {
        return (s1t[]) b.clone();
    }

    public boolean useSoftwareRendering(int i, boolean z, int i2) {
        int i3 = q1t.a[ordinal()];
        if (i3 == 1) {
            return false;
        }
        if (i3 != 2) {
            return (z && i < 28) || i2 > 4 || i <= 25;
        }
        return true;
    }
}
