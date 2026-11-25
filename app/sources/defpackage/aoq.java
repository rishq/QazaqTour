package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class aoq extends lwx implements Function2 {
    public byte h;
    public final /* synthetic */ boq i;
    public final /* synthetic */ long j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aoq(boq boqVar, long j, long j2, Continuation continuation) {
        super(2, continuation);
        this.i = boqVar;
        this.j = j;
        this.k = j2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new aoq(this.i, this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((aoq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a5, code lost:
    
        if (r6.send(r9, r19) == r1) goto L25;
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
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r0.h
            long r3 = r0.k
            r5 = 2
            r6 = 1
            long r7 = r0.j
            boq r9 = r0.i
            r10 = 0
            if (r2 == 0) goto L26
            if (r2 == r6) goto L20
            if (r2 != r5) goto L1a
            defpackage.hzg.W(r20)
            goto La8
        L1a:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            return r10
        L20:
            defpackage.hzg.W(r20)
            r2 = r20
            goto L4b
        L26:
            defpackage.hzg.W(r20)
            xyb r2 = r9.k
            v30 r11 = new v30
            r11.<init>(r7)
            r30 r12 = new r30
            r12.<init>(r3)
            kotlin.Pair r13 = new kotlin.Pair
            r13.<init>(r11, r12)
            java.util.Map r11 = defpackage.rjk.b(r13)
            ucb r2 = r2.h(r11)
            r0.h = r6
            java.lang.Object r2 = defpackage.cn3.O(r2, r0)
            if (r2 != r1) goto L4b
            goto La7
        L4b:
            java.util.Map r2 = (java.util.Map) r2
            if (r2 == 0) goto L5f
            v30 r6 = new v30
            r6.<init>(r7)
            java.lang.Object r2 = r2.get(r6)
            xxe r2 = (defpackage.xxe) r2
            if (r2 == 0) goto L5f
            b40$c r2 = r2.b
            goto L60
        L5f:
            r2 = r10
        L60:
            vi r6 = r9.l
            hz0 r6 = r6.a
            ae0 r14 = defpackage.ae0.PoiPage
            ol0 r15 = defpackage.ol0.Trail
            ba4 r11 = new ba4
            r17 = 0
            r18 = 24
            long r12 = r0.j
            r16 = 0
            r11.<init>(r12, r14, r15, r16, r17, r18)
            r6.b(r11)
            sm3 r6 = r9.o
            snq r9 = new snq
            long r3 = b40.a.m23constructorimpl(r3)
            if (r2 == 0) goto L8c
            long r11 = r2.m35unboximpl()
            java.lang.Long r2 = new java.lang.Long
            r2.<init>(r11)
            goto L8d
        L8c:
            r2 = r10
        L8d:
            com.qazaqtour.model.MapIdentifier r11 = new com.qazaqtour.model.MapIdentifier
            java.lang.Long r12 = new java.lang.Long
            r12.<init>(r3)
            java.lang.Long r3 = new java.lang.Long
            r3.<init>(r7)
            r11.<init>(r12, r2, r3, r10)
            r9.<init>(r11)
            r0.h = r5
            java.lang.Object r0 = r6.send(r9, r0)
            if (r0 != r1) goto La8
        La7:
            return r1
        La8:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aoq.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
