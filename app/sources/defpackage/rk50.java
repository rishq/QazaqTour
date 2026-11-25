package defpackage;

import android.content.Context;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.Task;
import io.netty.handler.codec.http.HttpConstants;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rk50 implements om50 {
    public final lp40 a;
    public final AppSetIdClient b;
    public final ScheduledExecutorService c;
    public final pp40 d;
    public final Context e;

    public rk50(Context context, lp40 lp40Var, ScheduledExecutorService scheduledExecutorService, pp40 pp40Var) {
        if (!((Boolean) qb40.d.c.a(xa40.T2)).booleanValue()) {
            this.b = AppSet.getClient(context);
        }
        this.e = context;
        this.a = lp40Var;
        this.c = scheduledExecutorService;
        this.d = pp40Var;
    }

    @Override // defpackage.om50
    public final int b() {
        return 11;
    }

    @Override // defpackage.om50
    public final lpi g() {
        Task<AppSetIdInfo> appSetIdInfo;
        qa40 qa40Var = xa40.P2;
        qb40 qb40Var = qb40.d;
        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
            if (!((Boolean) qb40Var.c.a(xa40.U2)).booleanValue()) {
                if (!((Boolean) qb40Var.c.a(xa40.Q2)).booleanValue()) {
                    return ha50.g(qx50.c(this.b.getAppSetIdInfo()), new ew30(HttpConstants.CR), qp40.g);
                }
                if (((Boolean) qb40Var.c.a(xa40.T2)).booleanValue()) {
                    cb60.O(this.e, false);
                    synchronized (cb60.r) {
                        appSetIdInfo = cb60.p;
                    }
                } else {
                    appSetIdInfo = this.b.getAppSetIdInfo();
                }
                if (appSetIdInfo == null) {
                    return ha50.e(new sk50(null, -1, (byte) 0));
                }
                lpi lpiVarH = ha50.h(qx50.c(appSetIdInfo), new ry30((byte) 12), qp40.g);
                if (((Boolean) qb40Var.c.a(xa40.R2)).booleanValue()) {
                    lpiVarH = ha50.i(lpiVarH, ((Long) qb40Var.c.a(xa40.S2)).longValue(), TimeUnit.MILLISECONDS, this.c);
                }
                return ha50.b(lpiVarH, Exception.class, new dx30(this, (byte) 5), this.d);
            }
        }
        return ha50.e(new sk50(null, -1, (byte) 0));
    }
}
