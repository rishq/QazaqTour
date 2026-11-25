package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t4r {
    public static final t4r IDLE;
    public static final t4r STREAMING;
    public static final /* synthetic */ t4r[] b;

    static {
        t4r t4rVar = new t4r("IDLE", 0);
        IDLE = t4rVar;
        t4r t4rVar2 = new t4r("STREAMING", 1);
        STREAMING = t4rVar2;
        b = new t4r[]{t4rVar, t4rVar2};
    }

    public static t4r valueOf(String str) {
        return (t4r) Enum.valueOf(t4r.class, str);
    }

    public static t4r[] values() {
        return (t4r[]) b.clone();
    }
}
