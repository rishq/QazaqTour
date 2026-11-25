package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class cl5 extends RuntimeException {
    public final /* synthetic */ byte b;

    @Override // java.lang.Throwable
    public String getMessage() {
        switch (this.b) {
            case 0:
                return "Chain of Causes for CompositeException In Order Received =>";
            default:
                return super.getMessage();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cl5(String str, byte b) {
        super(str);
        this.b = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cl5(String str, Throwable th) {
        super(str, th);
        this.b = (byte) 1;
    }
}
