package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ffd extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public byte i;
    public /* synthetic */ Object j;
    public Object k;
    public Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ffd(j5w j5wVar, ycd ycdVar, rhl rhlVar, Object obj, Continuation continuation) {
        super(2, continuation);
        this.k = j5wVar;
        this.l = ycdVar;
        this.m = rhlVar;
        this.j = obj;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                return new ffd((j5w) this.k, (ycd) this.l, (rhl) obj2, this.j, continuation);
            case 1:
                ffd ffdVar = new ffd((uhl) this.l, (gkg) obj2, continuation);
                ffdVar.j = obj;
                return ffdVar;
            default:
                return new ffd((oil) obj2, (Function2) this.j, continuation);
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
        return ((ffd) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ad A[PHI: r9 r10
  0x00ad: PHI (r9v3 bls) = (r9v1 bls), (r9v2 bls), (r9v2 bls), (r9v5 bls) binds: [B:36:0x009b, B:41:0x00ce, B:43:0x00ea, B:33:0x007b] A[DONT_GENERATE, DONT_INLINE]
  0x00ad: PHI (r10v3 to6) = (r10v1 to6), (r10v2 to6), (r10v2 to6), (r10v5 to6) binds: [B:36:0x009b, B:41:0x00ce, B:43:0x00ea, B:33:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9 A[PHI: r9 r10
  0x00c9: PHI (r9v2 bls) = (r9v3 bls), (r9v4 bls) binds: [B:38:0x00c6, B:35:0x008d] A[DONT_GENERATE, DONT_INLINE]
  0x00c9: PHI (r10v2 to6) = (r10v3 to6), (r10v4 to6) binds: [B:38:0x00c6, B:35:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v20, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, ycd] */
    /* JADX WARN: Type inference failed for: r8v1, types: [add, java.lang.Object, rhl] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00ce -> B:37:0x00ad). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00ea -> B:37:0x00ad). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ffd.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ffd(oil oilVar, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.m = oilVar;
        this.j = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ffd(uhl uhlVar, gkg gkgVar, Continuation continuation) {
        super(2, continuation);
        this.l = uhlVar;
        this.m = gkgVar;
    }
}
