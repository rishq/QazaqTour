package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import com.google.android.gms.internal.measurement.zzdw;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface h750 extends IInterface {
    void beginAdUnitExposure(String str, long j);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void clearMeasurementEnabled(long j);

    void endAdUnitExposure(String str, long j);

    void generateEventId(q950 q950Var);

    void getAppInstanceId(q950 q950Var);

    void getCachedAppInstanceId(q950 q950Var);

    void getConditionalUserProperties(String str, String str2, q950 q950Var);

    void getCurrentScreenClass(q950 q950Var);

    void getCurrentScreenName(q950 q950Var);

    void getGmpAppId(q950 q950Var);

    void getMaxUserProperties(String str, q950 q950Var);

    void getSessionId(q950 q950Var);

    void getTestFlag(q950 q950Var, int i);

    void getUserProperties(String str, String str2, boolean z, q950 q950Var);

    void initForTests(Map map);

    void initialize(h7g h7gVar, zzdw zzdwVar, long j);

    void isDataCollectionEnabled(q950 q950Var);

    void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j);

    void logEventAndBundle(String str, String str2, Bundle bundle, q950 q950Var, long j);

    void logHealthData(int i, String str, h7g h7gVar, h7g h7gVar2, h7g h7gVar3);

    void onActivityCreated(h7g h7gVar, Bundle bundle, long j);

    void onActivityDestroyed(h7g h7gVar, long j);

    void onActivityPaused(h7g h7gVar, long j);

    void onActivityResumed(h7g h7gVar, long j);

    void onActivitySaveInstanceState(h7g h7gVar, q950 q950Var, long j);

    void onActivityStarted(h7g h7gVar, long j);

    void onActivityStopped(h7g h7gVar, long j);

    void performAction(Bundle bundle, q950 q950Var, long j);

    void registerOnMeasurementEventListener(w950 w950Var);

    void resetAnalyticsData(long j);

    void setConditionalUserProperty(Bundle bundle, long j);

    void setConsent(Bundle bundle, long j);

    void setConsentThirdParty(Bundle bundle, long j);

    void setCurrentScreen(h7g h7gVar, String str, String str2, long j);

    void setDataCollectionEnabled(boolean z);

    void setDefaultEventParameters(Bundle bundle);

    void setEventInterceptor(w950 w950Var);

    void setInstanceIdProvider(jc50 jc50Var);

    void setMeasurementEnabled(boolean z, long j);

    void setMinimumSessionDuration(long j);

    void setSessionTimeoutDuration(long j);

    void setSgtmDebugInfo(Intent intent);

    void setUserId(String str, long j);

    void setUserProperty(String str, String str2, h7g h7gVar, boolean z, long j);

    void unregisterOnMeasurementEventListener(w950 w950Var);
}
