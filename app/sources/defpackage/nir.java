package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nir implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ tir c;

    public /* synthetic */ nir(tir tirVar, byte b) {
        this.b = b;
        this.c = tirVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        tir tirVar = this.c;
        switch (b) {
            case 0:
                tirVar.N = true;
                break;
            case 1:
                tirVar.z();
                break;
            default:
                if (!tirVar.T) {
                    tqk tqkVar = tirVar.s;
                    tqkVar.getClass();
                    tqkVar.b(tirVar);
                }
                break;
        }
    }
}
