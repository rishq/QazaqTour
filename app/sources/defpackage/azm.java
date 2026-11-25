package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class azm extends e98 implements exm {
    public final AtomicReference i;
    public sfy j;

    public azm(qtg qtgVar) {
        super(qtgVar, new t040(new m4m((byte) 28)), "network_status_data_source");
        this.i = new AtomicReference(null);
    }

    @Override // defpackage.exm
    public final void b(k66 k66Var) {
        k66Var.getClass();
        e36 e36Var = k66Var.a;
        if (this.i.getAndSet(e36Var) != e36Var) {
            long jD = this.d.d();
            sfy sfyVar = this.j;
            if (sfyVar != null) {
                baj.e0(sfyVar, Long.valueOf(jD), 2);
            }
            hvo.r(this, null, new x32(this, e36Var, jD, HttpConstants.CR), 3);
        }
    }
}
