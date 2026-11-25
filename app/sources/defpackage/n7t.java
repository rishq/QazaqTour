package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.bumptech.glide.a;
import com.bumptech.glide.manager.RequestManagerFragment;
import com.bumptech.glide.manager.SupportRequestManagerFragment;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n7t implements Handler.Callback {
    public static final hw5 i = new hw5();
    public volatile m7t b;
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public final Handler e;
    public final hw5 f;
    public final n0e g;
    public final ds4 h;

    public n7t(n030 n030Var) {
        new Bundle();
        hw5 hw5Var = i;
        this.f = hw5Var;
        this.e = new Handler(Looper.getMainLooper(), this);
        this.h = new ds4(hw5Var);
        this.g = (mif.e && mif.d) ? ((Map) n030Var.b).containsKey(d0f.class) ? new h61() : new mr5() : new sx5();
    }

    public static Activity a(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public final m7t b(Context context) {
        if (context == null) {
            k530.l("You cannot start a load on a null Context");
            return null;
        }
        if (Looper.myLooper() == Looper.getMainLooper() && !(context instanceof Application)) {
            if (context instanceof q) {
                return c((q) context);
            }
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                if (!(Looper.myLooper() == Looper.getMainLooper())) {
                    return b(activity.getApplicationContext());
                }
                if (activity instanceof q) {
                    return c((q) activity);
                }
                if (activity.isDestroyed()) {
                    k530.l("You cannot start a load for a destroyed activity");
                    return null;
                }
                this.g.getClass();
                FragmentManager fragmentManager = activity.getFragmentManager();
                Activity activityA = a(activity);
                boolean z = activityA == null || !activityA.isFinishing();
                RequestManagerFragment requestManagerFragmentD = d(fragmentManager);
                m7t m7tVar = requestManagerFragmentD.e;
                if (m7tVar != null) {
                    return m7tVar;
                }
                a aVarA = a.a(activity);
                hw5 hw5Var = this.f;
                kl40 kl40Var = requestManagerFragmentD.b;
                hpk hpkVar = requestManagerFragmentD.c;
                hw5Var.getClass();
                m7t m7tVar2 = new m7t(aVarA, kl40Var, hpkVar, activity);
                if (z) {
                    m7tVar2.onStart();
                }
                requestManagerFragmentD.e = m7tVar2;
                return m7tVar2;
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return b(contextWrapper.getBaseContext());
                }
            }
        }
        if (this.b == null) {
            synchronized (this) {
                try {
                    if (this.b == null) {
                        a aVarA2 = a.a(context.getApplicationContext());
                        hw5 hw5Var2 = this.f;
                        gjk gjkVar = new gjk((byte) 24);
                        pw5 pw5Var = new pw5();
                        Context applicationContext = context.getApplicationContext();
                        hw5Var2.getClass();
                        this.b = new m7t(aVarA2, gjkVar, pw5Var, applicationContext);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.b;
    }

    public final m7t c(q qVar) {
        if (!(Looper.myLooper() == Looper.getMainLooper())) {
            return b(qVar.getApplicationContext());
        }
        if (qVar.isDestroyed()) {
            k530.l("You cannot start a load for a destroyed activity");
            return null;
        }
        this.g.getClass();
        Activity activityA = a(qVar);
        return this.h.a(qVar, a.a(qVar.getApplicationContext()), qVar.getLifecycle(), qVar.getSupportFragmentManager(), activityA == null || !activityA.isFinishing());
    }

    public final RequestManagerFragment d(FragmentManager fragmentManager) {
        HashMap map = this.c;
        RequestManagerFragment requestManagerFragment = (RequestManagerFragment) map.get(fragmentManager);
        if (requestManagerFragment != null) {
            return requestManagerFragment;
        }
        RequestManagerFragment requestManagerFragment2 = (RequestManagerFragment) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (requestManagerFragment2 != null) {
            return requestManagerFragment2;
        }
        RequestManagerFragment requestManagerFragment3 = new RequestManagerFragment();
        map.put(fragmentManager, requestManagerFragment3);
        fragmentManager.beginTransaction().add(requestManagerFragment3, "com.bumptech.glide.manager").commitAllowingStateLoss();
        this.e.obtainMessage(1, fragmentManager).sendToTarget();
        return requestManagerFragment3;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        Object obj;
        Object obj2;
        boolean z = true;
        boolean z2 = false;
        boolean z3 = message.arg1 == 1;
        int i2 = message.what;
        Handler handler = this.e;
        Object objRemove = null;
        if (i2 != 1) {
            if (i2 != 2) {
                z = false;
            } else {
                y yVar = (y) message.obj;
                HashMap map = this.d;
                SupportRequestManagerFragment supportRequestManagerFragment = (SupportRequestManagerFragment) map.get(yVar);
                SupportRequestManagerFragment supportRequestManagerFragment2 = (SupportRequestManagerFragment) yVar.F("com.bumptech.glide.manager");
                if (supportRequestManagerFragment2 != supportRequestManagerFragment) {
                    if (z3 || yVar.K) {
                        if (yVar.K) {
                            if (Log.isLoggable("RMRetriever", 5)) {
                                Log.w("RMRetriever", "Parent was destroyed before our Fragment could be added, all requests for the destroyed parent are cancelled");
                            }
                        } else if (Log.isLoggable("RMRetriever", 6)) {
                            Log.e("RMRetriever", "ERROR: Tried adding Fragment twice and failed twice, giving up and cancelling all associated requests! This probably means you're starting loads in a unit test with an Activity that you haven't created and never create. If you're using Robolectric, create the Activity as part of your test setup");
                        }
                        supportRequestManagerFragment.b.a();
                    } else {
                        androidx.fragment.app.a aVar = new androidx.fragment.app.a(yVar);
                        aVar.j(0, supportRequestManagerFragment, "com.bumptech.glide.manager", 1);
                        if (supportRequestManagerFragment2 != null) {
                            aVar.m(supportRequestManagerFragment2);
                        }
                        if (aVar.g) {
                            k530.f("This transaction is already being added to the back stack");
                            return false;
                        }
                        aVar.h = false;
                        aVar.r.A(aVar, true);
                        handler.obtainMessage(2, 1, 0, yVar).sendToTarget();
                        if (Log.isLoggable("RMRetriever", 3)) {
                            Log.d("RMRetriever", "We failed to add our Fragment the first time around, trying again...");
                        }
                        z2 = true;
                        z = false;
                    }
                }
                objRemove = map.remove(yVar);
                obj = yVar;
                z2 = true;
                obj2 = obj;
            }
            obj2 = null;
        } else {
            FragmentManager fragmentManager = (FragmentManager) message.obj;
            HashMap map2 = this.c;
            RequestManagerFragment requestManagerFragment = (RequestManagerFragment) map2.get(fragmentManager);
            RequestManagerFragment requestManagerFragment2 = (RequestManagerFragment) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
            if (requestManagerFragment2 != requestManagerFragment) {
                if (requestManagerFragment2 != null && requestManagerFragment2.e != null) {
                    wg3.o("We've added two fragments with requests! Old: ", requestManagerFragment2, " New: ", requestManagerFragment);
                    return false;
                }
                if (z3 || fragmentManager.isDestroyed()) {
                    if (Log.isLoggable("RMRetriever", 5)) {
                        if (fragmentManager.isDestroyed()) {
                            Log.w("RMRetriever", "Parent was destroyed before our Fragment could be added");
                        } else {
                            Log.w("RMRetriever", "Tried adding Fragment twice and failed twice, giving up!");
                        }
                    }
                    requestManagerFragment.b.a();
                } else {
                    FragmentTransaction fragmentTransactionAdd = fragmentManager.beginTransaction().add(requestManagerFragment, "com.bumptech.glide.manager");
                    if (requestManagerFragment2 != null) {
                        fragmentTransactionAdd.remove(requestManagerFragment2);
                    }
                    fragmentTransactionAdd.commitAllowingStateLoss();
                    handler.obtainMessage(1, 1, 0, fragmentManager).sendToTarget();
                    if (Log.isLoggable("RMRetriever", 3)) {
                        Log.d("RMRetriever", "We failed to add our Fragment the first time around, trying again...");
                    }
                    z2 = true;
                    z = false;
                    obj2 = null;
                }
            }
            objRemove = map2.remove(fragmentManager);
            obj = fragmentManager;
            z2 = true;
            obj2 = obj;
        }
        if (Log.isLoggable("RMRetriever", 5) && z && objRemove == null) {
            Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
        }
        return z2;
    }
}
