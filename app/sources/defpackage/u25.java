package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u25 extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public byte i;
    public Object j;
    public Object k;
    public Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u25(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
        this.m = obj3;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        Object obj = this.m;
        switch (b) {
            case 0:
                return new u25((w25) obj, (String) this.l, continuation);
            case 1:
                return new u25((els) this.k, (ca8) this.l, (cls) obj, continuation, (byte) 1);
            case 2:
                return new u25((ca8) this.k, (CoroutineContext) this.l, (Function2) obj, continuation, (byte) 2);
            default:
                return new u25((roe) obj, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((u25) create(continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008d  */
    /* JADX WARN: Code duplicated, block: B:28:0x009f  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:52:0x0101  */
    /* JADX WARN: Code duplicated, block: B:54:0x0109  */
    /* JADX WARN: Code duplicated, block: B:58:0x0117  */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0111, code lost:
    
        if (r0.i(r13, true, r12) == r8) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0199, code lost:
    
        if (r13 == r8) goto L86;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u25.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u25(roe roeVar, Continuation continuation) {
        super(1, continuation);
        this.h = (byte) 3;
        this.m = roeVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u25(w25 w25Var, String str, Continuation continuation) {
        super(1, continuation);
        this.h = (byte) 0;
        this.m = w25Var;
        this.l = str;
    }
}
