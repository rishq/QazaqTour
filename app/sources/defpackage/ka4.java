package defpackage;

import android.net.Uri;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ka4 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public byte j;
    public Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka4(ekb ekbVar, laz lazVar, boolean z, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 4;
        this.k = ekbVar;
        this.l = lazVar;
        this.i = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                return new ka4(this.i, (hb1) this.k, (Function0) obj2, continuation, (byte) 0);
            case 1:
                return new ka4((fy5) this.k, (Uri) obj2, continuation);
            case 2:
                return new ka4(this.i, obj2, continuation, (byte) 2);
            case 3:
                ka4 ka4Var = new ka4(this.i, obj2, continuation, (byte) 3);
                ka4Var.k = obj;
                return ka4Var;
            case 4:
                return new ka4((ekb) this.k, (laz) obj2, this.i, continuation);
            case 5:
                return new ka4(this.i, (g4k) this.k, (h7c) obj2, continuation, (byte) 5);
            case 6:
                return new ka4((jnn) this.k, this.j, (String) obj2, continuation);
            default:
                return new ka4(this.i, (hb1) this.k, (hb1) obj2, continuation, (byte) 7);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((ka4) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((ka4) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((ka4) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((ka4) create((t1r) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((ka4) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((ka4) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((ka4) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((ka4) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:141:0x0272  */
    /* JADX WARN: Code duplicated, block: B:179:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:186:0x0322  */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0217, code lost:
    
        if (r2.e(r3, r1, r20) == r0) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0066, code lost:
    
        if (defpackage.hb1.b((defpackage.hb1) r10, r1, r2, null, r20, 12) == r7) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x03b3, code lost:
    
        if (defpackage.hb1.b(r0, r1, r2, null, r20, 12) == r12) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c7, code lost:
    
        if (r1 == r0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d9, code lost:
    
        if (r1 == r0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x012f, code lost:
    
        if (r0.B6(r10, r1, r20) == r3) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0145, code lost:
    
        if (r1 == r3) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01b3, code lost:
    
        if (r10.a(r0, r20) == r3) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01c7, code lost:
    
        if (r1.emit(r2, r20) == r3) goto L93;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [zz5] */
    /* JADX WARN: Type inference failed for: r8v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 978
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ka4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka4(fy5 fy5Var, Uri uri, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 1;
        this.k = fy5Var;
        this.l = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ka4(jnn jnnVar, int i, String str, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 6;
        this.k = jnnVar;
        this.j = i;
        this.l = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ka4(boolean z, Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = z;
        this.k = obj;
        this.l = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ka4(boolean z, Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = z;
        this.l = obj;
    }
}
