package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class t81 {
    public static final gif a;

    static {
        try {
            gif gifVar = s81.a;
            if (gifVar == null) {
                throw new NullPointerException("Scheduler Callable returned null");
            }
            a = gifVar;
        } catch (Throwable th) {
            hvo.G(th);
            throw null;
        }
    }
}
