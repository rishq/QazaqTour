package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class c3f {
    public final j6b a;

    public c3f(j6b j6bVar) {
        j6bVar.getClass();
        this.a = j6bVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        b3f b3fVar;
        if (yk6Var instanceof b3f) {
            b3fVar = (b3f) yk6Var;
            int i = b3fVar.j;
            if ((i & Level.ALL_INT) != 0) {
                b3fVar.j = i - Level.ALL_INT;
            } else {
                b3fVar = new b3f(this, yk6Var);
            }
        } else {
            b3fVar = new b3f(this, yk6Var);
        }
        Object objF = b3fVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = b3fVar.j;
        if (i2 == 0) {
            hzg.W(objF);
            a3f a3fVar = a3f.h;
            b3fVar.j = 1;
            objF = this.a.f(a3fVar, b3fVar);
            if (objF == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objF);
        }
        return Boolean.valueOf(objF == d3f.TREATMENT);
    }
}
