package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class laa implements iur {
    public static final laa INSTANCE;
    public static final /* synthetic */ laa[] b;

    static {
        laa laaVar = new laa("INSTANCE", 0);
        INSTANCE = laaVar;
        b = new laa[]{laaVar};
    }

    public static void complete(xhx xhxVar) {
        xhxVar.e(INSTANCE);
        xhxVar.a();
    }

    public static void error(Throwable th, xhx xhxVar) {
        xhxVar.e(INSTANCE);
        xhxVar.onError(th);
    }

    public static laa valueOf(String str) {
        return (laa) Enum.valueOf(laa.class, str);
    }

    public static laa[] values() {
        return (laa[]) b.clone();
    }

    @Override // defpackage.rcw
    public boolean isEmpty() {
        return true;
    }

    @Override // defpackage.rcw
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.rcw
    public Object poll() {
        return null;
    }

    @Override // defpackage.bix
    public void request(long j) {
        zjx.validate(j);
    }

    @Override // defpackage.hur
    public int requestFusion(int i) {
        return i & 2;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "EmptySubscription";
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.bix
    public void cancel() {
    }

    @Override // defpackage.rcw
    public void clear() {
    }
}
