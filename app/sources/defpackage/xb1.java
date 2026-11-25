package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xb1 extends lwx implements Function2 {
    public final /* synthetic */ byte h = 1;
    public byte i;
    public long j;
    public Object k;
    public Object l;
    public Object m;
    public /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb1(k4t k4tVar, vie vieVar, List list, Long l, Continuation continuation) {
        super(2, continuation);
        this.m = k4tVar;
        this.n = vieVar;
        this.l = list;
        this.o = l;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.o;
        switch (b) {
            case 0:
                return new xb1((cuq) this.m, (Function1) this.n, (uhl) obj2, continuation);
            case 1:
                return new xb1((bw4) this.n, continuation, (bw4) obj2, this.j);
            case 2:
                xb1 xb1Var = new xb1((dse) obj2, continuation);
                xb1Var.n = obj;
                return xb1Var;
            default:
                return new xb1((k4t) this.m, (vie) this.n, (List) this.l, (Long) obj2, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((xb1) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0345 A[PHI: r0 r3 r5 r7
  0x0345: PHI (r0v46 java.lang.Object) = (r0v42 java.lang.Object), (r0v52 java.lang.Object) binds: [B:98:0x0342, B:70:0x021a] A[DONT_GENERATE, DONT_INLINE]
  0x0345: PHI (r3v11 dse) = (r3v7 dse), (r3v13 dse) binds: [B:98:0x0342, B:70:0x021a] A[DONT_GENERATE, DONT_INLINE]
  0x0345: PHI (r5v34 long) = (r5v32 long), (r5v37 long) binds: [B:98:0x0342, B:70:0x021a] A[DONT_GENERATE, DONT_INLINE]
  0x0345: PHI (r7v10 ggz) = (r7v8 ggz), (r7v11 ggz) binds: [B:98:0x0342, B:70:0x021a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:104:0x036d  */
    /* JADX WARN: Code duplicated, block: B:137:0x0425  */
    /* JADX WARN: Code duplicated, block: B:21:0x0075  */
    /* JADX WARN: Code duplicated, block: B:22:0x009d  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b6 A[LOOP:1: B:23:0x00b0->B:25:0x00b6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:32:0x0104  */
    /* JADX WARN: Code duplicated, block: B:38:0x0125 A[PHI: r0
  0x0125: PHI (r0v82 java.lang.Object) = (r0v75 java.lang.Object), (r0v81 java.lang.Object), (r0v85 java.lang.Object) binds: [B:60:0x01cd, B:36:0x0120, B:9:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x0128 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x012a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0147 A[Catch: all -> 0x018d, LOOP:0: B:42:0x0141->B:44:0x0147, LOOP_END, TryCatch #0 {all -> 0x018d, blocks: (B:41:0x0130, B:42:0x0141, B:44:0x0147, B:47:0x018f), top: B:174:0x0130 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:58:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:61:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:82:0x02a7 A[PHI: r5 r6
  0x02a7: PHI (r5v24 d7s) = (r5v22 d7s), (r5v29 d7s) binds: [B:80:0x02a3, B:74:0x025f] A[DONT_GENERATE, DONT_INLINE]
  0x02a7: PHI (r6v3 java.lang.Object) = (r6v2 java.lang.Object), (r6v5 java.lang.Object) binds: [B:80:0x02a3, B:74:0x025f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:84:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:87:0x02d1 A[PHI: r0 r6 r7 r10
  0x02d1: PHI (r0v22 java.lang.Object) = (r0v21 java.lang.Object), (r0v34 java.lang.Object) binds: [B:85:0x02cd, B:73:0x024b] A[DONT_GENERATE, DONT_INLINE]
  0x02d1: PHI (r6v6 ggz) = (r6v4 ggz), (r6v7 ggz) binds: [B:85:0x02cd, B:73:0x024b] A[DONT_GENERATE, DONT_INLINE]
  0x02d1: PHI (r7v4 dse) = (r7v3 dse), (r7v7 dse) binds: [B:85:0x02cd, B:73:0x024b] A[DONT_GENERATE, DONT_INLINE]
  0x02d1: PHI (r10v11 long) = (r10v10 long), (r10v12 long) binds: [B:85:0x02cd, B:73:0x024b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:89:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:93:0x0305  */
    /* JADX WARN: Code duplicated, block: B:96:0x0321  */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0364, code lost:
    
        if (r0 == r2) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0380, code lost:
    
        if (r0 == r2) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0069, code lost:
    
        if (r5 == r10) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0554, code lost:
    
        if (defpackage.hb1.b(r19, r5, r1, r18, r34, 4) == r8) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0120, code lost:
    
        if (r0 == r10) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x02fa, code lost:
    
        if (r0 == r2) goto L106;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r5v2 */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xb1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb1(dse dseVar, Continuation continuation) {
        super(2, continuation);
        this.o = dseVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb1(cuq cuqVar, Function1 function1, uhl uhlVar, Continuation continuation) {
        super(2, continuation);
        this.m = cuqVar;
        this.n = function1;
        this.o = uhlVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb1(bw4 bw4Var, Continuation continuation, bw4 bw4Var2, long j) {
        super(2, continuation);
        this.n = bw4Var;
        this.o = bw4Var2;
        this.j = j;
    }
}
