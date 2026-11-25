package io.ktor.util.cio;

import defpackage.al6;
import defpackage.ct10;
import defpackage.d6e;
import defpackage.fbu;
import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.oo6;
import defpackage.pf8;
import defpackage.pi9;
import defpackage.to6;
import defpackage.vbh;
import defpackage.vo6;
import defpackage.wg3;
import defpackage.yn8;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.WriterScope;
import java.io.Closeable;
import java.io.IOException;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljava/nio/file/Path;", "", "start", "endInclusive", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lio/ktor/utils/io/ByteReadChannel;", "readChannel", "(Ljava/nio/file/Path;JJLkotlin/coroutines/CoroutineContext;)Lio/ktor/utils/io/ByteReadChannel;", "ktor-utils"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class FileChannelsAtNioPathKt {

    /* JADX INFO: renamed from: io.ktor.util.cio.FileChannelsAtNioPathKt$readChannel$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.util.cio.FileChannelsAtNioPathKt$readChannel$1", f = "FileChannelsAtNioPath.kt", l = {ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends lwx implements Function2<WriterScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $endInclusive;
        final /* synthetic */ long $fileLength;
        final /* synthetic */ long $start;
        final /* synthetic */ Path $this_readChannel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, long j2, long j3, Path path, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$start = j;
            this.$endInclusive = j2;
            this.$fileLength = j3;
            this.$this_readChannel = path;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$start, this.$endInclusive, this.$fileLength, this.$this_readChannel, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(writerScope, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) throws IOException {
            Throwable th;
            Closeable closeable;
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                WriterScope writerScope = (WriterScope) this.L$0;
                long j = this.$start;
                if (!(j >= 0)) {
                    wg3.l(d6e.i(j, "start position shouldn't be negative but it is "));
                    return null;
                }
                long j2 = this.$endInclusive;
                long j3 = this.$fileLength;
                if (!(j2 <= j3 - 1)) {
                    StringBuilder sbP = fbu.p(j3, "endInclusive points to the position out of the file: file size = ", ", endInclusive = ");
                    sbP.append(j2);
                    throw new IllegalArgumentException(sbP.toString().toString());
                }
                SeekableByteChannel seekableByteChannelNewByteChannel = Files.newByteChannel(this.$this_readChannel, new OpenOption[0]);
                long j4 = this.$start;
                long j5 = this.$endInclusive;
                try {
                    seekableByteChannelNewByteChannel.getClass();
                    this.L$0 = seekableByteChannelNewByteChannel;
                    this.label = 1;
                    if (FileChannelsKt.writeToScope(seekableByteChannelNewByteChannel, writerScope, j4, j5, this) == vo6Var) {
                        return vo6Var;
                    }
                    closeable = seekableByteChannelNewByteChannel;
                } catch (Throwable th2) {
                    th = th2;
                    closeable = seekableByteChannelNewByteChannel;
                    throw th;
                }
            } else {
                if (i != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                closeable = (Closeable) this.L$0;
                try {
                    hzg.W(obj);
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        vbh.o(closeable, th);
                        throw th4;
                    }
                }
            }
            Unit unit = Unit.a;
            vbh.o(closeable, null);
            return Unit.a;
        }
    }

    public static final ByteReadChannel readChannel(Path path, long j, long j2, CoroutineContext coroutineContext) throws IOException {
        path.getClass();
        coroutineContext.getClass();
        return ByteWriteChannelOperationsKt.writer((to6) al6.J(coroutineContext), new oo6("file-reader").plus(coroutineContext), false, (Function2<? super WriterScope, ? super Continuation<? super Unit>, ? extends Object>) new AnonymousClass1(j, j2, Files.size(path), path, null)).getChannel();
    }

    public static ByteReadChannel readChannel$default(Path path, long j, long j2, CoroutineContext coroutineContext, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = -1;
        }
        long j4 = j2;
        if ((i & 4) != 0) {
            pi9 pi9Var = pi9.a;
            coroutineContext = yn8.b;
        }
        return readChannel(path, j3, j4, coroutineContext);
    }
}
