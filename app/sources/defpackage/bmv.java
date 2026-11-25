package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bmv {
    public static final bmv IDLE;
    public static final bmv QUEUED;
    public static final bmv QUEUING;
    public static final bmv RUNNING;
    public static final /* synthetic */ bmv[] b;

    static {
        bmv bmvVar = new bmv("IDLE", 0);
        IDLE = bmvVar;
        bmv bmvVar2 = new bmv("QUEUING", 1);
        QUEUING = bmvVar2;
        bmv bmvVar3 = new bmv("QUEUED", 2);
        QUEUED = bmvVar3;
        bmv bmvVar4 = new bmv("RUNNING", 3);
        RUNNING = bmvVar4;
        b = new bmv[]{bmvVar, bmvVar2, bmvVar3, bmvVar4};
    }

    public static bmv valueOf(String str) {
        return (bmv) Enum.valueOf(bmv.class, str);
    }

    public static bmv[] values() {
        return (bmv[]) b.clone();
    }
}
