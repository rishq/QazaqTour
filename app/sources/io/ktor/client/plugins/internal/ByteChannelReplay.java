package io.ktor.client.plugins.internal;

import defpackage.cn3;
import defpackage.ct10;
import defpackage.els;
import defpackage.fe5;
import defpackage.ge5;
import defpackage.lwx;
import defpackage.myh;
import defpackage.pf8;
import defpackage.pi9;
import defpackage.to6;
import defpackage.vo6;
import defpackage.xvh;
import defpackage.z0f;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.WriterJob;
import io.ktor.utils.io.WriterScope;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\b¨\u0006\n"}, d2 = {"Lio/ktor/client/plugins/internal/ByteChannelReplay;", "", "Lio/ktor/utils/io/ByteReadChannel;", "origin", "<init>", "(Lio/ktor/utils/io/ByteReadChannel;)V", "replay", "()Lio/ktor/utils/io/ByteReadChannel;", "Lio/ktor/utils/io/ByteReadChannel;", "CopyFromSourceTask", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ByteChannelReplay {
    private static final /* synthetic */ AtomicReferenceFieldUpdater content$FU = AtomicReferenceFieldUpdater.newUpdater(ByteChannelReplay.class, Object.class, "content");
    private volatile /* synthetic */ Object content;
    private final ByteReadChannel origin;

    /* JADX INFO: renamed from: io.ktor.client.plugins.internal.ByteChannelReplay$replay$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.client.plugins.internal.ByteChannelReplay$replay$1", f = "ByteChannelReplay.kt", l = {ct10.FEATUREENTITLEMENTS_FIELD_NUMBER, ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends lwx implements Function2<WriterScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ els $copyTask;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(els elsVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$copyTask = elsVar;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$copyTask, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(writerScope, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
        
            if (io.ktor.utils.io.ByteWriteChannelOperationsKt.writeFully$default(r3, (byte[]) r11, 0, 0, r10, 6, null) == r0) goto L15;
         */
        @Override // defpackage.x23
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
            /*
                r10 = this;
                vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
                int r1 = r10.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L17
                if (r1 != r2) goto L10
                defpackage.hzg.W(r11)
                goto L50
            L10:
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.k530.f(r10)
                r10 = 0
                return r10
            L17:
                java.lang.Object r1 = r10.L$0
                io.ktor.utils.io.WriterScope r1 = (io.ktor.utils.io.WriterScope) r1
                defpackage.hzg.W(r11)
                goto L38
            L1f:
                defpackage.hzg.W(r11)
                java.lang.Object r11 = r10.L$0
                r1 = r11
                io.ktor.utils.io.WriterScope r1 = (io.ktor.utils.io.WriterScope) r1
                els r11 = r10.$copyTask
                java.lang.Object r11 = r11.b
                io.ktor.client.plugins.internal.ByteChannelReplay$CopyFromSourceTask r11 = (io.ktor.client.plugins.internal.ByteChannelReplay.CopyFromSourceTask) r11
                r10.L$0 = r1
                r10.label = r3
                java.lang.Object r11 = r11.awaitImpatiently(r10)
                if (r11 != r0) goto L38
                goto L4f
            L38:
                r4 = r11
                byte[] r4 = (byte[]) r4
                io.ktor.utils.io.ByteWriteChannel r3 = r1.getChannel()
                r11 = 0
                r10.L$0 = r11
                r10.label = r2
                r5 = 0
                r6 = 0
                r8 = 6
                r9 = 0
                r7 = r10
                java.lang.Object r10 = io.ktor.utils.io.ByteWriteChannelOperationsKt.writeFully$default(r3, r4, r5, r6, r7, r8, r9)
                if (r10 != r0) goto L50
            L4f:
                return r0
            L50:
                kotlin.Unit r10 = kotlin.Unit.a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.internal.ByteChannelReplay.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public ByteChannelReplay(ByteReadChannel byteReadChannel) {
        byteReadChannel.getClass();
        this.origin = byteReadChannel;
        this.content = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ByteReadChannel replay() throws Throwable {
        if (this.origin.getClosedCause() != null) {
            Throwable closedCause = this.origin.getClosedCause();
            closedCause.getClass();
            throw closedCause;
        }
        els elsVar = new els();
        Object obj = this.content;
        elsVar.b = obj;
        fe5 fe5Var = null;
        Object[] objArr = 0;
        if (obj == null) {
            CopyFromSourceTask copyFromSourceTask = new CopyFromSourceTask(this, fe5Var, 1, objArr == true ? 1 : 0);
            elsVar.b = copyFromSourceTask;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = content$FU;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, copyFromSourceTask)) {
                if (atomicReferenceFieldUpdater.get(this) != null) {
                    Object obj2 = this.content;
                    obj2.getClass();
                    elsVar.b = obj2;
                }
            }
            return ((CopyFromSourceTask) elsVar.b).start();
        }
        return ByteWriteChannelOperationsKt.writer$default((to6) z0f.b, (CoroutineContext) null, false, (Function2) new AnonymousClass1(elsVar, null), 3, (Object) null).getChannel();
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003H\u0086@¢\u0006\u0004\b\r\u0010\u000eR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0015\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\f¨\u0006\u0016"}, d2 = {"Lio/ktor/client/plugins/internal/ByteChannelReplay$CopyFromSourceTask;", "", "Lfe5;", "", "savedResponse", "<init>", "(Lio/ktor/client/plugins/internal/ByteChannelReplay;Lfe5;)V", "Lio/ktor/utils/io/ByteReadChannel;", "start", "()Lio/ktor/utils/io/ByteReadChannel;", "Lio/ktor/utils/io/WriterJob;", "receiveBody", "()Lio/ktor/utils/io/WriterJob;", "awaitImpatiently", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lfe5;", "getSavedResponse", "()Lfe5;", "writerJob$delegate", "Lxvh;", "getWriterJob", "writerJob", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class CopyFromSourceTask {
        private final fe5 savedResponse;
        final /* synthetic */ ByteChannelReplay this$0;

        /* JADX INFO: renamed from: writerJob$delegate, reason: from kotlin metadata */
        private final xvh writerJob;

        public CopyFromSourceTask(ByteChannelReplay byteChannelReplay, fe5 fe5Var) {
            fe5Var.getClass();
            this.this$0 = byteChannelReplay;
            this.savedResponse = fe5Var;
            this.writerJob = myh.b(new Function0() { // from class: io.ktor.client.plugins.internal.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.b.receiveBody();
                }
            });
        }

        private final WriterJob getWriterJob() {
            return (WriterJob) this.writerJob.getValue();
        }

        public final Object awaitImpatiently(Continuation<? super byte[]> continuation) throws Throwable {
            if (!ByteWriteChannelOperationsKt.isCompleted(getWriterJob())) {
                getWriterJob().getChannel().cancel(new SaveBodyAbandonedReadException());
            }
            Object objS = ((ge5) this.savedResponse).s(continuation);
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            return objS;
        }

        public final fe5 getSavedResponse() {
            return this.savedResponse;
        }

        public final WriterJob receiveBody() {
            return ByteWriteChannelOperationsKt.writer$default((to6) z0f.b, (CoroutineContext) pi9.c, false, (Function2) new ByteChannelReplay$CopyFromSourceTask$receiveBody$1(this.this$0, this, null), 2, (Object) null);
        }

        public final ByteReadChannel start() {
            return getWriterJob().getChannel();
        }

        public /* synthetic */ CopyFromSourceTask(ByteChannelReplay byteChannelReplay, fe5 fe5Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(byteChannelReplay, (i & 1) != 0 ? cn3.d() : fe5Var);
        }
    }
}
