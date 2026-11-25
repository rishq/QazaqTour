package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dtn extends lwx implements Function2 {
    public long h;
    public long i;
    public Object j;
    public xvn k;
    public byte l;
    public final /* synthetic */ htn m;
    public final /* synthetic */ long n;
    public final /* synthetic */ id0 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dtn(htn htnVar, long j, id0 id0Var, Continuation continuation) {
        super(2, continuation);
        this.m = htnVar;
        this.n = j;
        this.o = id0Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new dtn(this.m, this.n, this.o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((dtn) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0091  */
    /* JADX WARN: Code duplicated, block: B:29:0x009d A[PHI: r0 r9
  0x009d: PHI (r0v7 java.lang.Object) = (r0v6 java.lang.Object), (r0v16 java.lang.Object) binds: [B:27:0x009a, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]
  0x009d: PHI (r9v1 rhl) = (r9v0 rhl), (r9v3 rhl) binds: [B:27:0x009a, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ae, code lost:
    
        if (r9.emit(r0, r18) == r10) goto L31;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            r18 = this;
            r8 = r18
            htn r0 = r8.m
            m4w r9 = r0.B
            vo6 r10 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r8.l
            long r11 = r8.n
            r13 = 4
            r14 = 3
            r2 = 2
            r3 = 1
            r15 = 0
            if (r1 == 0) goto L50
            if (r1 == r3) goto L3a
            if (r1 == r2) goto L32
            if (r1 == r14) goto L26
            if (r1 != r13) goto L20
            defpackage.hzg.W(r19)
            goto Lb1
        L20:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            return r15
        L26:
            java.lang.Object r0 = r8.j
            r9 = r0
            rhl r9 = (defpackage.rhl) r9
            defpackage.hzg.W(r19)
            r0 = r19
            goto L9d
        L32:
            java.lang.Object r0 = r8.j
            ytn r0 = (defpackage.ytn) r0
            defpackage.hzg.W(r19)
            goto L91
        L3a:
            long r0 = r8.i
            long r3 = r8.h
            xvn r5 = r8.k
            java.lang.Object r6 = r8.j
            id0 r6 = (defpackage.id0) r6
            defpackage.hzg.W(r19)
            r7 = r6
            r16 = r3
            r3 = r19
            r4 = r5
            r5 = r16
            goto L7d
        L50:
            defpackage.hzg.W(r19)
            e6x r1 = r0.w
            java.lang.Object r1 = r1.getValue()
            boolean r4 = r1 instanceof defpackage.ytn
            if (r4 == 0) goto L60
            ytn r1 = (defpackage.ytn) r1
            goto L61
        L60:
            r1 = r15
        L61:
            if (r1 == 0) goto L91
            xvn r5 = r0.i
            long r0 = r1.a
            id0 r6 = r8.o
            r8.j = r6
            r8.k = r5
            r8.h = r11
            r8.i = r0
            r8.l = r3
            java.lang.Object r3 = defpackage.cn3.M(r9, r8)
            if (r3 != r10) goto L7a
            goto Lb0
        L7a:
            r4 = r5
            r7 = r6
            r5 = r11
        L7d:
            qsn r3 = (defpackage.qsn) r3
            long r13 = r3.b
            r8.j = r15
            r8.k = r15
            r8.l = r2
            r1 = r0
            r0 = r4
            r3 = r13
            java.lang.Object r0 = r0.c(r1, r3, r5, r7, r8)
            if (r0 != r10) goto L91
            goto Lb0
        L91:
            r8.j = r9
            r0 = 3
            r8.l = r0
            java.lang.Object r0 = defpackage.cn3.M(r9, r8)
            if (r0 != r10) goto L9d
            goto Lb0
        L9d:
            qsn r0 = (defpackage.qsn) r0
            r1 = 61
            qsn r0 = defpackage.qsn.a(r0, r11, r15, r1)
            r8.j = r15
            r1 = 4
            r8.l = r1
            java.lang.Object r0 = r9.emit(r0, r8)
            if (r0 != r10) goto Lb1
        Lb0:
            return r10
        Lb1:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dtn.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
