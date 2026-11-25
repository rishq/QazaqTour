package defpackage;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class lp1 implements jp1 {
    private final kp1 appStateMonitor;
    private boolean isRegisteredForAppState = false;
    private aq1 currentAppState = aq1.APPLICATION_PROCESS_STATE_UNKNOWN;
    private final WeakReference<jp1> appStateCallback = new WeakReference<>(this);

    public lp1(kp1 kp1Var) {
        this.appStateMonitor = kp1Var;
    }

    public aq1 getAppState() {
        return this.currentAppState;
    }

    public WeakReference<jp1> getAppStateCallback() {
        return this.appStateCallback;
    }

    public void incrementTsnsCount(int i) {
        this.appStateMonitor.i.addAndGet(i);
    }

    @Override // defpackage.jp1
    public void onUpdateAppState(aq1 aq1Var) {
        aq1 aq1Var2 = this.currentAppState;
        aq1 aq1Var3 = aq1.APPLICATION_PROCESS_STATE_UNKNOWN;
        if (aq1Var2 == aq1Var3) {
            this.currentAppState = aq1Var;
        } else {
            if (aq1Var2 == aq1Var || aq1Var == aq1Var3) {
                return;
            }
            this.currentAppState = aq1.FOREGROUND_BACKGROUND;
        }
    }

    public void registerForAppState() {
        if (this.isRegisteredForAppState) {
            return;
        }
        kp1 kp1Var = this.appStateMonitor;
        this.currentAppState = kp1Var.o;
        WeakReference<jp1> weakReference = this.appStateCallback;
        synchronized (kp1Var.g) {
            kp1Var.g.add(weakReference);
        }
        this.isRegisteredForAppState = true;
    }

    public void unregisterForAppState() {
        if (this.isRegisteredForAppState) {
            kp1 kp1Var = this.appStateMonitor;
            WeakReference<jp1> weakReference = this.appStateCallback;
            synchronized (kp1Var.g) {
                kp1Var.g.remove(weakReference);
            }
            this.isRegisteredForAppState = false;
        }
    }
}
