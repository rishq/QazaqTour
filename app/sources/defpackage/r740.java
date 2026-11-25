package defpackage;

import android.os.Bundle;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class r740 extends of50 {
    public final j52 d;
    public final j52 e;
    public long f;

    public r740(ln60 ln60Var) {
        super(ln60Var);
        this.e = new j52(0);
        this.d = new j52(0);
    }

    public final void Y1(long j) {
        du60 du60VarC2 = W1().c2(false);
        j52 j52Var = this.d;
        for (String str : (e52) j52Var.keySet()) {
            b2(str, j - ((Long) j52Var.get(str)).longValue(), du60VarC2);
        }
        if (!j52Var.isEmpty()) {
            a2(j - this.f, du60VarC2);
        }
        c2(j);
    }

    public final void Z1(long j, String str) {
        if (str == null || str.length() == 0) {
            j().h.b("Ad unit id must be a non-empty string");
        } else {
            m().d2(new lq30(this, str, j, (byte) 0));
        }
    }

    public final void a2(long j, du60 du60Var) {
        if (du60Var == null) {
            j().p.b("Not logging ad exposure. No active activity");
            return;
        }
        if (j < 1000) {
            j().p.a(Long.valueOf(j), "Not logging ad exposure. Less than 1000 ms. exposure");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("_xt", j);
        qy60.x2(du60Var, bundle, true);
        V1().x2("am", "_xa", bundle);
    }

    public final void b2(String str, long j, du60 du60Var) {
        if (du60Var == null) {
            j().p.b("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j < 1000) {
            j().p.a(Long.valueOf(j), "Not logging ad unit exposure. Less than 1000 ms. exposure");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_ai", str);
        bundle.putLong("_xt", j);
        qy60.x2(du60Var, bundle, true);
        V1().x2("am", "_xu", bundle);
    }

    public final void c2(long j) {
        j52 j52Var = this.d;
        Iterator it = ((e52) j52Var.keySet()).iterator();
        while (it.hasNext()) {
            j52Var.put((String) it.next(), Long.valueOf(j));
        }
        if (j52Var.isEmpty()) {
            return;
        }
        this.f = j;
    }

    public final void d2(long j, String str) {
        if (str == null || str.length() == 0) {
            j().h.b("Ad unit id must be a non-empty string");
        } else {
            m().d2(new lq30(this, str, j, (byte) 1));
        }
    }
}
