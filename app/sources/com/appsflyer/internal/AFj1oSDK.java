package com.appsflyer.internal;

import android.content.Context;
import com.appsflyer.AFLogger;
import com.miui.referrer.api.GetAppsReferrerClient;
import com.miui.referrer.api.GetAppsReferrerDetails;
import com.miui.referrer.api.GetAppsReferrerStateListener;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class AFj1oSDK extends AFi1cSDK {
    public AFj1oSDK(AFc1oSDK aFc1oSDK, Runnable runnable) {
        super("store", "xiaomi", aFc1oSDK, runnable);
    }

    private boolean getCurrencyIso4217Code() {
        if (!getRevenue()) {
            return false;
        }
        try {
            Class.forName("com.miui.referrer.api.GetAppsReferrerClient");
            AFLogger.INSTANCE.d(AFg1cSDK.REFERRER, "Xiaomi Install Referrer is allowed");
            return true;
        } catch (ClassNotFoundException unused) {
            AFLogger.INSTANCE.v(AFg1cSDK.REFERRER, "Class com.miui.referrer.api.GetAppsReferrerClient not found");
            return false;
        } catch (Throwable th) {
            AFLogger.INSTANCE.e(AFg1cSDK.REFERRER, "An error occurred while trying to access GetAppsReferrerClient", th);
            return false;
        }
    }

    @Override // com.appsflyer.internal.AFj1tSDK
    public final void getMonetizationNetwork(final Context context) {
        if (getCurrencyIso4217Code()) {
            this.component1 = System.currentTimeMillis();
            this.component4 = AFj1tSDK.AFa1tSDK.STARTED;
            addObserver(new AFj1tSDK.AnonymousClass1());
            final GetAppsReferrerClient getAppsReferrerClientBuild = GetAppsReferrerClient.Companion.newBuilder(context).build();
            getAppsReferrerClientBuild.startConnection(new GetAppsReferrerStateListener() { // from class: com.appsflyer.internal.AFj1oSDK.5
                public final void onGetAppsReferrerSetupFinished(int i) {
                    AFLogger aFLogger;
                    AFg1cSDK aFg1cSDK;
                    AFj1oSDK.this.getMediationNetwork.put("api_ver", Long.valueOf(AFj1kSDK.AFAdRevenueData(context, "com.xiaomi.mipicks")));
                    AFj1oSDK.this.getMediationNetwork.put("api_ver_name", AFj1kSDK.getRevenue(context, "com.xiaomi.mipicks"));
                    if (i == -1) {
                        aFLogger = AFLogger.INSTANCE;
                        aFg1cSDK = AFg1cSDK.REFERRER;
                        aFLogger.w(aFg1cSDK, "XiaomiInstallReferrer SERVICE_DISCONNECTED");
                        AFj1oSDK.this.getMediationNetwork.put("response", "SERVICE_DISCONNECTED");
                    } else if (i == 0) {
                        AFj1oSDK aFj1oSDK = AFj1oSDK.this;
                        GetAppsReferrerClient getAppsReferrerClient = getAppsReferrerClientBuild;
                        aFj1oSDK.getMediationNetwork.put("response", "OK");
                        try {
                            AFLogger aFLogger2 = AFLogger.INSTANCE;
                            AFg1cSDK aFg1cSDK2 = AFg1cSDK.REFERRER;
                            aFLogger2.d(aFg1cSDK2, "XiaomiInstallReferrer connected");
                            if (getAppsReferrerClient.isReady()) {
                                GetAppsReferrerDetails installReferrer = getAppsReferrerClient.getInstallReferrer();
                                String installReferrer2 = installReferrer.getInstallReferrer();
                                if (installReferrer2 != null) {
                                    aFj1oSDK.getMediationNetwork.put("referrer", installReferrer2);
                                }
                                aFj1oSDK.getMediationNetwork.put("click_ts", Long.valueOf(installReferrer.getReferrerClickTimestampSeconds()));
                                aFj1oSDK.getMediationNetwork.put("install_begin_ts", Long.valueOf(installReferrer.getInstallBeginTimestampSeconds()));
                                HashMap map = new HashMap();
                                map.put("click_server_ts", Long.valueOf(installReferrer.getReferrerClickTimestampServerSeconds()));
                                map.put("install_begin_server_ts", Long.valueOf(installReferrer.getInstallBeginTimestampServerSeconds()));
                                map.put("install_version", installReferrer.getInstallVersion());
                                aFj1oSDK.getMediationNetwork.put("xiaomi_custom", map);
                            } else {
                                aFLogger2.w(aFg1cSDK2, "XiaomiReferrerClient: XiaomiInstallReferrer is not ready");
                            }
                            aFLogger = aFLogger2;
                            aFg1cSDK = aFg1cSDK2;
                        } catch (Throwable th) {
                            AFLogger aFLogger3 = AFLogger.INSTANCE;
                            AFg1cSDK aFg1cSDK3 = AFg1cSDK.REFERRER;
                            StringBuilder sb = new StringBuilder("Failed to get Xiaomi install referrer: ");
                            sb.append(th.getMessage());
                            aFLogger3.w(aFg1cSDK3, sb.toString());
                            aFLogger = aFLogger3;
                            aFg1cSDK = aFg1cSDK3;
                        }
                    } else if (i == 1) {
                        AFj1oSDK.this.getMediationNetwork.put("response", "SERVICE_UNAVAILABLE");
                        aFLogger = AFLogger.INSTANCE;
                        aFg1cSDK = AFg1cSDK.REFERRER;
                        aFLogger.w(aFg1cSDK, "XiaomiInstallReferrer not supported");
                    } else if (i == 2) {
                        aFLogger = AFLogger.INSTANCE;
                        aFg1cSDK = AFg1cSDK.REFERRER;
                        aFLogger.w(aFg1cSDK, "XiaomiInstallReferrer FEATURE_NOT_SUPPORTED");
                        AFj1oSDK.this.getMediationNetwork.put("response", "FEATURE_NOT_SUPPORTED");
                    } else if (i == 3) {
                        aFLogger = AFLogger.INSTANCE;
                        aFg1cSDK = AFg1cSDK.REFERRER;
                        aFLogger.w(aFg1cSDK, "XiaomiInstallReferrer DEVELOPER_ERROR");
                        AFj1oSDK.this.getMediationNetwork.put("response", "DEVELOPER_ERROR");
                    } else if (i != 4) {
                        aFLogger = AFLogger.INSTANCE;
                        aFg1cSDK = AFg1cSDK.REFERRER;
                        aFLogger.w(aFg1cSDK, "responseCode not found.");
                    } else {
                        aFLogger = AFLogger.INSTANCE;
                        aFg1cSDK = AFg1cSDK.REFERRER;
                        aFLogger.w(aFg1cSDK, "XiaomiInstallReferrer DEVELOPER_ERROR");
                        AFj1oSDK.this.getMediationNetwork.put("response", "PERMISSION_ERROR");
                    }
                    aFLogger.d(aFg1cSDK, "Xiaomi Install Referrer collected locally");
                    AFj1oSDK.this.getMediationNetwork();
                    getAppsReferrerClientBuild.endConnection();
                }

                public final void onGetAppsServiceDisconnected() {
                }
            });
        }
    }
}
