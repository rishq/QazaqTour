package io.ktor.server.request;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import defpackage.ceh;
import defpackage.fgh;
import defpackage.hzg;
import defpackage.k530;
import defpackage.pf8;
import defpackage.ssw;
import defpackage.tos;
import defpackage.v39;
import defpackage.vo6;
import defpackage.yk6;
import io.ktor.http.BadContentTypeFormatException;
import io.ktor.http.HttpHeaders;
import io.ktor.http.LinkHeader;
import io.ktor.http.Parameters;
import io.ktor.http.content.MultiPartData;
import io.ktor.server.application.ApplicationCall;
import io.ktor.server.application.ApplicationKt;
import io.ktor.server.application.internal.TypeUtilsJvmKt;
import io.ktor.server.plugins.BadRequestException;
import io.ktor.server.plugins.CannotTransformContentToTypeException;
import io.ktor.server.plugins.ContentTransformationException;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.core.StringsKt;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\"\u0010\u0003\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u0002H\u0087H¢\u0006\u0004\b\u0003\u0010\u0004\u001a \u0010\u0005\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u0002H\u0086H¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u001e\u0010\u0006\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002H\u0086H¢\u0006\u0004\b\u0006\u0010\u0004\u001a,\u0010\u0005\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0086@¢\u0006\u0004\b\u0005\u0010\t\u001a\"\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u0005\u0010\f\u001a(\u0010\u0003\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0087@¢\u0006\u0004\b\u0003\u0010\f\u001a.\u0010\u0003\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0087@¢\u0006\u0004\b\u0003\u0010\t\u001a\u0014\u0010\u000e\u001a\u00020\r*\u00020\u0002H\u0086H¢\u0006\u0004\b\u000e\u0010\u0004\u001a\u0014\u0010\u0010\u001a\u00020\u000f*\u00020\u0002H\u0086H¢\u0006\u0004\b\u0010\u0010\u0004\u001a\u001e\u0010\u0014\u001a\u00020\u0013*\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0086H¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0014\u0010\u0017\u001a\u00020\u0016*\u00020\u0002H\u0086H¢\u0006\u0004\b\u0017\u0010\u0004\"\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a\" \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00188\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u001e\"(\u0010\u0012\u001a\u00020\u0011*\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00118F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#*\n\u0010%\"\u00020$2\u00020$¨\u0006&"}, d2 = {"", "T", "Lio/ktor/server/application/ApplicationCall;", "receiveOrNull", "(Lio/ktor/server/application/ApplicationCall;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receive", "receiveNullable", "Lceh;", LinkHeader.Parameters.Type, "(Lio/ktor/server/application/ApplicationCall;Lceh;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/util/reflect/TypeInfo;", "typeInfo", "(Lio/ktor/server/application/ApplicationCall;Lio/ktor/util/reflect/TypeInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "receiveText", "Lio/ktor/utils/io/ByteReadChannel;", "receiveChannel", "", "formFieldLimit", "Lio/ktor/http/content/MultiPartData;", "receiveMultipart", "(Lio/ktor/server/application/ApplicationCall;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/http/Parameters;", "receiveParameters", "Lio/ktor/util/AttributeKey;", "FORM_FIELD_LIMIT", "Lio/ktor/util/AttributeKey;", "Lio/ktor/server/request/DoubleReceivePreventionToken;", "DoubleReceivePreventionTokenKey", "getDoubleReceivePreventionTokenKey", "()Lio/ktor/util/AttributeKey;", "value", "getFormFieldLimit", "(Lio/ktor/server/application/ApplicationCall;)J", "setFormFieldLimit", "(Lio/ktor/server/application/ApplicationCall;J)V", "Lio/ktor/server/plugins/ContentTransformationException;", "ContentTransformationException", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ApplicationReceiveFunctionsKt {
    private static final AttributeKey<DoubleReceivePreventionToken> DoubleReceivePreventionTokenKey;
    private static final AttributeKey<Long> FORM_FIELD_LIMIT;

    /* JADX INFO: renamed from: io.ktor.server.request.ApplicationReceiveFunctionsKt$receive$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.request.ApplicationReceiveFunctionsKt", f = "ApplicationReceiveFunctions.kt", l = {SyslogConstants.LOG_ALERT}, m = "receive")
    public static final class AnonymousClass2<T> extends yk6 {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ApplicationReceiveFunctionsKt.receive((ApplicationCall) null, (ceh) null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.request.ApplicationReceiveFunctionsKt$receive$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.request.ApplicationReceiveFunctionsKt", f = "ApplicationReceiveFunctions.kt", l = {125}, m = "receive")
    public static final class AnonymousClass3<T> extends yk6 {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ApplicationReceiveFunctionsKt.receive((ApplicationCall) null, (TypeInfo) null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.request.ApplicationReceiveFunctionsKt$receiveChannel$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = SyslogConstants.LOG_LOCAL6)
    @pf8(c = "io.ktor.server.request.ApplicationReceiveFunctionsKt", f = "ApplicationReceiveFunctions.kt", l = {278}, m = "receiveChannel")
    public static final class AnonymousClass1 extends yk6 {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ApplicationReceiveFunctionsKt.receiveChannel(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.request.ApplicationReceiveFunctionsKt$receiveMultipart$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = SyslogConstants.LOG_LOCAL6)
    @pf8(c = "io.ktor.server.request.ApplicationReceiveFunctionsKt", f = "ApplicationReceiveFunctions.kt", l = {278}, m = "receiveMultipart")
    public static final class C04331 extends yk6 {
        int label;
        /* synthetic */ Object result;

        public C04331(Continuation<? super C04331> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ApplicationReceiveFunctionsKt.receiveMultipart(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.request.ApplicationReceiveFunctionsKt$receiveOrNull$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.request.ApplicationReceiveFunctionsKt", f = "ApplicationReceiveFunctions.kt", l = {143}, m = "receiveOrNull")
    public static final class C04342<T> extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04342(Continuation<? super C04342> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ApplicationReceiveFunctionsKt.receiveOrNull((ApplicationCall) null, (TypeInfo) null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.request.ApplicationReceiveFunctionsKt$receiveOrNull$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.request.ApplicationReceiveFunctionsKt", f = "ApplicationReceiveFunctions.kt", l = {165}, m = "receiveOrNull")
    public static final class C04353<T> extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04353(Continuation<? super C04353> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ApplicationReceiveFunctionsKt.receiveOrNull((ApplicationCall) null, (ceh) null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.request.ApplicationReceiveFunctionsKt$receiveParameters$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = SyslogConstants.LOG_LOCAL6)
    @pf8(c = "io.ktor.server.request.ApplicationReceiveFunctionsKt", f = "ApplicationReceiveFunctions.kt", l = {278}, m = "receiveParameters")
    public static final class C04361 extends yk6 {
        int label;
        /* synthetic */ Object result;

        public C04361(Continuation<? super C04361> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ApplicationReceiveFunctionsKt.receiveParameters(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.request.ApplicationReceiveFunctionsKt$receiveText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = SyslogConstants.LOG_LOCAL6)
    @pf8(c = "io.ktor.server.request.ApplicationReceiveFunctionsKt", f = "ApplicationReceiveFunctions.kt", l = {279, 185}, m = "receiveText")
    public static final class C04371 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04371(Continuation<? super C04371> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ApplicationReceiveFunctionsKt.receiveText(null, this);
        }
    }

    static {
        fgh fghVarB;
        ceh cehVarB = tos.a.b(Long.class);
        fgh fghVarB2 = null;
        try {
            fghVarB = tos.b(Long.TYPE);
        } catch (Throwable unused) {
            fghVarB = null;
        }
        FORM_FIELD_LIMIT = new AttributeKey<>("FormFieldLimit", new TypeInfo(cehVarB, fghVarB));
        ceh cehVarB2 = tos.a.b(DoubleReceivePreventionToken.class);
        try {
            fghVarB2 = tos.b(DoubleReceivePreventionToken.class);
        } catch (Throwable unused2) {
        }
        DoubleReceivePreventionTokenKey = new AttributeKey<>("DoubleReceivePreventionToken", new TypeInfo(cehVarB2, fghVarB2));
    }

    public static final AttributeKey<DoubleReceivePreventionToken> getDoubleReceivePreventionTokenKey() {
        return DoubleReceivePreventionTokenKey;
    }

    public static final long getFormFieldLimit(ApplicationCall applicationCall) {
        applicationCall.getClass();
        Long l = (Long) applicationCall.getAttributes().getOrNull(FORM_FIELD_LIMIT);
        return l != null ? l.longValue() : ApplicationReceiveFunctionsJvmKt.getDEFAULT_FORM_FIELD_LIMIT();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <T> Object receive(ApplicationCall applicationCall, ceh cehVar, Continuation<? super T> continuation) {
        AnonymousClass2 anonymousClass2;
        if (continuation instanceof AnonymousClass2) {
            anonymousClass2 = (AnonymousClass2) continuation;
            int i = anonymousClass2.label;
            if ((i & Level.ALL_INT) != 0) {
                anonymousClass2.label = i - Level.ALL_INT;
            } else {
                anonymousClass2 = new AnonymousClass2(continuation);
            }
        } else {
            anonymousClass2 = new AnonymousClass2(continuation);
        }
        Object objReceiveNullable = anonymousClass2.result;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            hzg.W(objReceiveNullable);
            TypeInfo typeInfo = new TypeInfo(cehVar, TypeUtilsJvmKt.starProjectedTypeBridge(cehVar));
            anonymousClass2.label = 1;
            objReceiveNullable = applicationCall.receiveNullable(typeInfo, anonymousClass2);
            if (objReceiveNullable == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objReceiveNullable);
        }
        objReceiveNullable.getClass();
        return objReceiveNullable;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object receiveChannel(ApplicationCall applicationCall, Continuation<? super ByteReadChannel> continuation) throws CannotTransformContentToTypeException {
        AnonymousClass1 anonymousClass1;
        fgh fghVarB;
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
        Object objReceiveNullable = anonymousClass1.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = anonymousClass1.label;
        fgh fghVarB2 = null;
        if (i2 == 0) {
            hzg.W(objReceiveNullable);
            ceh cehVarB = tos.a.b(ByteReadChannel.class);
            try {
                fghVarB = tos.b(ByteReadChannel.class);
            } catch (Throwable unused) {
                fghVarB = null;
            }
            TypeInfo typeInfo = new TypeInfo(cehVarB, fghVarB);
            anonymousClass1.label = 1;
            objReceiveNullable = applicationCall.receiveNullable(typeInfo, anonymousClass1);
            if (objReceiveNullable == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objReceiveNullable);
        }
        if (objReceiveNullable != null) {
            return objReceiveNullable;
        }
        ceh cehVarB2 = tos.a.b(ByteReadChannel.class);
        try {
            fghVarB2 = tos.b(ByteReadChannel.class);
        } catch (Throwable unused2) {
        }
        fgh kotlinType = new TypeInfo(cehVarB2, fghVarB2).getKotlinType();
        kotlinType.getClass();
        throw new CannotTransformContentToTypeException(kotlinType);
    }

    private static final Object receiveChannel$$forInline(ApplicationCall applicationCall, Continuation<? super ByteReadChannel> continuation) throws CannotTransformContentToTypeException {
        fgh fghVarB;
        ceh cehVarB = tos.a.b(ByteReadChannel.class);
        fgh fghVarB2 = null;
        try {
            fghVarB = tos.b(ByteReadChannel.class);
        } catch (Throwable unused) {
            fghVarB = null;
        }
        Object objReceiveNullable = applicationCall.receiveNullable(new TypeInfo(cehVarB, fghVarB), continuation);
        if (objReceiveNullable != null) {
            return objReceiveNullable;
        }
        ceh cehVarB2 = tos.a.b(ByteReadChannel.class);
        try {
            fghVarB2 = tos.b(ByteReadChannel.class);
        } catch (Throwable unused2) {
        }
        fgh kotlinType = new TypeInfo(cehVarB2, fghVarB2).getKotlinType();
        kotlinType.getClass();
        throw new CannotTransformContentToTypeException(kotlinType);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object receiveMultipart(ApplicationCall applicationCall, long j, Continuation<? super MultiPartData> continuation) throws CannotTransformContentToTypeException {
        C04331 c04331;
        fgh fghVarB;
        if (continuation instanceof C04331) {
            c04331 = (C04331) continuation;
            int i = c04331.label;
            if ((i & Level.ALL_INT) != 0) {
                c04331.label = i - Level.ALL_INT;
            } else {
                c04331 = new C04331(continuation);
            }
        } else {
            c04331 = new C04331(continuation);
        }
        Object objReceiveNullable = c04331.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c04331.label;
        fgh fghVarB2 = null;
        if (i2 == 0) {
            hzg.W(objReceiveNullable);
            if (j > 0) {
                setFormFieldLimit(applicationCall, j);
            }
            ceh cehVarB = tos.a.b(MultiPartData.class);
            try {
                fghVarB = tos.b(MultiPartData.class);
            } catch (Throwable unused) {
                fghVarB = null;
            }
            TypeInfo typeInfo = new TypeInfo(cehVarB, fghVarB);
            c04331.label = 1;
            objReceiveNullable = applicationCall.receiveNullable(typeInfo, c04331);
            if (objReceiveNullable == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objReceiveNullable);
        }
        if (objReceiveNullable != null) {
            return objReceiveNullable;
        }
        ceh cehVarB2 = tos.a.b(MultiPartData.class);
        try {
            fghVarB2 = tos.b(MultiPartData.class);
        } catch (Throwable unused2) {
        }
        fgh kotlinType = new TypeInfo(cehVarB2, fghVarB2).getKotlinType();
        kotlinType.getClass();
        throw new CannotTransformContentToTypeException(kotlinType);
    }

    private static final Object receiveMultipart$$forInline(ApplicationCall applicationCall, long j, Continuation<? super MultiPartData> continuation) throws CannotTransformContentToTypeException {
        fgh fghVarB;
        if (j > 0) {
            setFormFieldLimit(applicationCall, j);
        }
        ceh cehVarB = tos.a.b(MultiPartData.class);
        fgh fghVarB2 = null;
        try {
            fghVarB = tos.b(MultiPartData.class);
        } catch (Throwable unused) {
            fghVarB = null;
        }
        Object objReceiveNullable = applicationCall.receiveNullable(new TypeInfo(cehVarB, fghVarB), continuation);
        if (objReceiveNullable != null) {
            return objReceiveNullable;
        }
        ceh cehVarB2 = tos.a.b(MultiPartData.class);
        try {
            fghVarB2 = tos.b(MultiPartData.class);
        } catch (Throwable unused2) {
        }
        fgh kotlinType = new TypeInfo(cehVarB2, fghVarB2).getKotlinType();
        kotlinType.getClass();
        throw new CannotTransformContentToTypeException(kotlinType);
    }

    public static Object receiveMultipart$default(ApplicationCall applicationCall, long j, Continuation continuation, int i, Object obj) throws CannotTransformContentToTypeException {
        fgh fghVarB;
        if ((i & 1) != 0) {
            j = -1;
        }
        if (j > 0) {
            setFormFieldLimit(applicationCall, j);
        }
        ceh cehVarB = tos.a.b(MultiPartData.class);
        fgh fghVarB2 = null;
        try {
            fghVarB = tos.b(MultiPartData.class);
        } catch (Throwable unused) {
            fghVarB = null;
        }
        Object objReceiveNullable = applicationCall.receiveNullable(new TypeInfo(cehVarB, fghVarB), continuation);
        if (objReceiveNullable != null) {
            return objReceiveNullable;
        }
        ceh cehVarB2 = tos.a.b(MultiPartData.class);
        try {
            fghVarB2 = tos.b(MultiPartData.class);
        } catch (Throwable unused2) {
        }
        fgh kotlinType = new TypeInfo(cehVarB2, fghVarB2).getKotlinType();
        kotlinType.getClass();
        throw new CannotTransformContentToTypeException(kotlinType);
    }

    public static final <T> Object receiveNullable(ApplicationCall applicationCall, Continuation<? super T> continuation) {
        Intrinsics.k();
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @v39
    public static final <T> Object receiveOrNull(ApplicationCall applicationCall, ceh cehVar, Continuation<? super T> continuation) {
        C04353 c04353;
        if (continuation instanceof C04353) {
            c04353 = (C04353) continuation;
            int i = c04353.label;
            if ((i & Level.ALL_INT) != 0) {
                c04353.label = i - Level.ALL_INT;
            } else {
                c04353 = new C04353(continuation);
            }
        } else {
            c04353 = new C04353(continuation);
        }
        Object obj = c04353.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c04353.label;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                c04353.L$0 = applicationCall;
                c04353.label = 1;
                Object objReceive = receive(applicationCall, cehVar, c04353);
                return objReceive == vo6Var ? vo6Var : objReceive;
            }
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            return obj;
        } catch (ContentTransformationException e) {
            ApplicationKt.getLog(applicationCall.getApplication()).debug("Conversion failed, null returned", (Throwable) e);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object receiveParameters(ApplicationCall applicationCall, Continuation<? super Parameters> continuation) throws CannotTransformContentToTypeException {
        C04361 c04361;
        fgh fghVarB;
        if (continuation instanceof C04361) {
            c04361 = (C04361) continuation;
            int i = c04361.label;
            if ((i & Level.ALL_INT) != 0) {
                c04361.label = i - Level.ALL_INT;
            } else {
                c04361 = new C04361(continuation);
            }
        } else {
            c04361 = new C04361(continuation);
        }
        Object objReceiveNullable = c04361.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c04361.label;
        fgh fghVarB2 = null;
        if (i2 == 0) {
            hzg.W(objReceiveNullable);
            ceh cehVarB = tos.a.b(Parameters.class);
            try {
                fghVarB = tos.b(Parameters.class);
            } catch (Throwable unused) {
                fghVarB = null;
            }
            TypeInfo typeInfo = new TypeInfo(cehVarB, fghVarB);
            c04361.label = 1;
            objReceiveNullable = applicationCall.receiveNullable(typeInfo, c04361);
            if (objReceiveNullable == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objReceiveNullable);
        }
        if (objReceiveNullable != null) {
            return objReceiveNullable;
        }
        ceh cehVarB2 = tos.a.b(Parameters.class);
        try {
            fghVarB2 = tos.b(Parameters.class);
        } catch (Throwable unused2) {
        }
        fgh kotlinType = new TypeInfo(cehVarB2, fghVarB2).getKotlinType();
        kotlinType.getClass();
        throw new CannotTransformContentToTypeException(kotlinType);
    }

    private static final Object receiveParameters$$forInline(ApplicationCall applicationCall, Continuation<? super Parameters> continuation) throws CannotTransformContentToTypeException {
        fgh fghVarB;
        ceh cehVarB = tos.a.b(Parameters.class);
        fgh fghVarB2 = null;
        try {
            fghVarB = tos.b(Parameters.class);
        } catch (Throwable unused) {
            fghVarB = null;
        }
        Object objReceiveNullable = applicationCall.receiveNullable(new TypeInfo(cehVarB, fghVarB), continuation);
        if (objReceiveNullable != null) {
            return objReceiveNullable;
        }
        ceh cehVarB2 = tos.a.b(Parameters.class);
        try {
            fghVarB2 = tos.b(Parameters.class);
        } catch (Throwable unused2) {
        }
        fgh kotlinType = new TypeInfo(cehVarB2, fghVarB2).getKotlinType();
        kotlinType.getClass();
        throw new CannotTransformContentToTypeException(kotlinType);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007c, code lost:
    
        if (r11 == r1) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object receiveText(io.ktor.server.application.ApplicationCall r10, kotlin.coroutines.Continuation<? super java.lang.String> r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.server.request.ApplicationReceiveFunctionsKt.receiveText(io.ktor.server.application.ApplicationCall, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final Object receiveText$$forInline(ApplicationCall applicationCall, Continuation<? super String> continuation) throws CannotTransformContentToTypeException, BadRequestException {
        fgh fghVarB;
        try {
            Charset charsetContentCharset = ApplicationRequestPropertiesKt.contentCharset(applicationCall.getRequest());
            if (charsetContentCharset == null) {
                charsetContentCharset = Charsets.UTF_8;
            }
            ceh cehVarB = tos.a.b(ByteReadChannel.class);
            fgh fghVarB2 = null;
            try {
                fghVarB = tos.b(ByteReadChannel.class);
            } catch (Throwable unused) {
                fghVarB = null;
            }
            Object objReceiveNullable = applicationCall.receiveNullable(new TypeInfo(cehVarB, fghVarB), continuation);
            if (objReceiveNullable != null) {
                return StringsKt.readText$default((ssw) ByteReadChannelOperationsKt.readRemaining((ByteReadChannel) objReceiveNullable, continuation), charsetContentCharset, 0, 2, null);
            }
            ceh cehVarB2 = tos.a.b(ByteReadChannel.class);
            try {
                fghVarB2 = tos.b(ByteReadChannel.class);
            } catch (Throwable unused2) {
            }
            fgh kotlinType = new TypeInfo(cehVarB2, fghVarB2).getKotlinType();
            kotlinType.getClass();
            throw new CannotTransformContentToTypeException(kotlinType);
        } catch (BadContentTypeFormatException e) {
            throw new BadRequestException("Illegal Content-Type format: " + applicationCall.getRequest().getHeaders().get(HttpHeaders.INSTANCE.getContentType()), e);
        }
    }

    public static final void setFormFieldLimit(ApplicationCall applicationCall, long j) {
        applicationCall.getClass();
        applicationCall.getAttributes().put(FORM_FIELD_LIMIT, Long.valueOf(j));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <T> Object receive(ApplicationCall applicationCall, TypeInfo typeInfo, Continuation<? super T> continuation) {
        AnonymousClass3 anonymousClass3;
        if (continuation instanceof AnonymousClass3) {
            anonymousClass3 = (AnonymousClass3) continuation;
            int i = anonymousClass3.label;
            if ((i & Level.ALL_INT) != 0) {
                anonymousClass3.label = i - Level.ALL_INT;
            } else {
                anonymousClass3 = new AnonymousClass3(continuation);
            }
        } else {
            anonymousClass3 = new AnonymousClass3(continuation);
        }
        Object objReceiveNullable = anonymousClass3.result;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = anonymousClass3.label;
        if (i2 == 0) {
            hzg.W(objReceiveNullable);
            anonymousClass3.label = 1;
            objReceiveNullable = applicationCall.receiveNullable(typeInfo, anonymousClass3);
            if (objReceiveNullable == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objReceiveNullable);
        }
        objReceiveNullable.getClass();
        return objReceiveNullable;
    }

    public static final <T> Object receive(ApplicationCall applicationCall, Continuation<? super T> continuation) {
        Intrinsics.k();
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @v39
    public static final <T> Object receiveOrNull(ApplicationCall applicationCall, TypeInfo typeInfo, Continuation<? super T> continuation) {
        C04342 c04342;
        if (continuation instanceof C04342) {
            c04342 = (C04342) continuation;
            int i = c04342.label;
            if ((i & Level.ALL_INT) != 0) {
                c04342.label = i - Level.ALL_INT;
            } else {
                c04342 = new C04342(continuation);
            }
        } else {
            c04342 = new C04342(continuation);
        }
        Object obj = c04342.result;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = c04342.label;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                c04342.L$0 = applicationCall;
                c04342.label = 1;
                Object objReceiveNullable = applicationCall.receiveNullable(typeInfo, c04342);
                return objReceiveNullable == obj2 ? obj2 : objReceiveNullable;
            }
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            return obj;
        } catch (ContentTransformationException e) {
            ApplicationKt.getLog(applicationCall.getApplication()).debug("Conversion failed, null returned", (Throwable) e);
            return null;
        }
    }

    @v39
    public static final <T> Object receiveOrNull(ApplicationCall applicationCall, Continuation<? super T> continuation) {
        Intrinsics.k();
        throw null;
    }
}
