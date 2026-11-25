package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xm4 extends lwx implements Function1 {
    public boolean h;
    public final /* synthetic */ short i;
    public final /* synthetic */ i550 j;
    public final /* synthetic */ j2t k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public xm4(long j, i550 i550Var, j2t j2tVar, Continuation continuation) {
        super(1, continuation);
        this.i = (int) j;
        this.j = i550Var;
        this.k = j2tVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new xm4(this.i, this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((xm4) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        Continuation continuation = null;
        if (z) {
            if (z) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        vu9 vu9Var = wu9.c;
        long jH0 = bb20.H0(this.i, cv9.MILLISECONDS);
        le3 le3Var = new le3((Object) this.j, (Object) this.k, continuation, (byte) 10);
        this.h = true;
        Object objY = isi.Y(cn1.n0(jH0), le3Var, this);
        return objY == vo6Var ? vo6Var : objY;
    }
}
