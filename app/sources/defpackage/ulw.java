package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ulw extends lwx implements Function2 {
    public cmw h;
    public long i;
    public byte j;
    public final /* synthetic */ cmw k;
    public final /* synthetic */ long l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ulw(long j, cmw cmwVar, Continuation continuation) {
        super(2, continuation);
        this.k = cmwVar;
        this.l = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new ulw(this.l, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ulw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0085  */
    /* JADX WARN: Code duplicated, block: B:25:0x0098  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0095, code lost:
    
        if (r2.a(r4, null, r17) == r1) goto L24;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r0.j
            r3 = 3
            r4 = 2
            r5 = 1
            long r6 = r0.l
            cmw r8 = r0.k
            r9 = 0
            if (r2 == 0) goto L31
            if (r2 == r5) goto L2b
            if (r2 == r4) goto L21
            if (r2 != r3) goto L1b
            defpackage.hzg.W(r18)
            goto Lbd
        L1b:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            return r9
        L21:
            long r6 = r0.i
            cmw r8 = r0.h
            defpackage.hzg.W(r18)
            r2 = r18
            goto L81
        L2b:
            defpackage.hzg.W(r18)
            r2 = r18
            goto L5f
        L31:
            defpackage.hzg.W(r18)
            lc8 r2 = r8.a
            bvt r2 = r2.a
            jc8 r10 = new jc8
            r11 = 0
            r10.<init>(r6, r11)
            java.lang.Object r2 = defpackage.khg.x0(r2, r11, r5, r10)
            java.lang.Number r2 = (java.lang.Number) r2
            r2.intValue()
            ti00 r2 = r8.d
            yh00 r10 = new yh00
            di00 r15 = defpackage.di00.c
            r16 = 14
            long r11 = r0.l
            r13 = 0
            r14 = 0
            r10.<init>(r11, r13, r14, r15, r16)
            r0.j = r5
            java.lang.Object r2 = r2.b(r10, r0)
            if (r2 != r1) goto L5f
            goto L97
        L5f:
            xkz r2 = (defpackage.xkz) r2
            t60 r2 = defpackage.aij.O(r2)
            if (r2 == 0) goto Lab
            xoe r5 = r8.f
            y60 r2 = r2.f
            long r10 = r2.d
            r0.h = r8
            r0.i = r6
            r0.j = r4
            io6 r2 = r5.c
            woe r4 = new woe
            r4.<init>(r5, r10, r9)
            java.lang.Object r2 = defpackage.ln1.K0(r2, r4, r0)
            if (r2 != r1) goto L81
            goto L97
        L81:
            b40$c r2 = (b40.c) r2
            if (r2 == 0) goto L98
            long r4 = r2.m35unboximpl()
            hv8 r2 = r8.e
            r0.h = r8
            r0.i = r6
            r0.j = r3
            java.lang.Object r0 = r2.a(r4, r9, r0)
            if (r0 != r1) goto Lbd
        L97:
            return r1
        L98:
            tfj r2 = r8.c
            java.lang.String r0 = "Error getting downloaded map local id from trail "
            java.lang.String r4 = defpackage.d6e.i(r6, r0)
            r7 = 0
            r8 = 28
            java.lang.String r3 = "SmartDownloadRepositoryImpl"
            r5 = 0
            r6 = 0
            defpackage.tfj.k(r2, r3, r4, r5, r6, r7, r8)
            goto Lbd
        Lab:
            tfj r9 = r8.c
            java.lang.String r0 = "Error getting trail from trail "
            java.lang.String r11 = defpackage.d6e.i(r6, r0)
            r14 = 0
            r15 = 28
            java.lang.String r10 = "SmartDownloadRepositoryImpl"
            r12 = 0
            r13 = 0
            defpackage.tfj.k(r9, r10, r11, r12, r13, r14, r15)
        Lbd:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ulw.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
