package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ktx implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ otx c;

    public /* synthetic */ ktx(otx otxVar, byte b) {
        this.b = b;
        this.c = otxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        otx otxVar = this.c;
        switch (b) {
            case 0:
                ((dif) doj.D()).execute(new ktx(otxVar, (byte) 1));
                break;
            default:
                if (!otxVar.n) {
                    otxVar.d();
                }
                break;
        }
    }
}
