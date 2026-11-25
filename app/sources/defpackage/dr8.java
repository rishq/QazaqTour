package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dr8 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ cux c;

    public /* synthetic */ dr8(cux cuxVar, byte b) {
        this.b = b;
        this.c = cuxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        cux cuxVar = this.c;
        switch (b) {
            case 0:
                cuxVar.c();
                break;
            default:
                cuxVar.f.cancel(true);
                break;
        }
    }
}
