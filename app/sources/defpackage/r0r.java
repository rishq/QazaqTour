package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class r0r {
    public static final r0r DISPLAY_P3;
    public static final r0r SRGB;
    public static final /* synthetic */ r0r[] b;

    static {
        r0r r0rVar = new r0r("SRGB", 0);
        SRGB = r0rVar;
        r0r r0rVar2 = new r0r("DISPLAY_P3", 1);
        DISPLAY_P3 = r0rVar2;
        b = new r0r[]{r0rVar, r0rVar2};
    }

    public static r0r valueOf(String str) {
        return (r0r) Enum.valueOf(r0r.class, str);
    }

    public static r0r[] values() {
        return (r0r[]) b.clone();
    }
}
