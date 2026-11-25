package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f2h {
    public final yn10 a;

    public f2h(yn10 yn10Var) {
        yn10Var.getClass();
        this.a = yn10Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        e2h e2hVar;
        if (yk6Var instanceof e2h) {
            e2hVar = (e2h) yk6Var;
            int i = e2hVar.j;
            if ((i & Level.ALL_INT) != 0) {
                e2hVar.j = i - Level.ALL_INT;
            } else {
                e2hVar = new e2h(this, yk6Var);
            }
        } else {
            e2hVar = new e2h(this, yk6Var);
        }
        Object objD = e2hVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = e2hVar.j;
        if (i2 == 0) {
            hzg.W(objD);
            e2hVar.j = 1;
            objD = this.a.d(e2hVar);
            if (objD == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objD);
        }
        Boolean bool = (Boolean) objD;
        return Boolean.valueOf(bool != null ? bool.booleanValue() : true);
    }
}
