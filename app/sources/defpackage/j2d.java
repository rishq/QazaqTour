package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j2d extends lwx implements Function2 {
    public byte h;
    public final /* synthetic */ s2d i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2d(s2d s2dVar, Continuation continuation) {
        super(2, continuation);
        this.i = s2dVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new j2d(this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((j2d) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x007e, code lost:
    
        if (r9 == r0) goto L23;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r9.h
            r2 = 0
            s2d r3 = r9.i
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L1d
            if (r1 == r5) goto L19
            if (r1 != r4) goto L13
            defpackage.hzg.W(r10)
            goto L81
        L13:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            return r2
        L19:
            defpackage.hzg.W(r10)
            goto L2f
        L1d:
            defpackage.hzg.W(r10)
            f3h r10 = r3.q
            com.alltrails.infra.plus.upsell.domain.UpsellTrigger$Behavioral r1 = com.alltrails.infra.plus.upsell.domain.UpsellTrigger.Behavioral.PostNavCachedOfflineMap
            r9.h = r5
            i3h r10 = (defpackage.i3h) r10
            java.lang.Object r10 = r10.a(r1, r9)
            if (r10 != r0) goto L2f
            goto L80
        L2f:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 != 0) goto L81
            r9.h = r4
            dgh[] r10 = defpackage.s2d.A
            zt9 r10 = r3.b
            ycd r10 = r10.u()
            p2d r1 = new p2d
            r1.<init>(r10, r5)
            ycd r10 = defpackage.j740.v(r1)
            skd r1 = r3.p
            ycd r1 = r1.a()
            ycd r1 = defpackage.j740.v(r1)
            x00 r6 = new x00
            r7 = 3
            r8 = 10
            r6.<init>(r7, r2, r8)
            m2d r7 = new m2d
            r7.<init>(r3, r5)
            ycd[] r3 = new defpackage.ycd[r4]
            r4 = 0
            r3[r4] = r10
            r3[r5] = r1
            va6 r10 = defpackage.va6.e
            ted r1 = new ted
            r4 = 4
            r1.<init>(r6, r2, r4)
            java.lang.Object r9 = defpackage.ln1.H(r7, r1, r9, r10, r3)
            if (r9 != r0) goto L77
            goto L79
        L77:
            kotlin.Unit r9 = kotlin.Unit.a
        L79:
            if (r9 != r0) goto L7c
            goto L7e
        L7c:
            kotlin.Unit r9 = kotlin.Unit.a
        L7e:
            if (r9 != r0) goto L81
        L80:
            return r0
        L81:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j2d.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
