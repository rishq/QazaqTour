package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class akm implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ hkm c;

    public /* synthetic */ akm(hkm hkmVar, byte b) {
        this.b = b;
        this.c = hkmVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(long j, Continuation continuation) {
        ekm ekmVar;
        if (continuation instanceof ekm) {
            ekmVar = (ekm) continuation;
            int i = ekmVar.k;
            if ((i & Level.ALL_INT) != 0) {
                ekmVar.k = i - Level.ALL_INT;
            } else {
                ekmVar = new ekm(this, continuation);
            }
        } else {
            ekmVar = new ekm(this, continuation);
        }
        Object objM = ekmVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ekmVar.k;
        hkm hkmVar = this.c;
        if (i2 == 0) {
            hzg.W(objM);
            oh4 oh4Var = hkmVar.b.e;
            ekmVar.h = j;
            ekmVar.k = 1;
            objM = cn3.M(oh4Var, ekmVar);
            if (objM == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = ekmVar.h;
            hzg.W(objM);
        }
        qnd qndVar = (qnd) objM;
        if (qndVar != null && qndVar.a != j) {
            hkmVar.a();
        }
        return Unit.a;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.b) {
            case 0:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                hkm hkmVar = this.c;
                e6x e6xVar = hkmVar.f;
                if (((Boolean) e6xVar.getValue()).booleanValue() && !zBooleanValue) {
                    hkmVar.a();
                    hkmVar.g.invoke(t3u.b);
                }
                e6xVar.m(null, bool);
                return Unit.a;
            default:
                return b(((Number) obj).longValue(), continuation);
        }
    }
}
