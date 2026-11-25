package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hm50 implements om50 {
    public static final gl50 k = new gl50(new JSONArray().toString(), new Bundle(), 1);
    public final pp40 a;
    public final ScheduledExecutorService b;
    public final cj50 c;
    public final Context d;
    public final dq50 e;
    public final aj50 f;
    public final o950 g;
    public final qb50 h;
    public final int i;
    public final String j;

    public hm50(pp40 pp40Var, ScheduledExecutorService scheduledExecutorService, String str, cj50 cj50Var, Context context, dq50 dq50Var, aj50 aj50Var, o950 o950Var, qb50 qb50Var, int i) {
        this.a = pp40Var;
        this.b = scheduledExecutorService;
        this.j = str;
        this.c = cj50Var;
        this.d = context;
        this.e = dq50Var;
        this.f = aj50Var;
        this.g = o950Var;
        this.h = qb50Var;
        this.i = i;
    }

    public final a660 a(String str, List list, Bundle bundle, boolean z, boolean z2) {
        jx2 jx2Var = new jx2();
        jx2Var.e = this;
        jx2Var.b = str;
        jx2Var.f = list;
        jx2Var.g = bundle;
        jx2Var.c = z;
        jx2Var.d = z2;
        pp40 pp40Var = this.a;
        a660 a660VarR = a660.r(ha50.f(jx2Var, pp40Var));
        qa40 qa40Var = xa40.y1;
        qb40 qb40Var = qb40.d;
        if (!((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
            a660VarR = (a660) ha50.i(a660VarR, ((Long) qb40Var.c.a(xa40.r1)).longValue(), TimeUnit.MILLISECONDS, this.b);
        }
        return ha50.b(a660VarR, Throwable.class, new af40(str, (byte) 3), pp40Var);
    }

    @Override // defpackage.om50
    public final int b() {
        return 32;
    }

    public final void c(ArrayList arrayList, Map map) {
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            fj50 fj50Var = (fj50) ((Map.Entry) it.next()).getValue();
            String str = fj50Var.a;
            hm50 hm50Var = this;
            arrayList.add(hm50Var.a(str, Collections.singletonList(fj50Var.e), this.e.d.n.getBundle(str), fj50Var.b, fj50Var.c));
            this = hm50Var;
        }
    }

    @Override // defpackage.om50
    public final lpi g() {
        int i = this.i;
        gl50 gl50Var = k;
        if (i == 2) {
            return ha50.e(gl50Var);
        }
        dq50 dq50Var = this.e;
        if (dq50Var.r) {
            if (!Arrays.asList(((String) qb40.d.c.a(xa40.E1)).split(",")).contains(p2j.P(p2j.Q(dq50Var.d)))) {
                return ha50.e(gl50Var);
            }
        }
        return ha50.f(new ug10(this, (byte) 17), this.a);
    }
}
