package com.google.firebase.messaging;

import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import ch.qos.logback.core.CoreConstants;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import defpackage.Cfor;
import defpackage.a3d;
import defpackage.b470;
import defpackage.b7t;
import defpackage.bb20;
import defpackage.c31;
import defpackage.cn1;
import defpackage.cn3;
import defpackage.dxa;
import defpackage.e7z;
import defpackage.f1y;
import defpackage.g1f;
import defpackage.hey;
import defpackage.hmd;
import defpackage.ic0;
import defpackage.j23;
import defpackage.k2l;
import defpackage.k530;
import defpackage.k8c;
import defpackage.kkl;
import defpackage.ks8;
import defpackage.ldu;
import defpackage.n3d;
import defpackage.o3d;
import defpackage.og9;
import defpackage.om8;
import defpackage.p3d;
import defpackage.rbc;
import defpackage.s39;
import defpackage.s3d;
import defpackage.sbc;
import defpackage.sq00;
import defpackage.tax;
import defpackage.tg5;
import defpackage.uax;
import defpackage.v90;
import defpackage.vlf;
import defpackage.w470;
import defpackage.x6z;
import defpackage.yhx;
import defpackage.z070;
import defpackage.z21;
import defpackage.zg5;
import io.netty.handler.codec.http.HttpConstants;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessaging {
    private static final String EXTRA_DUMMY_P_INTENT = "app";
    static final String GMS_PACKAGE = "com.google.android.gms";

    @Deprecated
    public static final String INSTANCE_ID_SCOPE = "FCM";
    private static final long MIN_DELAY_SEC = 30;
    private static final String SEND_INTENT_ACTION = "com.google.android.gcm.intent.SEND";
    private static final String SUBTYPE_DEFAULT = "";
    static final String TAG = "FirebaseMessaging";
    private static uax store;
    static ScheduledExecutorService syncExecutor;
    private final s3d autoInit;
    private final Context context;
    private final Executor fileExecutor;
    private final a3d firebaseApp;
    private final g1f gmsRpc;
    private final o3d iid;
    private final Executor initExecutor;
    private final Application.ActivityLifecycleCallbacks lifecycleCallbacks;
    private final k2l metadata;
    private final b7t requestDeduplicator;
    private boolean syncScheduledOrRunning;
    private final Task<e7z> topicsSubscriberTask;
    private static final long MAX_DELAY_SEC = 28800;
    static Cfor transportFactory = new zg5(5);

    public FirebaseMessaging(a3d a3dVar, o3d o3dVar, Cfor cfor, yhx yhxVar, final k2l k2lVar, final g1f g1fVar, Executor executor, Executor executor2, Executor executor3) {
        final byte b = 0;
        this.syncScheduledOrRunning = false;
        transportFactory = cfor;
        this.firebaseApp = a3dVar;
        this.autoInit = new s3d(this, yhxVar);
        a3dVar.a();
        final Context context = a3dVar.a;
        this.context = context;
        sbc sbcVar = new sbc();
        this.lifecycleCallbacks = sbcVar;
        this.metadata = k2lVar;
        this.gmsRpc = g1fVar;
        this.requestDeduplicator = new b7t(executor);
        this.initExecutor = executor2;
        this.fileExecutor = executor3;
        a3dVar.a();
        Context context2 = a3dVar.a;
        if (context2 instanceof Application) {
            ((Application) context2).registerActivityLifecycleCallbacks(sbcVar);
        } else {
            Log.w(TAG, "Context " + context2 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (o3dVar != null) {
            o3dVar.a();
        }
        final byte b2 = 1;
        executor2.execute(new Runnable(this) { // from class: q3d
            public final /* synthetic */ FirebaseMessaging c;

            {
                this.c = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                FirebaseMessaging firebaseMessaging = this.c;
                switch (b3) {
                    case 0:
                        firebaseMessaging.lambda$new$4();
                        break;
                    default:
                        firebaseMessaging.lambda$new$2();
                        break;
                }
            }
        });
        final ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new kkl("Firebase-Messaging-Topics-Io"));
        w470 w470VarB = Tasks.b(scheduledThreadPoolExecutor, new Callable() { // from class: d7z
            @Override // java.util.concurrent.Callable
            public final Object call() {
                c7z c7zVar;
                Context context3 = context;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = scheduledThreadPoolExecutor;
                FirebaseMessaging firebaseMessaging = this;
                k2l k2lVar2 = k2lVar;
                g1f g1fVar2 = g1fVar;
                synchronized (c7z.class) {
                    try {
                        WeakReference weakReference = c7z.c;
                        c7z c7zVar2 = weakReference != null ? (c7z) weakReference.get() : null;
                        if (c7zVar2 == null) {
                            SharedPreferences sharedPreferences = context3.getSharedPreferences("com.google.android.gms.appid", 0);
                            c7zVar = new c7z(sharedPreferences, scheduledThreadPoolExecutor2);
                            synchronized (c7zVar) {
                                c7zVar.a = c9j.k(sharedPreferences, scheduledThreadPoolExecutor2);
                            }
                            c7z.c = new WeakReference(c7zVar);
                        } else {
                            c7zVar = c7zVar2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return new e7z(firebaseMessaging, k2lVar2, c7zVar, g1fVar2, context3, scheduledThreadPoolExecutor2);
            }
        });
        this.topicsSubscriberTask = w470VarB;
        w470VarB.addOnSuccessListener(executor2, new p3d(this, b));
        executor2.execute(new Runnable(this) { // from class: q3d
            public final /* synthetic */ FirebaseMessaging c;

            {
                this.c = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                FirebaseMessaging firebaseMessaging = this.c;
                switch (b3) {
                    case 0:
                        firebaseMessaging.lambda$new$4();
                        break;
                    default:
                        firebaseMessaging.lambda$new$2();
                        break;
                }
            }
        });
    }

    public static synchronized void clearStoreForTest() {
        store = null;
    }

    public static void clearTransportFactoryForTest() {
        transportFactory = new Cfor() { // from class: r3d
            @Override // defpackage.Cfor
            public final Object get() {
                return FirebaseMessaging.lambda$clearTransportFactoryForTest$12();
            }
        };
    }

    public static synchronized FirebaseMessaging getInstance(a3d a3dVar) {
        FirebaseMessaging firebaseMessaging;
        firebaseMessaging = (FirebaseMessaging) a3dVar.b(FirebaseMessaging.class);
        cn1.y(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    private static synchronized uax getStore(Context context) {
        uax uaxVar;
        uaxVar = store;
        if (uaxVar == null) {
            uaxVar = new uax(context);
            store = uaxVar;
        }
        return uaxVar;
    }

    private String getSubtype() {
        a3d a3dVar = this.firebaseApp;
        a3dVar.a();
        return "[DEFAULT]".equals(a3dVar.b) ? "" : this.firebaseApp.d();
    }

    public static sq00 getTransportFactory() {
        return (sq00) transportFactory.get();
    }

    private void handleProxiedNotificationData() {
        Task taskC;
        int i;
        ldu lduVar = this.gmsRpc.c;
        byte b = 1;
        if (lduVar.c.a() >= 241100000) {
            b470 b470VarA = b470.a(lduVar.b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (b470VarA) {
                i = b470VarA.a;
                b470VarA.a = i + 1;
            }
            taskC = b470VarA.b(new z070(i, 5, bundle, (byte) 1)).continueWith(og9.d, vlf.x);
        } else {
            taskC = Tasks.c(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        taskC.addOnSuccessListener(this.initExecutor, new p3d(this, b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initializeProxyNotifications, reason: merged with bridge method [inline-methods] */
    public void lambda$new$4() {
        c31.d(this.context);
        bb20.B0(this.context, this.gmsRpc, shouldRetainProxyNotifications());
        if (shouldRetainProxyNotifications()) {
            handleProxiedNotificationData();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invokeOnTokenRefresh, reason: merged with bridge method [inline-methods] */
    public void lambda$new$1(String str) {
        a3d a3dVar = this.firebaseApp;
        a3dVar.a();
        if ("[DEFAULT]".equals(a3dVar.b)) {
            if (Log.isLoggable(TAG, 3)) {
                StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                a3d a3dVar2 = this.firebaseApp;
                a3dVar2.a();
                sb.append(a3dVar2.b);
                Log.d(TAG, sb.toString());
            }
            Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
            intent.putExtra("token", str);
            new s39(this.context).J(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Task lambda$blockingGetToken$13(String str, tax taxVar, String str2) throws Exception {
        uax store2 = getStore(this.context);
        String subtype = getSubtype();
        String strA = this.metadata.a();
        synchronized (store2) {
            String strA2 = tax.a(System.currentTimeMillis(), str2, strA);
            if (strA2 != null) {
                SharedPreferences.Editor editorEdit = store2.a.edit();
                editorEdit.putString(uax.a(subtype, str), strA2);
                editorEdit.commit();
            }
        }
        if (taxVar == null || !str2.equals(taxVar.a)) {
            lambda$new$1(str2);
        }
        return Tasks.d(str2);
    }

    private Task lambda$blockingGetToken$14(String str, tax taxVar) {
        g1f g1fVar = this.gmsRpc;
        return g1fVar.a(g1fVar.c(k2l.b(g1fVar.a), "*", new Bundle())).onSuccessTask(this.fileExecutor, new v90(this, str, taxVar, (byte) 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ sq00 lambda$clearTransportFactoryForTest$12() {
        return null;
    }

    private /* synthetic */ void lambda$deleteToken$8(hey heyVar) {
        try {
            k2l.b(this.firebaseApp);
            throw null;
        } catch (Exception e) {
            heyVar.a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$deleteToken$9(hey heyVar) {
        try {
            g1f g1fVar = this.gmsRpc;
            g1fVar.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("delete", "1");
            Tasks.await(g1fVar.a(g1fVar.c(k2l.b(g1fVar.a), "*", bundle)));
            uax store2 = getStore(this.context);
            String subtype = getSubtype();
            String strB = k2l.b(this.firebaseApp);
            synchronized (store2) {
                String strA = uax.a(subtype, strB);
                SharedPreferences.Editor editorEdit = store2.a.edit();
                editorEdit.remove(strA);
                editorEdit.commit();
            }
            heyVar.b(null);
        } catch (Exception e) {
            heyVar.a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getToken$7(hey heyVar) {
        try {
            heyVar.b(blockingGetToken());
        } catch (Exception e) {
            heyVar.a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleProxiedNotificationData$5(CloudMessage cloudMessage) {
        if (cloudMessage != null) {
            cn3.j0(cloudMessage.Z());
            handleProxiedNotificationData();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2() {
        if (isAutoInitEnabled()) {
            startSyncIfNecessary();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$3(e7z e7zVar) {
        if (isAutoInitEnabled()) {
            e7zVar.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setNotificationDelegationEnabled$6(Void r2) {
        bb20.B0(this.context, this.gmsRpc, shouldRetainProxyNotifications());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ sq00 lambda$static$0() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Task lambda$subscribeToTopic$10(String str, e7z e7zVar) throws Exception {
        e7zVar.getClass();
        w470 w470VarC = e7zVar.c(new x6z("S", str));
        e7zVar.e();
        return w470VarC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Task lambda$unsubscribeFromTopic$11(String str, e7z e7zVar) throws Exception {
        e7zVar.getClass();
        w470 w470VarC = e7zVar.c(new x6z("U", str));
        e7zVar.e();
        return w470VarC;
    }

    private boolean shouldRetainProxyNotifications() {
        c31.d(this.context);
        if (!c31.e(this.context)) {
            return false;
        }
        if (this.firebaseApp.b(ic0.class) != null) {
            return true;
        }
        return cn3.G() && transportFactory != null;
    }

    private synchronized void startSync() {
        if (!this.syncScheduledOrRunning) {
            syncWithDelaySecondsInternal(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startSyncIfNecessary() {
        if (tokenNeedsRefresh(getTokenWithoutTriggeringSync())) {
            startSync();
        }
    }

    public String blockingGetToken() throws IOException {
        Task taskContinueWithTask;
        tax tokenWithoutTriggeringSync = getTokenWithoutTriggeringSync();
        if (!tokenNeedsRefresh(tokenWithoutTriggeringSync)) {
            return tokenWithoutTriggeringSync.a;
        }
        String strB = k2l.b(this.firebaseApp);
        b7t b7tVar = this.requestDeduplicator;
        synchronized (b7tVar) {
            taskContinueWithTask = (Task) b7tVar.b.get(strB);
            if (taskContinueWithTask == null) {
                if (Log.isLoggable(TAG, 3)) {
                    Log.d(TAG, "Making new request for: " + strB);
                }
                taskContinueWithTask = lambda$blockingGetToken$14(strB, tokenWithoutTriggeringSync).continueWithTask(b7tVar.a, new tg5(b7tVar, strB));
                b7tVar.b.put(strB, taskContinueWithTask);
            } else if (Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Joining ongoing request for: " + strB);
            }
        }
        try {
            return (String) Tasks.await(taskContinueWithTask);
        } catch (InterruptedException | ExecutionException e) {
            throw new IOException(e);
        }
    }

    public Task<Void> deleteToken() {
        if (getTokenWithoutTriggeringSync() == null) {
            return Tasks.d(null);
        }
        hey heyVar = new hey();
        Executors.newSingleThreadExecutor(new kkl("Firebase-Messaging-Network-Io")).execute(new om8(this, heyVar, (byte) 18));
        return heyVar.a;
    }

    public boolean deliveryMetricsExportToBigQueryEnabled() {
        return cn3.G();
    }

    public void enqueueTaskWithDelaySeconds(Runnable runnable, long j) {
        synchronized (FirebaseMessaging.class) {
            try {
                ScheduledExecutorService scheduledThreadPoolExecutor = syncExecutor;
                if (scheduledThreadPoolExecutor == null) {
                    scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new kkl("TAG"));
                    syncExecutor = scheduledThreadPoolExecutor;
                }
                scheduledThreadPoolExecutor.schedule(runnable, j, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Context getApplicationContext() {
        return this.context;
    }

    public Task<String> getToken() {
        hey heyVar = new hey();
        this.initExecutor.execute(new z21(this, heyVar, HttpConstants.CR));
        return heyVar.a;
    }

    public tax getTokenWithoutTriggeringSync() {
        tax taxVarB;
        uax store2 = getStore(this.context);
        String subtype = getSubtype();
        String strB = k2l.b(this.firebaseApp);
        synchronized (store2) {
            taxVarB = tax.b(store2.a.getString(uax.a(subtype, strB), null));
        }
        return taxVarB;
    }

    public Task<e7z> getTopicsSubscriberTask() {
        return this.topicsSubscriberTask;
    }

    public boolean isAutoInitEnabled() {
        boolean zBooleanValue;
        s3d s3dVar = this.autoInit;
        synchronized (s3dVar) {
            try {
                s3dVar.a();
                Boolean bool = s3dVar.d;
                zBooleanValue = bool != null ? bool.booleanValue() : s3dVar.e.firebaseApp.h();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    public boolean isGmsCorePresent() {
        return this.metadata.d();
    }

    public boolean isNotificationDelegationEnabled() {
        return c31.e(this.context);
    }

    @Deprecated
    public void send(RemoteMessage remoteMessage) {
        if (TextUtils.isEmpty(remoteMessage.e0())) {
            k530.l("Missing 'to'");
            return;
        }
        Intent intent = new Intent(SEND_INTENT_ACTION);
        Intent intent2 = new Intent();
        intent2.setPackage("com.google.example.invalidpackage");
        intent.putExtra(EXTRA_DUMMY_P_INTENT, PendingIntent.getBroadcast(this.context, 0, intent2, 67108864));
        intent.setPackage("com.google.android.gms");
        remoteMessage.n0(intent);
        this.context.sendOrderedBroadcast(intent, "com.google.android.gtalkservice.permission.GTALK_SERVICE");
    }

    public void setAutoInitEnabled(boolean z) {
        s3d s3dVar = this.autoInit;
        synchronized (s3dVar) {
            try {
                s3dVar.a();
                rbc rbcVar = s3dVar.c;
                if (rbcVar != null) {
                    ((dxa) s3dVar.a).b(rbcVar);
                    s3dVar.c = null;
                }
                a3d a3dVar = s3dVar.e.firebaseApp;
                a3dVar.a();
                SharedPreferences.Editor editorEdit = a3dVar.a.getSharedPreferences("com.google.firebase.messaging", 0).edit();
                editorEdit.putBoolean("auto_init", z);
                editorEdit.apply();
                if (z) {
                    s3dVar.e.startSyncIfNecessary();
                }
                s3dVar.d = Boolean.valueOf(z);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setDeliveryMetricsExportToBigQuery(boolean z) {
        a3d a3dVarC = a3d.c();
        a3dVarC.a();
        a3dVarC.a.getSharedPreferences("com.google.firebase.messaging", 0).edit().putBoolean("export_to_big_query", z).apply();
        bb20.B0(this.context, this.gmsRpc, shouldRetainProxyNotifications());
    }

    public Task<Void> setNotificationDelegationEnabled(boolean z) {
        w470 w470VarD;
        Executor executor = this.initExecutor;
        Context context = this.context;
        if (Build.VERSION.SDK_INT >= 29) {
            hey heyVar = new hey();
            executor.execute(new hmd(context, z, heyVar, (byte) 2));
            w470VarD = heyVar.a;
        } else {
            w470VarD = Tasks.d(null);
        }
        w470VarD.addOnSuccessListener(new ks8((byte) 1), new k8c(this, (byte) 9));
        return w470VarD;
    }

    public synchronized void setSyncScheduledOrRunning(boolean z) {
        this.syncScheduledOrRunning = z;
    }

    public Task<Void> subscribeToTopic(String str) {
        return this.topicsSubscriberTask.onSuccessTask(new j23(str, (byte) 1));
    }

    public synchronized void syncWithDelaySecondsInternal(long j) {
        enqueueTaskWithDelaySeconds(new f1y(this, Math.min(Math.max(MIN_DELAY_SEC, 2 * j), MAX_DELAY_SEC)), j);
        this.syncScheduledOrRunning = true;
    }

    public boolean tokenNeedsRefresh(tax taxVar) {
        if (taxVar != null) {
            return System.currentTimeMillis() > taxVar.c + CoreConstants.MILLIS_IN_ONE_WEEK || !this.metadata.a().equals(taxVar.b);
        }
        return true;
    }

    public Task<Void> unsubscribeFromTopic(String str) {
        return this.topicsSubscriberTask.onSuccessTask(new j23(str, (byte) 2));
    }

    public static synchronized FirebaseMessaging getInstance() {
        return getInstance(a3d.c());
    }

    public FirebaseMessaging(a3d a3dVar, o3d o3dVar, Cfor cfor, Cfor cfor2, n3d n3dVar, Cfor cfor3, yhx yhxVar, k2l k2lVar) {
        this(a3dVar, o3dVar, cfor3, yhxVar, k2lVar, new g1f(a3dVar, k2lVar, cfor, cfor2, n3dVar), Executors.newSingleThreadExecutor(new kkl("Firebase-Messaging-Task")), new ScheduledThreadPoolExecutor(1, new kkl("Firebase-Messaging-Init")), new ThreadPoolExecutor(0, 1, MIN_DELAY_SEC, TimeUnit.SECONDS, new LinkedBlockingQueue(), new kkl("Firebase-Messaging-File-Io")));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FirebaseMessaging(a3d a3dVar, o3d o3dVar, Cfor cfor, Cfor cfor2, n3d n3dVar, Cfor cfor3, yhx yhxVar) {
        this(a3dVar, o3dVar, cfor, cfor2, n3dVar, cfor3, yhxVar, new k2l(a3dVar.a));
        a3dVar.a();
    }
}
