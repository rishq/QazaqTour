package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gwn extends lwx implements Function2 {
    public byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Function0 j;
    public final /* synthetic */ Function0 k;
    public final /* synthetic */ Function2 l;
    public final /* synthetic */ Function0 m;
    public final /* synthetic */ Function0 n;
    public final /* synthetic */ h44 o;
    public final /* synthetic */ emn p;
    public final /* synthetic */ float q;
    public final /* synthetic */ float r;
    public final /* synthetic */ float s;
    public final /* synthetic */ float t;
    public final /* synthetic */ float u;
    public final /* synthetic */ float v;
    public final /* synthetic */ float w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gwn(float f, float f2, float f3, float f4, float f5, float f6, float f7, h44 h44Var, emn emnVar, Continuation continuation, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function2 function4) {
        super(2, continuation);
        this.j = function0;
        this.k = function1;
        this.l = function4;
        this.m = function2;
        this.n = function3;
        this.o = h44Var;
        this.p = emnVar;
        this.q = f;
        this.r = f2;
        this.s = f3;
        this.t = f4;
        this.u = f5;
        this.v = f6;
        this.w = f7;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        gwn gwnVar = new gwn(this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.o, this.p, continuation, this.j, this.k, this.m, this.n, this.l);
        gwnVar.i = obj;
        return gwnVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((gwn) create((tln) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0081  */
    /* JADX WARN: Code duplicated, block: B:37:0x0084  */
    /* JADX WARN: Code duplicated, block: B:39:0x009d  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:47:0x0171  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0173, code lost:
    
        if (r12 == r1) goto L49;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x00e2, please report this as an issue */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gwn.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
