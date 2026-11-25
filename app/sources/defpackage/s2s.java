package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class s2s extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ te1 i;
    public final /* synthetic */ pi6 j;
    public final /* synthetic */ pi6 k;
    public final /* synthetic */ zg6 l;
    public final /* synthetic */ qke m;
    public final /* synthetic */ zg6 n;
    public final /* synthetic */ z2s o;
    public final /* synthetic */ long p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2s(te1 te1Var, pi6 pi6Var, pi6 pi6Var2, zg6 zg6Var, qke qkeVar, zg6 zg6Var2, z2s z2sVar, long j, Continuation continuation) {
        super(2, continuation);
        this.i = te1Var;
        this.j = pi6Var;
        this.k = pi6Var2;
        this.l = zg6Var;
        this.m = qkeVar;
        this.n = zg6Var2;
        this.o = z2sVar;
        this.p = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new s2s(this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((s2s) create((fs8) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            ue1 ue1VarA = p45.a(30, 0.0f, 0.0f);
            Float f = new Float(1.0f);
            te1 qzwVar = this.i;
            if (qzwVar instanceof qzw) {
                qzw qzwVar2 = (qzw) qzwVar;
                qzwVar = new qzw(qzwVar2.a, qzwVar2.b, new Float(1.0E-4f));
            }
            r2s r2sVar = new r2s(this.j, this.k, this.l, this.m, this.n, this.o, this.p);
            this.h = true;
            if (cn3.u(ue1VarA, f, qzwVar, false, r2sVar, this, 4) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }
}
