package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lye extends lwx implements Function2 {
    public dt8 h;
    public xkz i;
    public byte j;
    public /* synthetic */ Object k;
    public final /* synthetic */ d6j l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ m45 n;
    public final /* synthetic */ lvw o;
    public final /* synthetic */ yh00 p;
    public final /* synthetic */ g6j q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lye(d6j d6jVar, boolean z, m45 m45Var, lvw lvwVar, yh00 yh00Var, g6j g6jVar, Continuation continuation) {
        super(2, continuation);
        this.l = d6jVar;
        this.m = z;
        this.n = m45Var;
        this.o = lvwVar;
        this.p = yh00Var;
        this.q = g6jVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        lye lyeVar = new lye(this.l, this.m, this.n, this.o, this.p, this.q, continuation);
        lyeVar.k = obj;
        return lyeVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((lye) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00e5 A[DONT_INVERT, PHI: r0 r1 r3 r8
  0x00e5: PHI (r0v10 lvw) = (r0v8 lvw), (r0v8 lvw), (r0v8 lvw), (r0v8 lvw), (r0v11 lvw) binds: [B:33:0x00b7, B:34:0x00b9, B:39:0x00c4, B:41:0x00ca, B:45:0x00e3] A[DONT_GENERATE, DONT_INLINE]
  0x00e5: PHI (r1v11 xkz) = (r1v9 xkz), (r1v9 xkz), (r1v9 xkz), (r1v9 xkz), (r1v12 xkz) binds: [B:33:0x00b7, B:34:0x00b9, B:39:0x00c4, B:41:0x00ca, B:45:0x00e3] A[DONT_GENERATE, DONT_INLINE]
  0x00e5: PHI (r3v5 m45) = (r3v3 m45), (r3v3 m45), (r3v3 m45), (r3v3 m45), (r3v6 m45) binds: [B:33:0x00b7, B:34:0x00b9, B:39:0x00c4, B:41:0x00ca, B:45:0x00e3] A[DONT_GENERATE, DONT_INLINE]
  0x00e5: PHI (r8v6 dt8) = (r8v4 dt8), (r8v4 dt8), (r8v4 dt8), (r8v4 dt8), (r8v7 dt8) binds: [B:33:0x00b7, B:34:0x00b9, B:39:0x00c4, B:41:0x00ca, B:45:0x00e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f9 A[PHI: r0 r1 r3
  0x00f9: PHI (r0v12 lvw) = (r0v10 lvw), (r0v21 lvw) binds: [B:46:0x00e5, B:50:0x00f7] A[DONT_GENERATE, DONT_INLINE]
  0x00f9: PHI (r1v13 xkz) = (r1v11 xkz), (r1v16 xkz) binds: [B:46:0x00e5, B:50:0x00f7] A[DONT_GENERATE, DONT_INLINE]
  0x00f9: PHI (r3v7 m45) = (r3v5 m45), (r3v9 m45) binds: [B:46:0x00e5, B:50:0x00f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:73:0x013b  */
    /* JADX WARN: Code duplicated, block: B:75:0x013f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0143  */
    /* JADX WARN: Code duplicated, block: B:79:0x0146  */
    /* JADX WARN: Code duplicated, block: B:81:0x014c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0150  */
    /* JADX WARN: Code duplicated, block: B:85:0x015a  */
    /* JADX WARN: Code duplicated, block: B:92:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0091, code lost:
    
        if (r2 == r7) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e0, code lost:
    
        if (r2 == r7) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f4, code lost:
    
        if (r2 == r7) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0110, code lost:
    
        if (r0 == r7) goto L56;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lye.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
