package io.ktor.server.request;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import defpackage.ceh;
import defpackage.ct10;
import defpackage.fgh;
import defpackage.hzg;
import defpackage.k530;
import defpackage.pf8;
import defpackage.tos;
import defpackage.vo6;
import defpackage.yk6;
import io.ktor.server.application.ApplicationCall;
import io.ktor.server.plugins.CannotTransformContentToTypeException;
import io.ktor.util.reflect.TypeInfo;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0086H¢\u0006\u0004\b\u0002\u0010\u0003\"\u001a\u0010\t\u001a\u00020\u00048@X\u0081\u0004¢\u0006\f\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lio/ktor/server/application/ApplicationCall;", "Ljava/io/InputStream;", "receiveStream", "(Lio/ktor/server/application/ApplicationCall;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getDEFAULT_FORM_FIELD_LIMIT", "()J", "getDEFAULT_FORM_FIELD_LIMIT$annotations", "()V", "DEFAULT_FORM_FIELD_LIMIT", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ApplicationReceiveFunctionsJvmKt {

    /* JADX INFO: renamed from: io.ktor.server.request.ApplicationReceiveFunctionsJvmKt$receiveStream$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = SyslogConstants.LOG_LOCAL6)
    @pf8(c = "io.ktor.server.request.ApplicationReceiveFunctionsJvmKt", f = "ApplicationReceiveFunctionsJvm.kt", l = {ct10.FAVORITES_FIELD_NUMBER}, m = "receiveStream")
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
            return ApplicationReceiveFunctionsJvmKt.receiveStream(null, this);
        }
    }

    public static final long getDEFAULT_FORM_FIELD_LIMIT() {
        Long lP0;
        String property = System.getProperty("io.ktor.server.request.formFieldLimit");
        if (property == null || (lP0 = StringsKt.p0(10, property)) == null) {
            return 52428800L;
        }
        return lP0.longValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object receiveStream(ApplicationCall applicationCall, Continuation<? super InputStream> continuation) throws CannotTransformContentToTypeException {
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
            ceh cehVarB = tos.a.b(InputStream.class);
            try {
                fghVarB = tos.b(InputStream.class);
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
        ceh cehVarB2 = tos.a.b(InputStream.class);
        try {
            fghVarB2 = tos.b(InputStream.class);
        } catch (Throwable unused2) {
        }
        fgh kotlinType = new TypeInfo(cehVarB2, fghVarB2).getKotlinType();
        kotlinType.getClass();
        throw new CannotTransformContentToTypeException(kotlinType);
    }

    private static final Object receiveStream$$forInline(ApplicationCall applicationCall, Continuation<? super InputStream> continuation) throws CannotTransformContentToTypeException {
        fgh fghVarB;
        ceh cehVarB = tos.a.b(InputStream.class);
        fgh fghVarB2 = null;
        try {
            fghVarB = tos.b(InputStream.class);
        } catch (Throwable unused) {
            fghVarB = null;
        }
        Object objReceiveNullable = applicationCall.receiveNullable(new TypeInfo(cehVarB, fghVarB), continuation);
        if (objReceiveNullable != null) {
            return objReceiveNullable;
        }
        ceh cehVarB2 = tos.a.b(InputStream.class);
        try {
            fghVarB2 = tos.b(InputStream.class);
        } catch (Throwable unused2) {
        }
        fgh kotlinType = new TypeInfo(cehVarB2, fghVarB2).getKotlinType();
        kotlinType.getClass();
        throw new CannotTransformContentToTypeException(kotlinType);
    }

    public static /* synthetic */ void getDEFAULT_FORM_FIELD_LIMIT$annotations() {
    }
}
