package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ylh extends qmh implements ofh {
    public final xvh o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ylh(cfh cfhVar, String str, Object obj, lkh lkhVar, beh behVar) {
        super(cfhVar, str, obj, lkhVar, behVar);
        cfhVar.getClass();
        str.getClass();
        lkhVar.getClass();
        behVar.getClass();
        this.o = myh.a(f2i.PUBLICATION, new a6h(this, (byte) 10));
    }

    @Override // defpackage.ofh
    public final jfh getSetter() {
        return (xlh) this.o.getValue();
    }

    @Override // defpackage.qmh, defpackage.dos
    public final dos y(cfh cfhVar, beh behVar) {
        cfhVar.getClass();
        behVar.getClass();
        return new ylh(cfhVar, this.e, hw3.NO_RECEIVER, this.g, behVar);
    }
}
