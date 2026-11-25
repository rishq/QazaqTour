package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tez {
    public final sfk a;
    public final ba20 b;
    public final k8r c;
    public final vyx d;
    public final tfj e;
    public final io6 f;

    public tez(sfk sfkVar, ba20 ba20Var, k8r k8rVar, vyx vyxVar, tfj tfjVar, io6 io6Var) {
        sfkVar.getClass();
        ba20Var.getClass();
        k8rVar.getClass();
        vyxVar.getClass();
        tfjVar.getClass();
        io6Var.getClass();
        this.a = sfkVar;
        this.b = ba20Var;
        this.c = k8rVar;
        this.d = vyxVar;
        this.e = tfjVar;
        this.f = io6Var;
    }

    public final Object a(ocz oczVar) {
        return ln1.K0(this.f, new j5z(this, null, (byte) 1), oczVar);
    }

    public final Object b(b40 b40Var, lcz lczVar) {
        Object objK0 = ln1.K0(this.f, new moq(this, b40Var, null, (byte) 21), lczVar);
        return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
    }
}
