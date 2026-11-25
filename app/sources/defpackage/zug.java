package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class zug {
    public static final zug COMMON_SUPER_TYPE;
    public static final zug INTERSECTION_TYPE;
    public static final /* synthetic */ zug[] b;

    static {
        zug zugVar = new zug("COMMON_SUPER_TYPE", 0);
        COMMON_SUPER_TYPE = zugVar;
        zug zugVar2 = new zug("INTERSECTION_TYPE", 1);
        INTERSECTION_TYPE = zugVar2;
        b = new zug[]{zugVar, zugVar2};
    }

    public static zug valueOf(String str) {
        return (zug) Enum.valueOf(zug.class, str);
    }

    public static zug[] values() {
        return (zug[]) b.clone();
    }
}
