package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.measurement.internal.zzbe;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ab40 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;
    public final zzbe f;

    public ab40(ln60 ln60Var, String str, String str2, String str3, long j, long j2, Bundle bundle) {
        zzbe zzbeVar;
        cn1.u(str2);
        cn1.u(str3);
        this.a = str2;
        this.b = str3;
        this.c = TextUtils.isEmpty(str) ? null : str;
        this.d = j;
        this.e = j2;
        if (j2 != 0 && j2 > j) {
            qc60 qc60Var = ln60Var.j;
            ln60.e(qc60Var);
            qc60Var.k.a(qc60.a2(str2), "Event created with reverse previous/current timestamps. appId");
        }
        if (bundle == null || bundle.isEmpty()) {
            zzbeVar = new zzbe(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    qc60 qc60Var2 = ln60Var.j;
                    ln60.e(qc60Var2);
                    qc60Var2.h.b("Param name can't be null");
                    it.remove();
                } else {
                    qy60 qy60Var = ln60Var.m;
                    ln60.c(qy60Var);
                    Object objP2 = qy60Var.P2(bundle2.get(next), next);
                    if (objP2 == null) {
                        qc60 qc60Var3 = ln60Var.j;
                        ln60.e(qc60Var3);
                        qc60Var3.k.a(ln60Var.n.f(next), "Param value can't be null");
                        it.remove();
                    } else {
                        qy60 qy60Var2 = ln60Var.m;
                        ln60.c(qy60Var2);
                        qy60Var2.o2(bundle2, next, objP2);
                    }
                }
            }
            zzbeVar = new zzbe(bundle2);
        }
        this.f = zzbeVar;
    }

    public final ab40 a(ln60 ln60Var, long j) {
        return new ab40(ln60Var, this.c, this.a, this.b, this.d, j, this.f);
    }

    public final String toString() {
        return u.p(rr4.w("Event{appId='", this.a, "', name='", this.b, "', params="), String.valueOf(this.f), "}");
    }

    public ab40(ln60 ln60Var, String str, String str2, String str3, long j, long j2, zzbe zzbeVar) {
        cn1.u(str2);
        cn1.u(str3);
        this.a = str2;
        this.b = str3;
        this.c = TextUtils.isEmpty(str) ? null : str;
        this.d = j;
        this.e = j2;
        if (j2 != 0 && j2 > j) {
            qc60 qc60Var = ln60Var.j;
            ln60.e(qc60Var);
            qc60Var.k.c("Event created with reverse previous/current timestamps. appId, name", qc60.a2(str2), qc60.a2(str3));
        }
        this.f = zzbeVar;
    }
}
