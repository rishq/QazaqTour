package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class kyo extends a5 {
    public final zvz g;
    public final iyo h;
    public final pyo i;
    public final zvz j;
    public final iyo k;
    public final cyo l;

    public kyo(m7i m7iVar, zvz zvzVar, iyo iyoVar, pyo pyoVar, zvz zvzVar2, iyo iyoVar2, skd skdVar) {
        m7iVar.getClass();
        zvzVar.getClass();
        this.g = zvzVar;
        this.h = iyoVar;
        this.i = pyoVar;
        this.j = zvzVar2;
        this.k = iyoVar2;
        cyo cyoVar = new cyo(m7iVar, new jyo(this), new ykg(this, HttpConstants.CR), skdVar);
        k(cyoVar);
        this.l = cyoVar;
    }

    @Override // defpackage.a5
    public final void A(p0p p0pVar) {
        p0pVar.getClass();
        Continuation continuation = null;
        this.l.A(bti.Y(bti.b0(p0pVar, new lpn(2, continuation, (byte) 3)), new d90(this, continuation, (byte) 18)));
    }

    @Override // defpackage.a5
    public final void B() {
        this.l.B();
    }

    @Override // defpackage.a5
    public final void C() {
        this.l.C();
    }

    @Override // defpackage.a5
    public final mtk y() {
        return this.l.k;
    }

    @Override // defpackage.a5
    public final void z(p0p p0pVar) {
        p0pVar.getClass();
        Continuation continuation = null;
        this.l.z(bti.Y(bti.b0(p0pVar, new lpn(2, continuation, (byte) 3)), new d90(this, continuation, (byte) 18)));
    }
}
