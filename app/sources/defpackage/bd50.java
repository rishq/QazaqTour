package defpackage;

import android.content.Context;
import android.os.Binder;
import com.google.android.gms.internal.ads.zzbud;
import com.google.android.gms.internal.ads.zzdwr;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bd50 implements pd50 {
    public static final Pattern h = Pattern.compile("Received error HTTP response code: (.*)");
    public final gi40 a;
    public final pp40 b;
    public final dq50 c;
    public final ScheduledExecutorService d;
    public final te50 e;
    public final hs50 f;
    public final Context g;

    public bd50(Context context, dq50 dq50Var, gi40 gi40Var, pp40 pp40Var, ScheduledExecutorService scheduledExecutorService, te50 te50Var, hs50 hs50Var) {
        this.g = context;
        this.c = dq50Var;
        this.a = gi40Var;
        this.b = pp40Var;
        this.d = scheduledExecutorService;
        this.e = te50Var;
        this.f = hs50Var;
    }

    @Override // defpackage.pd50
    public final lpi a(zzbud zzbudVar) {
        gi40 gi40Var = this.a;
        pp40 pp40Var = (pp40) gi40Var.d;
        String str = zzbudVar.e;
        m170 m170Var = g470.A.c;
        k460 k460VarC = ha50.c(m170.d(str) ? ha50.d(new zzdwr(1)) : ha50.c(((pp40) gi40Var.c).b(new y240(gi40Var, zzbudVar, (byte) 7)), ExecutionException.class, new ry30((byte) 3), pp40Var), zzdwr.class, new sc50(gi40Var, zzbudVar, Binder.getCallingUid(), (byte) 0), pp40Var);
        ds50 ds50VarA = cs50.a(11, this.g);
        gs50.b(k460VarC, ds50VarA);
        lpi lpiVarH = ha50.h(k460VarC, new jg40(this, (byte) 8), this.b);
        qa40 qa40Var = xa40.m5;
        qb40 qb40Var = qb40.d;
        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
            lpiVarH = ha50.c(ha50.i(lpiVarH, ((Integer) qb40Var.c.a(xa40.n5)).intValue(), TimeUnit.SECONDS, this.d), TimeoutException.class, new ry30((byte) 4), qp40.g);
        }
        gs50.d(lpiVarH, this.f, ds50VarA, false);
        lpiVarH.k(new d660(lpiVarH, new vwh(this, (byte) 25), (byte) 0), qp40.g);
        return lpiVarH;
    }
}
