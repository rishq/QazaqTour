package defpackage;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class hh4 extends gh4 {
    public final /* synthetic */ byte e;
    public final Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hh4(Object obj, CoroutineContext coroutineContext, int i, im3 im3Var, byte b) {
        super(coroutineContext, i, im3Var);
        this.e = b;
        this.f = obj;
    }

    @Override // defpackage.gh4, defpackage.ycd
    public Object collect(add addVar, Continuation continuation) {
        switch (this.e) {
            case 2:
                CoroutineContext context = continuation.getContext();
                Boolean bool = Boolean.FALSE;
                oh5 oh5Var = new oh5((byte) 11);
                CoroutineContext coroutineContext = this.b;
                if (Intrinsics.f(!((Boolean) coroutineContext.fold(bool, oh5Var)).booleanValue() ? context.plus(coroutineContext) : go6.a(context, coroutineContext, false), context)) {
                    Object objK = k(addVar, continuation);
                    return objK == vo6.COROUTINE_SUSPENDED ? objK : Unit.a;
                }
                Object objCollect = super.collect(addVar, continuation);
                return objCollect == vo6.COROUTINE_SUSPENDED ? objCollect : Unit.a;
            default:
                return super.collect(addVar, continuation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gh4
    public Object g(acr acrVar, Continuation continuation) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 0:
                Object objInvoke = ((Function2) obj).invoke(acrVar, continuation);
                return objInvoke == vo6.COROUTINE_SUSPENDED ? objInvoke : Unit.a;
            case 1:
                dlv dlvVar = new dlv(acrVar);
                Iterator it = ((Iterable) obj).iterator();
                while (it.hasNext()) {
                    ln1.f0(acrVar, null, null, new oa0(it.next(), (Object) dlvVar, (Continuation) null, (byte) 11), 3);
                }
                return Unit.a;
            default:
                CoroutineContext coroutineContext = ((j2) acrVar).e;
                Object objK = k(new dlv(acrVar.getChannel()), continuation);
                return objK == vo6.COROUTINE_SUSPENDED ? objK : Unit.a;
        }
    }

    @Override // defpackage.gh4
    public gh4 h(CoroutineContext coroutineContext, int i, im3 im3Var) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 0:
                return new hh4((Function2) obj, coroutineContext, i, im3Var, (byte) 0);
            case 1:
                return new hh4((Iterable) obj, coroutineContext, i, im3Var, (byte) 1);
            default:
                return new hh4((ipr) obj, coroutineContext, i, im3Var, (byte) 2);
        }
    }

    @Override // defpackage.gh4
    public d3s j(to6 to6Var) {
        switch (this.e) {
            case 1:
                oa0 oa0Var = new oa0(this, null, (byte) 10);
                im3 im3Var = im3.SUSPEND;
                yo6 yo6Var = yo6.DEFAULT;
                zbr zbrVar = new zbr(go6.b(to6Var, this.b), ut3.I(this.c, im3Var, null, 4), true, true);
                yo6Var.invoke(oa0Var, zbrVar, zbrVar);
                return zbrVar;
            default:
                return super.j(to6Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0082  */
    /* JADX WARN: Code duplicated, block: B:32:0x0086  */
    /* JADX WARN: Code duplicated, block: B:34:0x008c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0090 A[Catch: all -> 0x003b, TRY_ENTER, TryCatch #0 {all -> 0x003b, blocks: (B:13:0x0035, B:39:0x00a6, B:25:0x006e, B:36:0x0090, B:41:0x00b1, B:43:0x00b5, B:44:0x00bc, B:45:0x00bf, B:20:0x004a), top: B:54:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a3, code lost:
    
        if (r13.emit(r1, r2) == r3) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v8, types: [e0s] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00a3 -> B:14:0x0038). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object k(defpackage.add r17, kotlin.coroutines.Continuation r18) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hh4.k(add, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public long l() {
        if (this.d != im3.SUSPEND) {
            return Long.MAX_VALUE;
        }
        int i = this.c;
        if (i == -2) {
            ch4.i0.getClass();
            return bh4.b;
        }
        if (i == 0) {
            return 1L;
        }
        if (i == Integer.MAX_VALUE) {
            return Long.MAX_VALUE;
        }
        long j = i;
        if (j >= 1) {
            return j;
        }
        k530.f("Check failed.");
        return 0L;
    }

    @Override // defpackage.gh4
    public String toString() {
        switch (this.e) {
            case 0:
                return "block[" + ((Function2) this.f) + "] -> " + super.toString();
            default:
                return super.toString();
        }
    }
}
