package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class c1i implements fxs {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ozu c;

    public /* synthetic */ c1i(ozu ozuVar, byte b) {
        this.b = b;
        this.c = ozuVar;
    }

    @Override // defpackage.fxs
    public final void e(bvh bvhVar) {
        byte b = this.b;
        ozu ozuVar = this.c;
        switch (b) {
            case 0:
                ((e1i) ozuVar).l = bvhVar;
                break;
            default:
                ((nqw) ((h0p) ozuVar).x).setValue(bvhVar);
                break;
        }
    }
}
