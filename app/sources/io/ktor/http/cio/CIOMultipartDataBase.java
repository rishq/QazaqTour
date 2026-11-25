package io.ktor.http.cio;

import ch.qos.logback.classic.Level;
import com.appsflyer.AppsFlyerProperties;
import defpackage.ct10;
import defpackage.d3s;
import defpackage.dt8;
import defpackage.hzg;
import defpackage.k530;
import defpackage.pf8;
import defpackage.sm30;
import defpackage.ssw;
import defpackage.to6;
import defpackage.vo6;
import defpackage.yk6;
import io.ktor.http.ContentDisposition;
import io.ktor.http.cio.CIOMultipartDataBase;
import io.ktor.http.cio.MultipartEvent;
import io.ktor.http.content.MultiPartData;
import io.ktor.http.content.PartData;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.DeprecationKt;
import io.ktor.utils.io.InternalAPI;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@InternalAPI
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u000eH\u0096@¢\u0006\u0004\b\u0019\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00110\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lio/ktor/http/cio/CIOMultipartDataBase;", "Lio/ktor/http/content/MultiPartData;", "Lto6;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lio/ktor/utils/io/ByteReadChannel;", AppsFlyerProperties.CHANNEL, "", "contentType", "", "contentLength", "formFieldLimit", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lio/ktor/utils/io/ByteReadChannel;Ljava/lang/CharSequence;Ljava/lang/Long;J)V", "Lio/ktor/http/content/PartData;", "readPartSuspend", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/http/cio/MultipartEvent;", "event", "eventToData", "(Lio/ktor/http/cio/MultipartEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/http/cio/MultipartEvent$MultipartPart;", "part", "partToData", "(Lio/ktor/http/cio/MultipartEvent$MultipartPart;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readPart", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "previousPart", "Lio/ktor/http/content/PartData;", "Ld3s;", "events", "Ld3s;", "ktor-http-cio"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CIOMultipartDataBase implements MultiPartData, to6 {
    private final CoroutineContext coroutineContext;
    private final d3s events;
    private PartData previousPart;

    /* JADX INFO: renamed from: io.ktor.http.cio.CIOMultipartDataBase$eventToData$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.http.cio.CIOMultipartDataBase", f = "CIOMultipartDataBase.kt", l = {62}, m = "eventToData")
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
            return CIOMultipartDataBase.this.eventToData(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.CIOMultipartDataBase$partToData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.http.cio.CIOMultipartDataBase", f = "CIOMultipartDataBase.kt", l = {75, 82}, m = "partToData")
    public static final class C03811 extends yk6 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03811(Continuation<? super C03811> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return CIOMultipartDataBase.this.partToData(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.CIOMultipartDataBase$readPart$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.http.cio.CIOMultipartDataBase", f = "CIOMultipartDataBase.kt", l = {ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER, 45}, m = "readPart")
    public static final class C03821 extends yk6 {
        int label;
        /* synthetic */ Object result;

        public C03821(Continuation<? super C03821> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return CIOMultipartDataBase.this.readPart(this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.http.cio.CIOMultipartDataBase", f = "CIOMultipartDataBase.kt", l = {51, 52}, m = "readPartSuspend")
    public static final class C03831 extends yk6 {
        int label;
        /* synthetic */ Object result;

        public C03831(Continuation<? super C03831> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return CIOMultipartDataBase.this.readPartSuspend(this);
        }
    }

    public CIOMultipartDataBase(CoroutineContext coroutineContext, ByteReadChannel byteReadChannel, CharSequence charSequence, Long l, long j) {
        coroutineContext.getClass();
        byteReadChannel.getClass();
        charSequence.getClass();
        this.coroutineContext = coroutineContext;
        this.events = MultipartKt.parseMultipart(this, byteReadChannel, charSequence, l, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eventToData(MultipartEvent multipartEvent, Continuation<? super PartData> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object objPartToData = anonymousClass1.result;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                hzg.W(objPartToData);
                if (!(multipartEvent instanceof MultipartEvent.MultipartPart)) {
                    multipartEvent.release();
                    return null;
                }
                anonymousClass1.L$0 = multipartEvent;
                anonymousClass1.label = 1;
                objPartToData = partToData((MultipartEvent.MultipartPart) multipartEvent, anonymousClass1);
                if (objPartToData == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objPartToData);
            }
            return (PartData) objPartToData;
        } catch (Throwable th) {
            multipartEvent.release();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object partToData(final MultipartEvent.MultipartPart multipartPart, Continuation<? super PartData> continuation) throws Throwable {
        C03811 c03811;
        final MultipartEvent.MultipartPart multipartPart2;
        HttpHeadersMap httpHeadersMap;
        ssw sswVar;
        if (continuation instanceof C03811) {
            c03811 = (C03811) continuation;
            int i = c03811.label;
            if ((i & Level.ALL_INT) != 0) {
                c03811.label = i - Level.ALL_INT;
            } else {
                c03811 = new C03811(continuation);
            }
        } else {
            c03811 = new C03811(continuation);
        }
        Object objG = c03811.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c03811.label;
        final byte b = 2;
        final byte b2 = 1;
        if (i2 == 0) {
            hzg.W(objG);
            dt8 headers = multipartPart.getHeaders();
            c03811.L$0 = multipartPart;
            c03811.label = 1;
            objG = headers.g(c03811);
            if (objG != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            multipartPart = (MultipartEvent.MultipartPart) c03811.L$0;
            hzg.W(objG);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            httpHeadersMap = (HttpHeadersMap) c03811.L$1;
            multipartPart2 = (MultipartEvent.MultipartPart) c03811.L$0;
            hzg.W(objG);
        }
        sswVar = (ssw) objG;
        try {
            final byte b3 = 0;
            PartData.FormItem formItem = new PartData.FormItem(DeprecationKt.readText(sswVar), new Function0() { // from class: js3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    byte b4 = b3;
                    MultipartEvent.MultipartPart multipartPart3 = multipartPart2;
                    switch (b4) {
                        case 0:
                            return CIOMultipartDataBase.partToData$lambda$4$lambda$3(multipartPart3);
                        case 1:
                            return multipartPart3.getBody();
                        default:
                            return CIOMultipartDataBase.partToData$lambda$6(multipartPart3);
                    }
                }
            }, new CIOHeaders(httpHeadersMap));
            sm30.p(sswVar, null);
            return formItem;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                sm30.p(sswVar, th);
                throw th2;
            }
        }
        HttpHeadersMap httpHeadersMap2 = (HttpHeadersMap) objG;
        CharSequence charSequence = httpHeadersMap2.get("Content-Disposition");
        ContentDisposition contentDisposition = charSequence != null ? ContentDisposition.INSTANCE.parse(charSequence.toString()) : null;
        String strParameter = contentDisposition != null ? contentDisposition.parameter(ContentDisposition.Parameters.FileName) : null;
        ByteReadChannel body = multipartPart.getBody();
        if (strParameter != null) {
            return new PartData.FileItem(new Function0() { // from class: js3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    byte b4 = b2;
                    MultipartEvent.MultipartPart multipartPart3 = multipartPart;
                    switch (b4) {
                        case 0:
                            return CIOMultipartDataBase.partToData$lambda$4$lambda$3(multipartPart3);
                        case 1:
                            return multipartPart3.getBody();
                        default:
                            return CIOMultipartDataBase.partToData$lambda$6(multipartPart3);
                    }
                }
            }, new Function0() { // from class: js3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    byte b4 = b;
                    MultipartEvent.MultipartPart multipartPart3 = multipartPart;
                    switch (b4) {
                        case 0:
                            return CIOMultipartDataBase.partToData$lambda$4$lambda$3(multipartPart3);
                        case 1:
                            return multipartPart3.getBody();
                        default:
                            return CIOMultipartDataBase.partToData$lambda$6(multipartPart3);
                    }
                }
            }, new CIOHeaders(httpHeadersMap2));
        }
        c03811.L$0 = multipartPart;
        c03811.L$1 = httpHeadersMap2;
        c03811.label = 2;
        Object remaining = ByteReadChannelOperationsKt.readRemaining(body, c03811);
        if (remaining != vo6Var) {
            multipartPart2 = multipartPart;
            httpHeadersMap = httpHeadersMap2;
            objG = remaining;
            sswVar = (ssw) objG;
            final byte b4 = 0;
            PartData.FormItem formItem2 = new PartData.FormItem(DeprecationKt.readText(sswVar), new Function0() { // from class: js3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    byte b5 = b4;
                    MultipartEvent.MultipartPart multipartPart3 = multipartPart2;
                    switch (b5) {
                        case 0:
                            return CIOMultipartDataBase.partToData$lambda$4$lambda$3(multipartPart3);
                        case 1:
                            return multipartPart3.getBody();
                        default:
                            return CIOMultipartDataBase.partToData$lambda$6(multipartPart3);
                    }
                }
            }, new CIOHeaders(httpHeadersMap));
            sm30.p(sswVar, null);
            return formItem2;
        }
        return vo6Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit partToData$lambda$4$lambda$3(MultipartEvent.MultipartPart multipartPart) {
        multipartPart.release();
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit partToData$lambda$6(MultipartEvent.MultipartPart multipartPart) {
        multipartPart.release();
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0042  */
    /* JADX WARN: Code duplicated, block: B:22:0x0043 A[Catch: ClosedReceiveChannelException -> 0x0053, PHI: r7
  0x0043: PHI (r7v2 java.lang.Object) = (r7v6 java.lang.Object), (r7v1 java.lang.Object) binds: [B:20:0x0040, B:16:0x0031] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {ClosedReceiveChannelException -> 0x0053, blocks: (B:12:0x0027, B:25:0x004e, B:19:0x0038, B:22:0x0043, B:16:0x0031), top: B:29:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
    
        if (r7 == r1) goto L24;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x004b -> B:25:0x004e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object readPartSuspend(kotlin.coroutines.Continuation<? super io.ktor.http.content.PartData> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof io.ktor.http.cio.CIOMultipartDataBase.C03831
            if (r0 == 0) goto L13
            r0 = r7
            io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1 r0 = (io.ktor.http.cio.CIOMultipartDataBase.C03831) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1 r0 = new io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L35
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            defpackage.hzg.W(r7)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L53
            goto L4e
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L31:
            defpackage.hzg.W(r7)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L53
            goto L43
        L35:
            defpackage.hzg.W(r7)
        L38:
            d3s r7 = r6.events     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L53
            r0.label = r5     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L53
            java.lang.Object r7 = r7.receive(r0)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L53
            if (r7 != r1) goto L43
            goto L4d
        L43:
            io.ktor.http.cio.MultipartEvent r7 = (io.ktor.http.cio.MultipartEvent) r7     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L53
            r0.label = r4     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L53
            java.lang.Object r7 = r6.eventToData(r7, r0)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L53
            if (r7 != r1) goto L4e
        L4d:
            return r1
        L4e:
            io.ktor.http.content.PartData r7 = (io.ktor.http.content.PartData) r7     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L53
            if (r7 == 0) goto L38
            return r7
        L53:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.CIOMultipartDataBase.readPartSuspend(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.to6
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    /* JADX WARN: Code duplicated, block: B:27:0x005c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0063, code lost:
    
        if (r6 == r1) goto L30;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0063 -> B:31:0x0066). Please report as a decompilation issue!!! */
    @Override // io.ktor.http.content.MultiPartData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object readPart(kotlin.coroutines.Continuation<? super io.ktor.http.content.PartData> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof io.ktor.http.cio.CIOMultipartDataBase.C03821
            if (r0 == 0) goto L13
            r0 = r6
            io.ktor.http.cio.CIOMultipartDataBase$readPart$1 r0 = (io.ktor.http.cio.CIOMultipartDataBase.C03821) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.http.cio.CIOMultipartDataBase$readPart$1 r0 = new io.ktor.http.cio.CIOMultipartDataBase$readPart$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2a
            defpackage.hzg.W(r6)
            return r6
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r5)
            r5 = 0
            return r5
        L31:
            defpackage.hzg.W(r6)
            goto L66
        L35:
            defpackage.hzg.W(r6)
            io.ktor.http.content.PartData r6 = r5.previousPart
            if (r6 == 0) goto L45
            kotlin.jvm.functions.Function0 r6 = r6.getDispose()
            if (r6 == 0) goto L45
            r6.invoke()
        L45:
            d3s r6 = r5.events
            java.lang.Object r6 = r6.n()
            java.lang.Object r6 = defpackage.sh4.b(r6)
            io.ktor.http.cio.MultipartEvent r6 = (io.ktor.http.cio.MultipartEvent) r6
            if (r6 != 0) goto L5d
            r0.label = r3
            java.lang.Object r5 = r5.readPartSuspend(r0)
            if (r5 != r1) goto L5c
            goto L65
        L5c:
            return r5
        L5d:
            r0.label = r4
            java.lang.Object r6 = r5.eventToData(r6, r0)
            if (r6 != r1) goto L66
        L65:
            return r1
        L66:
            io.ktor.http.content.PartData r6 = (io.ktor.http.content.PartData) r6
            if (r6 == 0) goto L45
            r5.previousPart = r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.CIOMultipartDataBase.readPart(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public /* synthetic */ CIOMultipartDataBase(CoroutineContext coroutineContext, ByteReadChannel byteReadChannel, CharSequence charSequence, Long l, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineContext, byteReadChannel, charSequence, l, (i & 16) != 0 ? 65536L : j);
    }
}
