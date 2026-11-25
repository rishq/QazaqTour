package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rl8 extends lwx implements Function2 {
    public byte h;
    public final /* synthetic */ hb1 i;
    public final /* synthetic */ float j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ sl8 l;
    public final /* synthetic */ fvg m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rl8(hb1 hb1Var, float f, boolean z, sl8 sl8Var, fvg fvgVar, Continuation continuation) {
        super(2, continuation);
        this.i = hb1Var;
        this.j = f;
        this.k = z;
        this.l = sl8Var;
        this.m = fvgVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new rl8(this.i, this.j, this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((rl8) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00a7  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0041, code lost:
    
        if (r13.f(r1, r12) == r0) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00e0, code lost:
    
        if (r12 == r0) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00e2, code lost:
    
        return r0;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl8.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
