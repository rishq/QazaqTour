package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e11 extends lwx implements a4e {
    public byte h;
    public /* synthetic */ z11 i;
    public /* synthetic */ hm8 j;
    public /* synthetic */ Object k;
    public final /* synthetic */ e21 l;
    public final /* synthetic */ float m;
    public final /* synthetic */ te1 n;
    public final /* synthetic */ bls o;
    public final /* synthetic */ ch8 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e11(e21 e21Var, float f, te1 te1Var, bls blsVar, ch8 ch8Var, Continuation continuation) {
        super(4, continuation);
        this.l = e21Var;
        this.m = f;
        this.n = te1Var;
        this.o = blsVar;
        this.p = ch8Var;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        bls blsVar = this.o;
        ch8 ch8Var = this.p;
        e11 e11Var = new e11(this.l, this.m, this.n, blsVar, ch8Var, (Continuation) obj4);
        e11Var.i = (z11) obj;
        e11Var.j = (hm8) obj2;
        e11Var.k = obj3;
        return e11Var.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x009a, code lost:
    
        if (defpackage.cn3.s(r1, r5, false, r3, r16) == r7) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ae, code lost:
    
        if (defpackage.j62.w(r16.l, r14, r0, r3, r10, r16.n, r16) == r7) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c4, code lost:
    
        if (defpackage.j62.w(r16.l, r15, r0, r3, r10, r16.n, r16) == r7) goto L42;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e11.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
