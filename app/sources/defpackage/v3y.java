package defpackage;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class v3y {
    public static final String b = tgj.f("SystemJobInfoConverter");
    public final ComponentName a;

    public v3y(Context context, zgx zgxVar) {
        this.a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final JobInfo a(t930 t930Var, int i) {
        int i2;
        a96 a96Var = t930Var.j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", t930Var.a);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", t930Var.t);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", t930Var.c());
        JobInfo.Builder builder = new JobInfo.Builder(i, this.a);
        boolean z = a96Var.b;
        Set<y86> set = a96Var.h;
        JobInfo.Builder requiresCharging = builder.setRequiresCharging(z);
        boolean z2 = a96Var.c;
        JobInfo.Builder extras = requiresCharging.setRequiresDeviceIdle(z2).setExtras(persistableBundle);
        l0n l0nVar = a96Var.a;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 30 || l0nVar != l0n.TEMPORARILY_UNMETERED) {
            int i4 = u3y.a[l0nVar.ordinal()];
            if (i4 != 1) {
                i2 = 2;
                if (i4 == 2) {
                    i2 = 1;
                } else if (i4 != 3) {
                    i2 = 4;
                    if (i4 == 4) {
                        i2 = 3;
                    } else if (i4 != 5) {
                        tgj.d().a(b, "API version too low. Cannot convert network type value " + l0nVar);
                        i2 = 1;
                    }
                }
            } else {
                i2 = 0;
            }
            extras.setRequiredNetworkType(i2);
        } else {
            extras.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
        if (!z2) {
            extras.setBackoffCriteria(t930Var.m, t930Var.l == yy2.LINEAR ? 0 : 1);
        }
        long jMax = Math.max(t930Var.a() - System.currentTimeMillis(), 0L);
        if (i3 <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!t930Var.q) {
            extras.setImportantWhileForeground(true);
        }
        if (!set.isEmpty()) {
            for (y86 y86Var : set) {
                extras.addTriggerContentUri(new JobInfo.TriggerContentUri(y86Var.a(), y86Var.b() ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(a96Var.f);
            extras.setTriggerContentMaxDelay(a96Var.g);
        }
        extras.setPersisted(false);
        extras.setRequiresBatteryNotLow(a96Var.d);
        extras.setRequiresStorageNotLow(a96Var.e);
        Object[] objArr = t930Var.k > 0;
        boolean z3 = jMax > 0;
        if (Build.VERSION.SDK_INT >= 31 && t930Var.q && objArr == false && !z3) {
            extras.setExpedited(true);
        }
        return extras.build();
    }
}
