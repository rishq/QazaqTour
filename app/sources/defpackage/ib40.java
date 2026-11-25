package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Pair;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ib40 extends xv7 {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final List b = Arrays.asList(((String) qb40.d.c.a(xa40.A9)).split(","));
    public final w4g c;
    public final xv7 d;
    public final sa50 e;

    public ib40(w4g w4gVar, xv7 xv7Var, sa50 sa50Var) {
        this.d = xv7Var;
        this.c = w4gVar;
        this.e = sa50Var;
    }

    @Override // defpackage.xv7
    public final void a(Bundle bundle, String str) {
        xv7 xv7Var = this.d;
        if (xv7Var != null) {
            xv7Var.a(bundle, str);
        }
    }

    @Override // defpackage.xv7
    public final Bundle b(Bundle bundle, String str) {
        xv7 xv7Var = this.d;
        if (xv7Var != null) {
            return xv7Var.b(bundle, str);
        }
        return null;
    }

    @Override // defpackage.xv7
    public final void c(int i, int i2, Bundle bundle) {
        xv7 xv7Var = this.d;
        if (xv7Var != null) {
            xv7Var.c(i, i2, bundle);
        }
    }

    @Override // defpackage.xv7
    public final void d(Bundle bundle) {
        this.a.set(false);
        xv7 xv7Var = this.d;
        if (xv7Var != null) {
            xv7Var.d(bundle);
        }
    }

    @Override // defpackage.xv7
    public final void e(int i, Bundle bundle) {
        this.a.set(false);
        xv7 xv7Var = this.d;
        if (xv7Var != null) {
            xv7Var.e(i, bundle);
        }
        g470.A.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        w4g w4gVar = this.c;
        w4gVar.b = jCurrentTimeMillis;
        List list = this.b;
        if (list == null || !list.contains(String.valueOf(i))) {
            return;
        }
        w4gVar.a = SystemClock.elapsedRealtime() + ((long) ((Integer) qb40.d.c.a(xa40.x9)).intValue());
        if (((o340) w4gVar.h) == null) {
            w4gVar.h = new o340(w4gVar, (byte) 9);
        }
        w4gVar.j();
        p2j.R(this.e, "pact_action", new Pair("pe", "pact_reqpmc"));
    }

    @Override // defpackage.xv7
    public final void f(Bundle bundle, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("gpa", -1) == 0) {
                this.a.set(true);
                p2j.R(this.e, "pact_action", new Pair("pe", "pact_con"));
                this.c.i(jSONObject.getString("paw_id"));
            }
        } catch (JSONException e) {
            zvz.O("Message is not in JSON format: ", e);
        }
        xv7 xv7Var = this.d;
        if (xv7Var != null) {
            xv7Var.f(bundle, str);
        }
    }

    @Override // defpackage.xv7
    public final void g(int i, Uri uri, boolean z, Bundle bundle) {
        xv7 xv7Var = this.d;
        if (xv7Var != null) {
            xv7Var.g(i, uri, z, bundle);
        }
    }
}
