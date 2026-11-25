package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class akt implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ojx c;

    public /* synthetic */ akt(ojx ojxVar, byte b) {
        this.b = b;
        this.c = ojxVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        yjt yjtVar;
        q4x q4xVar;
        byte b = this.b;
        ojx ojxVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof yjt) {
                    yjtVar = (yjt) continuation;
                    int i = yjtVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        yjtVar.i = i - Level.ALL_INT;
                    } else {
                        yjtVar = new yjt(this, continuation);
                    }
                } else {
                    yjtVar = new yjt(this, continuation);
                }
                Object obj = yjtVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = yjtVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    xgs xgsVar = new xgs(addVar, (byte) 23);
                    yjtVar.i = 1;
                    if (m4w.m(ojxVar, xgsVar, yjtVar) == vo6Var) {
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
            default:
                if (continuation instanceof q4x) {
                    q4xVar = (q4x) continuation;
                    int i3 = q4xVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        q4xVar.i = i3 - Level.ALL_INT;
                    } else {
                        q4xVar = new q4x(this, continuation);
                    }
                } else {
                    q4xVar = new q4x(this, continuation);
                }
                Object obj2 = q4xVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = q4xVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    aed aedVar = new aed(new zks(), addVar, (byte) 1);
                    q4xVar.i = 1;
                    if (m4w.m(ojxVar, aedVar, q4xVar) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj2);
                }
                lr6.f();
                return null;
        }
    }
}
