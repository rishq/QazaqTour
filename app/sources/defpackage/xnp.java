package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xnp extends lwx implements Function2 {
    public add h;
    public long i;
    public byte j;
    public /* synthetic */ Object k;
    public final /* synthetic */ zdk l;
    public final /* synthetic */ long m;
    public final /* synthetic */ Function1 n;
    public final /* synthetic */ Function1 o;
    public final /* synthetic */ Function2 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xnp(zdk zdkVar, long j, Function1 function1, Function1 function2, Function2 function3, Continuation continuation) {
        super(2, continuation);
        this.l = zdkVar;
        this.m = j;
        this.n = function1;
        this.o = function2;
        this.p = function3;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        xnp xnpVar = new xnp(this.l, this.m, this.n, this.o, this.p, continuation);
        xnpVar.k = obj;
        return xnpVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((xnp) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x0084  */
    /* JADX WARN: Code duplicated, block: B:26:0x0093 A[PHI: r5
  0x0093: PHI (r5v17 java.lang.Object) = (r5v15 java.lang.Object), (r5v22 java.lang.Object) binds: [B:24:0x008f, B:16:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x009d  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ea A[PHI: r0
  0x00ea: PHI (r0v15 java.lang.Object) = (r0v14 java.lang.Object), (r0v21 java.lang.Object) binds: [B:33:0x00e6, B:14:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:40:0x0109  */
    /* JADX WARN: Code duplicated, block: B:41:0x010b  */
    /* JADX WARN: Code duplicated, block: B:43:0x010e A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:10:0x003b, B:43:0x010e, B:44:0x0111, B:45:0x012b, B:38:0x00f2), top: B:69:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0111 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:10:0x003b, B:43:0x010e, B:44:0x0111, B:45:0x012b, B:38:0x00f2), top: B:69:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:49:0x013a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0156  */
    /* JADX WARN: Code duplicated, block: B:53:0x016c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0174  */
    /* JADX WARN: Code duplicated, block: B:56:0x0185  */
    /* JADX WARN: Code duplicated, block: B:58:0x018d  */
    /* JADX WARN: Code duplicated, block: B:59:0x019e  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:64:0x01bf A[PHI: r0 r3
  0x01bf: PHI (r0v29 java.lang.Object) = (r0v10 java.lang.Object), (r0v31 java.lang.Object) binds: [B:62:0x01bc, B:6:0x0023] A[DONT_GENERATE, DONT_INLINE]
  0x01bf: PHI (r3v2 add) = (r3v1 add), (r3v3 add) binds: [B:62:0x01bc, B:6:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0152, code lost:
    
        if (r3.emit(r0, r23) == r4) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01cb, code lost:
    
        if (r3.emit(r0, r23) == r4) goto L66;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x0111, please report this as an issue */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xnp.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
