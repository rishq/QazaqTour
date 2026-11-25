package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h5v extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public byte i;
    public final /* synthetic */ float j;
    public Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5v(hb1 hb1Var, hqw hqwVar, tfg tfgVar, fqw fqwVar, float f, Continuation continuation) {
        super(2, continuation);
        this.k = hb1Var;
        this.l = hqwVar;
        this.m = tfgVar;
        this.n = fqwVar;
        this.j = f;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.n;
        Object obj3 = this.m;
        Object obj4 = this.l;
        switch (b) {
            case 0:
                return new h5v((hb1) this.k, (hqw) obj4, (tfg) obj3, (fqw) obj2, this.j, continuation);
            default:
                return new h5v((hpw) obj4, this.j, (Function1) obj3, (xyu) obj2, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((h5v) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0104 A[PHI: r2 r3 r4 r13
  0x0104: PHI (r2v7 int) = (r2v9 int), (r2v0 int) binds: [B:36:0x0101, B:33:0x00f2] A[DONT_GENERATE, DONT_INLINE]
  0x0104: PHI (r3v2 byte) = (r3v4 byte), (r3v0 byte) binds: [B:36:0x0101, B:33:0x00f2] A[DONT_GENERATE, DONT_INLINE]
  0x0104: PHI (r4v2 h5v) = (r4v3 h5v), (r4v0 h5v) binds: [B:36:0x0101, B:33:0x00f2] A[DONT_GENERATE, DONT_INLINE]
  0x0104: PHI (r13v2 byte) = (r13v4 byte), (r13v0 byte) binds: [B:36:0x0101, B:33:0x00f2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x012f A[PHI: r4 r12 r13 r16
  0x012f: PHI (r4v1 h5v) = (r4v2 h5v), (r4v0 h5v) binds: [B:39:0x012c, B:32:0x00ea] A[DONT_GENERATE, DONT_INLINE]
  0x012f: PHI (r12v2 int) = (r12v4 int), (r12v6 int) binds: [B:39:0x012c, B:32:0x00ea] A[DONT_GENERATE, DONT_INLINE]
  0x012f: PHI (r13v1 byte) = (r13v3 byte), (r13v7 byte) binds: [B:39:0x012c, B:32:0x00ea] A[DONT_GENERATE, DONT_INLINE]
  0x012f: PHI (r16v0 byte) = (r16v2 byte), (r16v4 byte) binds: [B:39:0x012c, B:32:0x00ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0160, code lost:
    
        if (defpackage.hb1.b(r0, r1, r2, r3, r4, 4) == r15) goto L43;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [epw] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0160 -> B:45:0x0164). Please report as a decompilation issue!!! */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h5v.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5v(hpw hpwVar, float f, Function1 function1, xyu xyuVar, Continuation continuation) {
        super(2, continuation);
        this.l = hpwVar;
        this.j = f;
        this.m = function1;
        this.n = xyuVar;
    }
}
