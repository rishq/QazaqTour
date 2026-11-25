package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rx60 {
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final Context c;
    public final sa50 d;
    public final pp40 e;

    public rx60(Context context, sa50 sa50Var, pp40 pp40Var) {
        this.c = context;
        this.d = sa50Var;
        this.e = pp40Var;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0030 A[Catch: all -> 0x002e, TryCatch #0 {all -> 0x002e, blocks: (B:3:0x0001, B:5:0x0011, B:10:0x0025, B:12:0x0029, B:18:0x0035, B:20:0x0039, B:22:0x004a, B:26:0x0054, B:29:0x0075, B:30:0x0079, B:32:0x007f, B:21:0x0042, B:17:0x0030), top: B:38:0x0001 }] */
    public final synchronized void a(final boolean z, g070 g070Var) {
        try {
            HashMap map = this.a;
            Boolean boolValueOf = Boolean.valueOf(z);
            g070 g070Var2 = (g070) map.get(boolValueOf);
            final boolean z2 = true;
            if (g070Var2 != null) {
                g470.A.getClass();
                if ((g070Var2.c <= System.currentTimeMillis()) || g070Var2.a == null || g070Var.a != null) {
                    this.a.put(boolValueOf, g070Var);
                }
            } else {
                this.a.put(boolValueOf, g070Var);
            }
            long jLongValue = (g070Var.a != null ? (Long) hc40.d.e() : (Long) hc40.e.e()).longValue();
            if (g070Var.a != null) {
                z2 = false;
            }
            qp40.d.schedule(new Runnable() { // from class: nt60
                @Override // java.lang.Runnable
                public final void run() {
                    this.b.e(z, z2);
                }
            }, jLongValue, TimeUnit.SECONDS);
            List list = (List) this.b.get(boolValueOf);
            this.b.put(boolValueOf, new ArrayList());
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    d(g070Var, (Pair) it.next(), false);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(Object obj, ktr ktrVar) {
        g470.A.getClass();
        qp40.f.execute(new c86((Object) this, obj, (Object) new Pair(ktrVar, Long.valueOf(System.currentTimeMillis())), (byte) 24));
    }

    public final void c(boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        HashMap map = this.b;
        if (map.containsKey(boolValueOf)) {
            return;
        }
        map.put(boolValueOf, new ArrayList());
        this.e.submit(new m62(this, z, (byte) 7));
    }

    public final void d(g070 g070Var, Pair pair, boolean z) {
        g070Var.e.set(true);
        kvf kvfVar = g070Var.a;
        if (kvfVar != null) {
            ((ktr) pair.first).b(kvfVar);
        } else {
            ((ktr) pair.first).a(g070Var.b);
        }
        Pair pair2 = new Pair("se", "query_g");
        Pair pair3 = new Pair("ad_format", jo.BANNER.name());
        Pair pair4 = new Pair("rtype", Integer.toString(6));
        Pair pair5 = new Pair("scar", "true");
        g470.A.getClass();
        p2j.R(this.d, "sgpcr", pair2, pair3, pair4, pair5, new Pair("lat_ms", Long.toString(System.currentTimeMillis() - ((Long) pair.second).longValue())), new Pair("sgpc_h", Boolean.toString(z)), new Pair("sgpc_rs", Boolean.toString(kvfVar != null)));
    }

    public final synchronized void e(boolean z, boolean z2) {
        rx60 rx60Var;
        Throwable th;
        int i;
        Boolean boolValueOf;
        try {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("query_info_type", "requester_type_6");
                bundle.putBoolean("accept_3p_cookie", z);
                HashMap map = this.a;
                Boolean boolValueOf2 = Boolean.valueOf(z);
                g070 g070Var = (g070) map.get(boolValueOf2);
                if (!z2 || g070Var == null) {
                    i = 0;
                } else {
                    try {
                        i = g070Var.d + 1;
                    } catch (Throwable th2) {
                        th = th2;
                        rx60Var = this;
                        throw th;
                    }
                }
                g070 g070Var2 = (g070) this.a.get(boolValueOf2);
                if (g070Var2 == null) {
                    boolValueOf = null;
                } else {
                    try {
                        boolValueOf = Boolean.valueOf(g070Var2.e.get());
                    } catch (Throwable th3) {
                        th = th3;
                        rx60Var = this;
                        th = th;
                        throw th;
                    }
                }
                rx60Var = this;
                zy60 zy60Var = new zy60(rx60Var, z, i, boolValueOf, this.d);
                try {
                    to toVar = new to((no) new no((byte) 0).g1(bundle));
                    if (((Boolean) qb40.d.c.a(xa40.Ja)).booleanValue()) {
                        rx60Var.e.submit(new yq30(rx60Var, toVar, zy60Var, (byte) 8));
                    } else {
                        kvf.q(rx60Var.c, jo.BANNER, toVar, zy60Var);
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th = th;
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                th = th;
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            rx60Var = this;
            th = th;
            throw th;
        }
    }
}
