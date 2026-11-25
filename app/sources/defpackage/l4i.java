package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l4i {
    public final kpe a;

    public l4i(kpe kpeVar) {
        kpeVar.getClass();
        this.a = kpeVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        k4i k4iVar;
        if (yk6Var instanceof k4i) {
            k4iVar = (k4i) yk6Var;
            int i = k4iVar.j;
            if ((i & Level.ALL_INT) != 0) {
                k4iVar.j = i - Level.ALL_INT;
            } else {
                k4iVar = new k4i(this, yk6Var);
            }
        } else {
            k4iVar = new k4i(this, yk6Var);
        }
        Object objA = k4iVar.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = k4iVar.j;
        if (i2 == 0) {
            hzg.W(objA);
            ffe ffeVar = ffe.b;
            k4iVar.j = 1;
            objA = this.a.a(ffeVar, k4iVar);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        return new s4i(6, (i1r) objA);
    }
}
