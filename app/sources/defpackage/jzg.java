package defpackage;

import io.ktor.utils.io.ByteWriteChannelOperationsKt$NO_CALLBACK$1;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jzg extends yk6 {
    public byte h;
    public final /* synthetic */ Function1 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jzg(ByteWriteChannelOperationsKt$NO_CALLBACK$1 byteWriteChannelOperationsKt$NO_CALLBACK$1, CoroutineContext coroutineContext, Function1 function1) {
        super(byteWriteChannelOperationsKt$NO_CALLBACK$1, coroutineContext);
        this.i = function1;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        if (b == 0) {
            this.h = (byte) 1;
            hzg.W(obj);
            Function1 function1 = this.i;
            p310.e(1, function1);
            return function1.invoke(this);
        }
        if (b != 1) {
            k530.f("This coroutine had already completed");
            return null;
        }
        this.h = (byte) 2;
        hzg.W(obj);
        return obj;
    }
}
