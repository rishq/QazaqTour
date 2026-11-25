package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class buv extends lwx implements Function2 {
    public opv h;
    public Iterator i;
    public s0k j;
    public boolean k;
    public /* synthetic */ Object l;
    public final /* synthetic */ List m;
    public final /* synthetic */ opv n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public buv(List list, opv opvVar, Continuation continuation) {
        super(2, continuation);
        this.m = list;
        this.n = opvVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        buv buvVar = new buv(this.m, this.n, continuation);
        buvVar.l = obj;
        return buvVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((buv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0035  */
    /* JADX WARN: Code duplicated, block: B:18:0x0063  */
    /* JADX WARN: Code duplicated, block: B:19:0x0064 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:6:0x0014, B:22:0x0069, B:16:0x003c, B:19:0x0064), top: B:30:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0068 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:15:0x0035
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.l
            to6 r0 = (defpackage.to6) r0
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            boolean r2 = r11.k
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L20
            if (r2 != r3) goto L1a
            s0k r2 = r11.j
            java.util.Iterator r5 = r11.i
            opv r6 = r11.h
            defpackage.hzg.W(r12)     // Catch: java.lang.Throwable -> L18
            goto L69
        L18:
            r12 = move-exception
            goto L6e
        L1a:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r11)
            return r4
        L20:
            defpackage.hzg.W(r12)
            java.util.List r12 = r11.m
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r12 = r12.iterator()
            opv r2 = r11.n
            r5 = r12
            r6 = r2
        L2f:
            boolean r12 = r5.hasNext()
            if (r12 == 0) goto L92
            java.lang.Object r12 = r5.next()
            r2 = r12
            s0k r2 = (defpackage.s0k) r2
            ect r12 = defpackage.gct.c     // Catch: java.lang.Throwable -> L18
            java.lang.Object r12 = r6.d     // Catch: java.lang.Throwable -> L18
            slw r12 = (defpackage.slw) r12     // Catch: java.lang.Throwable -> L18
            long r7 = r2.b     // Catch: java.lang.Throwable -> L18
            long r7 = b40.c.m30constructorimpl(r7)     // Catch: java.lang.Throwable -> L18
            r11.l = r0     // Catch: java.lang.Throwable -> L18
            r11.h = r6     // Catch: java.lang.Throwable -> L18
            r11.i = r5     // Catch: java.lang.Throwable -> L18
            r11.j = r2     // Catch: java.lang.Throwable -> L18
            r11.k = r3     // Catch: java.lang.Throwable -> L18
            cmw r12 = (defpackage.cmw) r12     // Catch: java.lang.Throwable -> L18
            io6 r9 = r12.b     // Catch: java.lang.Throwable -> L18
            tlw r10 = new tlw     // Catch: java.lang.Throwable -> L18
            r10.<init>(r7, r12, r4)     // Catch: java.lang.Throwable -> L18
            java.lang.Object r12 = defpackage.ln1.K0(r9, r10, r11)     // Catch: java.lang.Throwable -> L18
            vo6 r7 = defpackage.vo6.COROUTINE_SUSPENDED     // Catch: java.lang.Throwable -> L18
            if (r12 != r7) goto L64
            goto L66
        L64:
            kotlin.Unit r12 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L18
        L66:
            if (r12 != r1) goto L69
            return r1
        L69:
            kotlin.Unit r12 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L18
            ect r7 = defpackage.gct.c     // Catch: java.lang.Throwable -> L18
            goto L76
        L6e:
            ect r7 = defpackage.gct.c
            fct r7 = new fct
            r7.<init>(r12)
            r12 = r7
        L76:
            java.lang.Throwable r12 = defpackage.gct.b(r12)
            if (r12 == 0) goto L2f
            long r7 = r2.b
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to delete smart download for "
            r12.<init>(r2)
            r12.append(r7)
            java.lang.String r12 = r12.toString()
            java.lang.String r2 = "LogDownloadRetryLimitReached"
            defpackage.y.a(r2, r12)
            goto L2f
        L92:
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.buv.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
