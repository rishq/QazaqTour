package com.qazaqtour.qazaqtour.apiclient;

import defpackage.luv;
import defpackage.o92;
import defpackage.ofy;
import defpackage.pfj;
import defpackage.q92;
import defpackage.r92;
import defpackage.sjk;
import defpackage.tfj;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001e\u001dJ!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\n\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J!\u0010\u0018\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0010R\u0014\u0010\u001c\u001a\u00020\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001fÀ\u0006\u0001"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/HandleAuthTokenRefreshResultLogger;", "", "", "errorCode", "Lq92;", "result", "", "logFailureOtherAndLogout", "(Ljava/lang/Integer;Lq92;)V", "Lo92;", "logDataDomeAndLogout", "(Ljava/lang/Integer;Lo92;)V", "status", "", "throwable", "logDataDomeNoAuthChange", "(Ljava/lang/Integer;Ljava/lang/Throwable;)V", "Lr92;", "logFailureRevokedByServer", "(Lr92;)V", "logNoRefreshTokenFailure", "()V", "logAuthValidation", "logTimeout", "logOtherFailureDetected", "Lofy;", "getTelemetry", "()Lofy;", "telemetry", "Companion", "Impl", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface HandleAuthTokenRefreshResultLogger {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final /* synthetic */ Companion INSTANCE = Companion.$$INSTANCE;

    @Deprecated
    public static final String Tag = "HandleAuthTokenRefreshResultStrategy";

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/HandleAuthTokenRefreshResultLogger$Companion;", "", "<init>", "()V", "Tag", "", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String Tag = "HandleAuthTokenRefreshResultStrategy";

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/HandleAuthTokenRefreshResultLogger$Impl;", "Lcom/qazaqtour/qazaqtour/apiclient/HandleAuthTokenRefreshResultLogger;", "Lofy;", "telemetry", "<init>", "(Lofy;)V", "Lofy;", "getTelemetry", "()Lofy;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Impl implements HandleAuthTokenRefreshResultLogger {
        public static final int $stable = 8;
        private final ofy telemetry;

        public Impl(ofy ofyVar) {
            ofyVar.getClass();
            this.telemetry = ofyVar;
        }

        @Override // com.qazaqtour.qazaqtour.apiclient.HandleAuthTokenRefreshResultLogger
        public ofy getTelemetry() {
            return this.telemetry;
        }
    }

    ofy getTelemetry();

    default void logAuthValidation() {
        tfj.h(getTelemetry().a(), "HandleAuthTokenRefreshResultStrategy", "Re-validating auth session", null, null, luv.b(pfj.a), 12);
    }

    default void logDataDomeAndLogout(Integer errorCode, o92 result) {
        result.getClass();
        getTelemetry().a().e("HandleAuthTokenRefreshResultStrategy", "Irrecoverable auth refresh failure - logout (DataDome: " + errorCode + ").", result.b, sjk.e(new Pair("logoutReason", "DataDome"), new Pair("statusCode", String.valueOf(errorCode))), luv.b(pfj.a));
    }

    default void logDataDomeNoAuthChange(Integer status, Throwable throwable) {
        throwable.getClass();
        getTelemetry().a().l("HandleAuthTokenRefreshResultStrategy", "Irrecoverable auth refresh failure - DataDome - No auth change - Status: " + status + ".\n\n" + throwable, sjk.e(new Pair("logoutReason", "DataDome"), new Pair("statusCode", String.valueOf(status))), luv.b(pfj.a));
    }

    default void logFailureOtherAndLogout(Integer errorCode, q92 result) {
        result.getClass();
        tfj.k(getTelemetry().a(), "HandleAuthTokenRefreshResultStrategy", "Irrecoverable auth refresh failure - logout (Other: " + errorCode + ").", result.b, null, luv.b(pfj.a), 8);
    }

    default void logFailureRevokedByServer(r92 result) {
        result.getClass();
        tfj.k(getTelemetry().a(), "HandleAuthTokenRefreshResultStrategy", "Irrecoverable auth refresh failure - logout (RevokedByServer).", result.a, null, luv.b(pfj.a), 8);
    }

    default void logNoRefreshTokenFailure() {
        tfj.k(getTelemetry().a(), "HandleAuthTokenRefreshResultStrategy", "Irrecoverable auth refresh failure - logout (NoRefreshToken).", null, null, luv.b(pfj.a), 12);
    }

    default void logOtherFailureDetected(Integer status, Throwable throwable) {
        throwable.getClass();
        getTelemetry().a().l("HandleAuthTokenRefreshResultStrategy", "Irrecoverable auth refresh failure - No auth change - Status: " + status + ".\n\n" + throwable, sjk.e(new Pair("statusCode", String.valueOf(status)), new Pair("throwable", throwable.toString())), luv.b(pfj.a));
    }

    default void logTimeout() {
        tfj.b(getTelemetry().a(), "HandleAuthTokenRefreshResultStrategy", "Auth refresh timed out. Will not log out.", null, 12);
    }
}
