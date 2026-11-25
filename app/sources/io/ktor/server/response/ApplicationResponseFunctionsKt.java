package io.ktor.server.response;

import ch.qos.logback.classic.Level;
import defpackage.ceh;
import defpackage.fgh;
import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.nzr;
import defpackage.pf8;
import defpackage.tos;
import defpackage.vo6;
import defpackage.wd1;
import defpackage.yk6;
import io.ktor.http.BadContentTypeFormatException;
import io.ktor.http.ContentType;
import io.ktor.http.ContentTypesKt;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.URLBuilder;
import io.ktor.http.Url;
import io.ktor.http.content.ByteArrayContent;
import io.ktor.http.content.ChannelWriterContent;
import io.ktor.http.content.OutgoingContent;
import io.ktor.http.content.TextContent;
import io.ktor.server.application.ApplicationCall;
import io.ktor.server.util.URLBuilderKt;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a(\u0010\u0005\u001a\u00020\u0004\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0086H¢\u0006\u0004\b\u0005\u0010\u0006\u001a$\u0010\u0007\u001a\u00020\u0004\"\u0006\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0086H¢\u0006\u0004\b\u0007\u0010\u0006\u001a0\u0010\u0005\u001a\u00020\u0004\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00028\u0000H\u0087H¢\u0006\u0004\b\n\u0010\u000b\u001a.\u0010\u0005\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00002\u0006\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u0005\u0010\u000e\u001a,\u0010\u0007\u001a\u00020\u0004\"\u0006\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00028\u0000H\u0086H¢\u0006\u0004\b\u0007\u0010\u000b\u001a&\u0010\u0013\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014\u001a&\u0010\u0013\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00152\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0013\u0010\u0016\u001a7\u0010\u0013\u001a\u00020\u0004*\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0017\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00040\u0017¢\u0006\u0002\b\u0019H\u0086H¢\u0006\u0004\b\u0013\u0010\u001b\u001aO\u0010!\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u000f2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0019\b\u0002\u0010 \u001a\u0013\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00040\u0017¢\u0006\u0002\b\u0019H\u0086@¢\u0006\u0004\b!\u0010\"\u001aJ\u0010!\u001a\u00020\u0004*\u00020\u00022\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u001c\u0010$\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0#\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0017H\u0086@¢\u0006\u0004\b!\u0010%\u001aJ\u0010'\u001a\u00020\u0004*\u00020\u00022\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u001c\u0010$\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0#\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0017H\u0086@¢\u0006\u0004\b'\u0010%\u001aO\u0010'\u001a\u00020\u0004*\u00020\u00022\u0006\u0010(\u001a\u00020&2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0019\b\u0002\u0010 \u001a\u0013\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00040\u0017¢\u0006\u0002\b\u0019H\u0086@¢\u0006\u0004\b'\u0010)\u001a@\u0010.\u001a\u00020\u0004*\u00020\u00022\u0006\u0010+\u001a\u00020*2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,H\u0086@¢\u0006\u0004\b.\u0010/\u001aa\u00103\u001a\u00020\u0004*\u00020\u00022\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,2'\u00102\u001a#\b\u0001\u0012\u0004\u0012\u000201\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040#\u0012\u0006\u0012\u0004\u0018\u00010\u000000¢\u0006\u0002\b\u0019H\u0086@¢\u0006\u0004\b3\u00104\u001a\u001b\u00105\u001a\u00020\u001d*\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b5\u00106¨\u00067"}, d2 = {"", "T", "Lio/ktor/server/application/ApplicationCall;", ContentType.Message.TYPE, "", "respond", "(Lio/ktor/server/application/ApplicationCall;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "respondNullable", "Lio/ktor/http/HttpStatusCode;", "status", "respondWithType", "(Lio/ktor/server/application/ApplicationCall;Lio/ktor/http/HttpStatusCode;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/util/reflect/TypeInfo;", "messageType", "(Lio/ktor/server/application/ApplicationCall;Lio/ktor/http/HttpStatusCode;Ljava/lang/Object;Lio/ktor/util/reflect/TypeInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", RtspHeaders.Values.URL, "", "permanent", "respondRedirect", "(Lio/ktor/server/application/ApplicationCall;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/http/Url;", "(Lio/ktor/server/application/ApplicationCall;Lio/ktor/http/Url;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "Lio/ktor/http/URLBuilder;", "Lr5c;", "block", "(Lio/ktor/server/application/ApplicationCall;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ContentType.Text.TYPE, "Lio/ktor/http/ContentType;", "contentType", "Lio/ktor/http/content/OutgoingContent;", "configure", "respondText", "(Lio/ktor/server/application/ApplicationCall;Ljava/lang/String;Lio/ktor/http/ContentType;Lio/ktor/http/HttpStatusCode;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/coroutines/Continuation;", "provider", "(Lio/ktor/server/application/ApplicationCall;Lio/ktor/http/ContentType;Lio/ktor/http/HttpStatusCode;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "respondBytes", "bytes", "(Lio/ktor/server/application/ApplicationCall;[BLio/ktor/http/ContentType;Lio/ktor/http/HttpStatusCode;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lnzr;", "source", "", "contentLength", "respondSource", "(Lio/ktor/server/application/ApplicationCall;Lnzr;Lio/ktor/http/ContentType;Lio/ktor/http/HttpStatusCode;Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lio/ktor/utils/io/ByteWriteChannel;", "producer", "respondBytesWriter", "(Lio/ktor/server/application/ApplicationCall;Lio/ktor/http/ContentType;Lio/ktor/http/HttpStatusCode;Ljava/lang/Long;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "defaultTextContentType", "(Lio/ktor/server/application/ApplicationCall;Lio/ktor/http/ContentType;)Lio/ktor/http/ContentType;", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ApplicationResponseFunctionsKt {

    /* JADX INFO: renamed from: io.ktor.server.response.ApplicationResponseFunctionsKt$respondBytes$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.response.ApplicationResponseFunctionsKt", f = "ApplicationResponseFunctions.kt", l = {169, 261}, m = "respondBytes")
    public static final class AnonymousClass1 extends yk6 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ApplicationResponseFunctionsKt.respondBytes(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.response.ApplicationResponseFunctionsKt$respondSource$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/ByteWriteChannel;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.response.ApplicationResponseFunctionsKt$respondSource$2", f = "ApplicationResponseFunctions.kt", l = {207}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends lwx implements Function2<ByteWriteChannel, Continuation<? super Unit>, Object> {
        final /* synthetic */ nzr $source;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(nzr nzrVar, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$source = nzrVar;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$source, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ByteWriteChannel byteWriteChannel, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(byteWriteChannel, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                ByteWriteChannel byteWriteChannel = (ByteWriteChannel) this.L$0;
                nzr nzrVar = this.$source;
                this.label = 1;
                if (ByteWriteChannelOperationsKt.writeBuffer(byteWriteChannel, nzrVar, this) == vo6Var) {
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

    /* JADX INFO: renamed from: io.ktor.server.response.ApplicationResponseFunctionsKt$respondText$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.response.ApplicationResponseFunctionsKt", f = "ApplicationResponseFunctions.kt", l = {151, 261}, m = "respondText")
    public static final class AnonymousClass3 extends yk6 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ApplicationResponseFunctionsKt.respondText(null, null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    public static final ContentType defaultTextContentType(ApplicationCall applicationCall, ContentType contentType) {
        ContentType contentType2;
        applicationCall.getClass();
        if (contentType == null) {
            String str = applicationCall.getResponse().getHeaders().get(HttpHeaders.INSTANCE.getContentType());
            if (str != null) {
                try {
                    contentType2 = ContentType.INSTANCE.parse(str);
                } catch (BadContentTypeFormatException unused) {
                    contentType2 = null;
                }
                contentType = contentType2;
                if (contentType == null) {
                    contentType = ContentType.Text.INSTANCE.getPlain();
                }
            } else {
                contentType = ContentType.Text.INSTANCE.getPlain();
            }
        }
        return (ContentTypesKt.charset(contentType) == null && contentType.match(ContentType.Text.INSTANCE.getAny())) ? ContentTypesKt.withCharset(contentType, Charsets.UTF_8) : contentType;
    }

    public static final Object respond(ApplicationCall applicationCall, HttpStatusCode httpStatusCode, Object obj, TypeInfo typeInfo, Continuation<? super Unit> continuation) {
        applicationCall.getResponse().status(httpStatusCode);
        Object objRespond = applicationCall.respond(obj, typeInfo, continuation);
        return objRespond == vo6.COROUTINE_SUSPENDED ? objRespond : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007a, code lost:
    
        if (r6.respond(r9, r10, r0) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object respondBytes(io.ktor.server.application.ApplicationCall r6, io.ktor.http.ContentType r7, io.ktor.http.HttpStatusCode r8, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super byte[]>, ? extends java.lang.Object> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            boolean r0 = r10 instanceof io.ktor.server.response.ApplicationResponseFunctionsKt.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            io.ktor.server.response.ApplicationResponseFunctionsKt$respondBytes$1 r0 = (io.ktor.server.response.ApplicationResponseFunctionsKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.server.response.ApplicationResponseFunctionsKt$respondBytes$1 r0 = new io.ktor.server.response.ApplicationResponseFunctionsKt$respondBytes$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L42
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2b
            defpackage.hzg.W(r10)
            goto L7d
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r5
        L31:
            java.lang.Object r6 = r0.L$2
            io.ktor.server.application.ApplicationCall r6 = (io.ktor.server.application.ApplicationCall) r6
            java.lang.Object r7 = r0.L$1
            r8 = r7
            io.ktor.http.HttpStatusCode r8 = (io.ktor.http.HttpStatusCode) r8
            java.lang.Object r7 = r0.L$0
            io.ktor.http.ContentType r7 = (io.ktor.http.ContentType) r7
            defpackage.hzg.W(r10)
            goto L54
        L42:
            defpackage.hzg.W(r10)
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r6
            r0.label = r4
            java.lang.Object r10 = r9.invoke(r0)
            if (r10 != r1) goto L54
            goto L7c
        L54:
            byte[] r10 = (byte[]) r10
            io.ktor.http.content.ByteArrayContent r9 = new io.ktor.http.content.ByteArrayContent
            r9.<init>(r10, r7, r8)
            uos r7 = defpackage.tos.a
            java.lang.Class<io.ktor.http.content.ByteArrayContent> r8 = io.ktor.http.content.ByteArrayContent.class
            ceh r7 = r7.b(r8)
            fgh r8 = defpackage.tos.b(r8)     // Catch: java.lang.Throwable -> L68
            goto L69
        L68:
            r8 = r5
        L69:
            io.ktor.util.reflect.TypeInfo r10 = new io.ktor.util.reflect.TypeInfo
            r10.<init>(r7, r8)
            r0.L$0 = r5
            r0.L$1 = r5
            r0.L$2 = r5
            r0.label = r3
            java.lang.Object r6 = r6.respond(r9, r10, r0)
            if (r6 != r1) goto L7d
        L7c:
            return r1
        L7d:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.server.response.ApplicationResponseFunctionsKt.respondBytes(io.ktor.server.application.ApplicationCall, io.ktor.http.ContentType, io.ktor.http.HttpStatusCode, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object respondBytes$default(ApplicationCall applicationCall, byte[] bArr, ContentType contentType, HttpStatusCode httpStatusCode, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            contentType = null;
        }
        if ((i & 4) != 0) {
            httpStatusCode = null;
        }
        if ((i & 8) != 0) {
            function1 = new wd1((byte) 16);
        }
        return respondBytes(applicationCall, bArr, contentType, httpStatusCode, function1, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit respondBytes$lambda$1(OutgoingContent outgoingContent) {
        outgoingContent.getClass();
        return Unit.a;
    }

    public static final Object respondBytesWriter(ApplicationCall applicationCall, ContentType contentType, HttpStatusCode httpStatusCode, Long l, Function2<? super ByteWriteChannel, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        fgh fghVarB;
        if (contentType == null) {
            contentType = ContentType.Application.INSTANCE.getOctetStream();
        }
        ChannelWriterContent channelWriterContent = new ChannelWriterContent(function2, contentType, httpStatusCode, l);
        ceh cehVarB = tos.a.b(ChannelWriterContent.class);
        try {
            fghVarB = tos.b(ChannelWriterContent.class);
        } catch (Throwable unused) {
            fghVarB = null;
        }
        Object objRespond = applicationCall.respond(channelWriterContent, new TypeInfo(cehVarB, fghVarB), continuation);
        return objRespond == vo6.COROUTINE_SUSPENDED ? objRespond : Unit.a;
    }

    public static /* synthetic */ Object respondBytesWriter$default(ApplicationCall applicationCall, ContentType contentType, HttpStatusCode httpStatusCode, Long l, Function2 function2, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            contentType = null;
        }
        if ((i & 2) != 0) {
            httpStatusCode = null;
        }
        if ((i & 4) != 0) {
            l = null;
        }
        return respondBytesWriter(applicationCall, contentType, httpStatusCode, l, function2, continuation);
    }

    public static final <T> Object respondNullable(ApplicationCall applicationCall, HttpStatusCode httpStatusCode, T t, Continuation<? super Unit> continuation) {
        applicationCall.getResponse().status(httpStatusCode);
        Intrinsics.k();
        throw null;
    }

    public static final Object respondRedirect(ApplicationCall applicationCall, String str, boolean z, Continuation<? super Unit> continuation) {
        fgh fghVarB;
        ResponseHeaders.append$default(applicationCall.getResponse().getHeaders(), HttpHeaders.INSTANCE.getLocation(), str, false, 4, null);
        HttpStatusCode.Companion companion = HttpStatusCode.INSTANCE;
        HttpStatusCode movedPermanently = z ? companion.getMovedPermanently() : companion.getFound();
        ceh cehVarB = tos.a.b(HttpStatusCode.class);
        try {
            fghVarB = tos.b(HttpStatusCode.class);
        } catch (Throwable unused) {
            fghVarB = null;
        }
        Object objRespond = applicationCall.respond(movedPermanently, new TypeInfo(cehVarB, fghVarB), continuation);
        return objRespond == vo6.COROUTINE_SUSPENDED ? objRespond : Unit.a;
    }

    private static final Object respondRedirect$$forInline(ApplicationCall applicationCall, boolean z, Function1<? super URLBuilder, Unit> function1, Continuation<? super Unit> continuation) {
        URLBuilder uRLBuilderCreateFromCall = URLBuilderKt.createFromCall(URLBuilder.INSTANCE, applicationCall);
        function1.invoke(uRLBuilderCreateFromCall);
        respondRedirect(applicationCall, uRLBuilderCreateFromCall.buildString(), z, continuation);
        return Unit.a;
    }

    public static Object respondRedirect$default(ApplicationCall applicationCall, boolean z, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        URLBuilder uRLBuilderCreateFromCall = URLBuilderKt.createFromCall(URLBuilder.INSTANCE, applicationCall);
        function1.invoke(uRLBuilderCreateFromCall);
        respondRedirect(applicationCall, uRLBuilderCreateFromCall.buildString(), z, (Continuation<? super Unit>) continuation);
        return Unit.a;
    }

    public static final Object respondSource(ApplicationCall applicationCall, nzr nzrVar, ContentType contentType, HttpStatusCode httpStatusCode, Long l, Continuation<? super Unit> continuation) {
        fgh fghVarB = null;
        ChannelWriterContent channelWriterContent = new ChannelWriterContent(new AnonymousClass2(nzrVar, null), contentType, httpStatusCode, l);
        ceh cehVarB = tos.a.b(ChannelWriterContent.class);
        try {
            fghVarB = tos.b(ChannelWriterContent.class);
        } catch (Throwable unused) {
        }
        Object objRespond = applicationCall.respond(channelWriterContent, new TypeInfo(cehVarB, fghVarB), continuation);
        return objRespond == vo6.COROUTINE_SUSPENDED ? objRespond : Unit.a;
    }

    public static /* synthetic */ Object respondSource$default(ApplicationCall applicationCall, nzr nzrVar, ContentType contentType, HttpStatusCode httpStatusCode, Long l, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            contentType = null;
        }
        if ((i & 4) != 0) {
            httpStatusCode = null;
        }
        if ((i & 8) != 0) {
            l = null;
        }
        return respondSource(applicationCall, nzrVar, contentType, httpStatusCode, l, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007f, code lost:
    
        if (r6.respond(r9, r10, r0) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object respondText(io.ktor.server.application.ApplicationCall r6, io.ktor.http.ContentType r7, io.ktor.http.HttpStatusCode r8, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super java.lang.String>, ? extends java.lang.Object> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            boolean r0 = r10 instanceof io.ktor.server.response.ApplicationResponseFunctionsKt.AnonymousClass3
            if (r0 == 0) goto L13
            r0 = r10
            io.ktor.server.response.ApplicationResponseFunctionsKt$respondText$3 r0 = (io.ktor.server.response.ApplicationResponseFunctionsKt.AnonymousClass3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.server.response.ApplicationResponseFunctionsKt$respondText$3 r0 = new io.ktor.server.response.ApplicationResponseFunctionsKt$respondText$3
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L43
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2b
            defpackage.hzg.W(r10)
            goto L82
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r5
        L31:
            java.lang.Object r6 = r0.L$2
            r8 = r6
            io.ktor.http.HttpStatusCode r8 = (io.ktor.http.HttpStatusCode) r8
            java.lang.Object r6 = r0.L$1
            r7 = r6
            io.ktor.http.ContentType r7 = (io.ktor.http.ContentType) r7
            java.lang.Object r6 = r0.L$0
            io.ktor.server.application.ApplicationCall r6 = (io.ktor.server.application.ApplicationCall) r6
            defpackage.hzg.W(r10)
            goto L55
        L43:
            defpackage.hzg.W(r10)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r8
            r0.label = r4
            java.lang.Object r10 = r9.invoke(r0)
            if (r10 != r1) goto L55
            goto L81
        L55:
            java.lang.String r10 = (java.lang.String) r10
            io.ktor.http.ContentType r7 = defaultTextContentType(r6, r7)
            io.ktor.http.content.TextContent r9 = new io.ktor.http.content.TextContent
            r9.<init>(r10, r7, r8)
            uos r7 = defpackage.tos.a
            java.lang.Class<io.ktor.http.content.TextContent> r8 = io.ktor.http.content.TextContent.class
            ceh r7 = r7.b(r8)
            fgh r8 = defpackage.tos.b(r8)     // Catch: java.lang.Throwable -> L6d
            goto L6e
        L6d:
            r8 = r5
        L6e:
            io.ktor.util.reflect.TypeInfo r10 = new io.ktor.util.reflect.TypeInfo
            r10.<init>(r7, r8)
            r0.L$0 = r5
            r0.L$1 = r5
            r0.L$2 = r5
            r0.label = r3
            java.lang.Object r6 = r6.respond(r9, r10, r0)
            if (r6 != r1) goto L82
        L81:
            return r1
        L82:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.server.response.ApplicationResponseFunctionsKt.respondText(io.ktor.server.application.ApplicationCall, io.ktor.http.ContentType, io.ktor.http.HttpStatusCode, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object respondText$default(ApplicationCall applicationCall, String str, ContentType contentType, HttpStatusCode httpStatusCode, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            contentType = null;
        }
        if ((i & 4) != 0) {
            httpStatusCode = null;
        }
        if ((i & 8) != 0) {
            function1 = new wd1((byte) 17);
        }
        return respondText(applicationCall, str, contentType, httpStatusCode, function1, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit respondText$lambda$0(OutgoingContent outgoingContent) {
        outgoingContent.getClass();
        return Unit.a;
    }

    public static final <T> Object respondWithType(ApplicationCall applicationCall, HttpStatusCode httpStatusCode, T t, Continuation<? super Unit> continuation) {
        applicationCall.getResponse().status(httpStatusCode);
        Intrinsics.k();
        throw null;
    }

    public static final <T> Object respondNullable(ApplicationCall applicationCall, T t, Continuation<? super Unit> continuation) {
        Intrinsics.k();
        throw null;
    }

    public static final <T> Object respond(ApplicationCall applicationCall, T t, Continuation<? super Unit> continuation) {
        Intrinsics.k();
        throw null;
    }

    public static /* synthetic */ Object respondRedirect$default(ApplicationCall applicationCall, Url url, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return respondRedirect(applicationCall, url, z, (Continuation<? super Unit>) continuation);
    }

    public static /* synthetic */ Object respondRedirect$default(ApplicationCall applicationCall, String str, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return respondRedirect(applicationCall, str, z, (Continuation<? super Unit>) continuation);
    }

    public static /* synthetic */ Object respondBytes$default(ApplicationCall applicationCall, ContentType contentType, HttpStatusCode httpStatusCode, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            contentType = null;
        }
        if ((i & 2) != 0) {
            httpStatusCode = null;
        }
        return respondBytes(applicationCall, contentType, httpStatusCode, function1, continuation);
    }

    public static /* synthetic */ Object respondText$default(ApplicationCall applicationCall, ContentType contentType, HttpStatusCode httpStatusCode, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            contentType = null;
        }
        if ((i & 2) != 0) {
            httpStatusCode = null;
        }
        return respondText(applicationCall, contentType, httpStatusCode, function1, continuation);
    }

    public static final Object respondRedirect(ApplicationCall applicationCall, Url url, boolean z, Continuation<? super Unit> continuation) {
        Object objRespondRedirect = respondRedirect(applicationCall, url.getUrlString(), z, continuation);
        return objRespondRedirect == vo6.COROUTINE_SUSPENDED ? objRespondRedirect : Unit.a;
    }

    public static final Object respondRedirect(ApplicationCall applicationCall, boolean z, Function1<? super URLBuilder, Unit> function1, Continuation<? super Unit> continuation) {
        URLBuilder uRLBuilderCreateFromCall = URLBuilderKt.createFromCall(URLBuilder.INSTANCE, applicationCall);
        function1.invoke(uRLBuilderCreateFromCall);
        Object objRespondRedirect = respondRedirect(applicationCall, uRLBuilderCreateFromCall.buildString(), z, continuation);
        return objRespondRedirect == vo6.COROUTINE_SUSPENDED ? objRespondRedirect : Unit.a;
    }

    public static final Object respondBytes(ApplicationCall applicationCall, byte[] bArr, ContentType contentType, HttpStatusCode httpStatusCode, Function1<? super OutgoingContent, Unit> function1, Continuation<? super Unit> continuation) {
        fgh fghVarB;
        ByteArrayContent byteArrayContent = new ByteArrayContent(bArr, contentType, httpStatusCode);
        function1.invoke(byteArrayContent);
        ceh cehVarB = tos.a.b(ByteArrayContent.class);
        try {
            fghVarB = tos.b(ByteArrayContent.class);
        } catch (Throwable unused) {
            fghVarB = null;
        }
        Object objRespond = applicationCall.respond(byteArrayContent, new TypeInfo(cehVarB, fghVarB), continuation);
        return objRespond == vo6.COROUTINE_SUSPENDED ? objRespond : Unit.a;
    }

    public static final Object respondText(ApplicationCall applicationCall, String str, ContentType contentType, HttpStatusCode httpStatusCode, Function1<? super OutgoingContent, Unit> function1, Continuation<? super Unit> continuation) {
        fgh fghVarB;
        TextContent textContent = new TextContent(str, defaultTextContentType(applicationCall, contentType), httpStatusCode);
        function1.invoke(textContent);
        ceh cehVarB = tos.a.b(TextContent.class);
        try {
            fghVarB = tos.b(TextContent.class);
        } catch (Throwable unused) {
            fghVarB = null;
        }
        Object objRespond = applicationCall.respond(textContent, new TypeInfo(cehVarB, fghVarB), continuation);
        return objRespond == vo6.COROUTINE_SUSPENDED ? objRespond : Unit.a;
    }
}
