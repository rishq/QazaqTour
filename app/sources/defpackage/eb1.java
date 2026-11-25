package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class eb1 extends lwx implements Function1 {
    public ue1 h;
    public zks i;
    public boolean j;
    public final /* synthetic */ hb1 k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ aey m;
    public final /* synthetic */ long n;
    public final /* synthetic */ Function1 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb1(hb1 hb1Var, Object obj, aey aeyVar, long j, Function1 function1, Continuation continuation) {
        super(1, continuation);
        this.k = hb1Var;
        this.l = obj;
        this.m = aeyVar;
        this.n = j;
        this.o = function1;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new eb1(this.k, this.l, this.m, this.n, this.o, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((eb1) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        ue1 ue1Var;
        zks zksVar;
        aey aeyVar = this.m;
        hb1 hb1Var = this.k;
        ue1 ue1Var2 = hb1Var.c;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.j;
        try {
            if (!z) {
                hzg.W(obj);
                ue1Var2.d = (af1) hb1Var.a.a.invoke(this.l);
                ((nqw) hb1Var.e).setValue(aeyVar.c);
                ((nqw) hb1Var.d).setValue(Boolean.TRUE);
                ue1 ue1Var3 = new ue1(ue1Var2.b, ((nqw) ue1Var2.c).getValue(), o41.n(ue1Var2.d), ue1Var2.e, Long.MIN_VALUE, ue1Var2.g);
                zks zksVar2 = new zks();
                long j = this.n;
                db1 db1Var = new db1(hb1Var, ue1Var3, this.o, zksVar2, (byte) 0);
                this.h = ue1Var3;
                this.i = zksVar2;
                this.j = true;
                if (cn3.q(ue1Var3, aeyVar, j, db1Var, this) == vo6Var) {
                    return vo6Var;
                }
                ue1Var = ue1Var3;
                zksVar = zksVar2;
            } else {
                if (!z) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                zksVar = this.i;
                ue1Var = this.h;
                hzg.W(obj);
            }
            je1 je1Var = zksVar.b ? je1.BoundReached : je1.Finished;
            hb1Var.d();
            return new qe1(ue1Var, je1Var);
        } catch (CancellationException e) {
            hb1Var.d();
            throw e;
        }
    }
}
