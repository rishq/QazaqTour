package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class exf extends lwx implements Function2 {
    public g0r h;
    public long i;
    public byte j;
    public final /* synthetic */ hxf k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public exf(hxf hxfVar, Continuation continuation) {
        super(2, continuation);
        this.k = hxfVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new exf(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((exf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        g0r g0rVar;
        long j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.j;
        Continuation continuation = null;
        hxf hxfVar = this.k;
        if (b == 0) {
            hzg.W(obj);
            this.j = (byte) 1;
            obj = hxfVar.C6(this);
            if (obj != vo6Var) {
            }
            return vo6Var;
        }
        if (b == 1) {
            hzg.W(obj);
        } else {
            if (b != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = this.i;
            g0rVar = this.h;
            hzg.W(obj);
        }
        int iIntValue = ((Number) obj).intValue() + 1;
        g0rVar.getClass();
        g0rVar.i(iIntValue, "GDPR_EMAIL_SIGNUP_COLDSTART_COUNT" + j);
        return Unit.a;
        if (((Boolean) obj).booleanValue()) {
            g0r g0rVar2 = hxfVar.d;
            long jP = hxfVar.e.k.p();
            this.h = g0rVar2;
            this.i = jP;
            this.j = (byte) 2;
            Object objK0 = ln1.K0(hxfVar.h, new q1d(hxfVar, continuation, (byte) 7), this);
            if (objK0 != vo6Var) {
                obj = objK0;
                g0rVar = g0rVar2;
                j = jP;
                int iIntValue2 = ((Number) obj).intValue() + 1;
                g0rVar.getClass();
                g0rVar.i(iIntValue2, "GDPR_EMAIL_SIGNUP_COLDSTART_COUNT" + j);
            }
            return vo6Var;
        }
        return Unit.a;
    }
}
