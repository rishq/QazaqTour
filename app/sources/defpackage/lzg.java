package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class lzg extends yk6 {
    public byte h;
    public final /* synthetic */ Function2 i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lzg(Continuation continuation, CoroutineContext coroutineContext, Function2 function2, Object obj) {
        super(continuation, coroutineContext);
        this.i = function2;
        this.j = obj;
        continuation.getClass();
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        if (b != 0) {
            if (b != 1) {
                k530.f("This coroutine had already completed");
                return null;
            }
            this.h = (byte) 2;
            hzg.W(obj);
            return obj;
        }
        this.h = (byte) 1;
        hzg.W(obj);
        Function2 function2 = this.i;
        function2.getClass();
        p310.e(2, function2);
        return function2.invoke(this.j, this);
    }
}
