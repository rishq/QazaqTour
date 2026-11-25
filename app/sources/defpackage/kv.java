package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kv {
    public final g830 a;

    public kv(g830 g830Var) {
        g830Var.getClass();
        this.a = g830Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        jv jvVar;
        if (yk6Var instanceof jv) {
            jvVar = (jv) yk6Var;
            int i = jvVar.j;
            if ((i & Level.ALL_INT) != 0) {
                jvVar.j = i - Level.ALL_INT;
            } else {
                jvVar = new jv(this, yk6Var);
            }
        } else {
            jvVar = new jv(this, yk6Var);
        }
        Object objD = jvVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = jvVar.j;
        if (i2 == 0) {
            hzg.W(objD);
            mee meeVar = mee.b;
            jvVar.j = 1;
            objD = this.a.d(meeVar, jvVar);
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
        x1r x1rVar = (x1r) objD;
        if (Intrinsics.f(x1rVar, s1r.a)) {
            return gv.a;
        }
        if (Intrinsics.f(x1rVar, v1r.a)) {
            return hv.a;
        }
        k530.a();
        return null;
    }
}
