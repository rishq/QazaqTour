package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nve extends lwx implements Function2 {
    public et8 h;
    public Object i;
    public byte j;
    public /* synthetic */ Object k;
    public final /* synthetic */ ijc l;
    public final /* synthetic */ b1u m;
    public final /* synthetic */ vie n;
    public final /* synthetic */ pau o;
    public final /* synthetic */ b1u p;
    public final /* synthetic */ int q;
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nve(int i, int i2, ijc ijcVar, vie vieVar, b1u b1uVar, b1u b1uVar2, pau pauVar, Continuation continuation) {
        super(2, continuation);
        this.l = ijcVar;
        this.m = b1uVar;
        this.n = vieVar;
        this.o = pauVar;
        this.p = b1uVar2;
        this.q = i;
        this.r = i2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        nve nveVar = new nve(this.q, this.r, this.l, this.n, this.m, this.p, this.o, continuation);
        nveVar.k = obj;
        return nveVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((nve) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006f, code lost:
    
        if (r1 == r2) goto L15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nve.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
