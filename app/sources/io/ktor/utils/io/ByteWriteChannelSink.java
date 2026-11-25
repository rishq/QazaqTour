package io.ktor.utils.io;

import defpackage.cn1;
import defpackage.em3;
import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.mzr;
import defpackage.pf8;
import defpackage.to6;
import defpackage.vo6;
import io.ktor.utils.io.core.BytePacketBuilderKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010¨\u0006\u0011"}, d2 = {"Lio/ktor/utils/io/ByteWriteChannelSink;", "Lmzr;", "Lio/ktor/utils/io/ByteWriteChannel;", "origin", "<init>", "(Lio/ktor/utils/io/ByteWriteChannel;)V", "Lem3;", "source", "", "byteCount", "", "write", "(Lem3;J)V", "flush", "()V", "close", "Lio/ktor/utils/io/ByteWriteChannel;", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ByteWriteChannelSink implements mzr {
    private final ByteWriteChannel origin;

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteWriteChannelSink$close$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 1, 0})
    @pf8(c = "io.ktor.utils.io.ByteWriteChannelSink$close$1", f = "ByteWriteChannelSink.kt", l = {47}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ByteWriteChannelSink.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) throws Throwable {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                ByteReadChannelOperationsKt.rethrowCloseCauseIfNeeded(ByteWriteChannelSink.this.origin);
                ByteWriteChannel byteWriteChannel = ByteWriteChannelSink.this.origin;
                this.label = 1;
                if (byteWriteChannel.flushAndClose(this) == vo6Var) {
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

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteWriteChannelSink$flush$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 1, 0})
    @pf8(c = "io.ktor.utils.io.ByteWriteChannelSink$flush$1", f = "ByteWriteChannelSink.kt", l = {40}, m = "invokeSuspend")
    public static final class C04861 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        int label;

        public C04861(Continuation<? super C04861> continuation) {
            super(2, continuation);
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ByteWriteChannelSink.this.new C04861(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((C04861) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) throws Throwable {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                ByteReadChannelOperationsKt.rethrowCloseCauseIfNeeded(ByteWriteChannelSink.this.origin);
                ByteWriteChannel byteWriteChannel = ByteWriteChannelSink.this.origin;
                this.label = 1;
                if (byteWriteChannel.flush(this) == vo6Var) {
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

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteWriteChannelSink$write$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 1, 0})
    @pf8(c = "io.ktor.utils.io.ByteWriteChannelSink$write$1", f = "ByteWriteChannelSink.kt", l = {}, m = "invokeSuspend")
    public static final class C04871 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        int label;

        public C04871(Continuation<? super C04871> continuation) {
            super(2, continuation);
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ByteWriteChannelSink.this.new C04871(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((C04871) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            ByteWriteChannelSink.this.flush();
            return Unit.a;
        }
    }

    public ByteWriteChannelSink(ByteWriteChannel byteWriteChannel) {
        byteWriteChannel.getClass();
        this.origin = byteWriteChannel;
    }

    @Override // defpackage.mzr, java.lang.AutoCloseable
    public void close() {
        cn1.e0(new AnonymousClass1(null));
    }

    @Override // defpackage.mzr, java.io.Flushable
    public void flush() {
        cn1.e0(new C04861(null));
    }

    @Override // defpackage.mzr
    public void write(em3 source, long byteCount) throws Throwable {
        source.getClass();
        ByteReadChannelOperationsKt.rethrowCloseCauseIfNeeded(this.origin);
        this.origin.getWriteBuffer().write(source, byteCount);
        ByteWriteChannel byteWriteChannel = this.origin;
        ByteChannel byteChannel = byteWriteChannel instanceof ByteChannel ? (ByteChannel) byteWriteChannel : null;
        if ((byteChannel == null || !byteChannel.getAutoFlush()) && BytePacketBuilderKt.getSize(this.origin.getWriteBuffer()) < 1048576) {
            return;
        }
        cn1.e0(new C04871(null));
    }
}
