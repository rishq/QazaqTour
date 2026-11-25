package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yw40 {
    public final Context a;
    public final mp60 b;
    public final mg50 c;
    public final l950 d;
    public final pp40 e;
    public final pp40 f;
    public final ScheduledExecutorService g;
    public wl40 h;
    public wl40 i;

    public yw40(Context context, mp60 mp60Var, mg50 mg50Var, l950 l950Var, pp40 pp40Var, pp40 pp40Var2, ScheduledExecutorService scheduledExecutorService) {
        this.a = context;
        this.b = mp60Var;
        this.c = mg50Var;
        this.d = l950Var;
        this.e = pp40Var;
        this.f = pp40Var2;
        this.g = scheduledExecutorService;
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains((CharSequence) qb40.d.c.a(xa40.O9));
    }

    public final lpi a(String str, Random random) {
        return TextUtils.isEmpty(str) ? ha50.e(str) : ha50.c(c(str, this.d.a, random), Throwable.class, new cf40(this, str, (byte) 1), this.e);
    }

    public final lpi c(String str, MotionEvent motionEvent, Random random) {
        lpi lpiVarD;
        try {
            qa40 qa40Var = xa40.O9;
            qb40 qb40Var = qb40.d;
            wa40 wa40Var = qb40Var.c;
            wa40 wa40Var2 = qb40Var.c;
            if (!str.contains((CharSequence) wa40Var.a(qa40Var)) || this.b.k()) {
                return ha50.e(str);
            }
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            builderBuildUpon.appendQueryParameter((String) wa40Var2.a(xa40.P9), String.valueOf(random.nextInt(Integer.MAX_VALUE)));
            if (motionEvent == null) {
                builderBuildUpon.appendQueryParameter((String) wa40Var2.a(xa40.Q9), "11");
                return ha50.e(builderBuildUpon.toString());
            }
            mg50 mg50Var = this.c;
            mg50Var.getClass();
            try {
                uok uokVarA = uok.a(mg50Var.b);
                mg50Var.a = uokVarA;
                lpiVarD = uokVarA == null ? ha50.d(new IllegalStateException("MeasurementManagerFutures is null")) : uokVarA.b();
            } catch (Exception e) {
                lpiVarD = ha50.d(e);
            }
            return ha50.c(ha50.h(a660.r(lpiVarD), new ii40(this, builderBuildUpon, str, motionEvent), this.f), Throwable.class, new df40(this, builderBuildUpon, (byte) 2), this.e);
        } catch (Exception e2) {
            return ha50.d(e2);
        }
    }
}
