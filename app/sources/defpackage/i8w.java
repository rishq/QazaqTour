package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i8w {
    public final q2h a;

    public i8w(q2h q2hVar) {
        q2hVar.getClass();
        this.a = q2hVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(r7t r7tVar, yk6 yk6Var) {
        h8w h8wVar;
        if (yk6Var instanceof h8w) {
            h8wVar = (h8w) yk6Var;
            int i = h8wVar.j;
            if ((i & Level.ALL_INT) != 0) {
                h8wVar.j = i - Level.ALL_INT;
            } else {
                h8wVar = new h8w(this, yk6Var);
            }
        } else {
            h8wVar = new h8w(this, yk6Var);
        }
        Object objA = h8wVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = h8wVar.j;
        boolean z = true;
        if (i2 == 0) {
            hzg.W(objA);
            h8wVar.j = 1;
            objA = this.a.a(h8wVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        if (((Boolean) objA).booleanValue()) {
            z = false;
        } else {
            r7t r7tVar2 = r7t.Default;
        }
        return Boolean.valueOf(z);
    }
}
