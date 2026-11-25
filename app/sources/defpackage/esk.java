package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class esk extends lwx implements Function2 {
    public byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ ry7 j;
    public final /* synthetic */ String k;
    public final /* synthetic */ double l;
    public final /* synthetic */ double m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ boolean o;
    public final /* synthetic */ pg2 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public esk(double d, double d2, pg2 pg2Var, ry7 ry7Var, String str, Continuation continuation, boolean z, boolean z2) {
        super(2, continuation);
        this.j = ry7Var;
        this.k = str;
        this.l = d;
        this.m = d2;
        this.n = z;
        this.o = z2;
        this.p = pg2Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        boolean z = this.o;
        esk eskVar = new esk(this.l, this.m, this.p, this.j, this.k, continuation, this.n, z);
        eskVar.i = obj;
        return eskVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((esk) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x008f, code lost:
    
        if (r15.k(r1, r1, r16, r19) == r12) goto L20;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            r19 = this;
            r0 = r19
            ry7 r3 = r0.j
            java.lang.Object r1 = r3.d
            j6b r1 = (defpackage.j6b) r1
            java.lang.Object r2 = r0.i
            to6 r2 = (defpackage.to6) r2
            vo6 r12 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r4 = r0.h
            r13 = 0
            r14 = 3
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L2f
            if (r4 == r6) goto L2b
            if (r4 == r5) goto L27
            if (r4 != r14) goto L21
            defpackage.hzg.W(r20)
            goto L92
        L21:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            return r13
        L27:
            defpackage.hzg.W(r20)
            goto L4c
        L2b:
            defpackage.hzg.W(r20)
            goto L3f
        L2f:
            defpackage.hzg.W(r20)
            ggc r4 = defpackage.ggc.IdentityService
            r0.i = r2
            r0.h = r6
            java.lang.Object r4 = r1.c(r4, r0)
            if (r4 != r12) goto L3f
            goto L91
        L3f:
            ggc r4 = defpackage.ggc.IdentityServiceLogin
            r0.i = r2
            r0.h = r5
            java.lang.Object r1 = r1.c(r4, r0)
            if (r1 != r12) goto L4c
            goto L91
        L4c:
            java.lang.Object r1 = r3.d
            r15 = r1
            j6b r15 = (defpackage.j6b) r15
            ggc r1 = defpackage.ggc.IdentityService
            ggc r4 = defpackage.ggc.IdentityServiceLogin
            ggc[] r1 = new defpackage.ggc[]{r1, r4}
            r4 = r1
            bsk r1 = new bsk
            r5 = r4
            java.lang.String r4 = r0.k
            double r6 = r0.l
            double r8 = r0.m
            boolean r11 = r0.n
            boolean r10 = r0.o
            r16 = r5
            r5 = r6
            r7 = r8
            r9 = r11
            pg2 r11 = r0.p
            r17 = r16
            r1.<init>(r2, r3, r4, r5, r7, r9, r10, r11)
            bsk r16 = new bsk
            r18 = r11
            r11 = r9
            r8 = r7
            r6 = r5
            r5 = r18
            r18 = r1
            r1 = r16
            r1.<init>(r2, r3, r4, r5, r6, r8, r10, r11)
            r0.i = r13
            r0.h = r14
            r4 = r17
            r2 = r18
            java.lang.Object r0 = r15.k(r4, r2, r1, r0)
            if (r0 != r12) goto L92
        L91:
            return r12
        L92:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.esk.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
