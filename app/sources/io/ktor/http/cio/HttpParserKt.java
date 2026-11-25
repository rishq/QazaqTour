package io.ktor.http.cio;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import com.mapbox.maps.MapView;
import defpackage.bwm;
import defpackage.d6e;
import defpackage.hzg;
import defpackage.iqc;
import defpackage.iz4;
import defpackage.k530;
import defpackage.lr6;
import defpackage.pf8;
import defpackage.vo6;
import defpackage.w52;
import defpackage.yk6;
import io.ktor.http.ContentType;
import io.ktor.http.HttpMethod;
import io.ktor.http.cio.internals.AsciiCharTree;
import io.ktor.http.cio.internals.CharArrayBuilder;
import io.ktor.http.cio.internals.CharsKt;
import io.ktor.http.cio.internals.MutableRange;
import io.ktor.http.cio.internals.TokenizerKt;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.LineEndingMode;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0011\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\b\u0010\u0004\u001a,\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0080@¢\u0006\u0004\b\b\u0010\r\u001a\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001f\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0016\u001a\u001f\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u0019\u001a\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001bH\u0002¢\u0006\u0004\b \u0010!\u001a\u001f\u0010\"\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\"\u0010#\u001a/\u0010)\u001a\u00020(2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b)\u0010*\u001a\u001f\u0010+\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b+\u0010,\u001a\u001f\u0010-\u001a\u00020(2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b-\u0010.\u001a\u001f\u0010/\u001a\u00020(2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b/\u00100\u001a\u0017\u00101\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b1\u00102\u001a\u0017\u00104\u001a\u00020(2\u0006\u00103\u001a\u00020\u000eH\u0002¢\u0006\u0004\b4\u00105\"\u0014\u00106\u001a\u00020\u001b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b6\u00107\"\u0014\u00108\u001a\u00020\u001b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b8\u00107\"\u0014\u00109\u001a\u00020\u001b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b9\u00107\"\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020&0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<\" \u0010>\u001a\u00020=8\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b>\u00107\u0012\u0004\bA\u0010B\u001a\u0004\b?\u0010@\"\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020D0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006G"}, d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "input", "Lio/ktor/http/cio/Request;", "parseRequest", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/http/cio/Response;", "parseResponse", "Lio/ktor/http/cio/HttpHeadersMap;", "parseHeaders", "Lio/ktor/http/cio/internals/CharArrayBuilder;", "builder", "Lio/ktor/http/cio/internals/MutableRange;", "range", "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/http/cio/internals/CharArrayBuilder;Lio/ktor/http/cio/internals/MutableRange;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "host", "", "validateHostHeader", "(Ljava/lang/CharSequence;)V", ContentType.Text.TYPE, "Lio/ktor/http/HttpMethod;", "parseHttpMethod", "(Ljava/lang/CharSequence;Lio/ktor/http/cio/internals/MutableRange;)Lio/ktor/http/HttpMethod;", "parseHttpMethodFull", "parseUri", "(Ljava/lang/CharSequence;Lio/ktor/http/cio/internals/MutableRange;)Ljava/lang/CharSequence;", "parseVersion", "", "parseStatusCode", "(Ljava/lang/CharSequence;Lio/ktor/http/cio/internals/MutableRange;)I", "code", "", "statusOutOfRange", "(I)Z", "parseHeaderName", "(Lio/ktor/http/cio/internals/CharArrayBuilder;Lio/ktor/http/cio/internals/MutableRange;)I", "index", "start", "", "ch", "", "parseHeaderNameFailed", "(Lio/ktor/http/cio/internals/CharArrayBuilder;IIC)Ljava/lang/Void;", "parseHeaderValue", "(Lio/ktor/http/cio/internals/CharArrayBuilder;Lio/ktor/http/cio/internals/MutableRange;)V", "noColonFound", "(Ljava/lang/CharSequence;Lio/ktor/http/cio/internals/MutableRange;)Ljava/lang/Void;", "characterIsNotAllowed", "(Ljava/lang/CharSequence;C)Ljava/lang/Void;", "isDelimiter", "(C)Z", "result", "unsupportedHttpVersion", "(Ljava/lang/CharSequence;)Ljava/lang/Void;", "HTTP_LINE_LIMIT", "I", "HTTP_STATUS_CODE_MIN_RANGE", "HTTP_STATUS_CODE_MAX_RANGE", "", "hostForbiddenSymbols", "Ljava/util/Set;", "Lio/ktor/utils/io/LineEndingMode;", "httpLineEndings", "getHttpLineEndings", "()I", "getHttpLineEndings$annotations", "()V", "Lio/ktor/http/cio/internals/AsciiCharTree;", "", "versions", "Lio/ktor/http/cio/internals/AsciiCharTree;", "ktor-http-cio"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HttpParserKt {
    private static final int HTTP_LINE_LIMIT = 8192;
    private static final int HTTP_STATUS_CODE_MAX_RANGE = 999;
    private static final int HTTP_STATUS_CODE_MIN_RANGE = 100;
    private static final Set<Character> hostForbiddenSymbols = w52.a0(new Character[]{'/', '?', '#', '@'});
    private static final int httpLineEndings;
    private static final AsciiCharTree<String> versions;

    /* JADX INFO: renamed from: io.ktor.http.cio.HttpParserKt$parseHeaders$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.http.cio.HttpParserKt", f = "HttpParser.kt", l = {106}, m = "parseHeaders")
    public static final class AnonymousClass1 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return HttpParserKt.parseHeaders(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.HttpParserKt$parseHeaders$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.http.cio.HttpParserKt", f = "HttpParser.kt", l = {122}, m = "parseHeaders")
    public static final class AnonymousClass2 extends yk6 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return HttpParserKt.parseHeaders(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.HttpParserKt$parseRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.http.cio.HttpParserKt", f = "HttpParser.kt", l = {45, MapView.DEFAULT_FPS}, m = "parseRequest")
    public static final class C03871 extends yk6 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C03871(Continuation<? super C03871> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return HttpParserKt.parseRequest(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.HttpParserKt$parseResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.http.cio.HttpParserKt", f = "HttpParser.kt", l = {81, 90}, m = "parseResponse")
    public static final class C03881 extends yk6 {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C03881(Continuation<? super C03881> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return HttpParserKt.parseResponse(null, this);
        }
    }

    static {
        LineEndingMode.Companion companion = LineEndingMode.INSTANCE;
        httpLineEndings = LineEndingMode.m532plus1TerO4(companion.m537getCRLFf0jXZW8(), companion.m538getLFf0jXZW8());
        versions = AsciiCharTree.INSTANCE.build(iz4.j("HTTP/1.0", "HTTP/1.1"));
    }

    private static final Void characterIsNotAllowed(CharSequence charSequence, char c) {
        throw new ParserException("Character with code " + (c & 255) + " is not allowed in header names, \n" + ((Object) charSequence));
    }

    public static final int getHttpLineEndings() {
        return httpLineEndings;
    }

    private static final boolean isDelimiter(char c) {
        return Intrinsics.g(c, 32) <= 0 || StringsKt.M("\"(),/:;<=>?@[\\]{}", c);
    }

    private static final Void noColonFound(CharSequence charSequence, MutableRange mutableRange) {
        throw new ParserException("No colon in HTTP header in " + charSequence.subSequence(mutableRange.getStart(), mutableRange.getEnd()).toString() + " in builder: \n" + ((Object) charSequence));
    }

    public static final int parseHeaderName(CharArrayBuilder charArrayBuilder, MutableRange mutableRange) {
        charArrayBuilder.getClass();
        mutableRange.getClass();
        int end = mutableRange.getEnd();
        for (int start = mutableRange.getStart(); start < end; start++) {
            char cCharAt = charArrayBuilder.charAt(start);
            if (cCharAt == ':' && start != mutableRange.getStart()) {
                mutableRange.setStart(start + 1);
                return start;
            }
            if (isDelimiter(cCharAt)) {
                parseHeaderNameFailed(charArrayBuilder, start, mutableRange.getStart(), cCharAt);
                lr6.f();
                return 0;
            }
        }
        noColonFound(charArrayBuilder, mutableRange);
        lr6.f();
        return 0;
    }

    private static final Void parseHeaderNameFailed(CharArrayBuilder charArrayBuilder, int i, int i2, char c) {
        if (c == ':') {
            throw new ParserException("Empty header names are not allowed as per RFC7230.");
        }
        if (i == i2) {
            throw new ParserException("Multiline headers via line folding is not supported since it is deprecated as per RFC7230.");
        }
        characterIsNotAllowed(charArrayBuilder, c);
        throw new KotlinNothingValueException();
    }

    public static final void parseHeaderValue(CharArrayBuilder charArrayBuilder, MutableRange mutableRange) {
        charArrayBuilder.getClass();
        mutableRange.getClass();
        int start = mutableRange.getStart();
        int end = mutableRange.getEnd();
        int iSkipSpacesAndHorizontalTabs = TokenizerKt.skipSpacesAndHorizontalTabs(charArrayBuilder, start, end);
        if (iSkipSpacesAndHorizontalTabs >= end) {
            mutableRange.setStart(end);
            return;
        }
        int i = iSkipSpacesAndHorizontalTabs;
        int i2 = i;
        while (i < end) {
            char cCharAt = charArrayBuilder.charAt(i);
            if (cCharAt != '\t') {
                if (cCharAt == '\n' || cCharAt == '\r') {
                    characterIsNotAllowed(charArrayBuilder, cCharAt);
                    lr6.f();
                    return;
                } else if (cCharAt != ' ') {
                    i2 = i;
                }
            }
            i++;
        }
        mutableRange.setStart(iSkipSpacesAndHorizontalTabs);
        mutableRange.setEnd(i2 + 1);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0064 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX WARN: Code duplicated, block: B:25:0x0071 A[Catch: all -> 0x0075, TryCatch #2 {all -> 0x0075, blocks: (B:23:0x0069, B:25:0x0071, B:29:0x0078, B:32:0x008c, B:33:0x00ac, B:34:0x00b3, B:35:0x00b4, B:37:0x00c0), top: B:47:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0078 A[Catch: all -> 0x0075, TryCatch #2 {all -> 0x0075, blocks: (B:23:0x0069, B:25:0x0071, B:29:0x0078, B:32:0x008c, B:33:0x00ac, B:34:0x00b3, B:35:0x00b4, B:37:0x00c0), top: B:47:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x008c A[Catch: all -> 0x0075, TryCatch #2 {all -> 0x0075, blocks: (B:23:0x0069, B:25:0x0071, B:29:0x0078, B:32:0x008c, B:33:0x00ac, B:34:0x00b3, B:35:0x00b4, B:37:0x00c0), top: B:47:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0065 -> B:47:0x0069). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object parseHeaders(io.ktor.utils.io.ByteReadChannel r11, io.ktor.http.cio.internals.CharArrayBuilder r12, io.ktor.http.cio.internals.MutableRange r13, kotlin.coroutines.Continuation<? super io.ktor.http.cio.HttpHeadersMap> r14) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.HttpParserKt.parseHeaders(io.ktor.utils.io.ByteReadChannel, io.ktor.http.cio.internals.CharArrayBuilder, io.ktor.http.cio.internals.MutableRange, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object parseHeaders$default(ByteReadChannel byteReadChannel, CharArrayBuilder charArrayBuilder, MutableRange mutableRange, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            mutableRange = new MutableRange(0, 0);
        }
        return parseHeaders(byteReadChannel, charArrayBuilder, mutableRange, continuation);
    }

    private static final HttpMethod parseHttpMethod(CharSequence charSequence, MutableRange mutableRange) {
        TokenizerKt.skipSpaces(charSequence, mutableRange);
        HttpMethod httpMethod = (HttpMethod) CollectionsKt.z0(AsciiCharTree.search$default(CharsKt.getDefaultHttpMethods(), charSequence, mutableRange.getStart(), mutableRange.getEnd(), false, new iqc((byte) 27), 8, null));
        if (httpMethod == null) {
            return parseHttpMethodFull(charSequence, mutableRange);
        }
        mutableRange.setStart(httpMethod.getValue().length() + mutableRange.getStart());
        return httpMethod;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean parseHttpMethod$lambda$1(char c, int i) {
        return c == ' ';
    }

    private static final HttpMethod parseHttpMethodFull(CharSequence charSequence, MutableRange mutableRange) {
        return new HttpMethod(TokenizerKt.nextToken(charSequence, mutableRange).toString());
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0085  */
    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    /* JADX WARN: Code duplicated, block: B:32:0x0091 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0092 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:13:0x0037, B:30:0x0089, B:33:0x0092, B:35:0x00a3, B:37:0x00bc, B:39:0x00c2, B:41:0x00c8, B:52:0x00ee, B:53:0x00f5, B:54:0x00f6, B:55:0x00fd, B:56:0x00fe, B:57:0x0124, B:26:0x0073), top: B:61:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a3 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:13:0x0037, B:30:0x0089, B:33:0x0092, B:35:0x00a3, B:37:0x00bc, B:39:0x00c2, B:41:0x00c8, B:52:0x00ee, B:53:0x00f5, B:54:0x00f6, B:55:0x00fd, B:56:0x00fe, B:57:0x0124, B:26:0x0073), top: B:61:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00bc A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:13:0x0037, B:30:0x0089, B:33:0x0092, B:35:0x00a3, B:37:0x00bc, B:39:0x00c2, B:41:0x00c8, B:52:0x00ee, B:53:0x00f5, B:54:0x00f6, B:55:0x00fd, B:56:0x00fe, B:57:0x0124, B:26:0x0073), top: B:61:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c2 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:13:0x0037, B:30:0x0089, B:33:0x0092, B:35:0x00a3, B:37:0x00bc, B:39:0x00c2, B:41:0x00c8, B:52:0x00ee, B:53:0x00f5, B:54:0x00f6, B:55:0x00fd, B:56:0x00fe, B:57:0x0124, B:26:0x0073), top: B:61:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c8 A[Catch: all -> 0x0040, TRY_LEAVE, TryCatch #0 {all -> 0x0040, blocks: (B:13:0x0037, B:30:0x0089, B:33:0x0092, B:35:0x00a3, B:37:0x00bc, B:39:0x00c2, B:41:0x00c8, B:52:0x00ee, B:53:0x00f5, B:54:0x00f6, B:55:0x00fd, B:56:0x00fe, B:57:0x0124, B:26:0x0073), top: B:61:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e5 A[Catch: all -> 0x00eb, TRY_LEAVE, TryCatch #1 {all -> 0x00eb, blocks: (B:45:0x00df, B:48:0x00e5), top: B:62:0x00df }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ee A[Catch: all -> 0x0040, TRY_ENTER, TryCatch #0 {all -> 0x0040, blocks: (B:13:0x0037, B:30:0x0089, B:33:0x0092, B:35:0x00a3, B:37:0x00bc, B:39:0x00c2, B:41:0x00c8, B:52:0x00ee, B:53:0x00f5, B:54:0x00f6, B:55:0x00fd, B:56:0x00fe, B:57:0x0124, B:26:0x0073), top: B:61:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f6 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:13:0x0037, B:30:0x0089, B:33:0x0092, B:35:0x00a3, B:37:0x00bc, B:39:0x00c2, B:41:0x00c8, B:52:0x00ee, B:53:0x00f5, B:54:0x00f6, B:55:0x00fd, B:56:0x00fe, B:57:0x0124, B:26:0x0073), top: B:61:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00fe A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:13:0x0037, B:30:0x0089, B:33:0x0092, B:35:0x00a3, B:37:0x00bc, B:39:0x00c2, B:41:0x00c8, B:52:0x00ee, B:53:0x00f5, B:54:0x00f6, B:55:0x00fd, B:56:0x00fe, B:57:0x0124, B:26:0x0073), top: B:61:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0125  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2, types: [io.ktor.http.cio.HttpParserKt$parseRequest$1] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0086 -> B:30:0x0089). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object parseRequest(io.ktor.utils.io.ByteReadChannel r14, kotlin.coroutines.Continuation<? super io.ktor.http.cio.Request> r15) {
        /*
            Method dump skipped, instruction units count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.HttpParserKt.parseRequest(io.ktor.utils.io.ByteReadChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x008d A[Catch: all -> 0x0059, TRY_LEAVE, TryCatch #1 {all -> 0x0059, blocks: (B:20:0x0055, B:29:0x0084, B:32:0x008d), top: B:50:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cc A[Catch: all -> 0x00d3, TryCatch #0 {all -> 0x00d3, blocks: (B:36:0x00c8, B:38:0x00cc, B:42:0x00d7), top: B:48:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object parseResponse(ByteReadChannel byteReadChannel, Continuation<? super Response> continuation) throws Throwable {
        C03881 c03881;
        Throwable th;
        CharArrayBuilder charArrayBuilder;
        ByteReadChannel byteReadChannel2;
        MutableRange mutableRange;
        CharArrayBuilder charArrayBuilder2;
        CharSequence version;
        int statusCode;
        CharSequence charSequenceSubSequence;
        Object headers;
        CharSequence charSequence;
        CharArrayBuilder charArrayBuilder3;
        int i;
        CharSequence charSequence2;
        HttpHeadersMap httpHeadersMap;
        if (continuation instanceof C03881) {
            c03881 = (C03881) continuation;
            int i2 = c03881.label;
            if ((i2 & Level.ALL_INT) != 0) {
                c03881.label = i2 - Level.ALL_INT;
            } else {
                c03881 = new C03881(continuation);
            }
        } else {
            c03881 = new C03881(continuation);
        }
        Object obj = c03881.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = c03881.label;
        if (i3 == 0) {
            hzg.W(obj);
            CharArrayBuilder charArrayBuilder4 = new CharArrayBuilder(null, 1, null);
            MutableRange mutableRange2 = new MutableRange(0, 0);
            try {
                int i4 = httpLineEndings;
                c03881.L$0 = byteReadChannel;
                c03881.L$1 = charArrayBuilder4;
                c03881.L$2 = mutableRange2;
                c03881.label = 1;
                Object objM524readUTF8LineToRRvyBJ8 = ByteReadChannelOperationsKt.m524readUTF8LineToRRvyBJ8(byteReadChannel, charArrayBuilder4, 8192, i4, c03881);
                if (objM524readUTF8LineToRRvyBJ8 != vo6Var) {
                    byteReadChannel2 = byteReadChannel;
                    mutableRange = mutableRange2;
                    charArrayBuilder2 = charArrayBuilder4;
                    obj = objM524readUTF8LineToRRvyBJ8;
                    if (!((Boolean) obj).booleanValue()) {
                        return null;
                    }
                    mutableRange.setEnd(charArrayBuilder2.length());
                    version = parseVersion(charArrayBuilder2, mutableRange);
                    statusCode = parseStatusCode(charArrayBuilder2, mutableRange);
                    TokenizerKt.skipSpaces(charArrayBuilder2, mutableRange);
                    charSequenceSubSequence = charArrayBuilder2.subSequence(mutableRange.getStart(), mutableRange.getEnd());
                    mutableRange.setStart(mutableRange.getEnd());
                    c03881.L$0 = charArrayBuilder2;
                    c03881.L$1 = version;
                    c03881.L$2 = charSequenceSubSequence;
                    c03881.I$0 = statusCode;
                    c03881.label = 2;
                    headers = parseHeaders(byteReadChannel2, charArrayBuilder2, mutableRange, c03881);
                    if (headers != vo6Var) {
                        charSequence = version;
                        charArrayBuilder3 = charArrayBuilder2;
                        i = statusCode;
                        charSequence2 = charSequenceSubSequence;
                        obj = headers;
                        httpHeadersMap = (HttpHeadersMap) obj;
                        if (httpHeadersMap == null) {
                            httpHeadersMap = new HttpHeadersMap(charArrayBuilder3);
                        }
                        return new Response(charSequence, i, charSequence2, httpHeadersMap, charArrayBuilder3);
                    }
                }
                return vo6Var;
            } catch (Throwable th2) {
                th = th2;
                charArrayBuilder = charArrayBuilder4;
            }
        } else if (i3 == 1) {
            mutableRange = (MutableRange) c03881.L$2;
            charArrayBuilder2 = (CharArrayBuilder) c03881.L$1;
            byteReadChannel2 = (ByteReadChannel) c03881.L$0;
            try {
                hzg.W(obj);
                if (!((Boolean) obj).booleanValue()) {
                    return null;
                }
                mutableRange.setEnd(charArrayBuilder2.length());
                version = parseVersion(charArrayBuilder2, mutableRange);
                statusCode = parseStatusCode(charArrayBuilder2, mutableRange);
                TokenizerKt.skipSpaces(charArrayBuilder2, mutableRange);
                charSequenceSubSequence = charArrayBuilder2.subSequence(mutableRange.getStart(), mutableRange.getEnd());
                mutableRange.setStart(mutableRange.getEnd());
                c03881.L$0 = charArrayBuilder2;
                c03881.L$1 = version;
                c03881.L$2 = charSequenceSubSequence;
                c03881.I$0 = statusCode;
                c03881.label = 2;
                headers = parseHeaders(byteReadChannel2, charArrayBuilder2, mutableRange, c03881);
                if (headers != vo6Var) {
                    charSequence = version;
                    charArrayBuilder3 = charArrayBuilder2;
                    i = statusCode;
                    charSequence2 = charSequenceSubSequence;
                    obj = headers;
                    httpHeadersMap = (HttpHeadersMap) obj;
                    if (httpHeadersMap == null) {
                        httpHeadersMap = new HttpHeadersMap(charArrayBuilder3);
                    }
                    return new Response(charSequence, i, charSequence2, httpHeadersMap, charArrayBuilder3);
                }
                return vo6Var;
            } catch (Throwable th3) {
                th = th3;
                charArrayBuilder = charArrayBuilder2;
            }
        } else {
            if (i3 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i5 = c03881.I$0;
            CharSequence charSequence3 = (CharSequence) c03881.L$2;
            CharSequence charSequence4 = (CharSequence) c03881.L$1;
            charArrayBuilder = (CharArrayBuilder) c03881.L$0;
            try {
                hzg.W(obj);
                i = i5;
                charSequence2 = charSequence3;
                charSequence = charSequence4;
                charArrayBuilder3 = charArrayBuilder;
                try {
                    httpHeadersMap = (HttpHeadersMap) obj;
                    if (httpHeadersMap == null) {
                        httpHeadersMap = new HttpHeadersMap(charArrayBuilder3);
                    }
                    return new Response(charSequence, i, charSequence2, httpHeadersMap, charArrayBuilder3);
                } catch (Throwable th4) {
                    th = th4;
                    charArrayBuilder = charArrayBuilder3;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
        charArrayBuilder.release();
        throw th;
    }

    private static final int parseStatusCode(CharSequence charSequence, MutableRange mutableRange) {
        TokenizerKt.skipSpaces(charSequence, mutableRange);
        int end = mutableRange.getEnd();
        int end2 = mutableRange.getEnd();
        int i = 0;
        for (int start = mutableRange.getStart(); start < end2; start++) {
            char cCharAt = charSequence.charAt(start);
            if (cCharAt == ' ') {
                if (!statusOutOfRange(i)) {
                    end = start;
                    break;
                }
                throw new ParserException(d6e.k("Status-code must be 3-digit. Status received: ", i, CoreConstants.DOT));
            }
            if ('0' > cCharAt || cCharAt >= ':') {
                throw new NumberFormatException("Illegal digit " + cCharAt + " in status code " + charSequence.subSequence(mutableRange.getStart(), TokenizerKt.findSpaceOrEnd(charSequence, mutableRange)).toString());
            }
            i = (i * 10) + (cCharAt - '0');
        }
        mutableRange.setStart(end);
        return i;
    }

    private static final CharSequence parseUri(CharSequence charSequence, MutableRange mutableRange) {
        TokenizerKt.skipSpaces(charSequence, mutableRange);
        int start = mutableRange.getStart();
        int iFindSpaceOrEnd = TokenizerKt.findSpaceOrEnd(charSequence, mutableRange);
        int i = iFindSpaceOrEnd - start;
        if (i <= 0) {
            return "";
        }
        if (i == 1 && charSequence.charAt(start) == '/') {
            mutableRange.setStart(iFindSpaceOrEnd);
            return "/";
        }
        CharSequence charSequenceSubSequence = charSequence.subSequence(start, iFindSpaceOrEnd);
        mutableRange.setStart(iFindSpaceOrEnd);
        return charSequenceSubSequence;
    }

    private static final CharSequence parseVersion(CharSequence charSequence, MutableRange mutableRange) {
        TokenizerKt.skipSpaces(charSequence, mutableRange);
        if (mutableRange.getStart() >= mutableRange.getEnd()) {
            bwm.m(charSequence, "Failed to parse version: ");
            return null;
        }
        String str = (String) CollectionsKt.z0(AsciiCharTree.search$default(versions, charSequence, mutableRange.getStart(), mutableRange.getEnd(), false, new iqc((byte) 28), 8, null));
        if (str != null) {
            mutableRange.setStart(str.length() + mutableRange.getStart());
            return str;
        }
        unsupportedHttpVersion(TokenizerKt.nextToken(charSequence, mutableRange));
        lr6.f();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean parseVersion$lambda$3(char c, int i) {
        return c == ' ';
    }

    private static final boolean statusOutOfRange(int i) {
        return i < 100 || i > HTTP_STATUS_CODE_MAX_RANGE;
    }

    private static final Void unsupportedHttpVersion(CharSequence charSequence) {
        throw new ParserException("Unsupported HTTP version: " + ((Object) charSequence));
    }

    private static final void validateHostHeader(CharSequence charSequence) {
        if (StringsKt.O(charSequence, ServerSentEventKt.COLON)) {
            throw new ParserException("Host header with ':' should contains port: " + ((Object) charSequence));
        }
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            Set<Character> set = hostForbiddenSymbols;
            if (set.contains(Character.valueOf(cCharAt))) {
                throw new ParserException("Host cannot contain any of the following symbols: " + set);
            }
        }
    }

    public static /* synthetic */ void getHttpLineEndings$annotations() {
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object parseHeaders(ByteReadChannel byteReadChannel, Continuation<? super HttpHeadersMap> continuation) {
        AnonymousClass1 anonymousClass1;
        CharArrayBuilder charArrayBuilder;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Level.ALL_INT) != 0) {
                anonymousClass1.label = i - Level.ALL_INT;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object headers$default = anonymousClass2.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            hzg.W(headers$default);
            CharArrayBuilder charArrayBuilder2 = new CharArrayBuilder(null, 1, null);
            anonymousClass2.L$0 = charArrayBuilder2;
            anonymousClass2.label = 1;
            headers$default = parseHeaders$default(byteReadChannel, charArrayBuilder2, null, anonymousClass2, 4, null);
            if (headers$default == vo6Var) {
                return vo6Var;
            }
            charArrayBuilder = charArrayBuilder2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            charArrayBuilder = (CharArrayBuilder) anonymousClass2.L$0;
            hzg.W(headers$default);
        }
        HttpHeadersMap httpHeadersMap = (HttpHeadersMap) headers$default;
        return httpHeadersMap == null ? new HttpHeadersMap(charArrayBuilder) : httpHeadersMap;
    }
}
