package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q400 extends lwx implements Function2 {
    public int h;
    public byte i;
    public final /* synthetic */ n500 j;
    public final /* synthetic */ int k;
    public final /* synthetic */ String l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q400(n500 n500Var, int i, String str, Continuation continuation) {
        super(2, continuation);
        this.j = n500Var;
        this.k = i;
        this.l = str;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new q400(this.j, this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((q400) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0079  */
    /* JADX WARN: Code duplicated, block: B:32:0x0088  */
    /* JADX WARN: Code duplicated, block: B:35:0x008d  */
    /* JADX WARN: Code duplicated, block: B:37:0x008f A[DONT_INVERT, PHI: r8
  0x008f: PHI (r8v3 int) = (r8v2 int), (r8v4 int) binds: [B:28:0x0077, B:36:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x0091  */
    /* JADX WARN: Code duplicated, block: B:41:0x009c  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0046, code lost:
    
        if (r10 == r3) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0099, code lost:
    
        if (r0.E6(r9) == r3) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a8, code lost:
    
        if (r0.D6(r9.k, r9.l, r9) == r3) goto L43;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            n500 r0 = r9.j
            rvk r1 = r0.w
            g1s r2 = r0.T
            vo6 r3 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r4 = r9.i
            r5 = 4
            r6 = 3
            r7 = 2
            r8 = 1
            if (r4 == 0) goto L2f
            if (r4 == r8) goto L2b
            if (r4 == r7) goto L25
            if (r4 == r6) goto L20
            if (r4 != r5) goto L19
            goto L20
        L19:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            r9 = 0
            return r9
        L20:
            defpackage.hzg.W(r10)
            goto Lab
        L25:
            int r1 = r9.h
            defpackage.hzg.W(r10)
            goto L8e
        L2b:
            defpackage.hzg.W(r10)
            goto L49
        L2f:
            defpackage.hzg.W(r10)
            c6x r10 = r2.b
            java.lang.Object r10 = r10.getValue()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L6a
            r9.i = r8
            java.lang.Object r10 = r1.a(r9)
            if (r10 != r3) goto L49
            goto Laa
        L49:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L6a
            g1s r10 = r0.S
            c6x r10 = r10.b
            java.lang.Object r10 = r10.getValue()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L6a
            s0o r10 = r0.s
            boolean r10 = r10.isConnected()
            if (r10 == 0) goto L6a
            goto L6b
        L6a:
            r8 = 0
        L6b:
            c6x r10 = r2.b
            java.lang.Object r10 = r10.getValue()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L8f
            r9.h = r8
            r9.i = r7
            j6b r10 = r1.a
            cfy r1 = defpackage.cfy.h
            java.lang.Object r10 = r10.i(r1, r9)
            if (r10 != r3) goto L88
            goto L8a
        L88:
            kotlin.Unit r10 = kotlin.Unit.a
        L8a:
            if (r10 != r3) goto L8d
            goto Laa
        L8d:
            r1 = r8
        L8e:
            r8 = r1
        L8f:
            if (r8 == 0) goto L9c
            r9.h = r8
            r9.i = r6
            java.lang.Object r9 = r0.E6(r9)
            if (r9 != r3) goto Lab
            goto Laa
        L9c:
            r9.h = r8
            r9.i = r5
            int r10 = r9.k
            java.lang.String r1 = r9.l
            java.lang.Object r9 = r0.D6(r10, r1, r9)
            if (r9 != r3) goto Lab
        Laa:
            return r3
        Lab:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q400.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
