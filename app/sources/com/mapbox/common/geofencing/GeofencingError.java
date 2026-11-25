package com.mapbox.common.geofencing;

import ch.qos.logback.core.CoreConstants;
import defpackage.k530;
import defpackage.u;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import java.io.Serializable;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0014B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0013\u001a\u00020\u0005H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/mapbox/common/geofencing/GeofencingError;", "Ljava/io/Serializable;", LinkHeader.Parameters.Type, "Lcom/mapbox/common/geofencing/GeofencingErrorType;", ContentType.Message.TYPE, "", "(Lcom/mapbox/common/geofencing/GeofencingErrorType;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getType", "()Lcom/mapbox/common/geofencing/GeofencingErrorType;", "equals", "", "other", "", "hashCode", "", "toBuilder", "Lcom/mapbox/common/geofencing/GeofencingError$Builder;", "toString", "Builder", "common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GeofencingError implements Serializable {
    private final String message;
    private final GeofencingErrorType type;

    private GeofencingError(GeofencingErrorType geofencingErrorType, String str) {
        this.type = geofencingErrorType;
        this.message = str;
    }

    public boolean equals(Object other) {
        if (!(other instanceof GeofencingError)) {
            return false;
        }
        GeofencingError geofencingError = (GeofencingError) other;
        return this.type == geofencingError.type && Intrinsics.f(this.message, geofencingError.message);
    }

    public final String getMessage() {
        return this.message;
    }

    public final GeofencingErrorType getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(this.type, this.message);
    }

    public final Builder toBuilder() {
        return new Builder(this.type, this.message).setType(this.type).setMessage(this.message);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GeofencingError(type=");
        sb.append(this.type);
        sb.append(", message=");
        return u.o(sb, this.message, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003R$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/mapbox/common/geofencing/GeofencingError$Builder;", "", LinkHeader.Parameters.Type, "Lcom/mapbox/common/geofencing/GeofencingErrorType;", ContentType.Message.TYPE, "", "(Lcom/mapbox/common/geofencing/GeofencingErrorType;Ljava/lang/String;)V", "<set-?>", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "getType", "()Lcom/mapbox/common/geofencing/GeofencingErrorType;", "setType", "(Lcom/mapbox/common/geofencing/GeofencingErrorType;)V", "build", "Lcom/mapbox/common/geofencing/GeofencingError;", "common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Builder {
        private String message;
        private GeofencingErrorType type;

        public Builder(GeofencingErrorType geofencingErrorType, String str) {
            geofencingErrorType.getClass();
            str.getClass();
            this.type = geofencingErrorType;
            this.message = str;
        }

        public final GeofencingError build() {
            GeofencingErrorType geofencingErrorType = this.type;
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (geofencingErrorType == null) {
                k530.l("Could not build an instance of GeofencingError through GeofencingError.Builder because type was null.");
                return null;
            }
            if (this.message == null) {
                k530.l("Could not build an instance of GeofencingError through GeofencingError.Builder because message was null.");
                return null;
            }
            geofencingErrorType.getClass();
            String str = this.message;
            str.getClass();
            return new GeofencingError(geofencingErrorType, str, defaultConstructorMarker);
        }

        public final String getMessage() {
            return this.message;
        }

        public final GeofencingErrorType getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: setMessage, reason: collision with other method in class */
        public final /* synthetic */ void m319setMessage(String str) {
            str.getClass();
            this.message = str;
        }

        /* JADX INFO: renamed from: setType, reason: collision with other method in class */
        public final /* synthetic */ void m320setType(GeofencingErrorType geofencingErrorType) {
            geofencingErrorType.getClass();
            this.type = geofencingErrorType;
        }

        public final Builder setMessage(String message) {
            message.getClass();
            this.message = message;
            return this;
        }

        public final Builder setType(GeofencingErrorType type) {
            type.getClass();
            this.type = type;
            return this;
        }
    }

    public /* synthetic */ GeofencingError(GeofencingErrorType geofencingErrorType, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(geofencingErrorType, str);
    }
}
