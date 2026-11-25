package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class pr40 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ pr40(Object obj, boolean z, long j, byte b) {
        this.b = b;
        this.e = obj;
        this.c = z;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        long j = this.d;
        boolean z = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((vr40) obj).d.t0(j, z);
                break;
            case 1:
                ((gt40) obj).t0(j, z);
                break;
            default:
                ((wt40) obj).b.t0(j, z);
                break;
        }
    }
}
