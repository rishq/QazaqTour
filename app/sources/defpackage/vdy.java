package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vdy extends act implements Function2 {
    public ssq h;
    public long i;
    public byte j;
    public /* synthetic */ Object k;
    public final /* synthetic */ wdy l;
    public final /* synthetic */ Function1 m;
    public final /* synthetic */ Function1 n;
    public final /* synthetic */ wsq o;
    public final /* synthetic */ wdy p;
    public final /* synthetic */ wdy q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vdy(wdy wdyVar, Function1 function1, Function1 function2, wsq wsqVar, wdy wdyVar2, wdy wdyVar3, Continuation continuation) {
        super(2, continuation);
        this.l = wdyVar;
        this.m = function1;
        this.n = function2;
        this.o = wsqVar;
        this.p = wdyVar2;
        this.q = wdyVar3;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        vdy vdyVar = new vdy(this.l, this.m, this.n, this.o, this.p, this.q, continuation);
        vdyVar.k = obj;
        return vdyVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((vdy) create((swx) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0084  */
    /* JADX WARN: Code duplicated, block: B:25:0x009b  */
    /* JADX WARN: Code duplicated, block: B:26:0x009d A[Catch: PointerEventTimeoutCancellationException -> 0x0047, PHI: r1 r7 r14
  0x009d: PHI (r1v21 ??) = (r1v27 ??), (r1v28 ??) binds: [B:24:0x0099, B:11:0x0043] A[DONT_GENERATE, DONT_INLINE]
  0x009d: PHI (r7v9 swx) = (r7v7 swx), (r7v11 swx) binds: [B:24:0x0099, B:11:0x0043] A[DONT_GENERATE, DONT_INLINE]
  0x009d: PHI (r14v36 java.lang.Object) = (r14v34 java.lang.Object), (r14v0 java.lang.Object) binds: [B:24:0x0099, B:11:0x0043] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {PointerEventTimeoutCancellationException -> 0x0047, blocks: (B:11:0x0043, B:26:0x009d, B:23:0x0089), top: B:69:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:49:0x010a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0138  */
    /* JADX WARN: Code duplicated, block: B:56:0x0161  */
    /* JADX WARN: Code duplicated, block: B:59:0x0166  */
    /* JADX WARN: Code duplicated, block: B:63:0x0183  */
    /* JADX WARN: Code duplicated, block: B:65:0x019d  */
    /* JADX WARN: Code duplicated, block: B:71:0x00a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x017a, code lost:
    
        if (defpackage.tq9.o(r4, r1, r14, r13) == r0) goto L61;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [ssq] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vdy.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
