package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hwn extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ emn i;
    public final /* synthetic */ Function0 j;
    public final /* synthetic */ Function0 k;
    public final /* synthetic */ Function2 l;
    public final /* synthetic */ Function0 m;
    public final /* synthetic */ Function0 n;
    public final /* synthetic */ h44 o;
    public final /* synthetic */ float p;
    public final /* synthetic */ float q;
    public final /* synthetic */ float r;
    public final /* synthetic */ float s;
    public final /* synthetic */ float t;
    public final /* synthetic */ float u;
    public final /* synthetic */ float v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hwn(float f, float f2, float f3, float f4, float f5, float f6, float f7, h44 h44Var, emn emnVar, Continuation continuation, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function2 function4) {
        super(2, continuation);
        this.i = emnVar;
        this.j = function0;
        this.k = function1;
        this.l = function4;
        this.m = function2;
        this.n = function3;
        this.o = h44Var;
        this.p = f;
        this.q = f2;
        this.r = f3;
        this.s = f4;
        this.t = f5;
        this.u = f6;
        this.v = f7;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new hwn(this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.o, this.i, continuation, this.j, this.k, this.m, this.n, this.l);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((hwn) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            emn emnVar = this.i;
            e1s e1sVar = emnVar.G;
            gwn gwnVar = new gwn(this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.o, emnVar, null, this.j, this.k, this.m, this.n, this.l);
            e1sVar.getClass();
            this.h = true;
            if (uq50.r(e1sVar, gwnVar, this) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        k530.f("SharedFlow never completes, this call should never return.");
        return 0;
    }
}
