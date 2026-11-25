package com.qazaqtour.model.rpc.response;

import com.qazaqtour.model.rpc.Error;
import com.qazaqtour.model.rpc.Meta;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0001\fB+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/qazaqtour/model/rpc/response/EmailValidationResponse;", "Lcom/qazaqtour/model/rpc/response/FlattenedBaseResponse;", "is_valid", "", "errors", "", "Lcom/qazaqtour/model/rpc/Error;", "meta", "Lcom/qazaqtour/model/rpc/Meta;", "<init>", "(ZLjava/util/Collection;Lcom/qazaqtour/model/rpc/Meta;)V", "()Z", "Companion", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class EmailValidationResponse extends FlattenedBaseResponse {
    private final boolean is_valid;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String API_INVALID_EMAIL = "invalid_email";
    private static final String API_DUPLICATE_EMAIL = "duplicate_email";

    public /* synthetic */ EmailValidationResponse(boolean z, Collection collection, Meta meta, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, collection, meta);
    }

    /* JADX INFO: renamed from: is_valid, reason: from getter */
    public final boolean getIs_valid() {
        return this.is_valid;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/qazaqtour/model/rpc/response/EmailValidationResponse$Companion;", "", "<init>", "()V", "API_INVALID_EMAIL", "", "getAPI_INVALID_EMAIL", "()Ljava/lang/String;", "API_DUPLICATE_EMAIL", "getAPI_DUPLICATE_EMAIL", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getAPI_DUPLICATE_EMAIL() {
            return EmailValidationResponse.API_DUPLICATE_EMAIL;
        }

        public final String getAPI_INVALID_EMAIL() {
            return EmailValidationResponse.API_INVALID_EMAIL;
        }

        private Companion() {
        }
    }

    public EmailValidationResponse(boolean z, Collection<? extends Error> collection, Meta meta) {
        super(collection, meta);
        this.is_valid = z;
    }
}
