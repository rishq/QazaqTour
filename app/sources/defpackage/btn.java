package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class btn extends lwx implements Function2 {
    public long h;
    public long i;
    public byte j;
    public final /* synthetic */ long k;
    public final /* synthetic */ long l;
    public final /* synthetic */ htn m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public btn(long j, long j2, htn htnVar, Continuation continuation) {
        super(2, continuation);
        this.k = j;
        this.l = j2;
        this.m = htnVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new btn(this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((btn) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x009d, code lost:
    
        if (r3.send(r5, r20) == r1) goto L25;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r0.j
            htn r3 = r0.m
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L26
            if (r2 == r5) goto L1c
            if (r2 != r4) goto L16
            defpackage.hzg.W(r21)
            goto La0
        L16:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            return r6
        L1c:
            long r7 = r0.i
            long r9 = r0.h
            defpackage.hzg.W(r21)
            r2 = r21
            goto L54
        L26:
            defpackage.hzg.W(r21)
            xyb r2 = r3.f
            v30 r7 = new v30
            long r9 = r0.k
            r7.<init>(r9)
            r30 r8 = new r30
            long r11 = r0.l
            r8.<init>(r11)
            kotlin.Pair r13 = new kotlin.Pair
            r13.<init>(r7, r8)
            java.util.Map r7 = defpackage.rjk.b(r13)
            ucb r2 = r2.h(r7)
            r0.h = r9
            r0.i = r11
            r0.j = r5
            java.lang.Object r2 = defpackage.cn3.O(r2, r0)
            if (r2 != r1) goto L53
            goto L9f
        L53:
            r7 = r11
        L54:
            java.util.Map r2 = (java.util.Map) r2
            if (r2 == 0) goto L68
            v30 r5 = new v30
            r5.<init>(r9)
            java.lang.Object r2 = r2.get(r5)
            xxe r2 = (defpackage.xxe) r2
            if (r2 == 0) goto L68
            b40$c r2 = r2.b
            goto L69
        L68:
            r2 = r6
        L69:
            sm3 r3 = r3.y
            sqn r5 = new sqn
            if (r2 == 0) goto L78
            long r11 = r2.m35unboximpl()
            java.lang.Long r6 = new java.lang.Long
            r6.<init>(r11)
        L78:
            r15 = r6
            com.alltrails.model.MapIdentifier r13 = new com.alltrails.model.MapIdentifier
            java.lang.Long r14 = new java.lang.Long
            r14.<init>(r7)
            java.lang.Long r2 = new java.lang.Long
            r2.<init>(r9)
            r18 = 8
            r19 = 0
            r17 = 0
            r16 = r2
            r13.<init>(r14, r15, r16, r17, r18, r19)
            r5.<init>(r13)
            r0.h = r9
            r0.i = r7
            r0.j = r4
            java.lang.Object r0 = r3.send(r5, r0)
            if (r0 != r1) goto La0
        L9f:
            return r1
        La0:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.btn.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
