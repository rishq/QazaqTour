package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l7j extends lwx implements Function1 {
    public long h;
    public byte i;
    public final /* synthetic */ m7j j;
    public final /* synthetic */ hht k;
    public final /* synthetic */ vgt l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7j(m7j m7jVar, hht hhtVar, vgt vgtVar, Continuation continuation) {
        super(1, continuation);
        this.j = m7jVar;
        this.k = hhtVar;
        this.l = vgtVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new l7j(this.j, this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((l7j) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        long j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.i;
        m7j m7jVar = this.j;
        if (b == 0) {
            hzg.W(obj);
            xgt xgtVar = m7jVar.a;
            this.i = (byte) 1;
            obj = xgtVar.i(this.k, this);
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
            j = this.h;
            hzg.W(obj);
        }
        return new Long(j);
        long jLongValue = ((Number) obj).longValue();
        this.h = jLongValue;
        this.i = (byte) 2;
        if (m7jVar.h(jLongValue, this, this.l) != vo6Var) {
            j = jLongValue;
            return new Long(j);
        }
        return vo6Var;
    }
}
