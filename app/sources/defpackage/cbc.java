package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cbc extends lwx implements Function2 {
    public final /* synthetic */ byte h = 1;
    public byte i;
    public final /* synthetic */ float j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cbc(float f, gbv gbvVar, nml nmlVar, Continuation continuation) {
        super(2, continuation);
        this.j = f;
        this.k = gbvVar;
        this.l = nmlVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.l;
        Object obj3 = this.k;
        float f = this.j;
        switch (b) {
            case 0:
                return new cbc((iac) obj3, (hb1) obj2, f, continuation);
            default:
                return new cbc(f, (gbv) obj3, (nml) obj2, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((cbc) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
        if (r6.A0((defpackage.nml) r1, r14) == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008d, code lost:
    
        if (defpackage.hb1.b(r8, r9, r10, null, r14, 12) == r0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x009c, code lost:
    
        if (r8.f(r14, r14) == r0) goto L37;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            byte r0 = r14.h
            java.lang.Object r1 = r14.l
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r3 = 1
            r4 = 2
            float r5 = r14.j
            java.lang.Object r6 = r14.k
            r7 = 0
            switch(r0) {
                case 0: goto L54;
                default: goto L10;
            }
        L10:
            gbv r6 = (defpackage.gbv) r6
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r8 = r14.i
            r9 = 0
            if (r8 == 0) goto L29
            if (r8 == r3) goto L25
            if (r8 != r4) goto L21
            defpackage.hzg.W(r15)
            goto L51
        L21:
            defpackage.k530.f(r2)
            goto L53
        L25:
            defpackage.hzg.W(r15)
            goto L41
        L29:
            defpackage.hzg.W(r15)
            int r15 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r15 <= 0) goto L41
            r14.i = r3
            uhl r15 = r6.d
            nqw r15 = (defpackage.nqw) r15
            java.lang.Object r15 = r15.getValue()
            java.lang.Object r15 = r6.w0(r5, r15, r14)
            if (r15 != r0) goto L41
            goto L4f
        L41:
            int r15 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r15 != 0) goto L51
            nml r1 = (defpackage.nml) r1
            r14.i = r4
            java.lang.Object r14 = r6.A0(r1, r14)
            if (r14 != r0) goto L51
        L4f:
            r7 = r0
            goto L53
        L51:
            kotlin.Unit r7 = kotlin.Unit.a
        L53:
            return r7
        L54:
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r8 = r14.i
            if (r8 == 0) goto L6a
            if (r8 == r3) goto L66
            if (r8 != r4) goto L62
            defpackage.hzg.W(r15)
            goto La0
        L62:
            defpackage.k530.f(r2)
            goto La4
        L66:
            defpackage.hzg.W(r15)
            goto La2
        L6a:
            defpackage.hzg.W(r15)
            iac r6 = (defpackage.iac) r6
            boolean r15 = r6.c
            r8 = r1
            hb1 r8 = (defpackage.hb1) r8
            if (r15 == 0) goto L90
            java.lang.Float r9 = new java.lang.Float
            r9.<init>(r5)
            r15 = 0
            r1 = 6
            r2 = 750(0x2ee, float:1.051E-42)
            j210 r10 = defpackage.uq50.o0(r2, r15, r7, r1)
            r14.i = r3
            r11 = 0
            r13 = 12
            r12 = r14
            java.lang.Object r14 = defpackage.hb1.b(r8, r9, r10, r11, r12, r13)
            if (r14 != r0) goto La2
            goto L9e
        L90:
            r12 = r14
            java.lang.Float r14 = new java.lang.Float
            r14.<init>(r5)
            r12.i = r4
            java.lang.Object r14 = r8.f(r14, r12)
            if (r14 != r0) goto La0
        L9e:
            r7 = r0
            goto La4
        La0:
            kotlin.Unit r14 = kotlin.Unit.a
        La2:
            kotlin.Unit r7 = kotlin.Unit.a
        La4:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cbc.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cbc(iac iacVar, hb1 hb1Var, float f, Continuation continuation) {
        super(2, continuation);
        this.k = iacVar;
        this.l = hb1Var;
        this.j = f;
    }
}
