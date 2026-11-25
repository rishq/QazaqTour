package defpackage;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.media.AudioDeviceInfo;
import android.os.Build;
import android.util.Log;
import com.qazaqtour.qazaqtour.ui.record.telemetry.RecordingTelemetryFragment;
import com.facebook.CustomTabActivity;
import com.facebook.CustomTabMainActivity;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fl1 extends BroadcastReceiver {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ fl1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public void a() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Connectivity change received registered");
        }
        ((f1y) this.b).d.getApplicationContext().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) throws Exception {
        Object parcelableExtra;
        Pair pair;
        switch (this.a) {
            case 0:
                ((o7) this.b).v();
                return;
            case 1:
                ps00 ps00Var = (ps00) this.b;
                if (isInitialStickyBroadcast()) {
                    return;
                }
                ps00Var.h(tc2.b(context, intent, (pc2) ps00Var.k, (AudioDeviceInfo) ps00Var.j, ps00Var.f()));
                return;
            case 2:
                context.getClass();
                intent.getClass();
                ((CustomTabActivity) this.b).finish();
                return;
            case 3:
                context.getClass();
                intent.getClass();
                CustomTabMainActivity customTabMainActivity = (CustomTabMainActivity) this.b;
                Intent intent2 = new Intent(customTabMainActivity, (Class<?>) CustomTabMainActivity.class);
                intent2.setAction(CustomTabMainActivity.i);
                String str = CustomTabMainActivity.g;
                intent2.putExtra(str, intent.getStringExtra(str));
                intent2.addFlags(603979776);
                customTabMainActivity.startActivity(intent2);
                return;
            case 4:
                intent.getClass();
                if (Intrinsics.f(intent.getAction(), "android.intent.action.LOCALE_CHANGED")) {
                    Locale locale = Resources.getSystem().getConfiguration().getLocales().get(0);
                    locale.getClass();
                    ((acr) this.b).mo44trySendJP2dKIU(locale);
                    return;
                }
                return;
            case 5:
                ((Executor) ((o0n) this.b).c).execute(new c9i(this, context, (byte) 17));
                return;
            case 6:
                context.getClass();
                intent.getClass();
                String str2 = ((intent.getIntExtra("level", 0) * 100) / intent.getIntExtra("scale", 100)) + "%";
                y.e("RecordingTelemetryFragment", "batteryPercentSubject");
                ((RecordingTelemetryFragment) this.b).x.g(new mis(str2));
                return;
            case 7:
                context.getClass();
                intent.getClass();
                context.unregisterReceiver(this);
                if (Build.VERSION.SDK_INT >= 34) {
                    parcelableExtra = w7.m(intent);
                } else {
                    parcelableExtra = intent.getParcelableExtra("android.intent.extra.CHOSEN_COMPONENT");
                    if (!ComponentName.class.isInstance(parcelableExtra)) {
                        parcelableExtra = null;
                    }
                }
                ComponentName componentName = (ComponentName) parcelableExtra;
                d6e.C("onReceive: selected ", componentName != null ? componentName.getPackageName() : null, "ShareTargetBroadcastReceiver");
                ((qks) this.b).invoke(componentName);
                return;
            case 8:
                f1y f1yVar = (f1y) this.b;
                if (f1yVar != null && f1yVar.a()) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                    }
                    f1y f1yVar2 = (f1y) this.b;
                    f1yVar2.d.enqueueTaskWithDelaySeconds(f1yVar2, 0L);
                    ((f1y) this.b).d.getApplicationContext().unregisterReceiver(this);
                    this.b = null;
                    return;
                }
                return;
            case 9:
                context.getClass();
                intent.getClass();
                pcz pczVar = (pcz) this.b;
                tcz tczVar = pczVar.x;
                eez eezVar = pczVar.W;
                boolean z = pczVar.f0;
                Long lF = pczVar.f();
                boolean zP = nh60.p(context);
                boolean zA = pczVar.e.a();
                eezVar.getClass();
                if (tczVar.f) {
                    return;
                }
                tfj.b(tczVar.c.a(), "TrackRecorderAnalyticsLogger", "low battery level " + lF, null, 12);
                int i = qcz.b[eezVar.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        pair = new Pair(Boolean.TRUE, ym0.Paused);
                    } else {
                        if (i != 3) {
                            k530.a();
                            return;
                        }
                        pair = new Pair(Boolean.TRUE, ym0.Recording);
                    }
                } else if (z) {
                    pair = new Pair(Boolean.TRUE, ym0.Unknown);
                } else {
                    if (z) {
                        k530.a();
                        return;
                    }
                    pair = new Pair(Boolean.FALSE, ym0.Unknown);
                }
                boolean zBooleanValue = ((Boolean) pair.b).booleanValue();
                ym0 ym0Var = (ym0) pair.c;
                if (zBooleanValue) {
                    tczVar.a.b(new wfm(lF != null ? lF.longValue() : 0L, Boolean.valueOf(zP), ym0Var, Boolean.valueOf(zA)));
                }
                tczVar.f = true;
                return;
            case 10:
                ((n440) this.b).c();
                return;
            case 11:
                ((t540) this.b).c(3);
                return;
            case 12:
                mq20 mq20Var = (mq20) this.b;
                synchronized (mq20Var) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        for (Map.Entry entry : ((WeakHashMap) mq20Var.e).entrySet()) {
                            if (((IntentFilter) entry.getValue()).hasAction(intent.getAction())) {
                                arrayList.add((BroadcastReceiver) entry.getKey());
                            }
                        }
                        int size = arrayList.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            ((BroadcastReceiver) arrayList.get(i2)).onReceive(context, intent);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 13:
                if (isInitialStickyBroadcast()) {
                    return;
                }
                vl40 vl40Var = (vl40) this.b;
                vl40Var.m(yx60.c(context, intent, (if50) vl40Var.j, (vo30) vl40Var.i));
                return;
            case 14:
                ln60 ln60Var = (ln60) this.b;
                if (intent == null) {
                    qc60 qc60Var = ln60Var.j;
                    ln60.e(qc60Var);
                    qc60Var.k.b("App receiver called with null intent");
                    return;
                }
                String action = intent.getAction();
                if (action == null) {
                    qc60 qc60Var2 = ln60Var.j;
                    ln60.e(qc60Var2);
                    qc60Var2.k.b("App receiver called with null action");
                    return;
                }
                if (!action.equals("com.google.android.gms.measurement.TRIGGERS_AVAILABLE")) {
                    qc60 qc60Var3 = ln60Var.j;
                    ln60.e(qc60Var3);
                    qc60Var3.k.b("App receiver called with unknown action");
                    return;
                }
                pz60.a();
                if (ln60Var.h.e2(null, se40.H0)) {
                    qc60 qc60Var4 = ln60Var.j;
                    ln60.e(qc60Var4);
                    qc60Var4.p.b("App receiver notified triggers are available");
                    dn60 dn60Var = ln60Var.k;
                    ln60.e(dn60Var);
                    kd50 kd50Var = new kd50((byte) 28);
                    kd50Var.c = ln60Var;
                    dn60Var.d2(kd50Var);
                    return;
                }
                return;
            default:
                m170 m170Var = (m170) this.b;
                if (Objects.equals(intent.getAction(), "android.intent.action.USER_PRESENT")) {
                    m170Var.e = true;
                    return;
                } else {
                    if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                        m170Var.e = false;
                        return;
                    }
                    return;
                }
        }
    }

    public /* synthetic */ fl1(Object obj, boolean z, byte b) {
        this.a = b;
        this.b = obj;
    }
}
