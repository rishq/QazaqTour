package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class udd extends lwx implements y3e {
    public d3s h;
    public long i;
    public int j;
    public boolean k;
    public /* synthetic */ to6 l;
    public /* synthetic */ add m;
    public final /* synthetic */ long n;
    public final /* synthetic */ ycd o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public udd(long j, ycd ycdVar, Continuation continuation) {
        super(3, continuation);
        this.n = j;
        this.o = ycdVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        udd uddVar = new udd(this.n, this.o, (Continuation) obj3);
        uddVar.l = (to6) obj;
        uddVar.m = (add) obj2;
        return uddVar.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x008e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0097  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x008c -> B:20:0x008f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            to6 r1 = r0.l
            add r2 = r0.m
            vo6 r3 = defpackage.vo6.COROUTINE_SUSPENDED
            boolean r4 = r0.k
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L23
            if (r4 != r5) goto L1d
            int r1 = r0.j
            long r7 = r0.i
            d3s r4 = r0.h
            defpackage.hzg.W(r18)
            r9 = r18
            goto L8f
        L1d:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            return r6
        L23:
            defpackage.hzg.W(r18)
            vu9 r4 = defpackage.wu9.c
            r4.getClass()
            r7 = 0
            long r9 = r0.n
            int r4 = defpackage.wu9.c(r9, r7)
            if (r4 <= 0) goto L9a
            ycd r4 = r0.o
            r7 = 0
            ycd r12 = defpackage.p45.r(r4, r7)
            boolean r4 = r12 instanceof defpackage.gh4
            if (r4 == 0) goto L44
            r4 = r12
            gh4 r4 = (defpackage.gh4) r4
            goto L45
        L44:
            r4 = r6
        L45:
            if (r4 != 0) goto L52
            kh4 r11 = new kh4
            r15 = 0
            r16 = 14
            r13 = 0
            r14 = 0
            r11.<init>(r12, r13, r14, r15, r16)
            r4 = r11
        L52:
            d3s r1 = r4.j(r1)
            r4 = r1
            r1 = r7
            r7 = r9
        L59:
            wdv r9 = new wdv
            kotlin.coroutines.CoroutineContext r10 = r0.getContext()
            r9.<init>(r10)
            m930 r10 = r4.l()
            z1c r11 = new z1c
            r12 = 8
            r11.<init>(r2, r6, r12)
            r9.g(r10, r11)
            tdd r10 = new tdd
            r10.<init>(r7, r6)
            long r11 = defpackage.cn1.n0(r7)
            defpackage.bb20.l0(r9, r11, r10)
            r0.l = r6
            r0.m = r2
            r0.h = r4
            r0.i = r7
            r0.j = r1
            r0.k = r5
            java.lang.Object r9 = defpackage.wdv.d(r9, r0)
            if (r9 != r3) goto L8f
            return r3
        L8f:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L59
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        L9a:
            kotlinx.coroutines.TimeoutCancellationException r0 = new kotlinx.coroutines.TimeoutCancellationException
            java.lang.String r1 = "Timed out immediately"
            r0.<init>(r1, r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.udd.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
