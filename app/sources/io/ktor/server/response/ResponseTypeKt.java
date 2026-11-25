package io.ktor.server.response;

import defpackage.ceh;
import defpackage.fgh;
import defpackage.tos;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.InternalAPI;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\"\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003\",\u0010\n\u001a\u0004\u0018\u00010\u0001*\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00018F@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lio/ktor/util/AttributeKey;", "Lio/ktor/util/reflect/TypeInfo;", "ResponseTypeAttributeKey", "Lio/ktor/util/AttributeKey;", "Lio/ktor/server/response/ApplicationResponse;", "value", "getResponseType", "(Lio/ktor/server/response/ApplicationResponse;)Lio/ktor/util/reflect/TypeInfo;", "setResponseType", "(Lio/ktor/server/response/ApplicationResponse;Lio/ktor/util/reflect/TypeInfo;)V", "responseType", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ResponseTypeKt {
    private static final AttributeKey<TypeInfo> ResponseTypeAttributeKey;

    static {
        fgh fghVarB;
        ceh cehVarB = tos.a.b(TypeInfo.class);
        try {
            fghVarB = tos.b(TypeInfo.class);
        } catch (Throwable unused) {
            fghVarB = null;
        }
        ResponseTypeAttributeKey = new AttributeKey<>("ResponseTypeAttributeKey", new TypeInfo(cehVarB, fghVarB));
    }

    public static final TypeInfo getResponseType(ApplicationResponse applicationResponse) {
        applicationResponse.getClass();
        return (TypeInfo) applicationResponse.getCall().getAttributes().getOrNull(ResponseTypeAttributeKey);
    }

    @InternalAPI
    public static final void setResponseType(ApplicationResponse applicationResponse, TypeInfo typeInfo) {
        applicationResponse.getClass();
        if (typeInfo != null) {
            applicationResponse.getCall().getAttributes().put(ResponseTypeAttributeKey, typeInfo);
        } else {
            applicationResponse.getCall().getAttributes().remove(ResponseTypeAttributeKey);
        }
    }
}
