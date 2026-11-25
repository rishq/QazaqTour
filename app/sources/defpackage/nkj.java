package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nkj extends lwx implements Function1 {
    public boolean h;
    public final /* synthetic */ rkj i;
    public final /* synthetic */ int j;
    public final /* synthetic */ int k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ float m;
    public final /* synthetic */ dlj n;
    public final /* synthetic */ elj o;
    public final /* synthetic */ float p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ blj r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nkj(rkj rkjVar, int i, int i2, boolean z, float f, dlj dljVar, elj eljVar, float f2, boolean z2, blj bljVar, Continuation continuation) {
        super(1, continuation);
        this.i = rkjVar;
        this.j = i;
        this.k = i2;
        this.l = z;
        this.m = f;
        this.n = dljVar;
        this.o = eljVar;
        this.p = f2;
        this.q = z2;
        this.r = bljVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new nkj(this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((nkj) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        CoroutineContext coroutineContext;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        rkj rkjVar = this.i;
        try {
            if (!z) {
                hzg.W(obj);
                rkjVar.i(this.j);
                uhl uhlVar = rkjVar.d;
                int i = this.k;
                ((nqw) uhlVar).setValue(Integer.valueOf(i));
                ((nqw) rkjVar.e).setValue(Boolean.valueOf(this.l));
                uhl uhlVar2 = rkjVar.g;
                float f = this.m;
                ((nqw) uhlVar2).setValue(Float.valueOf(f));
                ((nqw) rkjVar.f).setValue(this.n);
                nqw nqwVar = (nqw) rkjVar.j;
                elj eljVar = this.o;
                nqwVar.setValue(eljVar);
                rkjVar.k(this.p);
                ((nqw) rkjVar.h).setValue(Boolean.valueOf(this.q));
                ((nqw) rkjVar.m).setValue(Long.MIN_VALUE);
                if (eljVar == null) {
                    rkjVar.j(false);
                    return Unit.a;
                }
                if (Float.isInfinite(f)) {
                    rkjVar.k(((Number) rkjVar.n.getValue()).floatValue());
                    rkjVar.j(false);
                    rkjVar.i(i);
                    return Unit.a;
                }
                rkjVar.j(true);
                int i2 = mkj.a[this.r.ordinal()];
                if (i2 == 1) {
                    coroutineContext = e5n.b;
                } else {
                    if (i2 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    coroutineContext = h.b;
                }
                lkj lkjVar = new lkj(this.r, cn3.U(getContext()), this.k, this.j, rkjVar, null);
                this.h = true;
                if (ln1.K0(coroutineContext, lkjVar, this) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (!z) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            cn3.K(getContext());
            rkjVar.j(false);
            return Unit.a;
        } catch (Throwable th) {
            rkjVar.j(false);
            throw th;
        }
    }
}
