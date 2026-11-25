package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class n0p implements nbd {
    public final hpw b;
    public final h0p c;

    public n0p(hpw hpwVar, h0p h0pVar) {
        this.b = hpwVar;
        this.c = h0pVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.nbd
    public final Object b(xyu xyuVar, float f, Continuation continuation) {
        m0p m0pVar;
        if (continuation instanceof m0p) {
            m0pVar = (m0p) continuation;
            int i = m0pVar.j;
            if ((i & Level.ALL_INT) != 0) {
                m0pVar.j = i - Level.ALL_INT;
            } else {
                m0pVar = new m0p(this, (yk6) continuation);
            }
        } else {
            m0pVar = new m0p(this, (yk6) continuation);
        }
        Object objC = m0pVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = m0pVar.j;
        Continuation continuation2 = null;
        if (i2 == 0) {
            hzg.W(objC);
            egn egnVar = new egn(this, xyuVar);
            m0pVar.j = 1;
            objC = this.b.c(xyuVar, f, egnVar, m0pVar);
            if (objC == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objC);
        }
        float fFloatValue = ((Number) objC).floatValue();
        h0p h0pVar = this.c;
        xzo xzoVar = h0pVar.d;
        xzo xzoVar2 = h0pVar.d;
        if (xzoVar.d() != 0.0f && Math.abs(xzoVar2.d()) < 0.001d) {
            int iC = xzoVar2.c();
            if (h0pVar.k.b()) {
                ln1.f0(((vzo) ((nqw) h0pVar.m).getValue()).s, null, null, new pzo(h0pVar, continuation2, (byte) 2), 3);
            }
            h0pVar.u(0.0f, iC, false);
        } else {
            new Float(xzoVar2.d());
        }
        return new Float(fFloatValue);
    }
}
