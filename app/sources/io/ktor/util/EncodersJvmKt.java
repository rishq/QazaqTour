package io.ktor.util;

import ch.qos.logback.classic.Level;
import com.appsflyer.AppsFlyerProperties;
import com.mapbox.common.logger.LogPriority;
import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.to6;
import defpackage.vo6;
import defpackage.yk6;
import defpackage.z0f;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannelOperations_jvmKt;
import io.ktor.utils.io.WriterScope;
import io.ktor.utils.io.pool.ObjectPool;
import java.nio.ByteBuffer;
import java.util.zip.Checksum;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001c\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0082\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u001a)\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a,\u0010\u0013\u001a\u00020\u0000*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0015\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\"\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001b¨\u0006\u001e"}, d2 = {"", "flag", "", "has", "(II)Z", "Lio/ktor/utils/io/ByteReadChannel;", "source", "gzip", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "inflate", "(Lio/ktor/utils/io/ByteReadChannel;ZLkotlin/coroutines/CoroutineContext;)Lio/ktor/utils/io/ByteReadChannel;", "Ljava/util/zip/Inflater;", "Lio/ktor/utils/io/ByteWriteChannel;", AppsFlyerProperties.CHANNEL, "Ljava/nio/ByteBuffer;", "buffer", "Ljava/util/zip/Checksum;", "checksum", "inflateTo", "(Ljava/util/zip/Inflater;Lio/ktor/utils/io/ByteWriteChannel;Ljava/nio/ByteBuffer;Ljava/util/zip/Checksum;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "GZIP_HEADER_SIZE", "I", "Lio/ktor/util/Encoder;", "Deflate", "Lio/ktor/util/Encoder;", "getDeflate", "()Lio/ktor/util/Encoder;", "GZip", "getGZip", "ktor-utils"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class EncodersJvmKt {
    private static final int GZIP_HEADER_SIZE = 10;
    private static final Encoder Deflate = new Encoder() { // from class: io.ktor.util.EncodersJvmKt$Deflate$1
        @Override // io.ktor.util.Encoder
        public ByteReadChannel decode(ByteReadChannel source, CoroutineContext coroutineContext) {
            source.getClass();
            coroutineContext.getClass();
            return EncodersJvmKt.inflate(source, false, coroutineContext);
        }

        @Override // io.ktor.util.Encoder
        public ByteReadChannel encode(ByteReadChannel source, CoroutineContext coroutineContext) {
            source.getClass();
            coroutineContext.getClass();
            return DeflaterKt.deflated$default(source, false, (ObjectPool) null, coroutineContext, 2, (Object) null);
        }

        @Override // io.ktor.util.Encoder
        public ByteWriteChannel encode(ByteWriteChannel source, CoroutineContext coroutineContext) {
            source.getClass();
            coroutineContext.getClass();
            return DeflaterKt.deflated$default(source, false, (ObjectPool) null, coroutineContext, 2, (Object) null);
        }
    };
    private static final Encoder GZip = new Encoder() { // from class: io.ktor.util.EncodersJvmKt$GZip$1
        @Override // io.ktor.util.Encoder
        public ByteReadChannel decode(ByteReadChannel source, CoroutineContext coroutineContext) {
            source.getClass();
            coroutineContext.getClass();
            return EncodersJvmKt.inflate$default(source, false, coroutineContext, 2, null);
        }

        @Override // io.ktor.util.Encoder
        public ByteReadChannel encode(ByteReadChannel source, CoroutineContext coroutineContext) {
            source.getClass();
            coroutineContext.getClass();
            return DeflaterKt.deflated$default(source, true, (ObjectPool) null, coroutineContext, 2, (Object) null);
        }

        @Override // io.ktor.util.Encoder
        public ByteWriteChannel encode(ByteWriteChannel source, CoroutineContext coroutineContext) {
            source.getClass();
            coroutineContext.getClass();
            return DeflaterKt.deflated$default(source, true, (ObjectPool) null, coroutineContext, 2, (Object) null);
        }
    };

    /* JADX INFO: renamed from: io.ktor.util.EncodersJvmKt$inflate$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.util.EncodersJvmKt$inflate$1", f = "EncodersJvm.kt", l = {82, LogPriority.NONE, 100, 110, 117, 123, 135}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends lwx implements Function2<WriterScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $gzip;
        final /* synthetic */ ByteReadChannel $source;
        byte B$0;
        byte B$1;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        short S$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, ByteReadChannel byteReadChannel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$gzip = z;
            this.$source = byteReadChannel;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$gzip, this.$source, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(writerScope, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:68:0x021c A[Catch: all -> 0x0038, TRY_ENTER, TryCatch #2 {all -> 0x0038, blocks: (B:7:0x0030, B:94:0x02d8, B:88:0x02b1, B:90:0x02b7, B:95:0x02ef, B:97:0x02f3, B:99:0x02fb, B:101:0x031b, B:104:0x0320, B:105:0x0344, B:106:0x0345, B:107:0x034c, B:108:0x034d, B:109:0x0370, B:110:0x0371, B:114:0x038b, B:115:0x0392, B:74:0x024f, B:76:0x0255, B:78:0x025b, B:84:0x02a0, B:65:0x0212, B:68:0x021c, B:71:0x0235, B:73:0x023d, B:85:0x02a5, B:87:0x02ab, B:116:0x0393, B:17:0x0081, B:64:0x0209), top: B:125:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:70:0x0233  */
        /* JADX WARN: Code duplicated, block: B:71:0x0235 A[Catch: all -> 0x0038, PHI: r2 r3 r5 r7 r8 r9 r10
  0x0235: PHI (r2v25 cls) = (r2v24 cls), (r2v26 cls) binds: [B:18:0x0084, B:69:0x0231] A[DONT_GENERATE, DONT_INLINE]
  0x0235: PHI (r3v12 java.util.zip.CRC32) = (r3v11 java.util.zip.CRC32), (r3v13 java.util.zip.CRC32) binds: [B:18:0x0084, B:69:0x0231] A[DONT_GENERATE, DONT_INLINE]
  0x0235: PHI (r5v17 java.lang.Object) = (r5v16 java.lang.Object), (r5v24 java.lang.Object) binds: [B:18:0x0084, B:69:0x0231] A[DONT_GENERATE, DONT_INLINE]
  0x0235: PHI (r7v20 io.ktor.utils.io.WriterScope) = (r7v19 io.ktor.utils.io.WriterScope), (r7v21 io.ktor.utils.io.WriterScope) binds: [B:18:0x0084, B:69:0x0231] A[DONT_GENERATE, DONT_INLINE]
  0x0235: PHI (r8v22 java.util.zip.Inflater) = (r8v20 java.util.zip.Inflater), (r8v23 java.util.zip.Inflater) binds: [B:18:0x0084, B:69:0x0231] A[DONT_GENERATE, DONT_INLINE]
  0x0235: PHI (r9v25 java.nio.ByteBuffer) = (r9v22 java.nio.ByteBuffer), (r9v26 java.nio.ByteBuffer) binds: [B:18:0x0084, B:69:0x0231] A[DONT_GENERATE, DONT_INLINE]
  0x0235: PHI (r10v22 java.nio.ByteBuffer) = (r10v19 java.nio.ByteBuffer), (r10v23 java.nio.ByteBuffer) binds: [B:18:0x0084, B:69:0x0231] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x0038, blocks: (B:7:0x0030, B:94:0x02d8, B:88:0x02b1, B:90:0x02b7, B:95:0x02ef, B:97:0x02f3, B:99:0x02fb, B:101:0x031b, B:104:0x0320, B:105:0x0344, B:106:0x0345, B:107:0x034c, B:108:0x034d, B:109:0x0370, B:110:0x0371, B:114:0x038b, B:115:0x0392, B:74:0x024f, B:76:0x0255, B:78:0x025b, B:84:0x02a0, B:65:0x0212, B:68:0x021c, B:71:0x0235, B:73:0x023d, B:85:0x02a5, B:87:0x02ab, B:116:0x0393, B:17:0x0081, B:64:0x0209), top: B:125:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:73:0x023d A[Catch: all -> 0x0038, TryCatch #2 {all -> 0x0038, blocks: (B:7:0x0030, B:94:0x02d8, B:88:0x02b1, B:90:0x02b7, B:95:0x02ef, B:97:0x02f3, B:99:0x02fb, B:101:0x031b, B:104:0x0320, B:105:0x0344, B:106:0x0345, B:107:0x034c, B:108:0x034d, B:109:0x0370, B:110:0x0371, B:114:0x038b, B:115:0x0392, B:74:0x024f, B:76:0x0255, B:78:0x025b, B:84:0x02a0, B:65:0x0212, B:68:0x021c, B:71:0x0235, B:73:0x023d, B:85:0x02a5, B:87:0x02ab, B:116:0x0393, B:17:0x0081, B:64:0x0209), top: B:125:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:76:0x0255 A[Catch: all -> 0x0038, TryCatch #2 {all -> 0x0038, blocks: (B:7:0x0030, B:94:0x02d8, B:88:0x02b1, B:90:0x02b7, B:95:0x02ef, B:97:0x02f3, B:99:0x02fb, B:101:0x031b, B:104:0x0320, B:105:0x0344, B:106:0x0345, B:107:0x034c, B:108:0x034d, B:109:0x0370, B:110:0x0371, B:114:0x038b, B:115:0x0392, B:74:0x024f, B:76:0x0255, B:78:0x025b, B:84:0x02a0, B:65:0x0212, B:68:0x021c, B:71:0x0235, B:73:0x023d, B:85:0x02a5, B:87:0x02ab, B:116:0x0393, B:17:0x0081, B:64:0x0209), top: B:125:0x0009 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x023b -> B:65:0x0212). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x023d -> B:74:0x024f). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x027c -> B:82:0x0284). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:93:0x02d7 -> B:94:0x02d8). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.x23
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 956
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.EncodersJvmKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: io.ktor.util.EncodersJvmKt$inflateTo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.util.EncodersJvmKt", f = "EncodersJvm.kt", l = {171}, m = "inflateTo")
    public static final class C04501 extends yk6 {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C04501(Continuation<? super C04501> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return EncodersJvmKt.inflateTo(null, null, null, null, this);
        }
    }

    public static final Encoder getDeflate() {
        return Deflate;
    }

    public static final Encoder getGZip() {
        return GZip;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean has(int i, int i2) {
        return (i & i2) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteReadChannel inflate(ByteReadChannel byteReadChannel, boolean z, CoroutineContext coroutineContext) {
        return ByteWriteChannelOperationsKt.writer$default((to6) z0f.b, coroutineContext, false, (Function2) new AnonymousClass1(z, byteReadChannel, null), 2, (Object) null).getChannel();
    }

    public static /* synthetic */ ByteReadChannel inflate$default(ByteReadChannel byteReadChannel, boolean z, CoroutineContext coroutineContext, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return inflate(byteReadChannel, z, coroutineContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object inflateTo(Inflater inflater, ByteWriteChannel byteWriteChannel, ByteBuffer byteBuffer, Checksum checksum, Continuation<? super Integer> continuation) throws DataFormatException {
        C04501 c04501;
        int iInflate;
        if (continuation instanceof C04501) {
            c04501 = (C04501) continuation;
            int i = c04501.label;
            if ((i & Level.ALL_INT) != 0) {
                c04501.label = i - Level.ALL_INT;
            } else {
                c04501 = new C04501(continuation);
            }
        } else {
            c04501 = new C04501(continuation);
        }
        Object obj = c04501.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c04501.label;
        if (i2 == 0) {
            hzg.W(obj);
            byteBuffer.clear();
            iInflate = inflater.inflate(byteBuffer.array(), byteBuffer.position(), byteBuffer.remaining());
            byteBuffer.position(byteBuffer.position() + iInflate);
            byteBuffer.flip();
            DeflaterKt.updateKeepPosition(checksum, byteBuffer);
            c04501.I$0 = iInflate;
            c04501.label = 1;
            if (ByteWriteChannelOperations_jvmKt.writeFully(byteWriteChannel, byteBuffer, c04501) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iInflate = c04501.I$0;
            hzg.W(obj);
        }
        return new Integer(iInflate);
    }
}
