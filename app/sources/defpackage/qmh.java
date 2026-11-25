package defpackage;

import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public class qmh extends omh {
    public final xvh n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qmh(cfh cfhVar, String str, Object obj, lkh lkhVar, beh behVar) {
        super(cfhVar, str, obj, lkhVar, behVar);
        cfhVar.getClass();
        str.getClass();
        lkhVar.getClass();
        behVar.getClass();
        this.n = myh.a(f2i.PUBLICATION, new a6h(this, HttpConstants.CR));
    }

    @Override // defpackage.omh
    public final fmh H() {
        return (pmh) this.n.getValue();
    }

    @Override // defpackage.dgh
    public final xfh getGetter() {
        return (pmh) this.n.getValue();
    }

    @Override // defpackage.dos
    public dos y(cfh cfhVar, beh behVar) {
        cfhVar.getClass();
        behVar.getClass();
        return new qmh(cfhVar, this.e, hw3.NO_RECEIVER, this.g, behVar);
    }
}
