package defpackage;

import android.content.ContentResolver;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xz0 extends lwx implements Function2 {
    public final /* synthetic */ byte h = 1;
    public byte i;
    public final /* synthetic */ boolean j;
    public Object k;
    public Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xz0(b01 b01Var, Continuation continuation, b01 b01Var2, String str, boolean z) {
        super(2, continuation);
        this.l = b01Var;
        this.m = b01Var2;
        this.n = str;
        this.j = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.n;
        Object obj3 = this.m;
        switch (b) {
            case 0:
                return new xz0((b01) this.l, continuation, (b01) obj3, (String) obj2, this.j);
            case 1:
                return new xz0((a8q) obj3, (ContentResolver) obj2, this.j, continuation);
            default:
                xz0 xz0Var = new xz0((ps00) this.l, (int[]) obj3, this.j, (String[]) obj2, continuation);
                xz0Var.k = obj;
                return xz0Var;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((xz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((xz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((xz0) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0264 A[Catch: all -> 0x0212, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0212, blocks: (B:105:0x020e, B:124:0x0264, B:131:0x0283), top: B:136:0x020e }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:94:0x01da  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a2, code lost:
    
        if (r2.a(r14, r20) == r13) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x013f, code lost:
    
        if (r13.c.send(r2, r20) == r14) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0143, code lost:
    
        r2 = r3;
        r0 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0166, code lost:
    
        if (r13.c.send(r7, r20) == r14) goto L82;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xz0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xz0(a8q a8qVar, ContentResolver contentResolver, boolean z, Continuation continuation) {
        super(2, continuation);
        this.m = a8qVar;
        this.n = contentResolver;
        this.j = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xz0(ps00 ps00Var, int[] iArr, boolean z, String[] strArr, Continuation continuation) {
        super(2, continuation);
        this.l = ps00Var;
        this.m = iArr;
        this.j = z;
        this.n = strArr;
    }
}
