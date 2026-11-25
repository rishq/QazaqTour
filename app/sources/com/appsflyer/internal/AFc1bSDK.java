package com.appsflyer.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import android.view.ViewConfiguration;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.PurchaseHandler;
import defpackage.k530;
import java.lang.reflect.Constructor;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class AFc1bSDK implements AFd1zSDK {
    private static final int getMediationNetwork = 30000;
    private ExecutorService AFAdRevenueData;
    private AFc1tSDK AFInAppEventParameterName;
    private AFf1eSDK AFInAppEventType;
    private AFd1wSDK AFKeystoreWrapper;
    private AFe1vSDK AFLogger;
    private AFg1zSDK AFLoggerLogLevel;
    private AFa1lSDK afDebugLog;
    private AFg1vSDK afErrorLog;
    private AFi1oSDK afInfoLog;
    private AFg1bSDK afLogForce;
    private AFi1hSDK afRDLog;
    private AFf1fSDK afVerboseLog;
    private AFe1sSDK afWarnLog;
    private PurchaseHandler areAllFieldsValid;
    private AFc1pSDK component1;
    private AFf1kSDK component2;
    private AFd1mSDK component3;
    private AFc1oSDK component4;
    private AFj1lSDK copy;
    private AFe1oSDK copydefault;
    private AFj1cSDK d;
    private AFb1aSDK e;
    private AFg1nSDK equals;
    private AFa1mSDK force;
    private AFh1pSDK getLevel;
    private ExecutorService getMonetizationNetwork;
    private ScheduledExecutorService getRevenue;
    private AFd1oSDK hashCode;
    private AFi1kSDK i;
    private AFj1sSDK registerClient;
    private AFh1xSDK toString;
    private AFg1uSDK unregisterClient;
    private AFa1cSDK v;
    private AFc1eSDK valueOf;
    private AFi1pSDK w;
    private String afErrorLogForExcManagerOnly = null;
    public final AFc1hSDK getCurrencyIso4217Code = new AFc1hSDK();

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes4.dex */
    public static class AFa1zSDK implements ThreadFactory {
        private static final AtomicInteger getCurrencyIso4217Code = new AtomicInteger();
        private final AtomicInteger getRevenue = new AtomicInteger();

        public AFa1zSDK() {
            getCurrencyIso4217Code.incrementAndGet();
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            int i = getCurrencyIso4217Code.get();
            int iIncrementAndGet = this.getRevenue.incrementAndGet();
            StringBuilder sb = new StringBuilder("queue-");
            sb.append(i);
            sb.append("-");
            sb.append(iIncrementAndGet);
            return new Thread(runnable, sb.toString());
        }
    }

    private String AFLoggerLogLevel() {
        String str = this.afErrorLogForExcManagerOnly;
        if (str != null) {
            return str;
        }
        String strAFAdRevenueData = new AFa1uSDK().AFAdRevenueData();
        this.afErrorLogForExcManagerOnly = strAFAdRevenueData;
        return strAFAdRevenueData;
    }

    private synchronized ExecutorService AFPurchaseDetails() {
        ExecutorService mediationNetwork;
        mediationNetwork = this.getMonetizationNetwork;
        if (mediationNetwork == null) {
            mediationNetwork = AFc1kSDK.getMediationNetwork();
            this.getMonetizationNetwork = mediationNetwork;
        }
        return mediationNetwork;
    }

    private synchronized AFd1mSDK afRDLog() {
        AFd1mSDK aFd1mSDK;
        aFd1mSDK = this.component3;
        if (aFd1mSDK == null) {
            aFd1mSDK = new AFd1mSDK(new AFd1gSDK(getMediationNetwork), getMonetizationNetwork());
            this.component3 = aFd1mSDK;
        }
        return aFd1mSDK;
    }

    private synchronized ScheduledExecutorService getLevel() {
        ScheduledExecutorService revenue;
        revenue = this.getRevenue;
        if (revenue == null) {
            revenue = AFc1kSDK.getRevenue();
            this.getRevenue = revenue;
        }
        return revenue;
    }

    private synchronized AFj1cSDK getPurchaseToken() {
        AFj1cSDK aFj1cSDK;
        aFj1cSDK = this.d;
        if (aFj1cSDK == null) {
            aFj1cSDK = new AFj1cSDK(AFAdRevenueData());
            this.d = aFj1cSDK;
        }
        return aFj1cSDK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ SharedPreferences o_() {
        Context context = this.getCurrencyIso4217Code.getMonetizationNetwork;
        if (context != null) {
            return AFa1ySDK.d_(context);
        }
        k530.f("Context must be set via setContext method before calling this dependency.");
        return null;
    }

    private synchronized AFg1zSDK valueOf() {
        AFg1zSDK aFg1zSDK;
        aFg1zSDK = this.AFLoggerLogLevel;
        if (aFg1zSDK == null) {
            aFg1zSDK = new AFg1zSDK(AFInAppEventParameterName(), AFAdRevenueData());
            this.AFLoggerLogLevel = aFg1zSDK;
        }
        return aFg1zSDK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.appsflyer.internal.AFd1zSDK
    /* JADX INFO: renamed from: values, reason: merged with bridge method [inline-methods] */
    public synchronized AFd1wSDK afErrorLogForExcManagerOnly() {
        AFd1wSDK aFd1wSDK;
        aFd1wSDK = this.AFKeystoreWrapper;
        if (aFd1wSDK == null) {
            aFd1wSDK = new AFd1wSDK(this);
            this.AFKeystoreWrapper = aFd1wSDK;
        }
        return aFd1wSDK;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final synchronized AFc1oSDK AFAdRevenueData() {
        AFc1oSDK aFc1oSDK;
        try {
            aFc1oSDK = this.component4;
            if (aFc1oSDK == null) {
                AFc1hSDK aFc1hSDKAFInAppEventParameterName = AFInAppEventParameterName();
                AFc1qSDK aFc1qSDKComponent4 = component4();
                AFc1eSDK aFc1eSDK = this.valueOf;
                if (aFc1eSDK == null) {
                    aFc1eSDK = new AFc1eSDK();
                    this.valueOf = aFc1eSDK;
                }
                aFc1oSDK = new AFc1oSDK(aFc1hSDKAFInAppEventParameterName, aFc1qSDKComponent4, aFc1eSDK, getMonetizationNetwork());
                this.component4 = aFc1oSDK;
            }
        } catch (Throwable th) {
            throw th;
        }
        return aFc1oSDK;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final synchronized AFc1hSDK AFInAppEventParameterName() {
        return this.getCurrencyIso4217Code;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final synchronized AFf1eSDK AFInAppEventType() {
        AFf1eSDK aFf1eSDK;
        aFf1eSDK = this.AFInAppEventType;
        if (aFf1eSDK == null) {
            aFf1eSDK = new AFf1eSDK(AFInAppEventParameterName(), new AFf1dSDK());
            this.AFInAppEventType = aFf1eSDK;
        }
        return aFf1eSDK;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final synchronized AFe1vSDK AFKeystoreWrapper() {
        AFe1vSDK aFe1vSDK;
        aFe1vSDK = this.AFLogger;
        if (aFe1vSDK == null) {
            aFe1vSDK = new AFe1vSDK(AFAdRevenueData(), component4());
            this.AFLogger = aFe1vSDK;
        }
        return aFe1vSDK;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final synchronized AFj1sSDK AFLogger() {
        AFj1sSDK aFj1sSDK;
        aFj1sSDK = this.registerClient;
        if (aFj1sSDK == null) {
            aFj1sSDK = new AFj1sSDK(this);
            this.registerClient = aFj1sSDK;
        }
        return aFj1sSDK;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final AFf1fSDK afDebugLog() {
        AFf1fSDK aFf1fSDK = this.afVerboseLog;
        if (aFf1fSDK != null) {
            return aFf1fSDK;
        }
        Context context = this.getCurrencyIso4217Code.getMonetizationNetwork;
        if (context == null) {
            k530.f("Context must be set via setContext method before calling this dependency.");
            return null;
        }
        AFg1ySDK aFg1ySDK = new AFg1ySDK(context, AppsFlyerProperties.getInstance());
        AFc1eSDK aFc1eSDK = this.valueOf;
        if (aFc1eSDK == null) {
            aFc1eSDK = new AFc1eSDK();
            this.valueOf = aFc1eSDK;
        }
        AFf1gSDK aFf1gSDK = new AFf1gSDK(aFg1ySDK, aFc1eSDK, AppsFlyerProperties.getInstance());
        this.afVerboseLog = aFf1gSDK;
        return aFf1gSDK;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final AFi1hSDK afErrorLog() {
        try {
            if (this.afRDLog == null) {
                try {
                    Object[] objArr = {AFAdRevenueData(), AFInAppEventParameterName(), AFInAppEventType()};
                    Map map = AFi1fSDK.w;
                    Object declaredConstructor = map.get(-362937351);
                    if (declaredConstructor == null) {
                        declaredConstructor = ((Class) AFi1fSDK.getMediationNetwork((char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 31028), ViewConfiguration.getMaximumDrawingCacheSize() >> 24, (Process.myPid() >> 22) + 37)).getDeclaredConstructor(AFc1oSDK.class, AFc1hSDK.class, AFf1eSDK.class);
                        map.put(-362937351, declaredConstructor);
                    }
                    this.afRDLog = (AFi1hSDK) ((Constructor) declaredConstructor).newInstance(objArr);
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            AFLogger.INSTANCE.e(AFg1cSDK.PLAY_INTEGRITY_API, th2.getMessage() != null ? th2.getMessage() : "", th2, false, false);
        }
        return this.afRDLog;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final AFg1bSDK afInfoLog() {
        AFg1bSDK aFg1bSDK = this.afLogForce;
        if (aFg1bSDK != null) {
            return aFg1bSDK;
        }
        AFh1uSDK aFh1uSDK = new AFh1uSDK(this);
        this.afLogForce = aFh1uSDK;
        return aFh1uSDK;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final AFb1hSDK afLogForce() {
        AFc1eSDK aFc1eSDK = this.valueOf;
        if (aFc1eSDK == null) {
            aFc1eSDK = new AFc1eSDK();
            this.valueOf = aFc1eSDK;
        }
        return new AFb1cSDK(aFc1eSDK, AFInAppEventParameterName(), AFInAppEventType());
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final AFa1lSDK afVerboseLog() {
        AFa1lSDK aFa1lSDK = this.afDebugLog;
        if (aFa1lSDK != null) {
            return aFa1lSDK;
        }
        AFa1gSDK aFa1gSDK = new AFa1gSDK(component4());
        this.afDebugLog = aFa1gSDK;
        return aFa1gSDK;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final AFh1pSDK afWarnLog() {
        if (AFh1sSDK.getMonetizationNetwork() && this.getLevel == null) {
            this.getLevel = new AFh1oSDK(AFAdRevenueData(), AFLogger());
        }
        return this.getLevel;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final synchronized AFh1xSDK areAllFieldsValid() {
        AFh1xSDK aFh1xSDK;
        aFh1xSDK = this.toString;
        if (aFh1xSDK == null) {
            aFh1xSDK = new AFh1xSDK(component4(), AFAdRevenueData());
            this.toString = aFh1xSDK;
        }
        return aFh1xSDK;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final synchronized AFf1kSDK component1() {
        AFf1kSDK aFf1kSDK;
        aFf1kSDK = this.component2;
        if (aFf1kSDK == null) {
            AFf1hSDK aFf1hSDK = new AFf1hSDK(component4());
            AFf1kSDK aFf1kSDK2 = new AFf1kSDK(new AFf1nSDK(), AFAdRevenueData(), AFInAppEventType(), aFf1hSDK, new AFd1nSDK(afRDLog(), AFAdRevenueData(), AppsFlyerProperties.getInstance(), AFKeystoreWrapper(), getPurchaseToken(), AFInAppEventType()), new AFf1jSDK(AFAdRevenueData(), aFf1hSDK), copydefault());
            this.component2 = aFf1kSDK2;
            aFf1kSDK = aFf1kSDK2;
        }
        return aFf1kSDK;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final synchronized PurchaseHandler component2() {
        PurchaseHandler purchaseHandler;
        purchaseHandler = this.areAllFieldsValid;
        if (purchaseHandler == null) {
            purchaseHandler = new PurchaseHandler(this);
            this.areAllFieldsValid = purchaseHandler;
        }
        return purchaseHandler;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final AFg1nSDK component3() {
        AFg1nSDK aFg1nSDK = this.equals;
        if (aFg1nSDK == null) {
            String strAFLoggerLogLevel = AFLoggerLogLevel();
            Context context = this.getCurrencyIso4217Code.getMonetizationNetwork;
            aFg1nSDK = null;
            if (context != null) {
                AFi1kSDK aFi1iSDK = this.i;
                if (aFi1iSDK == null) {
                    aFi1iSDK = new AFi1iSDK();
                    this.i = aFi1iSDK;
                }
                AFg1uSDK aFg1wSDK = this.unregisterClient;
                if (aFg1wSDK == null) {
                    aFg1wSDK = new AFg1wSDK();
                    this.unregisterClient = aFg1wSDK;
                }
                AFj1lSDK aFj1pSDK = this.copy;
                if (aFj1pSDK == null) {
                    Context context2 = this.getCurrencyIso4217Code.getMonetizationNetwork;
                    if (context2 == null) {
                        k530.f("Context must be set via setContext method before calling this dependency.");
                        return null;
                    }
                    aFj1pSDK = new AFj1pSDK(context2, AFPurchaseDetails());
                    this.copy = aFj1pSDK;
                }
                AFg1vSDK aFg1qSDK = this.afErrorLog;
                if (aFg1qSDK == null) {
                    aFg1qSDK = new AFg1qSDK();
                    this.afErrorLog = aFg1qSDK;
                }
                AFh1xSDK aFh1xSDKAreAllFieldsValid = areAllFieldsValid();
                AFi1kSDK aFi1kSDK = aFi1iSDK;
                AFg1uSDK aFg1uSDK = aFg1wSDK;
                AFj1lSDK aFj1lSDK = aFj1pSDK;
                AFg1vSDK aFg1vSDK = aFg1qSDK;
                AFc1qSDK aFc1qSDKComponent4 = component4();
                AFc1oSDK aFc1oSDKAFAdRevenueData = AFAdRevenueData();
                AFi1pSDK aFi1pSDK = this.w;
                if (aFi1pSDK == null) {
                    Context context3 = this.getCurrencyIso4217Code.getMonetizationNetwork;
                    if (context3 == null) {
                        k530.f("Context must be set via setContext method before calling this dependency.");
                        return null;
                    }
                    aFi1pSDK = new AFi1pSDK(context3);
                    this.w = aFi1pSDK;
                }
                AFi1pSDK aFi1pSDK2 = aFi1pSDK;
                AFf1eSDK aFf1eSDKAFInAppEventType = AFInAppEventType();
                AFc1hSDK aFc1hSDKAFInAppEventParameterName = AFInAppEventParameterName();
                AFg1zSDK aFg1zSDKValueOf = valueOf();
                AFc1eSDK aFc1eSDK = this.valueOf;
                if (aFc1eSDK == null) {
                    aFc1eSDK = new AFc1eSDK();
                    this.valueOf = aFc1eSDK;
                }
                AFg1rSDK aFg1rSDK = new AFg1rSDK(strAFLoggerLogLevel, context, aFi1kSDK, aFg1uSDK, aFj1lSDK, aFg1vSDK, aFh1xSDKAreAllFieldsValid, aFc1qSDKComponent4, aFc1oSDKAFAdRevenueData, aFi1pSDK2, aFf1eSDKAFInAppEventType, aFc1hSDKAFInAppEventParameterName, aFg1zSDKValueOf, aFc1eSDK);
                this.equals = aFg1rSDK;
                return aFg1rSDK;
            }
            k530.f("Context must be set via setContext method before calling this dependency.");
        }
        return aFg1nSDK;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final AFc1qSDK component4() {
        AFc1pSDK aFc1pSDK = this.component1;
        if (aFc1pSDK != null) {
            return aFc1pSDK;
        }
        AFc1pSDK aFc1pSDK2 = new AFc1pSDK(new AFc1gSDK(new d(this, (byte) 1)));
        this.component1 = aFc1pSDK2;
        return aFc1pSDK2;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final synchronized AFd1oSDK copy() {
        AFd1oSDK aFd1lSDK;
        aFd1lSDK = this.hashCode;
        if (aFd1lSDK == null) {
            aFd1lSDK = new AFd1lSDK(this);
            this.hashCode = aFd1lSDK;
        }
        return aFd1lSDK;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final synchronized AFe1oSDK copydefault() {
        AFe1oSDK aFe1oSDK;
        aFe1oSDK = this.copydefault;
        if (aFe1oSDK == null) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 6, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue<Runnable>() { // from class: com.appsflyer.internal.AFc1bSDK.1
                /* JADX INFO: Access modifiers changed from: private */
                @Override // java.util.concurrent.LinkedBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
                /* JADX INFO: renamed from: getMediationNetwork, reason: merged with bridge method [inline-methods] */
                public boolean offer(Runnable runnable) {
                    if (isEmpty()) {
                        return super.offer(runnable);
                    }
                    return false;
                }
            }, new AFa1zSDK());
            threadPoolExecutor.setRejectedExecutionHandler(new RejectedExecutionHandler() { // from class: com.appsflyer.internal.g
                @Override // java.util.concurrent.RejectedExecutionHandler
                public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor2) {
                    AFc1bSDK.getCurrencyIso4217Code(runnable, threadPoolExecutor2);
                }
            });
            aFe1oSDK = new AFe1oSDK(threadPoolExecutor);
            this.copydefault = aFe1oSDK;
        }
        return aFe1oSDK;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final AFi1pSDK d() {
        AFi1pSDK aFi1pSDK = this.w;
        if (aFi1pSDK != null) {
            return aFi1pSDK;
        }
        Context context = this.getCurrencyIso4217Code.getMonetizationNetwork;
        if (context == null) {
            k530.f("Context must be set via setContext method before calling this dependency.");
            return null;
        }
        AFi1pSDK aFi1pSDK2 = new AFi1pSDK(context);
        this.w = aFi1pSDK2;
        return aFi1pSDK2;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final synchronized AFa1cSDK e() {
        AFa1cSDK aFb1zSDK;
        aFb1zSDK = this.v;
        if (aFb1zSDK == null) {
            aFb1zSDK = new AFb1zSDK(AFInAppEventParameterName());
            this.v = aFb1zSDK;
        }
        return aFb1zSDK;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final AFj1lSDK equals() {
        AFj1lSDK aFj1lSDK = this.copy;
        if (aFj1lSDK != null) {
            return aFj1lSDK;
        }
        Context context = this.getCurrencyIso4217Code.getMonetizationNetwork;
        if (context == null) {
            k530.f("Context must be set via setContext method before calling this dependency.");
            return null;
        }
        AFj1pSDK aFj1pSDK = new AFj1pSDK(context, AFPurchaseDetails());
        this.copy = aFj1pSDK;
        return aFj1pSDK;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final AFc1eSDK force() {
        AFc1eSDK aFc1eSDK = this.valueOf;
        if (aFc1eSDK != null) {
            return aFc1eSDK;
        }
        AFc1eSDK aFc1eSDK2 = new AFc1eSDK();
        this.valueOf = aFc1eSDK2;
        return aFc1eSDK2;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final AFe1sSDK getCurrencyIso4217Code() {
        AFe1sSDK aFe1sSDK = this.afWarnLog;
        if (aFe1sSDK != null) {
            return aFe1sSDK;
        }
        AFe1sSDK aFe1sSDK2 = new AFe1sSDK(component4(), AFInAppEventParameterName(), AFAdRevenueData(), getMonetizationNetwork(), component3(), AFInAppEventType(), copydefault());
        this.afWarnLog = aFe1sSDK2;
        return aFe1sSDK2;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final synchronized ScheduledExecutorService getMediationNetwork() {
        ScheduledExecutorService monetizationNetwork;
        monetizationNetwork = this.getRevenue;
        if (monetizationNetwork == null) {
            monetizationNetwork = AFc1kSDK.getMonetizationNetwork();
            this.getRevenue = monetizationNetwork;
        }
        return monetizationNetwork;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final synchronized ExecutorService getMonetizationNetwork() {
        ExecutorService currencyIso4217Code;
        currencyIso4217Code = this.AFAdRevenueData;
        if (currencyIso4217Code == null) {
            currencyIso4217Code = AFc1kSDK.getCurrencyIso4217Code();
            this.AFAdRevenueData = currencyIso4217Code;
        }
        return currencyIso4217Code;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final AFd1nSDK getRevenue() {
        return new AFd1nSDK(afRDLog(), AFAdRevenueData(), AppsFlyerProperties.getInstance(), AFKeystoreWrapper(), getPurchaseToken(), AFInAppEventType());
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final synchronized AFa1mSDK i() {
        AFa1mSDK aFa1mSDK;
        aFa1mSDK = this.force;
        if (aFa1mSDK == null) {
            aFa1mSDK = new AFa1mSDK(this);
            this.force = aFa1mSDK;
        }
        return aFa1mSDK;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final synchronized AFc1tSDK registerClient() {
        AFc1tSDK aFc1vSDK;
        aFc1vSDK = this.AFInAppEventParameterName;
        if (aFc1vSDK == null) {
            aFc1vSDK = new AFc1vSDK(AFInAppEventParameterName(), component4());
            this.AFInAppEventParameterName = aFc1vSDK;
        }
        return aFc1vSDK;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final AFi1kSDK unregisterClient() {
        AFi1kSDK aFi1kSDK = this.i;
        if (aFi1kSDK != null) {
            return aFi1kSDK;
        }
        AFi1iSDK aFi1iSDK = new AFi1iSDK();
        this.i = aFi1iSDK;
        return aFi1iSDK;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final AFb1aSDK v() {
        AFb1aSDK aFb1bSDK = this.e;
        if (aFb1bSDK == null) {
            ScheduledExecutorService level = getLevel();
            AFa1mSDK aFa1mSDKI = i();
            AFi1oSDK aFi1lSDK = this.afInfoLog;
            if (aFi1lSDK == null) {
                aFi1lSDK = new AFi1lSDK();
                this.afInfoLog = aFi1lSDK;
            }
            aFb1bSDK = new AFb1bSDK(level, aFa1mSDKI, aFi1lSDK);
            this.e = aFb1bSDK;
        }
        return aFb1bSDK;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final AFi1oSDK w() {
        AFi1oSDK aFi1oSDK = this.afInfoLog;
        if (aFi1oSDK != null) {
            return aFi1oSDK;
        }
        AFi1lSDK aFi1lSDK = new AFi1lSDK();
        this.afInfoLog = aFi1lSDK;
        return aFi1lSDK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void getCurrencyIso4217Code(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        try {
            threadPoolExecutor.getQueue().put(runnable);
        } catch (InterruptedException e) {
            AFLogger.afErrorLogForExcManagerOnly("could not create executor for queue", e);
            Thread.currentThread().interrupt();
        }
    }
}
