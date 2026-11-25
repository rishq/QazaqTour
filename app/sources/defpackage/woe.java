package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class woe extends lwx implements Function2 {
    public akk h;
    public byte i;
    public final /* synthetic */ xoe j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public woe(xoe xoeVar, long j, Continuation continuation) {
        super(2, continuation);
        this.j = xoeVar;
        this.k = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new woe(this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((woe) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:30:0x007b  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008a, code lost:
    
        if ((r12 instanceof defpackage.yjk) != false) goto L34;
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
            byte r1 = r11.i
            xoe r2 = r11.j
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L1f
            if (r1 == r4) goto L1b
            if (r1 != r3) goto L15
            akk r11 = r11.h
            defpackage.hzg.W(r12)
            goto L62
        L15:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r11)
            return r5
        L1b:
            defpackage.hzg.W(r12)
            goto L2f
        L1f:
            defpackage.hzg.W(r12)
            zfk r12 = r2.a
            r11.i = r4
            long r6 = r11.k
            java.lang.Object r12 = r12.c(r6, r11)
            if (r12 != r0) goto L2f
            goto L5e
        L2f:
            akk r12 = (defpackage.akk) r12
            if (r12 == 0) goto L8d
            boolean r1 = r12 instanceof defpackage.zjk
            if (r1 == 0) goto L88
            r1 = r12
            zjk r1 = (defpackage.zjk) r1
            b40 r1 = r1.a
            wq10 r4 = r1.getUser()
            if (r4 != 0) goto L8c
            long r6 = r1.getLocalId()
            r8 = 0
            int r4 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r4 <= 0) goto L8c
            ya30 r2 = r2.b
            long r6 = r1.getLocalId()
            r11.h = r12
            r11.i = r3
            qty r2 = (defpackage.qty) r2
            java.lang.Object r11 = r2.e(r6, r11)
            if (r11 != r0) goto L5f
        L5e:
            return r0
        L5f:
            r10 = r12
            r12 = r11
            r11 = r10
        L62:
            java.util.Collection r12 = (java.util.Collection) r12
            boolean r12 = r12.isEmpty()
            zjk r11 = (defpackage.zjk) r11
            b40 r11 = r11.a
            long r0 = r11.getLocalId()
            java.lang.Long r11 = new java.lang.Long
            r11.<init>(r0)
            if (r12 != 0) goto L78
            goto L79
        L78:
            r11 = r5
        L79:
            if (r11 == 0) goto L8c
            long r11 = r11.longValue()
            long r11 = b40.c.m30constructorimpl(r11)
            b40$c r11 = b40.c.m29boximpl(r11)
            return r11
        L88:
            boolean r11 = r12 instanceof defpackage.yjk
            if (r11 == 0) goto L8d
        L8c:
            return r5
        L8d:
            defpackage.k530.a()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.woe.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
