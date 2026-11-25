package defpackage;

import android.content.Context;
import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qon {
    public final mq50 a;
    public final lbg b;
    public final io6 c;
    public final String d;

    public qon(mq50 mq50Var, Context context, lbg lbgVar, io6 io6Var) {
        lbgVar.getClass();
        io6Var.getClass();
        this.a = mq50Var;
        this.b = lbgVar;
        this.c = io6Var;
        ri1.a.getClass();
        this.d = ri1.a(context);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, yk6 yk6Var) {
        pon ponVar;
        if (yk6Var instanceof pon) {
            ponVar = (pon) yk6Var;
            int i = ponVar.j;
            if ((i & Level.ALL_INT) != 0) {
                ponVar.j = i - Level.ALL_INT;
            } else {
                ponVar = new pon(this, yk6Var);
            }
        } else {
            ponVar = new pon(this, yk6Var);
        }
        Object objK0 = ponVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ponVar.j;
        if (i2 == 0) {
            hzg.W(objK0);
            q1 q1Var = new q1(this, j, null, (byte) 9);
            ponVar.j = 1;
            objK0 = ln1.K0(this.c, q1Var, ponVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }
}
