package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ggw extends lwx implements Function2 {
    public byte h;
    public final /* synthetic */ int i;
    public final /* synthetic */ hgw j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ggw(int i, hgw hgwVar, Continuation continuation) {
        super(2, continuation);
        this.i = i;
        this.j = hgwVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new ggw(this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ggw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004b, code lost:
    
        if (r12 == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:
    
        if (r12 == r0) goto L20;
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1b
            if (r1 == r3) goto L17
            if (r1 != r2) goto L10
            defpackage.hzg.W(r12)
            goto L66
        L10:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r11)
            r11 = 0
            return r11
        L17:
            defpackage.hzg.W(r12)
            goto L4e
        L1b:
            defpackage.hzg.W(r12)
            r12 = -1
            int r1 = r11.i
            if (r1 == r12) goto L68
            hgw r12 = r11.j
            hb1 r4 = r12.a
            java.lang.Object r4 = r4.e()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            hb1 r5 = r12.a
            if (r4 != 0) goto L51
            float r1 = (float) r1
            java.lang.Float r6 = new java.lang.Float
            r6.<init>(r1)
            oih r7 = r12.c
            r11.h = r3
            r8 = 0
            r10 = 12
            r9 = r11
            java.lang.Object r12 = defpackage.hb1.b(r5, r6, r7, r8, r9, r10)
            if (r12 != r0) goto L4e
            goto L65
        L4e:
            qe1 r12 = (defpackage.qe1) r12
            goto L68
        L51:
            r9 = r11
            float r11 = (float) r1
            java.lang.Float r6 = new java.lang.Float
            r6.<init>(r11)
            j210 r7 = r12.b
            r9.h = r2
            r8 = 0
            r10 = 12
            java.lang.Object r12 = defpackage.hb1.b(r5, r6, r7, r8, r9, r10)
            if (r12 != r0) goto L66
        L65:
            return r0
        L66:
            qe1 r12 = (defpackage.qe1) r12
        L68:
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ggw.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
