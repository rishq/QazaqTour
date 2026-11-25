package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class iwn extends lwx implements Function2 {
    public final /* synthetic */ to6 h;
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
    public iwn(to6 to6Var, emn emnVar, Function0 function0, Function0 function1, Function2 function2, Function0 function3, Function0 function4, h44 h44Var, float f, float f2, float f3, float f4, float f5, float f6, float f7, Continuation continuation) {
        super(2, continuation);
        this.h = to6Var;
        this.i = emnVar;
        this.j = function0;
        this.k = function1;
        this.l = function2;
        this.m = function3;
        this.n = function4;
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
        return new iwn(this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((iwn) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        ln1.f0(this.h, null, null, new hwn(this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.o, this.i, null, this.j, this.k, this.m, this.n, this.l), 3);
        return Unit.a;
    }
}
