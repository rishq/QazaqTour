package io.ktor.server.engine;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import defpackage.ceh;
import defpackage.d6e;
import defpackage.fbu;
import defpackage.fgh;
import defpackage.hzg;
import defpackage.k530;
import defpackage.la10;
import defpackage.ln1;
import defpackage.lwx;
import defpackage.me;
import defpackage.myh;
import defpackage.pf8;
import defpackage.pi9;
import defpackage.to6;
import defpackage.tos;
import defpackage.u8;
import defpackage.vo6;
import defpackage.wm6;
import defpackage.xvh;
import defpackage.yk6;
import defpackage.zks;
import io.ktor.http.ContentType;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.LinkHeader;
import io.ktor.http.content.OutgoingContent;
import io.ktor.server.application.ApplicationCall;
import io.ktor.server.application.PipelineCall;
import io.ktor.server.http.LinkHeaderKt;
import io.ktor.server.response.ApplicationResponsePropertiesKt;
import io.ktor.server.response.ApplicationSendPipeline;
import io.ktor.server.response.PipelineResponse;
import io.ktor.server.response.ResponseCookies;
import io.ktor.server.response.ResponseHeaders;
import io.ktor.server.response.ResponsePushBuilder;
import io.ktor.server.response.UseHttp2Push;
import io.ktor.util.AttributeKey;
import io.ktor.util.internal.ExceptionUtilsJvmKt;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelKt;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b&\u0018\u0000 G2\u00020\u0001:\u0005HIJKGB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0094@¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0017H\u0094@¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u001aH\u0094@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001dH\u0094@¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010#\u001a\u00020\t2\u0006\u0010\"\u001a\u00020!H\u0094@¢\u0006\u0004\b#\u0010$J\u0018\u0010'\u001a\u00020\t2\u0006\u0010&\u001a\u00020%H¤@¢\u0006\u0004\b'\u0010(J\u0010\u0010*\u001a\u00020)H¤@¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\t2\u0006\u0010,\u001a\u00020\fH$¢\u0006\u0004\b-\u0010\u0010J\u0017\u00100\u001a\u00020\t2\u0006\u0010/\u001a\u00020.H\u0017¢\u0006\u0004\b0\u00101R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u00104R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u00105R$\u00107\u001a\u0002062\u0006\u0010\u000f\u001a\u0002068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b7\u00109R\u001b\u0010?\u001a\u00020:8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0016\u0010@\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u00108R\u0017\u0010B\u001a\u00020A8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0014\u0010F\u001a\u0002068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u00109¨\u0006L"}, d2 = {"Lio/ktor/server/engine/BaseApplicationResponse;", "Lio/ktor/server/response/PipelineResponse;", "Lio/ktor/server/application/PipelineCall;", "call", "<init>", "(Lio/ktor/server/application/PipelineCall;)V", "", "expected", "actual", "", "ensureLength", "(JJ)V", "Lio/ktor/http/HttpStatusCode;", "status", "()Lio/ktor/http/HttpStatusCode;", "value", "(Lio/ktor/http/HttpStatusCode;)V", "Lio/ktor/http/content/OutgoingContent;", "content", "commitHeaders", "(Lio/ktor/http/content/OutgoingContent;)V", "respondOutgoingContent", "(Lio/ktor/http/content/OutgoingContent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/http/content/OutgoingContent$NoContent;", "respondNoContent", "(Lio/ktor/http/content/OutgoingContent$NoContent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/http/content/OutgoingContent$WriteChannelContent;", "respondWriteChannelContent", "(Lio/ktor/http/content/OutgoingContent$WriteChannelContent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "bytes", "respondFromBytes", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/ByteReadChannel;", "readChannel", "respondFromChannel", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/http/content/OutgoingContent$ProtocolUpgrade;", "upgrade", "respondUpgrade", "(Lio/ktor/http/content/OutgoingContent$ProtocolUpgrade;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/ByteWriteChannel;", "responseChannel", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "statusCode", "setStatus", "Lio/ktor/server/response/ResponsePushBuilder;", "builder", "push", "(Lio/ktor/server/response/ResponsePushBuilder;)V", "Lio/ktor/server/application/PipelineCall;", "getCall", "()Lio/ktor/server/application/PipelineCall;", "Lio/ktor/http/HttpStatusCode;", "", "isSent", "Z", "()Z", "Lio/ktor/server/response/ResponseCookies;", "cookies$delegate", "Lxvh;", "getCookies", "()Lio/ktor/server/response/ResponseCookies;", "cookies", "responded", "Lio/ktor/server/response/ApplicationSendPipeline;", "pipeline", "Lio/ktor/server/response/ApplicationSendPipeline;", "getPipeline", "()Lio/ktor/server/response/ApplicationSendPipeline;", "isCommitted", "Companion", "ResponseAlreadySentException", "InvalidHeaderForContent", "BodyLengthIsTooSmall", "BodyLengthIsTooLong", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseApplicationResponse implements PipelineResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0 == true ? 1 : 0);
    private static final AttributeKey<BaseApplicationResponse> EngineResponseAttributeKey;
    private final PipelineCall call;

    /* JADX INFO: renamed from: cookies$delegate, reason: from kotlin metadata */
    private final xvh cookies;
    private boolean isSent;
    private final ApplicationSendPipeline pipeline;
    private boolean responded;
    private HttpStatusCode status;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\n¨\u0006\u000b"}, d2 = {"Lio/ktor/server/engine/BaseApplicationResponse$BodyLengthIsTooLong;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "Lwm6;", "", "expected", "<init>", "(J)V", "createCopy", "()Lio/ktor/server/engine/BaseApplicationResponse$BodyLengthIsTooLong;", "J", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BodyLengthIsTooLong extends IllegalStateException implements wm6 {
        private final long expected;

        public BodyLengthIsTooLong(long j) {
            super(d6e.i(j, "Body.size is too long. Expected "));
            this.expected = j;
        }

        @Override // defpackage.wm6
        public BodyLengthIsTooLong createCopy() {
            BodyLengthIsTooLong bodyLengthIsTooLong = new BodyLengthIsTooLong(this.expected);
            ExceptionUtilsJvmKt.initCauseBridge(bodyLengthIsTooLong, this);
            return bodyLengthIsTooLong;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\b\u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000b¨\u0006\f"}, d2 = {"Lio/ktor/server/engine/BaseApplicationResponse$BodyLengthIsTooSmall;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "Lwm6;", "", "expected", "actual", "<init>", "(JJ)V", "createCopy", "()Lio/ktor/server/engine/BaseApplicationResponse$BodyLengthIsTooSmall;", "J", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BodyLengthIsTooSmall extends IllegalStateException implements wm6 {
        private final long actual;
        private final long expected;

        /* JADX WARN: Illegal instructions before constructor call */
        public BodyLengthIsTooSmall(long j, long j2) {
            StringBuilder sbP = fbu.p(j2, "Body.size is too small. Body: ", ", Content-Length: ");
            sbP.append(j);
            super(sbP.toString());
            this.expected = j;
            this.actual = j2;
        }

        @Override // defpackage.wm6
        public BodyLengthIsTooSmall createCopy() {
            BodyLengthIsTooSmall bodyLengthIsTooSmall = new BodyLengthIsTooSmall(this.expected, this.actual);
            ExceptionUtilsJvmKt.initCauseBridge(bodyLengthIsTooSmall, this);
            return bodyLengthIsTooSmall;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000b¨\u0006\f"}, d2 = {"Lio/ktor/server/engine/BaseApplicationResponse$InvalidHeaderForContent;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "Lwm6;", "", "name", "content", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "createCopy", "()Lio/ktor/server/engine/BaseApplicationResponse$InvalidHeaderForContent;", "Ljava/lang/String;", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class InvalidHeaderForContent extends IllegalStateException implements wm6 {
        private final String content;
        private final String name;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InvalidHeaderForContent(String str, String str2) {
            super("Header " + str + " is not allowed for " + str2);
            str.getClass();
            str2.getClass();
            this.name = str;
            this.content = str2;
        }

        @Override // defpackage.wm6
        public InvalidHeaderForContent createCopy() {
            InvalidHeaderForContent invalidHeaderForContent = new InvalidHeaderForContent(this.name, this.content);
            ExceptionUtilsJvmKt.initCauseBridge(invalidHeaderForContent, this);
            return invalidHeaderForContent;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/server/engine/BaseApplicationResponse$ResponseAlreadySentException;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "<init>", "()V", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ResponseAlreadySentException extends IllegalStateException {
        public ResponseAlreadySentException() {
            super("Response has already been sent");
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.engine.BaseApplicationResponse$respondFromBytes$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 1, 0})
    @pf8(c = "io.ktor.server.engine.BaseApplicationResponse$respondFromBytes$3", f = "BaseApplicationResponse.kt", l = {210, 211}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        final /* synthetic */ byte[] $bytes;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(byte[] bArr, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$bytes = bArr;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BaseApplicationResponse.this.new AnonymousClass3(this.$bytes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            ByteWriteChannel byteWriteChannel;
            byte[] bArr;
            Throwable th;
            ByteWriteChannel byteWriteChannel2;
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            try {
                if (i == 0) {
                    hzg.W(obj);
                    BaseApplicationResponse baseApplicationResponse = BaseApplicationResponse.this;
                    this.label = 1;
                    obj = baseApplicationResponse.responseChannel(this);
                    if (obj != vo6Var) {
                    }
                    return vo6Var;
                }
                if (i != 1) {
                    if (i != 2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    byteWriteChannel2 = (ByteWriteChannel) this.L$0;
                    try {
                        hzg.W(obj);
                        ByteWriteChannelKt.close(byteWriteChannel2);
                        return Unit.a;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            ByteWriteChannelOperationsKt.close(byteWriteChannel2, th);
                            throw th;
                        } catch (Throwable th3) {
                            ByteWriteChannelKt.close(byteWriteChannel2);
                            throw th3;
                        }
                    }
                }
                hzg.W(obj);
                this.L$0 = byteWriteChannel;
                this.label = 2;
                if (ByteWriteChannelOperationsKt.writeFully$default(byteWriteChannel, bArr, 0, 0, this, 6, null) != vo6Var) {
                    byteWriteChannel2 = byteWriteChannel;
                    ByteWriteChannelKt.close(byteWriteChannel2);
                    return Unit.a;
                }
                return vo6Var;
            } catch (Throwable th4) {
                th = th4;
                byteWriteChannel2 = byteWriteChannel;
                ByteWriteChannelOperationsKt.close(byteWriteChannel2, th);
                throw th;
            }
            byteWriteChannel = (ByteWriteChannel) obj;
            bArr = this.$bytes;
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.engine.BaseApplicationResponse$respondFromChannel$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.engine.BaseApplicationResponse", f = "BaseApplicationResponse.kt", l = {220, 222, 227}, m = "respondFromChannel$suspendImpl")
    public static final class AnonymousClass1 extends yk6 {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return BaseApplicationResponse.respondFromChannel$suspendImpl(BaseApplicationResponse.this, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.engine.BaseApplicationResponse$respondOutgoingContent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.engine.BaseApplicationResponse", f = "BaseApplicationResponse.kt", l = {125, 134, 142, SyslogConstants.LOG_LOCAL3, 161, 164}, m = "respondOutgoingContent$suspendImpl")
    public static final class C04081 extends yk6 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04081(Continuation<? super C04081> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return BaseApplicationResponse.respondOutgoingContent$suspendImpl(BaseApplicationResponse.this, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.engine.BaseApplicationResponse$respondWriteChannelContent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.engine.BaseApplicationResponse", f = "BaseApplicationResponse.kt", l = {181, 185}, m = "respondWriteChannelContent$suspendImpl")
    public static final class C04091 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04091(Continuation<? super C04091> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return BaseApplicationResponse.respondWriteChannelContent$suspendImpl(BaseApplicationResponse.this, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        fgh fghVarB = null;
        ceh cehVarB = tos.a.b(BaseApplicationResponse.class);
        try {
            fghVarB = tos.b(BaseApplicationResponse.class);
        } catch (Throwable unused) {
        }
        EngineResponseAttributeKey = new AttributeKey<>("EngineResponse", new TypeInfo(cehVarB, fghVarB));
    }

    public BaseApplicationResponse(PipelineCall pipelineCall) {
        pipelineCall.getClass();
        this.call = pipelineCall;
        this.cookies = myh.b(new u8(this, (byte) 26));
        ApplicationSendPipeline applicationSendPipeline = new ApplicationSendPipeline(pipelineCall.getApplication().getDevelopmentMode());
        applicationSendPipeline.resetFrom(pipelineCall.getApplication().getSendPipeline());
        this.pipeline = applicationSendPipeline;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit commitHeaders$lambda$3(zks zksVar, OutgoingContent outgoingContent, BaseApplicationResponse baseApplicationResponse, String str, List list) {
        str.getClass();
        list.getClass();
        HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
        if (Intrinsics.f(str, httpHeaders.getTransferEncoding())) {
            zksVar.b = true;
        } else if (Intrinsics.f(str, httpHeaders.getUpgrade())) {
            if (!(outgoingContent instanceof OutgoingContent.ProtocolUpgrade)) {
                throw new InvalidHeaderForContent(httpHeaders.getUpgrade(), "non-upgrading response");
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                baseApplicationResponse.getHeaders().append(str, (String) it.next(), false);
            }
            return Unit.a;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ResponseHeaders.append$default(baseApplicationResponse.getHeaders(), str, (String) it2.next(), false, 4, null);
        }
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ResponseCookies cookies_delegate$lambda$0(BaseApplicationResponse baseApplicationResponse) {
        return new ResponseCookies(baseApplicationResponse);
    }

    private final void ensureLength(long expected, long actual) {
        if (expected < actual) {
            throw new BodyLengthIsTooLong(expected);
        }
        if (expected > actual) {
            throw new BodyLengthIsTooSmall(expected, actual);
        }
    }

    public static Object respondFromBytes$suspendImpl(BaseApplicationResponse baseApplicationResponse, byte[] bArr, Continuation<? super Unit> continuation) {
        String str = baseApplicationResponse.getHeaders().get(HttpHeaders.INSTANCE.getContentLength());
        if (str != null) {
            baseApplicationResponse.ensureLength(Long.parseLong(str), bArr.length);
        }
        Object objK0 = ln1.K0(pi9.c, baseApplicationResponse.new AnonymousClass3(bArr, null), continuation);
        return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00be A[Catch: all -> 0x00e7, TRY_LEAVE, TryCatch #1 {all -> 0x00e7, blocks: (B:37:0x00b6, B:39:0x00be), top: B:56:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v3, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v7 */
    public static Object respondFromChannel$suspendImpl(BaseApplicationResponse baseApplicationResponse, ByteReadChannel byteReadChannel, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        ByteWriteChannel byteWriteChannel;
        Long l;
        ByteWriteChannel byteWriteChannel2;
        long jLongValue;
        BaseApplicationResponse baseApplicationResponse2;
        Long l2;
        long j;
        ?? r4;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Level.ALL_INT) != 0) {
                anonymousClass1.label = i - Level.ALL_INT;
            } else {
                anonymousClass1 = baseApplicationResponse.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = baseApplicationResponse.new AnonymousClass1(continuation);
        }
        Object objResponseChannel = anonymousClass1.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        ?? r2 = anonymousClass1.label;
        try {
            if (r2 == 0) {
                hzg.W(objResponseChannel);
                anonymousClass1.L$0 = baseApplicationResponse;
                anonymousClass1.L$1 = byteReadChannel;
                anonymousClass1.label = 1;
                objResponseChannel = baseApplicationResponse.responseChannel(anonymousClass1);
                if (objResponseChannel != vo6Var) {
                }
                return vo6Var;
            }
            if (r2 == 1) {
                byteReadChannel = (ByteReadChannel) anonymousClass1.L$1;
                baseApplicationResponse = (BaseApplicationResponse) anonymousClass1.L$0;
                hzg.W(objResponseChannel);
            } else {
                if (r2 == 2) {
                    Long l3 = (Long) anonymousClass1.L$3;
                    ByteWriteChannel byteWriteChannel3 = (ByteWriteChannel) anonymousClass1.L$2;
                    byteReadChannel = (ByteReadChannel) anonymousClass1.L$1;
                    BaseApplicationResponse baseApplicationResponse3 = (BaseApplicationResponse) anonymousClass1.L$0;
                    hzg.W(objResponseChannel);
                    byteWriteChannel = byteWriteChannel3;
                    l = l3;
                    baseApplicationResponse = baseApplicationResponse3;
                    byteWriteChannel2 = byteWriteChannel;
                    try {
                        jLongValue = ((Number) objResponseChannel).longValue();
                        r4 = byteWriteChannel2;
                        if (l != null) {
                            anonymousClass1.L$0 = baseApplicationResponse;
                            anonymousClass1.L$1 = byteWriteChannel2;
                            anonymousClass1.L$2 = l;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.J$0 = jLongValue;
                            anonymousClass1.label = 3;
                            objResponseChannel = ByteReadChannelOperationsKt.discard(byteReadChannel, 1L, anonymousClass1);
                            if (objResponseChannel != vo6Var) {
                                baseApplicationResponse2 = baseApplicationResponse;
                                l2 = l;
                                r2 = byteWriteChannel2;
                                j = jLongValue;
                            }
                            return vo6Var;
                        }
                        ByteWriteChannelKt.close(r4);
                        return Unit.a;
                    } catch (Throwable th) {
                        th = th;
                        r2 = byteWriteChannel2;
                        try {
                            ByteWriteChannelOperationsKt.close(r2, th);
                            throw th;
                        } catch (Throwable th2) {
                            ByteWriteChannelKt.close(r2);
                            throw th2;
                        }
                    }
                }
                if (r2 != 3) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = anonymousClass1.J$0;
                l2 = (Long) anonymousClass1.L$2;
                ByteWriteChannel byteWriteChannel4 = (ByteWriteChannel) anonymousClass1.L$1;
                baseApplicationResponse2 = (BaseApplicationResponse) anonymousClass1.L$0;
                hzg.W(objResponseChannel);
                r2 = byteWriteChannel4;
            }
            baseApplicationResponse2.ensureLength(l2.longValue(), j + ((Number) objResponseChannel).longValue());
            r4 = r2;
            ByteWriteChannelKt.close(r4);
            return Unit.a;
            ByteWriteChannel byteWriteChannel5 = (ByteWriteChannel) objResponseChannel;
            String str = baseApplicationResponse.getHeaders().get(HttpHeaders.INSTANCE.getContentLength());
            Long l4 = str != null ? new Long(Long.parseLong(str)) : null;
            la10 la10Var = pi9.c;
            BaseApplicationResponse$respondFromChannel$2$copied$1 baseApplicationResponse$respondFromChannel$2$copied$1 = new BaseApplicationResponse$respondFromChannel$2$copied$1(byteReadChannel, byteWriteChannel5, l4, null);
            anonymousClass1.L$0 = baseApplicationResponse;
            anonymousClass1.L$1 = byteReadChannel;
            anonymousClass1.L$2 = byteWriteChannel5;
            anonymousClass1.L$3 = l4;
            anonymousClass1.label = 2;
            Object objK0 = ln1.K0(la10Var, baseApplicationResponse$respondFromChannel$2$copied$1, anonymousClass1);
            if (objK0 != vo6Var) {
                byteWriteChannel = byteWriteChannel5;
                l = l4;
                objResponseChannel = objK0;
                byteWriteChannel2 = byteWriteChannel;
                jLongValue = ((Number) objResponseChannel).longValue();
                r4 = byteWriteChannel2;
                if (l != null) {
                    anonymousClass1.L$0 = baseApplicationResponse;
                    anonymousClass1.L$1 = byteWriteChannel2;
                    anonymousClass1.L$2 = l;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.J$0 = jLongValue;
                    anonymousClass1.label = 3;
                    objResponseChannel = ByteReadChannelOperationsKt.discard(byteReadChannel, 1L, anonymousClass1);
                    if (objResponseChannel != vo6Var) {
                        baseApplicationResponse2 = baseApplicationResponse;
                        l2 = l;
                        r2 = byteWriteChannel2;
                        j = jLongValue;
                        baseApplicationResponse2.ensureLength(l2.longValue(), j + ((Number) objResponseChannel).longValue());
                        r4 = r2;
                    }
                }
                ByteWriteChannelKt.close(r4);
                return Unit.a;
            }
            return vo6Var;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static /* synthetic */ Object respondNoContent$suspendImpl(BaseApplicationResponse baseApplicationResponse, OutgoingContent.NoContent noContent, Continuation<? super Unit> continuation) {
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
    
        if (r5.respondUpgrade((io.ktor.http.content.OutgoingContent.ProtocolUpgrade) r6, r0) == r1) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0071, code lost:
    
        if (r5.respondFromBytes(r7, r0) == r1) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0087, code lost:
    
        if (r5.respondWriteChannelContent((io.ktor.http.content.OutgoingContent.WriteChannelContent) r6, r0) == r1) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c5, code lost:
    
        if (r5.respondNoContent((io.ktor.http.content.OutgoingContent.NoContent) r6, r0) == r1) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00db, code lost:
    
        if (r5.respondOutgoingContent(r6, r0) == r1) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object respondOutgoingContent$suspendImpl(io.ktor.server.engine.BaseApplicationResponse r5, io.ktor.http.content.OutgoingContent r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.server.engine.BaseApplicationResponse.respondOutgoingContent$suspendImpl(io.ktor.server.engine.BaseApplicationResponse, io.ktor.http.content.OutgoingContent, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0066, code lost:
    
        if (defpackage.ln1.K0(r8, r2, r0) == r1) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [io.ktor.server.engine.BaseApplicationResponse] */
    /* JADX WARN: Type inference failed for: r6v1, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object respondWriteChannelContent$suspendImpl(io.ktor.server.engine.BaseApplicationResponse r6, io.ktor.http.content.OutgoingContent.WriteChannelContent r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            boolean r0 = r8 instanceof io.ktor.server.engine.BaseApplicationResponse.C04091
            if (r0 == 0) goto L13
            r0 = r8
            io.ktor.server.engine.BaseApplicationResponse$respondWriteChannelContent$1 r0 = (io.ktor.server.engine.BaseApplicationResponse.C04091) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.server.engine.BaseApplicationResponse$respondWriteChannelContent$1 r0 = new io.ktor.server.engine.BaseApplicationResponse$respondWriteChannelContent$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L42
            if (r2 == r5) goto L39
            if (r2 != r3) goto L33
            java.lang.Object r6 = r0.L$0
            io.ktor.utils.io.ByteWriteChannel r6 = (io.ktor.utils.io.ByteWriteChannel) r6
            defpackage.hzg.W(r8)     // Catch: java.lang.Throwable -> L2f io.ktor.utils.io.ClosedWriteChannelException -> L31
            goto L69
        L2f:
            r7 = move-exception
            goto L75
        L31:
            r7 = move-exception
            goto L6f
        L33:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r4
        L39:
            java.lang.Object r6 = r0.L$0
            r7 = r6
            io.ktor.http.content.OutgoingContent$WriteChannelContent r7 = (io.ktor.http.content.OutgoingContent.WriteChannelContent) r7
            defpackage.hzg.W(r8)
            goto L50
        L42:
            defpackage.hzg.W(r8)
            r0.L$0 = r7
            r0.label = r5
            java.lang.Object r8 = r6.responseChannel(r0)
            if (r8 != r1) goto L50
            goto L68
        L50:
            r6 = r8
            io.ktor.utils.io.ByteWriteChannel r6 = (io.ktor.utils.io.ByteWriteChannel) r6
            pi9 r8 = defpackage.pi9.a     // Catch: java.lang.Throwable -> L2f io.ktor.utils.io.ClosedWriteChannelException -> L31
            io6 r8 = io.ktor.server.engine.internal.ApplicationUtilsJvmKt.getIOBridge(r8)     // Catch: java.lang.Throwable -> L2f io.ktor.utils.io.ClosedWriteChannelException -> L31
            io.ktor.server.engine.BaseApplicationResponse$respondWriteChannelContent$2$1 r2 = new io.ktor.server.engine.BaseApplicationResponse$respondWriteChannelContent$2$1     // Catch: java.lang.Throwable -> L2f io.ktor.utils.io.ClosedWriteChannelException -> L31
            r2.<init>(r7, r6, r4)     // Catch: java.lang.Throwable -> L2f io.ktor.utils.io.ClosedWriteChannelException -> L31
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L2f io.ktor.utils.io.ClosedWriteChannelException -> L31
            r0.label = r3     // Catch: java.lang.Throwable -> L2f io.ktor.utils.io.ClosedWriteChannelException -> L31
            java.lang.Object r7 = defpackage.ln1.K0(r8, r2, r0)     // Catch: java.lang.Throwable -> L2f io.ktor.utils.io.ClosedWriteChannelException -> L31
            if (r7 != r1) goto L69
        L68:
            return r1
        L69:
            io.ktor.utils.io.ByteWriteChannelKt.close(r6)
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L6f:
            io.ktor.util.cio.ChannelWriteException r8 = new io.ktor.util.cio.ChannelWriteException     // Catch: java.lang.Throwable -> L2f
            r8.<init>(r4, r7, r5, r4)     // Catch: java.lang.Throwable -> L2f
            throw r8     // Catch: java.lang.Throwable -> L2f
        L75:
            io.ktor.utils.io.ByteWriteChannelOperationsKt.close(r6, r7)     // Catch: java.lang.Throwable -> L79
            throw r7     // Catch: java.lang.Throwable -> L79
        L79:
            r7 = move-exception
            io.ktor.utils.io.ByteWriteChannelKt.close(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.server.engine.BaseApplicationResponse.respondWriteChannelContent$suspendImpl(io.ktor.server.engine.BaseApplicationResponse, io.ktor.http.content.OutgoingContent$WriteChannelContent, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void commitHeaders(OutgoingContent content) {
        ContentType contentType;
        content.getClass();
        if (this.responded) {
            throw new ResponseAlreadySentException();
        }
        this.responded = true;
        zks zksVar = new zks();
        HttpStatusCode status = content.getStatus();
        if (status != null) {
            status(status);
            Unit unit = Unit.a;
        } else if (getStatus() == null) {
            status = HttpStatusCode.INSTANCE.getOK();
            status(status);
            Unit unit2 = Unit.a;
        }
        content.getHeaders().forEach(new me((Object) zksVar, (Object) content, (Object) this, (byte) 14));
        Long contentLength = content.getContentLength();
        if (contentLength != null) {
            getHeaders().append(HttpHeaders.INSTANCE.getContentLength(), LongKt.toStringFast(contentLength.longValue()), false);
        } else if (!zksVar.b && !(content instanceof OutgoingContent.ProtocolUpgrade)) {
            if (content instanceof OutgoingContent.NoContent) {
                getHeaders().append(HttpHeaders.INSTANCE.getContentLength(), "0", false);
            } else {
                getHeaders().append(HttpHeaders.INSTANCE.getTransferEncoding(), io.netty.handler.codec.http.HttpHeaders.Values.CHUNKED, false);
            }
        }
        ResponseHeaders headers = getHeaders();
        HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
        if (!headers.contains(httpHeaders.getContentType()) && (contentType = content.getContentType()) != null) {
            getHeaders().append(httpHeaders.getContentType(), contentType.toString(), false);
        }
        String str = this.call.getRequest().getHeaders().get(httpHeaders.getConnection());
        if (str == null || this.call.getResponse().getHeaders().contains(httpHeaders.getConnection())) {
            return;
        }
        if (str.equalsIgnoreCase("close")) {
            ApplicationResponsePropertiesKt.header(this, "Connection", "close");
        } else if (str.equalsIgnoreCase("keep-alive")) {
            ApplicationResponsePropertiesKt.header(this, "Connection", "keep-alive");
        }
    }

    @Override // io.ktor.server.response.ApplicationResponse
    public /* bridge */ /* synthetic */ ApplicationCall getCall() {
        return this.call;
    }

    @Override // io.ktor.server.response.ApplicationResponse
    public ResponseCookies getCookies() {
        return (ResponseCookies) this.cookies.getValue();
    }

    @Override // io.ktor.server.response.PipelineResponse
    public final ApplicationSendPipeline getPipeline() {
        return this.pipeline;
    }

    @Override // io.ktor.server.response.ApplicationResponse
    /* JADX INFO: renamed from: isCommitted, reason: from getter */
    public boolean getResponded() {
        return this.responded;
    }

    @Override // io.ktor.server.response.ApplicationResponse
    /* JADX INFO: renamed from: isSent, reason: from getter */
    public final boolean getIsSent() {
        return this.isSent;
    }

    @Override // io.ktor.server.response.ApplicationResponse
    @UseHttp2Push
    public void push(ResponsePushBuilder builder) {
        builder.getClass();
        LinkHeaderKt.link(this, builder.getUrl().buildString(), LinkHeader.Rel.Prefetch);
    }

    public Object respondFromBytes(byte[] bArr, Continuation<? super Unit> continuation) {
        return respondFromBytes$suspendImpl(this, bArr, continuation);
    }

    public Object respondFromChannel(ByteReadChannel byteReadChannel, Continuation<? super Unit> continuation) {
        return respondFromChannel$suspendImpl(this, byteReadChannel, continuation);
    }

    public Object respondNoContent(OutgoingContent.NoContent noContent, Continuation<? super Unit> continuation) {
        return respondNoContent$suspendImpl(this, noContent, continuation);
    }

    public Object respondOutgoingContent(OutgoingContent outgoingContent, Continuation<? super Unit> continuation) {
        return respondOutgoingContent$suspendImpl(this, outgoingContent, continuation);
    }

    public abstract Object respondUpgrade(OutgoingContent.ProtocolUpgrade protocolUpgrade, Continuation<? super Unit> continuation);

    public Object respondWriteChannelContent(OutgoingContent.WriteChannelContent writeChannelContent, Continuation<? super Unit> continuation) {
        return respondWriteChannelContent$suspendImpl(this, writeChannelContent, continuation);
    }

    public abstract Object responseChannel(Continuation<? super ByteWriteChannel> continuation);

    public abstract void setStatus(HttpStatusCode statusCode);

    @Override // io.ktor.server.response.ApplicationResponse
    public void status(HttpStatusCode value) {
        value.getClass();
        this.status = value;
        setStatus(value);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\n\u0010\r\u001a\u00060\u000bj\u0002`\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lio/ktor/server/engine/BaseApplicationResponse$Companion;", "", "<init>", "()V", "Lio/ktor/server/response/ApplicationSendPipeline;", "sendPipeline", "", "setupSendPipeline", "(Lio/ktor/server/response/ApplicationSendPipeline;)V", "Lio/ktor/server/engine/EnginePipeline;", ContentType.Application.TYPE, "Lorg/slf4j/Logger;", "Lio/ktor/util/logging/Logger;", "logger", "setupFallbackResponse$ktor_server_core", "(Lio/ktor/server/engine/EnginePipeline;Lorg/slf4j/Logger;)V", "setupFallbackResponse", "Lio/ktor/util/AttributeKey;", "Lio/ktor/server/engine/BaseApplicationResponse;", "EngineResponseAttributeKey", "Lio/ktor/util/AttributeKey;", "getEngineResponseAttributeKey", "()Lio/ktor/util/AttributeKey;", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AttributeKey<BaseApplicationResponse> getEngineResponseAttributeKey() {
            return BaseApplicationResponse.EngineResponseAttributeKey;
        }

        public final void setupFallbackResponse$ktor_server_core(EnginePipeline application, Logger logger) {
            application.getClass();
            logger.getClass();
            application.intercept(EnginePipeline.INSTANCE.getBefore(), new BaseApplicationResponse$Companion$setupFallbackResponse$1(logger, application.getDevelopmentMode(), null));
        }

        public final void setupSendPipeline(ApplicationSendPipeline sendPipeline) {
            sendPipeline.getClass();
            sendPipeline.intercept(ApplicationSendPipeline.INSTANCE.getEngine(), new BaseApplicationResponse$Companion$setupSendPipeline$1(null));
        }

        private Companion() {
        }
    }

    @Override // io.ktor.server.response.PipelineResponse, io.ktor.server.response.ApplicationResponse
    public final PipelineCall getCall() {
        return this.call;
    }

    @Override // io.ktor.server.response.ApplicationResponse
    /* JADX INFO: renamed from: status, reason: from getter */
    public HttpStatusCode getStatus() {
        return this.status;
    }
}
