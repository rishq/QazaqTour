package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class tiv {
    public static final int a = al6.V0(100, 12, "kotlinx.coroutines.semaphore.maxSpinCycles");
    public static final pq8 b = new pq8("PERMIT", (byte) 4);
    public static final pq8 c = new pq8("TAKEN", (byte) 4);
    public static final pq8 d = new pq8("BROKEN", (byte) 4);
    public static final pq8 e = new pq8("CANCELLED", (byte) 4);
    public static final int f = al6.V0(16, 12, "kotlinx.coroutines.semaphore.segmentSize");

    public static siv a(int i) {
        return new siv(i, 0);
    }
}
