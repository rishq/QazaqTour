package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ra00 extends lwx implements Function2 {
    public boolean h;
    public boolean i;
    public ta00 j;
    public ta00 k;
    public byte l;
    public final /* synthetic */ w07 m;
    public final /* synthetic */ t60 n;
    public final /* synthetic */ boolean o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra00(w07 w07Var, t60 t60Var, boolean z, Continuation continuation) {
        super(2, continuation);
        this.m = w07Var;
        this.n = t60Var;
        this.o = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new ra00(this.m, this.n, this.o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ra00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0095  */
    /* JADX WARN: Code duplicated, block: B:21:0x0098  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e8 A[PHI: r2 r16
  0x00e8: PHI (r2v15 java.lang.Object) = (r2v12 java.lang.Object), (r2v18 java.lang.Object) binds: [B:32:0x00e4, B:12:0x006b] A[DONT_GENERATE, DONT_INLINE]
  0x00e8: PHI (r16v1 char) = (r16v0 char), (r16v2 char) binds: [B:32:0x00e4, B:12:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:40:0x0103  */
    /* JADX WARN: Code duplicated, block: B:42:0x0106  */
    /* JADX WARN: Code duplicated, block: B:72:0x0163  */
    /* JADX WARN: Code duplicated, block: B:74:0x0167  */
    /* JADX WARN: Code duplicated, block: B:77:0x0180 A[PHI: r0 r1 r2 r3 r16
  0x0180: PHI (r0v16 o9w) = (r0v13 o9w), (r0v23 o9w) binds: [B:75:0x017d, B:9:0x0043] A[DONT_GENERATE, DONT_INLINE]
  0x0180: PHI (r1v3 boolean) = (r1v2 boolean), (r1v4 boolean) binds: [B:75:0x017d, B:9:0x0043] A[DONT_GENERATE, DONT_INLINE]
  0x0180: PHI (r2v41 ta00) = (r2v23 ta00), (r2v42 ta00) binds: [B:75:0x017d, B:9:0x0043] A[DONT_GENERATE, DONT_INLINE]
  0x0180: PHI (r3v5 java.lang.Object) = (r3v3 java.lang.Object), (r3v14 java.lang.Object) binds: [B:75:0x017d, B:9:0x0043] A[DONT_GENERATE, DONT_INLINE]
  0x0180: PHI (r16v8 char) = (r16v5 char), (r16v9 char) binds: [B:75:0x017d, B:9:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:79:0x0188  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d6  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0116, code lost:
    
        if (r2 == r8) goto L85;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ra00.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
