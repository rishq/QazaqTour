package com.alltrails.alltrails.apiclient;

import com.google.gson.annotations.SerializedName;
import defpackage.lbt;
import defpackage.lro;
import defpackage.pqp;
import defpackage.qgn;
import defpackage.sf3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0002\u000b\fJ/\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointCreateDiagnosticsData;", "", "", "mapRemoteId", "Lcom/alltrails/alltrails/apiclient/EndpointCreateDiagnosticsData$DiagnosticsRequest;", "diagnosticsRequest", "Lqgn;", "Llbt;", "", "createDiagnosticsData", "(JLcom/alltrails/alltrails/apiclient/EndpointCreateDiagnosticsData$DiagnosticsRequest;)Lqgn;", "DiagnosticsRequest", "DiagnosticsDataRequest", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointCreateDiagnosticsData {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R-\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e\u0092\u0002\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0002¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005Ê\u0001\f\b\f\u0012\b\b\r\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u000b"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointCreateDiagnosticsData$DiagnosticsRequest;", "", "data", "Lcom/alltrails/alltrails/apiclient/EndpointCreateDiagnosticsData$DiagnosticsDataRequest;", "<init>", "(Lcom/alltrails/alltrails/apiclient/EndpointCreateDiagnosticsData$DiagnosticsDataRequest;)V", "getData", "()Lcom/alltrails/alltrails/apiclient/EndpointCreateDiagnosticsData$DiagnosticsDataRequest;", "setData", "Lcom/google/gson/annotations/SerializedName;", "value", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class DiagnosticsRequest {
        public static final int $stable = 8;

        @SerializedName("data")
        private DiagnosticsDataRequest data;

        public DiagnosticsRequest(DiagnosticsDataRequest diagnosticsDataRequest) {
            diagnosticsDataRequest.getClass();
            this.data = diagnosticsDataRequest;
        }

        public final DiagnosticsDataRequest getData() {
            return this.data;
        }

        public final void setData(DiagnosticsDataRequest diagnosticsDataRequest) {
            diagnosticsDataRequest.getClass();
            this.data = diagnosticsDataRequest;
        }
    }

    @lro("maps/{mapRemoteId}/diagnostics")
    qgn<lbt<Unit>> createDiagnosticsData(@pqp("mapRemoteId") long mapRemoteId, @sf3 DiagnosticsRequest diagnosticsRequest);

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR-\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e\u0092\u0002\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR-\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e\u0092\u0002\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0016¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R-\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u0092\u0002\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u001b¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR1\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e\u0092\u0002\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(!¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR%\u0010\"\u001a\u00020\u00038\u0006X\u0087D\u0092\u0002\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\"¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\fÊ\u0001\f\b%\u0012\b\b&\u0012\u0004\b\u0003\u0010\u0000¨\u0006$"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointCreateDiagnosticsData$DiagnosticsDataRequest;", "", "clientVersion", "", "adjustedDistance", "", "adjustedElevationGain", "", "legacyAdjustedElevationGain", "<init>", "(Ljava/lang/String;DJLjava/lang/Long;)V", "getClientVersion", "()Ljava/lang/String;", "setClientVersion", "(Ljava/lang/String;)V", "Lcom/google/gson/annotations/SerializedName;", "value", "client_version", "getAdjustedDistance", "()D", "setAdjustedDistance", "(D)V", "adjusted_distance", "getAdjustedElevationGain", "()J", "setAdjustedElevationGain", "(J)V", "adjusted_elevation_gain", "getLegacyAdjustedElevationGain", "()Ljava/lang/Long;", "setLegacyAdjustedElevationGain", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "legacy_adjusted_elevation_gain", "client", "getClient", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class DiagnosticsDataRequest {
        public static final int $stable = 8;

        @SerializedName("adjusted_distance")
        private double adjustedDistance;

        @SerializedName("adjusted_elevation_gain")
        private long adjustedElevationGain;

        @SerializedName("client")
        private final String client;

        @SerializedName("client_version")
        private String clientVersion;

        @SerializedName("legacy_adjusted_elevation_gain")
        private Long legacyAdjustedElevationGain;

        public DiagnosticsDataRequest(String str, double d, long j, Long l) {
            str.getClass();
            this.clientVersion = str;
            this.adjustedDistance = d;
            this.adjustedElevationGain = j;
            this.legacyAdjustedElevationGain = l;
            this.client = "Android";
        }

        public final double getAdjustedDistance() {
            return this.adjustedDistance;
        }

        public final long getAdjustedElevationGain() {
            return this.adjustedElevationGain;
        }

        public final String getClient() {
            return this.client;
        }

        public final String getClientVersion() {
            return this.clientVersion;
        }

        public final Long getLegacyAdjustedElevationGain() {
            return this.legacyAdjustedElevationGain;
        }

        public final void setAdjustedDistance(double d) {
            this.adjustedDistance = d;
        }

        public final void setAdjustedElevationGain(long j) {
            this.adjustedElevationGain = j;
        }

        public final void setClientVersion(String str) {
            str.getClass();
            this.clientVersion = str;
        }

        public final void setLegacyAdjustedElevationGain(Long l) {
            this.legacyAdjustedElevationGain = l;
        }

        public /* synthetic */ DiagnosticsDataRequest(String str, double d, long j, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, d, j, (i & 8) != 0 ? null : l);
        }
    }
}
