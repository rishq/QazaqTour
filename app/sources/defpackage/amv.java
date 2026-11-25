package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class amv {
    public static final amv IDLE;
    public static final amv QUEUED;
    public static final amv QUEUING;
    public static final amv RUNNING;
    public static final /* synthetic */ amv[] b;

    static {
        amv amvVar = new amv("IDLE", 0);
        IDLE = amvVar;
        amv amvVar2 = new amv("QUEUING", 1);
        QUEUING = amvVar2;
        amv amvVar3 = new amv("QUEUED", 2);
        QUEUED = amvVar3;
        amv amvVar4 = new amv("RUNNING", 3);
        RUNNING = amvVar4;
        b = new amv[]{amvVar, amvVar2, amvVar3, amvVar4};
    }

    public static amv valueOf(String str) {
        return (amv) Enum.valueOf(amv.class, str);
    }

    public static amv[] values() {
        return (amv[]) b.clone();
    }
}
