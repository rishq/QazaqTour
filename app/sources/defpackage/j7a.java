package defpackage;

import android.app.usage.StorageStats;
import android.app.usage.StorageStatsManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.StatFs;
import android.os.SystemClock;
import android.os.storage.StorageManager;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class j7a implements a3l {
    public final Context a;
    public final xs5 b;
    public final aih c;
    public final cr4 d;
    public final vy2 e;
    public final v2y f;
    public final v2y g;
    public volatile ai9 h;
    public volatile fr4 i;

    public j7a(hlg hlgVar, Context context, xs5 xs5Var, aih aihVar, cr4 cr4Var, vy2 vy2Var) {
        context.getClass();
        xs5Var.getClass();
        aihVar.getClass();
        this.a = context;
        this.b = xs5Var;
        this.c = aihVar;
        this.d = cr4Var;
        this.e = vy2Var;
        this.f = myh.b(new p37(hlgVar, (byte) 19));
        this.g = myh.b(new ga9((byte) 27));
    }

    public static final void a(j7a j7aVar) {
        Object fctVar;
        Object fctVar2;
        Long l;
        Long lValueOf;
        ((t4w) j7aVar.c).a(new p37(j7aVar, (byte) 20));
        long freeBytes = ((StatFs) j7aVar.g.getValue()).getFreeBytes();
        fr4 fr4Var = null;
        if (((zs5) j7aVar.b).j.c.isDiskUsageCaptureEnabled()) {
            StorageStatsManager storageStatsManager = (StorageStatsManager) iaj.b0(j7aVar.a, "storagestats");
            try {
                ect ectVar = gct.c;
                if (storageStatsManager != null) {
                    StorageStats storageStatsQueryStatsForPackage = storageStatsManager.queryStatsForPackage(StorageManager.UUID_DEFAULT, j7aVar.a.getPackageName(), Process.myUserHandle());
                    storageStatsQueryStatsForPackage.getClass();
                    lValueOf = Long.valueOf(storageStatsQueryStatsForPackage.getAppBytes() + storageStatsQueryStatsForPackage.getDataBytes() + storageStatsQueryStatsForPackage.getCacheBytes());
                } else {
                    Unit unit = Unit.a;
                    lValueOf = null;
                }
            } catch (Throwable unused) {
                ect ectVar2 = gct.c;
            }
            if (lValueOf != null) {
                j7aVar.h = new ai9(lValueOf, Long.valueOf(freeBytes));
            }
        }
        if (j7aVar.h == null) {
            j7aVar.h = new ai9(null, Long.valueOf(freeBytes));
        }
        cr4 cr4Var = j7aVar.d;
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                ect ectVar3 = gct.c;
                fctVar = Long.valueOf(cr4Var.d() - SystemClock.currentGnssTimeClock().millis());
            } catch (Throwable th) {
                ect ectVar4 = gct.c;
                fctVar = new fct(th);
            }
            if (fctVar instanceof fct) {
                fctVar = null;
            }
            Long l2 = (Long) fctVar;
            if (Build.VERSION.SDK_INT >= 33) {
                try {
                    fctVar2 = Long.valueOf(cr4Var.d() - SystemClock.currentNetworkTimeClock().millis());
                } catch (Throwable th2) {
                    ect ectVar5 = gct.c;
                    fctVar2 = new fct(th2);
                }
                if (fctVar2 instanceof fct) {
                    fctVar2 = null;
                }
                l = (Long) fctVar2;
            } else {
                l = null;
            }
            if (l2 != null || l != null) {
                fr4Var = new fr4(l, l2);
            }
        }
        j7aVar.i = fr4Var;
    }
}
