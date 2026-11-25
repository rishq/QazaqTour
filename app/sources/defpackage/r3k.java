package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r3k extends lwx implements Function2 {
    public Integer h;
    public lio i;
    public boolean j;
    public boolean k;
    public boolean l;
    public byte m;
    public final /* synthetic */ g4k n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3k(g4k g4kVar, Continuation continuation) {
        super(2, continuation);
        this.n = g4kVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new r3k(this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((r3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x008b A[PHI: r1
  0x008b: PHI (r1v2 java.lang.Integer) = (r1v1 java.lang.Integer), (r1v6 java.lang.Integer) binds: [B:14:0x0071, B:19:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x008f  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ac A[PHI: r1 r4 r5
  0x00ac: PHI (r1v8 java.lang.Integer) = (r1v4 java.lang.Integer), (r1v11 java.lang.Integer) binds: [B:26:0x00a8, B:11:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x00ac: PHI (r4v12 boolean) = (r4v6 boolean), (r4v14 boolean) binds: [B:26:0x00a8, B:11:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x00ac: PHI (r5v3 java.lang.Object) = (r5v2 java.lang.Object), (r5v8 java.lang.Object) binds: [B:26:0x00a8, B:11:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:39:0x0102  */
    /* JADX WARN: Code duplicated, block: B:43:0x011b A[LOOP:0: B:41:0x0115->B:43:0x011b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x0151  */
    /* JADX WARN: Code duplicated, block: B:51:0x01f6  */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x007d, code lost:
    
        if (r4 == r10) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01f8, code lost:
    
        if (r0 == r10) goto L53;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r3k.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
