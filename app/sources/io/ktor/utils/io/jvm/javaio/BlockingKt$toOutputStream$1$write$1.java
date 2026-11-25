package io.ktor.utils.io.jvm.javaio;

import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.to6;
import defpackage.vo6;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 1, 0})
@pf8(c = "io.ktor.utils.io.jvm.javaio.BlockingKt$toOutputStream$1$write$1", f = "Blocking.kt", l = {59}, m = "invokeSuspend")
public final class BlockingKt$toOutputStream$1$write$1 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $b;
    final /* synthetic */ ByteWriteChannel $this_toOutputStream;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlockingKt$toOutputStream$1$write$1(ByteWriteChannel byteWriteChannel, int i, Continuation<? super BlockingKt$toOutputStream$1$write$1> continuation) {
        super(2, continuation);
        this.$this_toOutputStream = byteWriteChannel;
        this.$b = i;
    }

    @Override // defpackage.x23
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BlockingKt$toOutputStream$1$write$1(this.$this_toOutputStream, this.$b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
        return ((BlockingKt$toOutputStream$1$write$1) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            hzg.W(obj);
            ByteWriteChannel byteWriteChannel = this.$this_toOutputStream;
            byte b = (byte) this.$b;
            this.label = 1;
            if (ByteWriteChannelOperationsKt.writeByte(byteWriteChannel, b, this) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }
}
