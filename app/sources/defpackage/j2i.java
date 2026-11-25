package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j2i extends vmh {
    public final fcj c;
    public final Function0 d;
    public final bcj e;

    public j2i(fcj fcjVar, Function0 function0) {
        fcjVar.getClass();
        this.c = fcjVar;
        this.d = function0;
        this.e = new bcj(fcjVar, function0);
    }

    @Override // defpackage.vmh
    public final List R() {
        return h0().R();
    }

    @Override // defpackage.vmh
    public final t210 a0() {
        return h0().a0();
    }

    @Override // defpackage.vmh
    public final y210 c0() {
        return h0().c0();
    }

    @Override // defpackage.vmh
    public final boolean d0() {
        return h0().d0();
    }

    @Override // defpackage.vmh
    public final vmh f0(bnh bnhVar) {
        return new j2i(this.c, new a6h(bnhVar, this, (byte) 16));
    }

    @Override // defpackage.vmh
    public final od10 g0() {
        vmh vmhVarH0 = h0();
        while (vmhVarH0 instanceof j2i) {
            vmhVarH0 = ((j2i) vmhVarH0).h0();
        }
        vmhVarH0.getClass();
        return (od10) vmhVarH0;
    }

    public final vmh h0() {
        return (vmh) this.e.invoke();
    }

    public final String toString() {
        bcj bcjVar = this.e;
        return (bcjVar.d == dcj.NOT_COMPUTED || bcjVar.d == dcj.COMPUTING) ? "<Not computed yet>" : h0().toString();
    }

    @Override // defpackage.vmh
    public final kuk w() {
        return h0().w();
    }
}
