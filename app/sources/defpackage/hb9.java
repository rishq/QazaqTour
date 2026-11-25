package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hb9 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ hb9(Object obj, int i, Object obj2, byte b) {
        this.b = b;
        this.e = obj;
        this.c = i;
        this.d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        Object obj = this.d;
        byte b2 = this.c;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                ((hdr) ((cf7) obj2).e).i(b2, obj);
                break;
            default:
                ((c6j) obj2).i(b2, obj);
                break;
        }
    }
}
