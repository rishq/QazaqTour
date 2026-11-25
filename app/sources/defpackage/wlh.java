package defpackage;

import kotlin.reflect.full.IllegalCallableAccessException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class wlh extends nmh implements nfh {
    public final xvh p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wlh(cfh cfhVar, String str, Object obj, lkh lkhVar, beh behVar) {
        super(cfhVar, str, obj, lkhVar, behVar);
        cfhVar.getClass();
        str.getClass();
        lkhVar.getClass();
        behVar.getClass();
        this.p = myh.a(f2i.PUBLICATION, new a6h(this, (byte) 9));
    }

    @Override // defpackage.ofh
    public final jfh getSetter() {
        return (vlh) this.p.getValue();
    }

    @Override // defpackage.nfh
    public final void set(Object obj, Object obj2) throws IllegalCallableAccessException {
        ((vlh) this.p.getValue()).call(obj, obj2);
    }

    @Override // defpackage.nmh, defpackage.dos
    public final dos y(cfh cfhVar, beh behVar) {
        cfhVar.getClass();
        behVar.getClass();
        return new wlh(cfhVar, this.e, hw3.NO_RECEIVER, this.g, behVar);
    }

    @Override // defpackage.nfh, defpackage.ofh
    public final mfh getSetter() {
        return (vlh) this.p.getValue();
    }
}
