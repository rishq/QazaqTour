package com.appsflyer.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class AFb1bSDK implements AFb1aSDK {
    private final ScheduledExecutorService AFAdRevenueData;
    private final AFa1mSDK getCurrencyIso4217Code;
    private AFb1iSDK getMonetizationNetwork;
    private final AFi1oSDK getRevenue;

    public AFb1bSDK(ScheduledExecutorService scheduledExecutorService, AFa1mSDK aFa1mSDK, AFi1oSDK aFi1oSDK) {
        scheduledExecutorService.getClass();
        aFa1mSDK.getClass();
        aFi1oSDK.getClass();
        this.AFAdRevenueData = scheduledExecutorService;
        this.getCurrencyIso4217Code = aFa1mSDK;
        this.getRevenue = aFi1oSDK;
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final void AFAdRevenueData(Context context, AFb1aSDK.AFa1tSDK aFa1tSDK) {
        context.getClass();
        aFa1tSDK.getClass();
        context.getClass();
        if (this.getMonetizationNetwork != null) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).unregisterActivityLifecycleCallbacks(this.getMonetizationNetwork);
        }
        this.getMonetizationNetwork = null;
        AFb1iSDK aFb1iSDK = new AFb1iSDK(this.AFAdRevenueData, this.getCurrencyIso4217Code, this.getRevenue, aFa1tSDK);
        this.getMonetizationNetwork = aFb1iSDK;
        if (context instanceof Activity) {
            aFb1iSDK.onActivityResumed((Activity) context);
        }
        Application applicationO_ = AFj1kSDK.O_(context);
        if (applicationO_ != null) {
            applicationO_.registerActivityLifecycleCallbacks(this.getMonetizationNetwork);
        }
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final boolean getMediationNetwork() {
        return this.getMonetizationNetwork != null;
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final void getMonetizationNetwork() {
        AFb1aSDK.AFa1tSDK aFa1tSDK;
        AFb1iSDK aFb1iSDK = this.getMonetizationNetwork;
        if (aFb1iSDK == null || (aFa1tSDK = aFb1iSDK.getRevenue) == null) {
            return;
        }
        aFa1tSDK.getMediationNetwork();
    }
}
