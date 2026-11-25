package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lkj extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ blj i;
    public final /* synthetic */ m7h j;
    public final /* synthetic */ int k;
    public final /* synthetic */ int l;
    public final /* synthetic */ rkj m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lkj(blj bljVar, m7h m7hVar, int i, int i2, rkj rkjVar, Continuation continuation) {
        super(2, continuation);
        this.i = bljVar;
        this.j = m7hVar;
        this.k = i;
        this.l = i2;
        this.m = rkjVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new lkj(this.i, this.j, this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((lkj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    /* JADX WARN: Code duplicated, block: B:17:0x0039  */
    /* JADX WARN: Code duplicated, block: B:18:0x0044  */
    /* JADX WARN: Code duplicated, block: B:20:0x0057 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0060  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            boolean r1 = r5.h
            r2 = 1
            if (r1 == 0) goto L14
            if (r1 != r2) goto Ld
            defpackage.hzg.W(r6)
            goto L58
        Ld:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r5)
            r5 = 0
            return r5
        L14:
            defpackage.hzg.W(r6)
        L17:
            int[] r6 = defpackage.kkj.a
            blj r1 = r5.i
            int r1 = r1.ordinal()
            r6 = r6[r1]
            int r1 = r5.k
            if (r6 != r2) goto L30
            m7h r6 = r5.j
            boolean r6 = r6.isActive()
            if (r6 == 0) goto L2e
            goto L30
        L2e:
            int r1 = r5.l
        L30:
            r5.h = r2
            r6 = 2147483647(0x7fffffff, float:NaN)
            rkj r3 = r5.m
            if (r1 != r6) goto L44
            okj r6 = new okj
            r4 = 0
            r6.<init>(r3, r1, r4)
            java.lang.Object r6 = defpackage.e78.a0(r6, r5)
            goto L55
        L44:
            okj r6 = new okj
            r6.<init>(r3, r1, r2)
            kotlin.coroutines.CoroutineContext r1 = r5.getContext()
            lal r1 = defpackage.isg.F(r1)
            java.lang.Object r6 = r1.j(r6, r5)
        L55:
            if (r6 != r0) goto L58
            return r0
        L58:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 != 0) goto L17
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lkj.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
