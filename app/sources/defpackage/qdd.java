package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qdd extends lwx implements y3e {
    public d3s h;
    public els i;
    public dls j;
    public byte k;
    public /* synthetic */ to6 l;
    public /* synthetic */ add m;
    public final /* synthetic */ Function1 n;
    public final /* synthetic */ ycd o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qdd(Function1 function1, ycd ycdVar, Continuation continuation) {
        super(3, continuation);
        this.n = function1;
        this.o = ycdVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        qdd qddVar = new qdd(this.n, this.o, (Continuation) obj3);
        qddVar.l = (to6) obj;
        qddVar.m = (add) obj2;
        return qddVar.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0047  */
    /* JADX WARN: Code duplicated, block: B:16:0x004e  */
    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    /* JADX WARN: Code duplicated, block: B:21:0x0067  */
    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX WARN: Code duplicated, block: B:24:0x006d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0083 A[PHI: r0 r3 r7
  0x0083: PHI (r0v2 dls) = (r0v4 dls), (r0v7 dls), (r0v7 dls) binds: [B:28:0x0081, B:15:0x004c, B:21:0x0067] A[DONT_GENERATE, DONT_INLINE]
  0x0083: PHI (r3v3 els) = (r3v5 els), (r3v6 els), (r3v6 els) binds: [B:28:0x0081, B:15:0x004c, B:21:0x0067] A[DONT_GENERATE, DONT_INLINE]
  0x0083: PHI (r7v2 d3s) = (r7v4 d3s), (r7v5 d3s), (r7v5 d3s) binds: [B:28:0x0081, B:15:0x004c, B:21:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x0087  */
    /* JADX WARN: Code duplicated, block: B:34:0x009a  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c3  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007e, code lost:
    
        if (r1.emit(r14, r13) == r2) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c0, code lost:
    
        if (defpackage.wdv.d(r7, r13) == r2) goto L37;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00c0 -> B:7:0x0018). Please report as a decompilation issue!!! */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            to6 r0 = r13.l
            add r1 = r13.m
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r3 = r13.k
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L2a
            if (r3 == r5) goto L20
            if (r3 != r4) goto L1a
            els r0 = r13.i
            d3s r3 = r13.h
            defpackage.hzg.W(r14)
        L18:
            r7 = r3
            goto L40
        L1a:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r13)
            return r6
        L20:
            dls r0 = r13.j
            els r3 = r13.i
            d3s r7 = r13.h
            defpackage.hzg.W(r14)
            goto L81
        L2a:
            defpackage.hzg.W(r14)
            pdd r14 = new pdd
            ycd r3 = r13.o
            r7 = 0
            r14.<init>(r3, r6, r7)
            r3 = 3
            zbr r14 = defpackage.hzg.M(r0, r6, r7, r14, r3)
            els r0 = new els
            r0.<init>()
            r7 = r14
        L40:
            r3 = r0
            java.lang.Object r14 = r3.b
            pq8 r0 = defpackage.o41.e
            if (r14 == r0) goto Lc3
            dls r0 = new dls
            r0.<init>()
            if (r14 == 0) goto L83
            pq8 r8 = defpackage.o41.c
            if (r14 != r8) goto L53
            r14 = r6
        L53:
            kotlin.jvm.functions.Function1 r9 = r13.n
            java.lang.Object r14 = r9.invoke(r14)
            java.lang.Number r14 = (java.lang.Number) r14
            long r9 = r14.longValue()
            r0.b = r9
            r11 = 0
            int r14 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r14 < 0) goto L87
            if (r14 != 0) goto L83
            java.lang.Object r14 = r3.b
            if (r14 != r8) goto L6e
            r14 = r6
        L6e:
            r13.l = r6
            r13.m = r1
            r13.h = r7
            r13.i = r3
            r13.j = r0
            r13.k = r5
            java.lang.Object r14 = r1.emit(r14, r13)
            if (r14 != r2) goto L81
            goto Lc2
        L81:
            r3.b = r6
        L83:
            r14 = r0
            r0 = r3
            r3 = r7
            goto L8d
        L87:
            java.lang.String r13 = "Debounce timeout should not be negative"
            defpackage.k530.l(r13)
            return r6
        L8d:
            wdv r7 = new wdv
            kotlin.coroutines.CoroutineContext r8 = r13.getContext()
            r7.<init>(r8)
            java.lang.Object r8 = r0.b
            if (r8 == 0) goto La4
            long r8 = r14.b
            mdd r14 = new mdd
            r14.<init>(r1, r0, r6)
            defpackage.bb20.l0(r7, r8, r14)
        La4:
            m930 r14 = r3.l()
            p23 r8 = new p23
            r8.<init>(r1, r0, r6)
            r7.g(r14, r8)
            r13.l = r6
            r13.m = r1
            r13.h = r3
            r13.i = r0
            r13.j = r6
            r13.k = r4
            java.lang.Object r14 = defpackage.wdv.d(r7, r13)
            if (r14 != r2) goto L18
        Lc2:
            return r2
        Lc3:
            kotlin.Unit r13 = kotlin.Unit.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qdd.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
