package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wb1 extends lwx implements Function2 {
    public byte h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ rkj k;
    public final /* synthetic */ elj l;
    public final /* synthetic */ int m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ float o;
    public final /* synthetic */ dlj p;
    public final /* synthetic */ blj q;
    public final /* synthetic */ uhl r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb1(boolean z, boolean z2, rkj rkjVar, elj eljVar, int i, boolean z3, float f, dlj dljVar, blj bljVar, uhl uhlVar, Continuation continuation) {
        super(2, continuation);
        this.i = z;
        this.j = z2;
        this.k = rkjVar;
        this.l = eljVar;
        this.m = i;
        this.n = z3;
        this.o = f;
        this.p = dljVar;
        this.q = bljVar;
        this.r = uhlVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new wb1(this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((wb1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
    
        if (defpackage.al6.U(r1, r11.l, r11.m, r11.n, r11.o, r11.p, r7, r11.q, r11, ch.qos.logback.core.net.SyslogConstants.SYSLOG_PORT) == r0) goto L25;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r11.h
            uhl r2 = r11.r
            r3 = 2
            r4 = 1
            boolean r5 = r11.i
            if (r1 == 0) goto L1f
            if (r1 == r4) goto L1b
            if (r1 != r3) goto L14
            defpackage.hzg.W(r12)
            goto L69
        L14:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r11)
            r11 = 0
            return r11
        L1b:
            defpackage.hzg.W(r12)
            goto L3f
        L1f:
            defpackage.hzg.W(r12)
            if (r5 == 0) goto L3f
            java.lang.Object r12 = r2.getValue()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 != 0) goto L3f
            boolean r12 = r11.j
            if (r12 == 0) goto L3f
            r11.h = r4
            rkj r12 = r11.k
            java.lang.Object r12 = defpackage.jq6.a0(r12, r11)
            if (r12 != r0) goto L3f
            goto L68
        L3f:
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r5)
            r2.setValue(r12)
            if (r5 != 0) goto L4b
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        L4b:
            rkj r1 = r11.k
            float r7 = r1.f()
            r11.h = r3
            elj r2 = r11.l
            int r3 = r11.m
            boolean r4 = r11.n
            float r5 = r11.o
            dlj r6 = r11.p
            blj r8 = r11.q
            r10 = 514(0x202, float:7.2E-43)
            r9 = r11
            java.lang.Object r11 = defpackage.al6.U(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            if (r11 != r0) goto L69
        L68:
            return r0
        L69:
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wb1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
