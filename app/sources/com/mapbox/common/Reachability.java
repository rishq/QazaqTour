package com.mapbox.common;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Looper;
import defpackage.k530;
import defpackage.szr;
import java.io.IOException;
import java.net.InetAddress;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class Reachability implements ReachabilityInterface {
    private ConnectionChangeCallback callback;
    private final ConnectivityManager connectivityManager;
    private final Context context;
    private final String hostname;
    private final ReachabilityOfflineSwitchObserver offlineObserver;
    public int peer;
    public final String TAG = "MapboxReachability";
    public int timeoutInMs = 200;
    private final Map<Long, ReachabilityChanged> listeners = new ConcurrentHashMap();
    private NetworkStatus currentStatus = NetworkStatus.NOT_REACHABLE;
    private boolean networkConnected = true;
    private boolean publish = false;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public class ReachabilityOfflineSwitchObserver implements OfflineSwitchObserver {
        private ReachabilityOfflineSwitchObserver() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$statusChanged$0(boolean z) {
            Reachability.this.setNetworkConnected(z);
            Reachability.this.onNetworkChanged();
        }

        @Override // com.mapbox.common.OfflineSwitchObserver
        public void statusChanged(final boolean z) {
            boolean z2 = Looper.myLooper() == Looper.getMainLooper();
            Runnable runnable = new Runnable() { // from class: com.mapbox.common.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.b.lambda$statusChanged$0(z);
                }
            };
            if (z2) {
                runnable.run();
            } else {
                new Handler(Looper.getMainLooper()).post(runnable);
            }
        }
    }

    public Reachability(String str) {
        Context context = MapboxSDKCommon.INSTANCE.getContext();
        this.context = context;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        this.connectivityManager = connectivityManager;
        this.callback = null;
        if (connectivityManager == null) {
            k530.h("This Android platform doesn't have Connectivity Service");
            throw null;
        }
        this.hostname = str;
        if (szr.n(context, "android.permission.ACCESS_NETWORK_STATE") == 0) {
            NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).addCapability(16).build();
            Log.info("Application permission for ACCESS_NETWORK_STATE granted", "MapboxReachability");
            ConnectionChangeCallback connectionChangeCallback = new ConnectionChangeCallback(this);
            try {
                connectivityManager.registerNetworkCallback(networkRequestBuild, connectionChangeCallback);
                this.callback = connectionChangeCallback;
            } catch (RuntimeException e) {
                Log.error("Failed to subscribe to network connectivity changes: " + e.getMessage(), "MapboxReachability");
            }
        } else {
            Log.warning("Couldn't get application permission for ACCESS_NETWORK_STATE", "MapboxReachability");
        }
        ReachabilityOfflineSwitchObserver reachabilityOfflineSwitchObserver = new ReachabilityOfflineSwitchObserver();
        this.offlineObserver = reachabilityOfflineSwitchObserver;
        OfflineSwitch.getInstance().registerObserver(reachabilityOfflineSwitchObserver);
        onNetworkChanged();
    }

    public static ReachabilityInterface createPlatformReachability(String str) {
        return new Reachability(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void setNetworkConnected(boolean z) {
        this.networkConnected = z;
    }

    @Override // com.mapbox.common.ReachabilityInterface
    public synchronized long addListener(ReachabilityChanged reachabilityChanged) {
        long newId;
        newId = IdGenerator.getNewId();
        this.listeners.put(Long.valueOf(newId), reachabilityChanged);
        reachabilityChanged.run(this.currentStatus);
        this.publish = true;
        return newId;
    }

    @Override // com.mapbox.common.ReachabilityInterface
    public synchronized NetworkStatus currentNetworkStatus() {
        return this.currentStatus;
    }

    public void finalize() {
        OfflineSwitch.getInstance().unregisterObserver(this.offlineObserver);
        try {
            ConnectionChangeCallback connectionChangeCallback = this.callback;
            if (connectionChangeCallback != null) {
                this.connectivityManager.unregisterNetworkCallback(connectionChangeCallback);
            }
            super.finalize();
        } catch (Throwable th) {
            Log.error(th.toString(), "MapboxReachability");
        }
    }

    @Override // com.mapbox.common.ReachabilityInterface
    public synchronized boolean isReachable() {
        boolean z = false;
        if (!this.networkConnected) {
            return false;
        }
        String str = this.hostname;
        if (str == null || str.isEmpty()) {
            if (szr.n(this.context, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                try {
                    ConnectivityManager connectivityManager = this.connectivityManager;
                    NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                    if (networkCapabilities != null && networkCapabilities.hasCapability(12)) {
                        z = true;
                    }
                    return z;
                } catch (RuntimeException e) {
                    Log.error("ConnectivityManager interaction failed with exception: " + e.getMessage(), "MapboxReachability");
                }
            }
            return false;
        }
        try {
            return InetAddress.getByName(this.hostname).isReachable(this.timeoutInMs);
        } catch (IOException e2) {
            Log.warning("Network error. " + e2.getMessage(), "MapboxReachability");
            return false;
        } catch (IllegalArgumentException e3) {
            Log.warning("Bad timeout. " + e3.getMessage(), "MapboxReachability");
            return false;
        }
        throw th;
    }

    public synchronized void onNetworkChanged() {
        NetworkStatus networkStatus = this.currentStatus;
        this.currentStatus = NetworkStatus.NOT_REACHABLE;
        if (this.networkConnected) {
            if (szr.n(this.context, "android.permission.ACCESS_NETWORK_STATE") == -1) {
                Log.warning("Unable to get application permission for ACCESS_NETWORK_STATE", "MapboxReachability");
                return;
            }
            try {
                ConnectivityManager connectivityManager = this.connectivityManager;
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                if (networkCapabilities != null) {
                    if (networkCapabilities.hasTransport(1)) {
                        this.currentStatus = NetworkStatus.REACHABLE_VIA_WI_FI;
                    } else if (networkCapabilities.hasTransport(0)) {
                        this.currentStatus = NetworkStatus.REACHABLE_VIA_WWAN;
                    } else if (networkCapabilities.hasTransport(3)) {
                        this.currentStatus = NetworkStatus.REACHABLE_VIA_ETHERNET;
                    }
                }
            } catch (RuntimeException e) {
                Log.error("ConnectivityManager interaction failed with exception: " + e.getMessage(), "MapboxReachability");
                return;
            }
        }
        if (this.publish && networkStatus != this.currentStatus) {
            Iterator<ReachabilityChanged> it = this.listeners.values().iterator();
            while (it.hasNext()) {
                it.next().run(this.currentStatus);
            }
        }
    }

    @Override // com.mapbox.common.ReachabilityInterface
    public synchronized boolean removeListener(long j) {
        try {
            this.listeners.remove(Long.valueOf(j));
            if (this.listeners.isEmpty()) {
                this.publish = false;
            }
        } catch (Exception unused) {
            return false;
        }
        return true;
    }
}
