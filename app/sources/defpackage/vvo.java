package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vvo extends lwx implements Function2 {
    public add h;
    public byte i;
    public /* synthetic */ Object j;
    public final /* synthetic */ gwo k;
    public final /* synthetic */ vuo l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vvo(gwo gwoVar, vuo vuoVar, Continuation continuation) {
        super(2, continuation);
        this.k = gwoVar;
        this.l = vuoVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        vvo vvoVar = new vvo(this.k, this.l, continuation);
        vvoVar.j = obj;
        return vvoVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((vvo) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x009c, code lost:
    
        if (defpackage.uq50.B(r0, (defpackage.ycd) r15, r14) == r1) goto L15;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = r14.j
            add r0 = (defpackage.add) r0
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r14.i
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L22
            if (r2 == r4) goto L1c
            if (r2 != r3) goto L16
            defpackage.hzg.W(r15)
            goto L9f
        L16:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r14)
            return r5
        L1c:
            add r0 = r14.h
            defpackage.hzg.W(r15)
            goto L90
        L22:
            defpackage.hzg.W(r15)
            gwo r15 = r14.k
            zoe r15 = r15.a
            com.alltrails.shared.premium.upsell.ui.embedded.MembershipBenefitsCardUpsell$Type r2 = new com.alltrails.shared.premium.upsell.ui.embedded.MembershipBenefitsCardUpsell$Type
            ivk r6 = new ivk
            vuo r7 = r14.l
            nnx r8 = r7.a
            uuo r9 = r7.b
            hvk r10 = new hvk
            java.lang.String r11 = r9.a
            java.lang.String r12 = r9.b
            java.lang.String r9 = r9.c
            r10.<init>(r11, r12, r9)
            uuo r9 = r7.c
            hvk r11 = new hvk
            java.lang.String r12 = r9.a
            java.lang.String r13 = r9.b
            java.lang.String r9 = r9.c
            r11.<init>(r12, r13, r9)
            uuo r7 = r7.d
            hvk r9 = new hvk
            java.lang.String r12 = r7.a
            java.lang.String r13 = r7.b
            java.lang.String r7 = r7.c
            r9.<init>(r12, r13, r7)
            r6.<init>(r8, r10, r11, r9)
            r2.<init>(r6)
            r14.j = r5
            r14.h = r0
            r14.i = r4
            r15.getClass()
            r15.getClass()
            ovk r15 = r15.d
            r15.getClass()
            dte r4 = r15.a
            oh4 r4 = r4.a()
            qm r6 = new qm
            r7 = 12
            ivk r2 = r2.a
            r6.<init>(r4, r15, r2, r7)
            ycd r4 = defpackage.j740.v(r6)
            n0j r6 = new n0j
            r7 = 21
            r6.<init>(r15, r2, r5, r7)
            oh4 r15 = defpackage.ued.a(r4, r6)
            if (r15 != r1) goto L90
            goto L9e
        L90:
            ycd r15 = (defpackage.ycd) r15
            r14.j = r5
            r14.h = r5
            r14.i = r3
            java.lang.Object r14 = defpackage.uq50.B(r0, r15, r14)
            if (r14 != r1) goto L9f
        L9e:
            return r1
        L9f:
            kotlin.Unit r14 = kotlin.Unit.a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vvo.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
