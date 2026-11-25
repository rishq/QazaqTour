package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gjw extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ float i;
    public final /* synthetic */ float j;
    public final /* synthetic */ Function0 k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ fqw m;
    public final /* synthetic */ fqw n;
    public final /* synthetic */ uhl o;
    public final /* synthetic */ bls p;
    public final /* synthetic */ bls q;
    public final /* synthetic */ pr4 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gjw(float f, float f2, Function0 function0, boolean z, fqw fqwVar, fqw fqwVar2, uhl uhlVar, bls blsVar, bls blsVar2, pr4 pr4Var, Continuation continuation) {
        super(2, continuation);
        this.i = f;
        this.j = f2;
        this.k = function0;
        this.l = z;
        this.m = fqwVar;
        this.n = fqwVar2;
        this.o = uhlVar;
        this.p = blsVar;
        this.q = blsVar2;
        this.r = pr4Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new gjw(this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((gjw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            hb1 hb1VarA = cn3.a(this.i);
            Float f = new Float(this.j);
            j210 j210Var = rjw.b;
            Float f2 = new Float(0.0f);
            fjw fjwVar = new fjw((byte) 0, this.m, this.n, this.o, this.p, this.q, this.r, this.l);
            this.h = true;
            if (hb1VarA.a(f, j210Var, f2, fjwVar, this) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        Function0 function0 = this.k;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.a;
    }
}
