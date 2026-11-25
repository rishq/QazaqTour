package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ji implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ byte b;
    public final Object c;

    public ji() {
        this.b = (byte) 0;
        this.c = ut3.I(Integer.MAX_VALUE, null, null, 6);
    }

    public sm3 a() {
        return (sm3) this.c;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004f  */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                activity.getClass();
                ((sm3) obj).mo44trySendJP2dKIU(new ye(new WeakReference(activity), ze.Created));
                return;
            case 1:
                activity.getClass();
                ((lp3) obj).i(activity);
                return;
            case 2:
                ((je50) obj).g(new hn50(this, bundle, activity));
                return;
            default:
                uq60 uq60Var = (uq60) obj;
                try {
                    try {
                        uq60Var.j().p.b("onActivityCreated");
                        Intent intent = activity.getIntent();
                        if (intent == null) {
                            return;
                        }
                        Uri data = intent.getData();
                        if (data == null || !data.isHierarchical()) {
                            Bundle extras = intent.getExtras();
                            if (extras != null) {
                                String string = extras.getString("com.android.vending.referral_url");
                                if (TextUtils.isEmpty(string)) {
                                    data = null;
                                } else {
                                    data = Uri.parse(string);
                                }
                            } else {
                                data = null;
                            }
                        }
                        Uri uri = data;
                        if (uri != null && uri.isHierarchical()) {
                            uq60Var.Q1();
                            uq60Var.m().d2(new jp60(this, bundle == null, uri, qy60.E2(intent) ? "gs" : "auto", uri.getQueryParameter("referrer")));
                            return;
                        }
                        return;
                    } catch (RuntimeException e) {
                        uq60Var.j().h.a(e, "Throwable caught in onActivityCreated");
                        return;
                    }
                } finally {
                    uq60Var.W1().d2(activity, bundle);
                }
                uq60Var.W1().d2(activity, bundle);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        switch (this.b) {
            case 0:
                activity.getClass();
                ((sm3) this.c).mo44trySendJP2dKIU(new ye(new WeakReference(activity), ze.Destroyed));
                return;
            case 1:
                activity.getClass();
                return;
            case 2:
                ((je50) this.c).g(new bt50(this, activity, (byte) 4));
                return;
            default:
                cu60 cu60VarW1 = ((uq60) this.c).W1();
                synchronized (cu60VarW1.n) {
                    try {
                        if (activity == cu60VarW1.i) {
                            cu60VarW1.i = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                if (((ln60) cu60VarW1.c).h.g2()) {
                    cu60VarW1.h.remove(Integer.valueOf(activity.hashCode()));
                    return;
                }
                return;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        byte b;
        switch (this.b) {
            case 0:
                activity.getClass();
                ((sm3) this.c).mo44trySendJP2dKIU(new ye(new WeakReference(activity), ze.Paused));
                return;
            case 1:
                activity.getClass();
                ((lp3) this.c).o(activity);
                return;
            case 2:
                ((je50) this.c).g(new bt50(this, activity, (byte) 3));
                return;
            default:
                cu60 cu60VarW1 = ((uq60) this.c).W1();
                synchronized (cu60VarW1.n) {
                    b = 0;
                    cu60VarW1.m = false;
                    cu60VarW1.j = true;
                    break;
                }
                ((ln60) cu60VarW1.c).o.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (((ln60) cu60VarW1.c).h.g2()) {
                    du60 du60VarH2 = cu60VarW1.h2(activity);
                    cu60VarW1.f = cu60VarW1.e;
                    cu60VarW1.e = null;
                    cu60VarW1.m().d2(new hr30(cu60VarW1, du60VarH2, jElapsedRealtime, (byte) 4));
                } else {
                    cu60VarW1.e = null;
                    cu60VarW1.m().d2(new xd8(cu60VarW1, jElapsedRealtime, (byte) 4));
                }
                vv60 vv60VarX1 = ((uq60) this.c).X1();
                ((ln60) vv60VarX1.c).o.getClass();
                vv60VarX1.m().d2(new yv60(vv60VarX1, SystemClock.elapsedRealtime(), b));
                return;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        switch (this.b) {
            case 0:
                activity.getClass();
                ((sm3) this.c).mo44trySendJP2dKIU(new ye(new WeakReference(activity), ze.Resumed));
                return;
            case 1:
                activity.getClass();
                lp3 lp3Var = (lp3) this.c;
                lp3Var.y(activity);
                lp3Var.r(activity);
                return;
            case 2:
                ((je50) this.c).g(new bt50(this, activity, (byte) 0));
                return;
            default:
                vv60 vv60VarX1 = ((uq60) this.c).X1();
                ((ln60) vv60VarX1.c).o.getClass();
                vv60VarX1.m().d2(new yv60(vv60VarX1, SystemClock.elapsedRealtime(), (byte) 1));
                cu60 cu60VarW1 = ((uq60) this.c).W1();
                synchronized (cu60VarW1.n) {
                    cu60VarW1.m = true;
                    if (activity != cu60VarW1.i) {
                        synchronized (cu60VarW1.n) {
                            cu60VarW1.i = activity;
                            cu60VarW1.j = false;
                            break;
                        }
                        if (((ln60) cu60VarW1.c).h.g2()) {
                            cu60VarW1.k = null;
                            cu60VarW1.m().d2(new iu60(cu60VarW1, (byte) 1));
                        }
                    }
                }
                if (!((ln60) cu60VarW1.c).h.g2()) {
                    cu60VarW1.e = cu60VarW1.k;
                    cu60VarW1.m().d2(new iu60(cu60VarW1, (byte) 0));
                    return;
                }
                cu60VarW1.e2(activity, cu60VarW1.h2(activity), false);
                r740 r740VarL = ((ln60) cu60VarW1.c).l();
                ((ln60) r740VarL.c).o.getClass();
                r740VarL.m().d2(new xd8(r740VarL, SystemClock.elapsedRealtime(), (byte) 3));
                return;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        du60 du60Var;
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
            case 1:
                activity.getClass();
                bundle.getClass();
                break;
            case 2:
                t750 t750Var = new t750();
                ((je50) obj).g(new hn50(this, activity, t750Var));
                Bundle bundleL0 = t750Var.l0(50L);
                if (bundleL0 != null) {
                    bundle.putAll(bundleL0);
                }
                break;
            default:
                cu60 cu60VarW1 = ((uq60) obj).W1();
                if (((ln60) cu60VarW1.c).h.g2() && bundle != null && (du60Var = (du60) cu60VarW1.h.get(Integer.valueOf(activity.hashCode()))) != null) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("id", du60Var.c);
                    bundle2.putString("name", du60Var.a);
                    bundle2.putString("referrer_name", du60Var.b);
                    bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                activity.getClass();
                ((sm3) obj).mo44trySendJP2dKIU(new ye(new WeakReference(activity), ze.Started));
                break;
            case 1:
                activity.getClass();
                lp3 lp3Var = (lp3) obj;
                lp3Var.j(activity);
                lp3Var.x(activity);
                break;
            case 2:
                ((je50) obj).g(new bt50(this, activity, (byte) 1));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                activity.getClass();
                ((sm3) obj).mo44trySendJP2dKIU(new ye(new WeakReference(activity), ze.Stopped));
                break;
            case 1:
                activity.getClass();
                break;
            case 2:
                ((je50) obj).g(new bt50(this, activity, (byte) 2));
                break;
        }
    }

    public /* synthetic */ ji(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    private final void b(Activity activity) {
    }

    private final void c(Activity activity) {
    }
}
