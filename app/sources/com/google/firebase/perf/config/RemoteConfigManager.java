package com.google.firebase.perf.config;

import android.content.Context;
import android.content.pm.PackageManager;
import defpackage.Cfor;
import defpackage.a3d;
import defpackage.b71;
import defpackage.czs;
import defpackage.fzs;
import defpackage.g4d;
import defpackage.l4d;
import defpackage.m4d;
import defpackage.nt5;
import defpackage.yao;
import defpackage.yu2;
import defpackage.z99;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class RemoteConfigManager {
    private static final long FETCH_NEVER_HAPPENED_TIMESTAMP_MS = 0;
    private static final String FIREPERF_FRC_NAMESPACE_NAME = "fireperf";
    private static final long MIN_APP_START_CONFIG_FETCH_DELAY_MS = 5000;
    private static final int RANDOM_APP_START_CONFIG_FETCH_DELAY_MS = 25000;
    private final ConcurrentHashMap<String, l4d> allRcConfigMap;
    private final long appStartConfigFetchDelayInMs;
    private final long appStartTimeInMs;
    private final z99 cache;
    private final Executor executor;
    private g4d firebaseRemoteConfig;
    private long firebaseRemoteConfigLastFetchTimestampMs;
    private Cfor firebaseRemoteConfigProvider;
    private static final b71 logger = b71.d();
    private static final RemoteConfigManager instance = new RemoteConfigManager();
    private static final long TIME_AFTER_WHICH_A_FETCH_IS_CONSIDERED_STALE_MS = 43200000;

    private RemoteConfigManager() {
        this(z99.b(), new ThreadPoolExecutor(0, 1, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue()), null, ((long) new Random().nextInt(RANDOM_APP_START_CONFIG_FETCH_DELAY_MS)) + MIN_APP_START_CONFIG_FETCH_DELAY_MS, getInitialStartupMillis());
    }

    public static long getInitialStartupMillis() {
        yu2 yu2Var;
        try {
            yu2Var = (yu2) a3d.c().b(yu2.class);
        } catch (IllegalStateException unused) {
            logger.a("Unable to get StartupTime instance.");
            yu2Var = null;
        }
        return yu2Var != null ? yu2Var.a : System.currentTimeMillis();
    }

    public static RemoteConfigManager getInstance() {
        return instance;
    }

    private l4d getRemoteConfigValue(String str) {
        triggerRemoteConfigFetchIfNecessary();
        if (!isFirebaseRemoteConfigAvailable() || !this.allRcConfigMap.containsKey(str)) {
            return null;
        }
        m4d m4dVar = (m4d) this.allRcConfigMap.get(str);
        if (m4dVar.e() != 2) {
            return null;
        }
        logger.b("Fetched value: '%s' for key: '%s' from Firebase Remote Config.", m4dVar.d(), str);
        return m4dVar;
    }

    public static int getVersionCode(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }

    private boolean hasAppStartConfigFetchDelayElapsed(long j) {
        return j - this.appStartTimeInMs >= this.appStartConfigFetchDelayInMs;
    }

    private boolean hasLastFetchBecomeStale(long j) {
        return j - this.firebaseRemoteConfigLastFetchTimestampMs > TIME_AFTER_WHICH_A_FETCH_IS_CONSIDERED_STALE_MS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch$0(Boolean bool) {
        syncConfigValues(this.firebaseRemoteConfig.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch$1(Exception exc) {
        logger.g("Call to Remote Config failed: %s. This may cause a degraded experience with Firebase Performance. Please reach out to Firebase Support https://firebase.google.com/support/", exc);
        this.firebaseRemoteConfigLastFetchTimestampMs = 0L;
    }

    private boolean shouldFetchAndActivateRemoteConfigValues() {
        long currentSystemTimeMillis = getCurrentSystemTimeMillis();
        return hasAppStartConfigFetchDelayElapsed(currentSystemTimeMillis) && hasLastFetchBecomeStale(currentSystemTimeMillis);
    }

    private void triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch() {
        this.firebaseRemoteConfigLastFetchTimestampMs = getCurrentSystemTimeMillis();
        this.firebaseRemoteConfig.a().addOnSuccessListener(this.executor, new fzs(this)).addOnFailureListener(this.executor, new fzs(this));
    }

    private void triggerRemoteConfigFetchIfNecessary() {
        if (isFirebaseRemoteConfigAvailable()) {
            if (this.allRcConfigMap.isEmpty()) {
                this.allRcConfigMap.putAll(this.firebaseRemoteConfig.b());
            }
            if (shouldFetchAndActivateRemoteConfigValues()) {
                triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch();
            }
        }
    }

    public yao getBoolean(String str) {
        if (str == null) {
            logger.a("The key to get Remote Config boolean value is null.");
            return new yao();
        }
        l4d remoteConfigValue = getRemoteConfigValue(str);
        if (remoteConfigValue != null) {
            try {
                return new yao(Boolean.valueOf(((m4d) remoteConfigValue).a()));
            } catch (IllegalArgumentException unused) {
                m4d m4dVar = (m4d) remoteConfigValue;
                if (!m4dVar.d().isEmpty()) {
                    logger.b("Could not parse value: '%s' for key: '%s'.", m4dVar.d(), str);
                }
            }
        }
        return new yao();
    }

    public long getCurrentSystemTimeMillis() {
        return System.currentTimeMillis();
    }

    public yao getDouble(String str) {
        if (str == null) {
            logger.a("The key to get Remote Config double value is null.");
            return new yao();
        }
        l4d remoteConfigValue = getRemoteConfigValue(str);
        if (remoteConfigValue != null) {
            try {
                return new yao(Double.valueOf(((m4d) remoteConfigValue).b()));
            } catch (IllegalArgumentException unused) {
                m4d m4dVar = (m4d) remoteConfigValue;
                if (!m4dVar.d().isEmpty()) {
                    logger.b("Could not parse value: '%s' for key: '%s'.", m4dVar.d(), str);
                }
            }
        }
        return new yao();
    }

    public yao getLong(String str) {
        if (str == null) {
            logger.a("The key to get Remote Config long value is null.");
            return new yao();
        }
        l4d remoteConfigValue = getRemoteConfigValue(str);
        if (remoteConfigValue != null) {
            try {
                return new yao(Long.valueOf(((m4d) remoteConfigValue).c()));
            } catch (IllegalArgumentException unused) {
                m4d m4dVar = (m4d) remoteConfigValue;
                if (!m4dVar.d().isEmpty()) {
                    logger.b("Could not parse value: '%s' for key: '%s'.", m4dVar.d(), str);
                }
            }
        }
        return new yao();
    }

    public <T> T getRemoteConfigValueOrDefault(String str, T t) {
        l4d remoteConfigValue = getRemoteConfigValue(str);
        if (remoteConfigValue != null) {
            try {
                if (t instanceof Boolean) {
                    return (T) Boolean.valueOf(((m4d) remoteConfigValue).a());
                }
                if (t instanceof Double) {
                    return (T) Double.valueOf(((m4d) remoteConfigValue).b());
                }
                if (!(t instanceof Long) && !(t instanceof Integer)) {
                    if (t instanceof String) {
                        return (T) ((m4d) remoteConfigValue).d();
                    }
                    T t2 = (T) ((m4d) remoteConfigValue).d();
                    try {
                        logger.b("No matching type found for the defaultValue: '%s', using String.", t);
                        return t2;
                    } catch (IllegalArgumentException unused) {
                        t = t2;
                        m4d m4dVar = (m4d) remoteConfigValue;
                        if (!m4dVar.d().isEmpty()) {
                            logger.b("Could not parse value: '%s' for key: '%s'.", m4dVar.d(), str);
                        }
                        return t;
                    }
                }
                return (T) Long.valueOf(((m4d) remoteConfigValue).c());
            } catch (IllegalArgumentException unused2) {
            }
        }
        return t;
    }

    public yao getString(String str) {
        if (str == null) {
            logger.a("The key to get Remote Config String value is null.");
            return new yao();
        }
        l4d remoteConfigValue = getRemoteConfigValue(str);
        return remoteConfigValue != null ? new yao(((m4d) remoteConfigValue).d()) : new yao();
    }

    public boolean isFirebaseRemoteConfigAvailable() {
        Cfor cfor;
        czs czsVar;
        if (this.firebaseRemoteConfig == null && (cfor = this.firebaseRemoteConfigProvider) != null && (czsVar = (czs) cfor.get()) != null) {
            this.firebaseRemoteConfig = czsVar.b(FIREPERF_FRC_NAMESPACE_NAME);
        }
        return this.firebaseRemoteConfig != null;
    }

    public boolean isLastFetchFailed() {
        g4d g4dVar = this.firebaseRemoteConfig;
        return g4dVar == null || g4dVar.c().a == 1 || this.firebaseRemoteConfig.c().a == 2;
    }

    public void setFirebaseRemoteConfigProvider(Cfor cfor) {
        this.firebaseRemoteConfigProvider = cfor;
    }

    public void syncConfigValues(Map<String, l4d> map) {
        this.allRcConfigMap.putAll(map);
        for (String str : this.allRcConfigMap.keySet()) {
            if (!map.containsKey(str)) {
                this.allRcConfigMap.remove(str);
            }
        }
        nt5 nt5VarK0 = nt5.k0();
        ConcurrentHashMap<String, l4d> concurrentHashMap = this.allRcConfigMap;
        nt5VarK0.getClass();
        l4d l4dVar = concurrentHashMap.get("fpr_experiment_app_start_ttid");
        if (l4dVar == null) {
            logger.a("ExperimentTTID remote config flag does not exist.");
            return;
        }
        try {
            this.cache.g("com.google.firebase.perf.ExperimentTTID", ((m4d) l4dVar).a());
        } catch (Exception unused) {
            logger.a("ExperimentTTID remote config flag has invalid value, expected boolean.");
        }
    }

    public RemoteConfigManager(z99 z99Var, Executor executor, g4d g4dVar, long j, long j2) {
        ConcurrentHashMap<String, l4d> concurrentHashMap;
        this.firebaseRemoteConfigLastFetchTimestampMs = 0L;
        this.cache = z99Var;
        this.executor = executor;
        this.firebaseRemoteConfig = g4dVar;
        if (g4dVar == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
        } else {
            concurrentHashMap = new ConcurrentHashMap<>(g4dVar.b());
        }
        this.allRcConfigMap = concurrentHashMap;
        this.appStartTimeInMs = j2;
        this.appStartConfigFetchDelayInMs = j;
    }
}
