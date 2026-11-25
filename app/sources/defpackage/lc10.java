package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lc10 {
    public final rd8 a;
    public final ofy b;
    public final io6 c;

    public lc10(rd8 rd8Var, ofy ofyVar, io6 io6Var) {
        rd8Var.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        this.a = rd8Var;
        this.b = ofyVar;
        this.c = io6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, yk6 yk6Var) {
        kc10 kc10Var;
        if (yk6Var instanceof kc10) {
            kc10Var = (kc10) yk6Var;
            int i = kc10Var.j;
            if ((i & Level.ALL_INT) != 0) {
                kc10Var.j = i - Level.ALL_INT;
            } else {
                kc10Var = new kc10(this, yk6Var);
            }
        } else {
            kc10Var = new kc10(this, yk6Var);
        }
        Object obj = kc10Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = kc10Var.j;
        if (i2 == 0) {
            hzg.W(obj);
            b22 b22Var = new b22(this, j, null, (byte) 11);
            kc10Var.j = 1;
            if (ln1.K0(this.c, b22Var, kc10Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }
}
