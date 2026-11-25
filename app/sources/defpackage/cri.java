package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cri implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ xme c;

    public /* synthetic */ cri(xme xmeVar, byte b) {
        this.b = b;
        this.c = xmeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        xme xmeVar = this.c;
        switch (b) {
            case 0:
                wfd wfdVar = (wfd) xmeVar.d;
                if (wfdVar != null) {
                    ((mgl) xmeVar.b).j(wfdVar);
                }
                break;
            default:
                wfd wfdVar2 = (wfd) xmeVar.d;
                if (wfdVar2 == null) {
                    wfdVar2 = new wfd(xmeVar, (byte) 3);
                    xmeVar.d = wfdVar2;
                }
                ((mgl) xmeVar.b).f(wfdVar2);
                break;
        }
    }
}
