package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xfu extends yk6 implements add {
    public final add h;
    public final CoroutineContext i;
    public final int j;
    public CoroutineContext k;
    public Continuation l;

    public xfu(add addVar, CoroutineContext coroutineContext) {
        super(b4n.b, h.b);
        this.h = addVar;
        this.i = coroutineContext;
        this.j = ((Number) coroutineContext.fold(0, new oh5((byte) 17))).intValue();
    }

    public final Object b(Continuation continuation, Object obj) {
        CoroutineContext context = continuation.getContext();
        cn3.K(context);
        CoroutineContext coroutineContext = this.k;
        if (coroutineContext != context) {
            if (coroutineContext instanceof ep9) {
                lr6.h(ndx.c("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((ep9) coroutineContext).c + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            "));
                return null;
            }
            if (((Number) context.fold(0, new zi5((Object) this, (byte) 5))).intValue() != this.j) {
                qfu.i("Flow invariant is violated:\n\t\tFlow was collected in ", this.i, ",\n\t\tbut emission happened in ", context, ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead");
                return null;
            }
            this.k = context;
        }
        this.l = continuation;
        y3e y3eVar = zfu.a;
        add addVar = this.h;
        addVar.getClass();
        Object objInvoke = y3eVar.invoke(addVar, obj, this);
        if (!Intrinsics.f(objInvoke, vo6.COROUTINE_SUSPENDED)) {
            this.l = null;
        }
        return objInvoke;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        try {
            Object objB = b(continuation, obj);
            return objB == vo6.COROUTINE_SUSPENDED ? objB : Unit.a;
        } catch (Throwable th) {
            this.k = new ep9(continuation.getContext(), th);
            throw th;
        }
    }

    @Override // defpackage.x23, defpackage.wo6
    public final wo6 getCallerFrame() {
        Continuation continuation = this.l;
        if (continuation instanceof wo6) {
            return (wo6) continuation;
        }
        return null;
    }

    @Override // defpackage.yk6, kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        CoroutineContext coroutineContext = this.k;
        return coroutineContext == null ? h.b : coroutineContext;
    }

    @Override // defpackage.x23
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Throwable thB = gct.b(obj);
        if (thB != null) {
            this.k = new ep9(getContext(), thB);
        }
        Continuation continuation = this.l;
        if (continuation != null) {
            continuation.resumeWith(obj);
        }
        return vo6.COROUTINE_SUSPENDED;
    }
}
