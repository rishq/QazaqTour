package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xks {
    public static final xks REDUCED_MOTION;
    public static final xks STANDARD_MOTION;
    public static final /* synthetic */ xks[] b;

    static {
        xks xksVar = new xks("STANDARD_MOTION", 0);
        STANDARD_MOTION = xksVar;
        xks xksVar2 = new xks("REDUCED_MOTION", 1);
        REDUCED_MOTION = xksVar2;
        b = new xks[]{xksVar, xksVar2};
    }

    public static xks valueOf(String str) {
        return (xks) Enum.valueOf(xks.class, str);
    }

    public static xks[] values() {
        return (xks[]) b.clone();
    }
}
