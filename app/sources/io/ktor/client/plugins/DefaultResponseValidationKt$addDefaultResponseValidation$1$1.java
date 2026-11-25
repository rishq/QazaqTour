package io.ktor.client.plugins;

import defpackage.ct10;
import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.vo6;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.call.SavedCallKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.utils.io.charsets.MalformedInputException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "response", "Lio/ktor/client/statement/HttpResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@pf8(c = "io.ktor.client.plugins.DefaultResponseValidationKt$addDefaultResponseValidation$1$1", f = "DefaultResponseValidation.kt", l = {ct10.PHONENUMBER_FIELD_NUMBER, 48}, m = "invokeSuspend")
public final class DefaultResponseValidationKt$addDefaultResponseValidation$1$1 extends lwx implements Function2<HttpResponse, Continuation<? super Unit>, Object> {
    int I$0;
    /* synthetic */ Object L$0;
    Object L$1;
    int label;

    public DefaultResponseValidationKt$addDefaultResponseValidation$1$1(Continuation<? super DefaultResponseValidationKt$addDefaultResponseValidation$1$1> continuation) {
        super(2, continuation);
    }

    @Override // defpackage.x23
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DefaultResponseValidationKt$addDefaultResponseValidation$1$1 defaultResponseValidationKt$addDefaultResponseValidation$1$1 = new DefaultResponseValidationKt$addDefaultResponseValidation$1$1(continuation);
        defaultResponseValidationKt$addDefaultResponseValidation$1$1.L$0 = obj;
        return defaultResponseValidationKt$addDefaultResponseValidation$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(HttpResponse httpResponse, Continuation<? super Unit> continuation) {
        return ((DefaultResponseValidationKt$addDefaultResponseValidation$1$1) create(httpResponse, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00db  */
    /* JADX WARN: Code duplicated, block: B:40:0x00df A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f4  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        HttpResponse httpResponse;
        int value;
        Object objSave;
        HttpResponse response;
        HttpResponse httpResponse2;
        int i;
        HttpResponse httpResponse3;
        String str;
        Throwable responseException;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = this.label;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                httpResponse = (HttpResponse) this.L$0;
                if (!((Boolean) httpResponse.getCall().getAttributes().get(HttpCallValidatorKt.getExpectSuccessAttributeKey())).booleanValue()) {
                    DefaultResponseValidationKt.LOGGER.trace("Skipping default response validation for " + httpResponse.getCall().getRequest().getUrl());
                    return Unit.a;
                }
                value = httpResponse.getStatus().getValue();
                HttpClientCall call = httpResponse.getCall();
                if (value < 300 || call.getAttributes().contains(DefaultResponseValidationKt.ValidateMark)) {
                    return Unit.a;
                }
                this.L$0 = httpResponse;
                this.I$0 = value;
                this.label = 1;
                objSave = SavedCallKt.save(call, this);
                if (objSave != vo6Var) {
                }
                return vo6Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = this.I$0;
                httpResponse3 = (HttpResponse) this.L$1;
                httpResponse2 = (HttpResponse) this.L$0;
                try {
                    hzg.W(obj);
                    str = (String) obj;
                } catch (MalformedInputException unused) {
                    str = "<body failed decoding>";
                }
                if (300 > i && i < 400) {
                    responseException = new RedirectResponseException(httpResponse3, str);
                } else if (400 > i && i < 500) {
                    responseException = new ClientRequestException(httpResponse3, str);
                } else if (500 <= i || i >= 600) {
                    responseException = new ResponseException(httpResponse3, str);
                } else {
                    responseException = new ServerResponseException(httpResponse3, str);
                }
                DefaultResponseValidationKt.LOGGER.trace("Default response validation for " + httpResponse2.getCall().getRequest().getUrl() + " failed with " + responseException);
                throw responseException;
            }
            value = this.I$0;
            HttpResponse httpResponse4 = (HttpResponse) this.L$0;
            hzg.W(obj);
            objSave = obj;
            httpResponse = httpResponse4;
            this.L$0 = httpResponse;
            this.L$1 = response;
            this.I$0 = value;
            this.label = 2;
            Object objBodyAsText$default = HttpResponseKt.bodyAsText$default(response, null, this, 1, null);
            if (objBodyAsText$default != vo6Var) {
                HttpResponse httpResponse5 = httpResponse;
                obj = objBodyAsText$default;
                httpResponse2 = httpResponse5;
                i = value;
                httpResponse3 = response;
                str = (String) obj;
                if (300 > i) {
                    if (400 > i) {
                        if (500 <= i) {
                            responseException = new ResponseException(httpResponse3, str);
                        } else {
                            responseException = new ResponseException(httpResponse3, str);
                        }
                    } else if (500 <= i) {
                        responseException = new ResponseException(httpResponse3, str);
                    } else {
                        responseException = new ResponseException(httpResponse3, str);
                    }
                } else if (400 > i) {
                    if (500 <= i) {
                        responseException = new ResponseException(httpResponse3, str);
                    } else {
                        responseException = new ResponseException(httpResponse3, str);
                    }
                } else if (500 <= i) {
                    responseException = new ResponseException(httpResponse3, str);
                } else {
                    responseException = new ResponseException(httpResponse3, str);
                }
                DefaultResponseValidationKt.LOGGER.trace("Default response validation for " + httpResponse2.getCall().getRequest().getUrl() + " failed with " + responseException);
                throw responseException;
            }
            return vo6Var;
        } catch (MalformedInputException unused2) {
            httpResponse2 = httpResponse;
            i = value;
            httpResponse3 = response;
            str = "<body failed decoding>";
        }
        HttpClientCall httpClientCall = (HttpClientCall) objSave;
        httpClientCall.getAttributes().put(DefaultResponseValidationKt.ValidateMark, Unit.a);
        response = httpClientCall.getResponse();
    }
}
