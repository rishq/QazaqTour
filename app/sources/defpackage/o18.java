package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o18 implements o61 {
    public final /* synthetic */ byte a;

    public /* synthetic */ o18(byte b) {
        this.a = b;
    }

    @Override // defpackage.o61
    public final p61 a(Object obj) {
        switch (this.a) {
            case 0:
                return new vo5();
            case 1:
                return new ir5();
            case 2:
                return new mr5();
            case 3:
                return new us5((byte) 4, false);
            case 4:
                return new vs5();
            default:
                return new cv5();
        }
    }
}
