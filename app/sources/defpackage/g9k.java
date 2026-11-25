package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class g9k {
    public static final g9k STARTED;
    public static final g9k STOPPED;
    public static final /* synthetic */ g9k[] b;

    static {
        g9k g9kVar = new g9k("STARTED", 0);
        STARTED = g9kVar;
        g9k g9kVar2 = new g9k("STOPPED", 1);
        STOPPED = g9kVar2;
        b = new g9k[]{g9kVar, g9kVar2};
    }

    public static g9k valueOf(String str) {
        return (g9k) Enum.valueOf(g9k.class, str);
    }

    public static g9k[] values() {
        return (g9k[]) b.clone();
    }
}
