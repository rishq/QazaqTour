package io.ktor.http.cio;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.mapbox.maps.MapboxMap;
import defpackage.acr;
import defpackage.bs3;
import defpackage.cls;
import defpackage.d3s;
import defpackage.d6e;
import defpackage.fbu;
import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.t52;
import defpackage.to6;
import defpackage.vo6;
import defpackage.yk6;
import io.ktor.http.ContentType;
import io.ktor.http.cio.internals.CharArrayBuilder;
import io.ktor.http.cio.internals.UnsupportedMediaTypeExceptionCIO;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.core.StringsKt;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.EOFException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0004\u001a2\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\b\u0010\t\u001a\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u000b\u0010\f\u001a8\u0010\u000f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001c\u0010\u0012\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0000H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013\u001a1\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016*\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019\u001a;\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016*\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u001d\u001a;\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016*\u00020\u00142\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u001f\u001a\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010$\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b$\u0010%\u001a\u001f\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010)\"\u0014\u0010*\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+\"\u0014\u0010-\u001a\u00020,8\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010.\"\u0014\u0010/\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010+¨\u00060"}, d2 = {"Lbs3;", HttpHeaders.Values.BOUNDARY, "Lio/ktor/utils/io/ByteReadChannel;", "input", "Lio/ktor/utils/io/ByteWriteChannel;", "output", "", MapboxMap.QFE_LIMIT, "parsePreambleImpl", "(Lbs3;Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/http/cio/HttpHeadersMap;", "parsePartHeadersImpl", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "boundaryPrefixed", "headers", "parsePartBodyImpl", "(Lbs3;Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;Lio/ktor/http/cio/HttpHeadersMap;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prefix", "skipIfFoundReadCount", "(Lio/ktor/utils/io/ByteReadChannel;Lbs3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lto6;", "maxPartSize", "Ld3s;", "Lio/ktor/http/cio/MultipartEvent;", "parseMultipart", "(Lto6;Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/http/cio/HttpHeadersMap;J)Ld3s;", "", "contentType", "contentLength", "(Lto6;Lio/ktor/utils/io/ByteReadChannel;Ljava/lang/CharSequence;Ljava/lang/Long;J)Ld3s;", "totalLength", "(Lto6;Lbs3;Lio/ktor/utils/io/ByteReadChannel;Ljava/lang/Long;J)Ld3s;", "", "findBoundary", "(Ljava/lang/CharSequence;)I", "", "parseBoundaryInternal", "(Ljava/lang/CharSequence;)[B", "actual", "", "throwLimitExceeded", "(JJ)Ljava/lang/Void;", "CrLf", "Lbs3;", "", "PrefixChar", "B", "PrefixString", "ktor-http-cio"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MultipartKt {
    private static final bs3 CrLf = new bs3(StringsKt.toByteArray$default(ServerSentEventKt.END_OF_LINE, null, 1, null), 0);
    private static final byte PrefixChar = 45;
    private static final bs3 PrefixString = new bs3(new byte[]{PrefixChar, PrefixChar});

    /* JADX INFO: renamed from: io.ktor.http.cio.MultipartKt$parseMultipart$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lacr;", "Lio/ktor/http/cio/MultipartEvent;", "", "<anonymous>", "(Lacr;)V"}, k = 3, mv = {2, 1, 0})
    @pf8(c = "io.ktor.http.cio.MultipartKt$parseMultipart$1", f = "Multipart.kt", l = {209, 212, 215, 216, 221, 225, 232, 244, 245, 252, 252, 255, 257}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends lwx implements Function2<acr, Continuation<? super Unit>, Object> {
        final /* synthetic */ bs3 $boundaryPrefixed;
        final /* synthetic */ ByteReadChannel $input;
        final /* synthetic */ long $maxPartSize;
        final /* synthetic */ Long $totalLength;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ByteReadChannel byteReadChannel, bs3 bs3Var, long j, Long l, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$input = byteReadChannel;
            this.$boundaryPrefixed = bs3Var;
            this.$maxPartSize = j;
            this.$totalLength = l;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$input, this.$boundaryPrefixed, this.$maxPartSize, this.$totalLength, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(acr acrVar, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(acrVar, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0094 A[PHI: r0 r2 r3 r4 r5 r8 r12
  0x0094: PHI (r0v17 long) = (r0v11 long), (r0v25 long) binds: [B:18:0x0092, B:57:0x01e6] A[DONT_GENERATE, DONT_INLINE]
  0x0094: PHI (r2v18 io.ktor.utils.io.CountedByteReadChannel) = (r2v16 io.ktor.utils.io.CountedByteReadChannel), (r2v21 io.ktor.utils.io.CountedByteReadChannel) binds: [B:18:0x0092, B:57:0x01e6] A[DONT_GENERATE, DONT_INLINE]
  0x0094: PHI (r3v33 fe5) = (r3v26 fe5), (r3v36 fe5) binds: [B:18:0x0092, B:57:0x01e6] A[DONT_GENERATE, DONT_INLINE]
  0x0094: PHI (r4v18 io.ktor.utils.io.ByteChannel) = (r4v11 io.ktor.utils.io.ByteChannel), (r4v27 io.ktor.utils.io.ByteChannel) binds: [B:18:0x0092, B:57:0x01e6] A[DONT_GENERATE, DONT_INLINE]
  0x0094: PHI (r5v6 acr) = (r5v4 acr), (r5v7 acr) binds: [B:18:0x0092, B:57:0x01e6] A[DONT_GENERATE, DONT_INLINE]
  0x0094: PHI (r8v2 long) = (r8v0 long), (r8v5 long) binds: [B:18:0x0092, B:57:0x01e6] A[DONT_GENERATE, DONT_INLINE]
  0x0094: PHI (r12v5 java.lang.Object) = (r12v4 java.lang.Object), (r12v8 java.lang.Object) binds: [B:18:0x0092, B:57:0x01e6] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:24:0x00c8 A[PHI: r0 r2 r3 r8
  0x00c8: PHI (r0v26 long) = (r0v9 long), (r0v27 long) binds: [B:23:0x00bb, B:50:0x01a8] A[DONT_GENERATE, DONT_INLINE]
  0x00c8: PHI (r2v22 io.ktor.utils.io.CountedByteReadChannel) = (r2v9 io.ktor.utils.io.CountedByteReadChannel), (r2v23 io.ktor.utils.io.CountedByteReadChannel) binds: [B:23:0x00bb, B:50:0x01a8] A[DONT_GENERATE, DONT_INLINE]
  0x00c8: PHI (r3v37 acr) = (r3v21 acr), (r3v40 acr) binds: [B:23:0x00bb, B:50:0x01a8] A[DONT_GENERATE, DONT_INLINE]
  0x00c8: PHI (r8v6 long) = (r8v0 long), (r8v7 long) binds: [B:23:0x00bb, B:50:0x01a8] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:44:0x0174  */
        /* JADX WARN: Code duplicated, block: B:47:0x018f A[PHI: r0 r2 r3 r4 r8
  0x018f: PHI (r0v27 long) = (r0v8 long), (r0v28 long) binds: [B:25:0x00cb, B:45:0x018b] A[DONT_GENERATE, DONT_INLINE]
  0x018f: PHI (r2v23 io.ktor.utils.io.CountedByteReadChannel) = (r2v7 io.ktor.utils.io.CountedByteReadChannel), (r2v24 io.ktor.utils.io.CountedByteReadChannel) binds: [B:25:0x00cb, B:45:0x018b] A[DONT_GENERATE, DONT_INLINE]
  0x018f: PHI (r3v40 acr) = (r3v19 acr), (r3v41 acr) binds: [B:25:0x00cb, B:45:0x018b] A[DONT_GENERATE, DONT_INLINE]
  0x018f: PHI (r4v31 java.lang.Object) = (r4v6 java.lang.Object), (r4v38 java.lang.Object) binds: [B:25:0x00cb, B:45:0x018b] A[DONT_GENERATE, DONT_INLINE]
  0x018f: PHI (r8v7 long) = (r8v0 long), (r8v8 long) binds: [B:25:0x00cb, B:45:0x018b] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:49:0x0197  */
        /* JADX WARN: Code duplicated, block: B:55:0x01d0  */
        /* JADX WARN: Code duplicated, block: B:62:0x01f6 A[Catch: all -> 0x0225, TRY_LEAVE, TryCatch #2 {all -> 0x0225, blocks: (B:60:0x01ed, B:62:0x01f6, B:73:0x0228, B:74:0x0232), top: B:118:0x01ed }] */
        /* JADX WARN: Code duplicated, block: B:65:0x0216  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0216 -> B:114:0x0219). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.x23
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                Method dump skipped, instruction units count: 786
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.MultipartKt$parsePartBodyImpl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.http.cio.MultipartKt", f = "Multipart.kt", l = {133, 134, 134, 137}, m = "parsePartBodyImpl")
    public static final class C03891 extends yk6 {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C03891(Continuation<? super C03891> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return MultipartKt.parsePartBodyImpl(null, null, null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.MultipartKt$parsePartHeadersImpl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.http.cio.MultipartKt", f = "Multipart.kt", l = {114}, m = "parsePartHeadersImpl")
    public static final class C03901 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03901(Continuation<? super C03901> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return MultipartKt.parsePartHeadersImpl(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.MultipartKt$skipIfFoundReadCount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.http.cio.MultipartKt", f = "Multipart.kt", l = {SyslogConstants.LOG_LOCAL2}, m = "skipIfFoundReadCount")
    public static final class C03911 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03911(Continuation<? super C03911> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return MultipartKt.skipIfFoundReadCount(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0023  */
    /* JADX WARN: Code duplicated, block: B:20:0x002e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0038  */
    private static final int findBoundary(CharSequence charSequence) {
        int length = charSequence.length();
        char c = 0;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = charSequence.charAt(i2);
            if (c != 0) {
                if (c != 1) {
                    if (c != 2) {
                        if (c != 3) {
                            if (c == 4) {
                                c = 3;
                            }
                        } else if (cCharAt == '\"') {
                            i = 0;
                            c = 1;
                        } else if (cCharAt == '\\') {
                            c = 4;
                        }
                    } else if (cCharAt == '\"') {
                        c = 3;
                    } else if (cCharAt == ',') {
                        c = 0;
                    } else if (cCharAt == ';') {
                        i = 0;
                        c = 1;
                    }
                } else if (cCharAt == '=') {
                    c = 2;
                } else if (cCharAt == ';') {
                    i = 0;
                } else if (cCharAt == ',') {
                    c = 0;
                } else if (cCharAt == ' ') {
                    continue;
                } else {
                    if (i == 0 && kotlin.text.StringsKt.e0(charSequence, i2)) {
                        return i2;
                    }
                    i++;
                }
            } else if (cCharAt == ';') {
                i = 0;
                c = 1;
            }
        }
        return -1;
    }

    public static final byte[] parseBoundaryInternal(CharSequence charSequence) throws IOException {
        charSequence.getClass();
        int iFindBoundary = findBoundary(charSequence);
        if (iFindBoundary == -1) {
            k530.n("Failed to parse multipart: Content-Type's boundary parameter is missing");
            return null;
        }
        byte[] bArr = new byte[74];
        cls clsVar = new cls();
        parseBoundaryInternal$put(clsVar, bArr, HttpConstants.CR);
        parseBoundaryInternal$put(clsVar, bArr, (byte) 10);
        parseBoundaryInternal$put(clsVar, bArr, PrefixChar);
        parseBoundaryInternal$put(clsVar, bArr, PrefixChar);
        int length = charSequence.length();
        char c = 0;
        for (int i = iFindBoundary + 9; i < length; i++) {
            char cCharAt = charSequence.charAt(i);
            int i2 = cCharAt & 65535;
            if ((65535 & cCharAt) > 127) {
                String string = Integer.toString(i2, CharsKt.checkRadix(16));
                string.getClass();
                throw new IOException("Failed to parse multipart: wrong boundary byte 0x" + string + " - should be 7bit character");
            }
            if (c != 0) {
                if (c == 1) {
                    if (cCharAt == ' ' || cCharAt == ',' || cCharAt == ';') {
                        break;
                    }
                    parseBoundaryInternal$put(clsVar, bArr, (byte) i2);
                } else if (c == 2) {
                    if (cCharAt == '\"') {
                        break;
                    }
                    if (cCharAt != '\\') {
                        parseBoundaryInternal$put(clsVar, bArr, (byte) i2);
                    } else {
                        c = 3;
                    }
                } else if (c == 3) {
                    parseBoundaryInternal$put(clsVar, bArr, (byte) i2);
                    c = 2;
                }
            } else if (cCharAt == ' ') {
                continue;
            } else if (cCharAt == '\"') {
                c = 2;
            } else {
                if (cCharAt == ',' || cCharAt == ';') {
                    break;
                }
                parseBoundaryInternal$put(clsVar, bArr, (byte) i2);
                c = 1;
            }
        }
        int i3 = clsVar.b;
        if (i3 != 4) {
            return t52.j(bArr, 0, i3);
        }
        k530.n("Empty multipart boundary is not allowed");
        return null;
    }

    private static final void parseBoundaryInternal$put(cls clsVar, byte[] bArr, byte b) throws IOException {
        int i = clsVar.b;
        if (i >= bArr.length) {
            k530.n("Failed to parse multipart: boundary shouldn't be longer than 70 characters");
        } else {
            clsVar.b = i + 1;
            bArr[i] = b;
        }
    }

    public static final d3s parseMultipart(to6 to6Var, ByteReadChannel byteReadChannel, CharSequence charSequence, Long l, long j) throws UnsupportedMediaTypeExceptionCIO {
        to6Var.getClass();
        byteReadChannel.getClass();
        charSequence.getClass();
        if (ContentType.MultiPart.INSTANCE.contains(charSequence)) {
            return parseMultipart(to6Var, new bs3(parseBoundaryInternal(charSequence), 0), byteReadChannel, l, j);
        }
        throw new UnsupportedMediaTypeExceptionCIO("Failed to parse multipart: Content-Type should be multipart/* but it is " + ((Object) charSequence));
    }

    public static /* synthetic */ d3s parseMultipart$default(to6 to6Var, ByteReadChannel byteReadChannel, CharSequence charSequence, Long l, long j, int i, Object obj) {
        if ((i & 8) != 0) {
            j = Long.MAX_VALUE;
        }
        return parseMultipart(to6Var, byteReadChannel, charSequence, l, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:41:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00fe, code lost:
    
        if (r3.flush(r6) == r7) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object parsePartBodyImpl(defpackage.bs3 r19, io.ktor.utils.io.ByteReadChannel r20, io.ktor.utils.io.ByteWriteChannel r21, io.ktor.http.cio.HttpHeadersMap r22, long r23, kotlin.coroutines.Continuation<? super java.lang.Long> r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt.parsePartBodyImpl(bs3, io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel, io.ktor.http.cio.HttpHeadersMap, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object parsePartHeadersImpl(ByteReadChannel byteReadChannel, Continuation<? super HttpHeadersMap> continuation) throws Throwable {
        C03901 c03901;
        Throwable th;
        CharArrayBuilder charArrayBuilder;
        if (continuation instanceof C03901) {
            c03901 = (C03901) continuation;
            int i = c03901.label;
            if ((i & Level.ALL_INT) != 0) {
                c03901.label = i - Level.ALL_INT;
            } else {
                c03901 = new C03901(continuation);
            }
        } else {
            c03901 = new C03901(continuation);
        }
        C03901 c03902 = c03901;
        Object headers$default = c03902.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c03902.label;
        if (i2 == 0) {
            hzg.W(headers$default);
            CharArrayBuilder charArrayBuilder2 = new CharArrayBuilder(null, 1, null);
            try {
                c03902.L$0 = charArrayBuilder2;
                c03902.label = 1;
                headers$default = HttpParserKt.parseHeaders$default(byteReadChannel, charArrayBuilder2, null, c03902, 4, null);
                if (headers$default == vo6Var) {
                    return vo6Var;
                }
                charArrayBuilder = charArrayBuilder2;
            } catch (Throwable th2) {
                th = th2;
                charArrayBuilder = charArrayBuilder2;
                charArrayBuilder.release();
                throw th;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            charArrayBuilder = (CharArrayBuilder) c03902.L$0;
            try {
                hzg.W(headers$default);
            } catch (Throwable th3) {
                th = th3;
                charArrayBuilder.release();
                throw th;
            }
        }
        HttpHeadersMap httpHeadersMap = (HttpHeadersMap) headers$default;
        if (httpHeadersMap != null) {
            return httpHeadersMap;
        }
        throw new EOFException("Failed to parse multipart headers: unexpected end of stream");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object parsePreambleImpl(bs3 bs3Var, ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, long j, Continuation<? super Long> continuation) {
        return ByteReadChannelOperationsKt.readUntil(byteReadChannel, bs3Var, byteWriteChannel, j, true, continuation);
    }

    public static /* synthetic */ Object parsePreambleImpl$default(bs3 bs3Var, ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, long j, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            j = Long.MAX_VALUE;
        }
        return parsePreambleImpl(bs3Var, byteReadChannel, byteWriteChannel, j, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object skipIfFoundReadCount(ByteReadChannel byteReadChannel, bs3 bs3Var, Continuation<? super Long> continuation) {
        C03911 c03911;
        if (continuation instanceof C03911) {
            c03911 = (C03911) continuation;
            int i = c03911.label;
            if ((i & Level.ALL_INT) != 0) {
                c03911.label = i - Level.ALL_INT;
            } else {
                c03911 = new C03911(continuation);
            }
        } else {
            c03911 = new C03911(continuation);
        }
        Object objSkipIfFound = c03911.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c03911.label;
        if (i2 == 0) {
            hzg.W(objSkipIfFound);
            c03911.L$0 = bs3Var;
            c03911.label = 1;
            objSkipIfFound = ByteReadChannelOperationsKt.skipIfFound(byteReadChannel, bs3Var, c03911);
            if (objSkipIfFound == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bs3Var = (bs3) c03911.L$0;
            hzg.W(objSkipIfFound);
        }
        return new Long(((Boolean) objSkipIfFound).booleanValue() ? bs3Var.b.length : 0L);
    }

    private static final Void throwLimitExceeded(long j, long j2) throws IOException {
        throw new IOException(d6e.r(fbu.p(j, "Multipart content length exceeds limit ", " > "), "; limit is defined using 'formFieldLimit' argument", j2));
    }

    public static /* synthetic */ d3s parseMultipart$default(to6 to6Var, ByteReadChannel byteReadChannel, HttpHeadersMap httpHeadersMap, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = Long.MAX_VALUE;
        }
        return parseMultipart(to6Var, byteReadChannel, httpHeadersMap, j);
    }

    public static final d3s parseMultipart(to6 to6Var, ByteReadChannel byteReadChannel, HttpHeadersMap httpHeadersMap, long j) throws UnsupportedMediaTypeExceptionCIO {
        to6Var.getClass();
        byteReadChannel.getClass();
        httpHeadersMap.getClass();
        CharSequence charSequence = httpHeadersMap.get("Content-Type");
        if (charSequence != null) {
            CharSequence charSequence2 = httpHeadersMap.get("Content-Length");
            return parseMultipart(to6Var, byteReadChannel, charSequence, charSequence2 != null ? Long.valueOf(io.ktor.http.cio.internals.CharsKt.parseDecLong(charSequence2)) : null, j);
        }
        throw new UnsupportedMediaTypeExceptionCIO("Failed to parse multipart: no Content-Type header");
    }

    private static final d3s parseMultipart(to6 to6Var, bs3 bs3Var, ByteReadChannel byteReadChannel, Long l, long j) {
        return hzg.M(to6Var, null, 0, new AnonymousClass1(byteReadChannel, bs3Var, j, l, null), 3);
    }
}
