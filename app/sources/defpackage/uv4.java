package defpackage;

import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uv4 extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public Object i;
    public byte j;
    public final /* synthetic */ int k;
    public Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv4(w4t w4tVar, to5 to5Var, y4t y4tVar, int i, Continuation continuation) {
        super(2, continuation);
        this.m = w4tVar;
        this.n = to5Var;
        this.o = y4tVar;
        this.k = i;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.n;
        Object obj3 = this.m;
        switch (b) {
            case 0:
                return new uv4((bw4) obj3, continuation, (bw4) obj2, this.k);
            case 1:
                return new uv4((w4t) obj3, (to5) obj2, (y4t) this.o, this.k, continuation);
            default:
                Bitmap bitmap = (Bitmap) this.o;
                return new uv4((p1w) obj3, this.k, (Bitmap) obj2, bitmap, continuation);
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
        }
        return ((uv4) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:125:0x028d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0296  */
    /* JADX WARN: Code duplicated, block: B:129:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cc A[PHI: r1
  0x00cc: PHI (r1v17 java.lang.Object) = (r1v16 java.lang.Object), (r1v18 java.lang.Object) binds: [B:28:0x00a4, B:32:0x00b9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:67:0x0180  */
    /* JADX WARN: Code duplicated, block: B:70:0x0196  */
    /* JADX WARN: Code duplicated, block: B:72:0x0198 A[PHI: r3 r16
  0x0198: PHI (r3v25 java.lang.Object) = (r3v24 java.lang.Object), (r3v29 java.lang.Object) binds: [B:66:0x017e, B:71:0x0197] A[DONT_GENERATE, DONT_INLINE]
  0x0198: PHI (r16v3 boolean) = (r5v0 boolean), (r16v4 boolean) binds: [B:66:0x017e, B:71:0x0197] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x019c  */
    /* JADX WARN: Code duplicated, block: B:75:0x019f  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:86:0x01cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x01ce A[LOOP:0: B:87:0x01ce->B:134:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:89:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:90:0x01de  */
    /* JADX WARN: Code duplicated, block: B:92:0x01e1  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b6, code lost:
    
        if (kotlin.Unit.a == r13) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e5, code lost:
    
        if (kotlin.Unit.a == r13) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01c8, code lost:
    
        if (r0.H(defpackage.v3t.b, r18) == r12) goto L85;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 720
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uv4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv4(bw4 bw4Var, Continuation continuation, bw4 bw4Var2, int i) {
        super(2, continuation);
        this.m = bw4Var;
        this.n = bw4Var2;
        this.k = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv4(p1w p1wVar, int i, Bitmap bitmap, Bitmap bitmap2, Continuation continuation) {
        super(2, continuation);
        this.m = p1wVar;
        this.k = i;
        this.n = bitmap;
        this.o = bitmap2;
    }
}
