package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class xn60 implements Runnable {
    public final /* synthetic */ byte b;
    public /* synthetic */ uq60 c;

    public xn60(uq60 uq60Var) {
        this.b = (byte) 2;
        this.c = uq60Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                this.c.t2();
                break;
            case 1:
                uq60 uq60Var = this.c;
                uq60Var.S1();
                if (uq60Var.K1().w.d()) {
                    uq60Var.j().o.b("Deferred Deep Link already retrieved. Not fetching again.");
                } else {
                    long jA = uq60Var.K1().x.a();
                    uq60Var.K1().x.b(1 + jA);
                    if (jA >= 5) {
                        uq60Var.j().k.b("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                        uq60Var.K1().w.c(true);
                    } else {
                        is60 is60Var = uq60Var.u;
                        if (is60Var == null) {
                            is60Var = new is60(uq60Var, (ln60) uq60Var.c, (byte) 2);
                            uq60Var.u = is60Var;
                        }
                        is60Var.b(0L);
                    }
                }
                break;
            case 2:
                vp40 vp40Var = this.c.s;
                ln60 ln60Var = (ln60) vp40Var.c;
                dn60 dn60Var = ln60Var.k;
                uq60 uq60Var2 = ln60Var.q;
                uj60 uj60Var = ln60Var.i;
                ln60.e(dn60Var);
                dn60Var.S1();
                if (vp40Var.f()) {
                    if (vp40Var.h()) {
                        ln60.c(uj60Var);
                        uj60Var.z.t(null);
                        Bundle bundle = new Bundle();
                        bundle.putString("source", "(not set)");
                        bundle.putString("medium", "(not set)");
                        bundle.putString("_cis", "intent");
                        bundle.putLong("_cc", 1L);
                        ln60.d(uq60Var2);
                        uq60Var2.x2("auto", "_cmpx", bundle);
                    } else {
                        ln60.c(uj60Var);
                        rc2 rc2Var = uj60Var.z;
                        String strP = rc2Var.p();
                        if (TextUtils.isEmpty(strP)) {
                            qc60 qc60Var = ln60Var.j;
                            ln60.e(qc60Var);
                            qc60Var.i.b("Cache still valid but referrer not found");
                        } else {
                            long jA2 = ((uj60Var.A.a() / CoreConstants.MILLIS_IN_ONE_HOUR) - 1) * CoreConstants.MILLIS_IN_ONE_HOUR;
                            Uri uri = Uri.parse(strP);
                            Bundle bundle2 = new Bundle();
                            Pair pair = new Pair(uri.getPath(), bundle2);
                            for (String str : uri.getQueryParameterNames()) {
                                bundle2.putString(str, uri.getQueryParameter(str));
                            }
                            ((Bundle) pair.second).putLong("_cc", jA2);
                            Object obj = pair.first;
                            String str2 = obj == null ? "app" : (String) obj;
                            ln60.d(uq60Var2);
                            uq60Var2.x2(str2, "_cmp", (Bundle) pair.second);
                        }
                        rc2Var.t(null);
                    }
                    ln60.c(uj60Var);
                    uj60Var.A.b(0L);
                    break;
                }
                break;
            default:
                this.c.t2();
                break;
        }
    }

    public /* synthetic */ xn60(byte b) {
        this.b = b;
    }
}
