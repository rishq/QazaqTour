package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tw7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public tn00 i;
    public byte j;
    public /* synthetic */ Object k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ bvt n;
    public final /* synthetic */ Function1 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tw7(boolean z, boolean z2, bvt bvtVar, Continuation continuation, Function1 function1, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = z;
        this.m = z2;
        this.n = bvtVar;
        this.o = function1;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                tw7 tw7Var = new tw7(this.l, this.m, this.n, continuation, this.o, (byte) 0);
                tw7Var.k = obj;
                return tw7Var;
            default:
                tw7 tw7Var2 = new tw7(this.l, this.m, this.n, continuation, this.o, (byte) 1);
                tw7Var2.k = obj;
                return tw7Var2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        un00 un00Var = (un00) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((tw7) create(un00Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x009f A[DONT_INVERT, PHI: r1 r14
  0x009f: PHI (r1v22 un00) = (r1v19 un00), (r1v26 un00) binds: [B:33:0x009c, B:12:0x002f] A[DONT_GENERATE, DONT_INLINE]
  0x009f: PHI (r14v31 java.lang.Object) = (r14v29 java.lang.Object), (r14v0 java.lang.Object) binds: [B:33:0x009c, B:12:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:77:0x015b A[DONT_INVERT, PHI: r1 r14
  0x015b: PHI (r1v9 un00) = (r1v6 un00), (r1v13 un00) binds: [B:75:0x0158, B:54:0x00ea] A[DONT_GENERATE, DONT_INLINE]
  0x015b: PHI (r14v14 java.lang.Object) = (r14v12 java.lang.Object), (r14v0 java.lang.Object) binds: [B:75:0x0158, B:54:0x00ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:78:0x015d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0169  */
    /* JADX WARN: Code duplicated, block: B:84:0x0173  */
    /* JADX WARN: Code duplicated, block: B:85:0x017b  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0084, code lost:
    
        if (r14.c(r13) == r0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x013f, code lost:
    
        if (r14.c(r13) == r0) goto L80;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tw7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
