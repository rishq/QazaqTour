package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cv8 implements x7o {
    public final ybp a;
    public final tfj b;
    public final io6 c;

    public cv8(ybp ybpVar, tfj tfjVar, io6 io6Var) {
        ybpVar.getClass();
        tfjVar.getClass();
        io6Var.getClass();
        this.a = ybpVar;
        this.b = tfjVar;
        this.c = io6Var;
    }

    @Override // defpackage.x7o
    public final Object a(long j, long j2, oe9 oe9Var) {
        Object objK0 = ln1.K0(this.c, new ia((Object) this, (Continuation) null, (byte) 16), oe9Var);
        return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
    }
}
