package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.facebook.FacebookRequestError;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class fn1 {
    public static ScheduledFuture c;
    public static volatile an1 a = new an1((byte) 0);
    public static final ScheduledExecutorService b = Executors.newSingleThreadScheduledExecutor();
    public static final en1 d = new en1(0);

    public static final e4f a(y6 y6Var, srv srvVar, boolean z, ih3 ih3Var) {
        Set set = qp6.a;
        if (!set.contains(fn1.class)) {
            try {
                String str = y6Var.b;
                xuc xucVarF = avc.f(str, false);
                String str2 = e4f.j;
                e4f e4fVarO = jq6.O(null, String.format("%s/activities", Arrays.copyOf(new Object[]{str}, 1)), null, null);
                e4fVarO.i = true;
                Bundle bundle = e4fVarO.d;
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putString("access_token", y6Var.c);
                synchronized (ao1.c()) {
                    set.contains(ao1.class);
                }
                nh60.A(new fb20((byte) 24));
                String string = y8c.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString("install_referrer", null);
                if (string != null) {
                    bundle.putString("install_referrer", string);
                }
                e4fVarO.d = bundle;
                int iD = srvVar.d(e4fVarO, y8c.a(), xucVarF != null ? xucVarF.a : false, z);
                if (iD != 0) {
                    ih3Var.b += iD;
                    e4fVarO.j(new b7((byte) 1, y6Var, e4fVarO, srvVar, ih3Var));
                    return e4fVarO;
                }
            } catch (Throwable th) {
                qp6.a(fn1.class, th);
                return null;
            }
        }
        return null;
    }

    public static final ArrayList b(an1 an1Var, ih3 ih3Var) {
        srv srvVar;
        if (qp6.a.contains(fn1.class)) {
            return null;
        }
        try {
            an1Var.getClass();
            boolean zF = y8c.f(y8c.a());
            ArrayList arrayList = new ArrayList();
            for (y6 y6Var : an1Var.d()) {
                synchronized (an1Var) {
                    y6Var.getClass();
                    srvVar = (srv) an1Var.a.get(y6Var);
                }
                if (srvVar == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                e4f e4fVarA = a(y6Var, srvVar, zF, ih3Var);
                if (e4fVarA != null) {
                    arrayList.add(e4fVarA);
                    if (nn1.B()) {
                        yn1.c(e4fVarA);
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            qp6.a(fn1.class, th);
            return null;
        }
    }

    public static final void c(ajd ajdVar) {
        if (qp6.a.contains(fn1.class)) {
            return;
        }
        try {
            ajdVar.getClass();
            b.execute(new z1(ajdVar, (byte) 2));
        } catch (Throwable th) {
            qp6.a(fn1.class, th);
        }
    }

    public static final void d(ajd ajdVar) {
        if (qp6.a.contains(fn1.class)) {
            return;
        }
        try {
            ajdVar.getClass();
            a.a(cn1.c0());
            try {
                ih3 ih3VarF = f(ajdVar, a);
                if (ih3VarF != null) {
                    Intent intent = new Intent("com.facebook.sdk.APP_EVENTS_FLUSHED");
                    intent.putExtra("com.facebook.sdk.APP_EVENTS_NUM_EVENTS_FLUSHED", ih3VarF.b);
                    intent.putExtra("com.facebook.sdk.APP_EVENTS_FLUSH_RESULT", (bjd) ih3VarF.c);
                    g7.j(y8c.a()).s(intent);
                }
            } catch (Exception e) {
                Log.w("fn1", "Caught unexpected exception while flushing app events: ", e);
            }
        } catch (Throwable th) {
            qp6.a(fn1.class, th);
        }
    }

    public static final void e(y6 y6Var, e4f e4fVar, h4f h4fVar, srv srvVar, ih3 ih3Var) {
        bjd bjdVar;
        if (qp6.a.contains(fn1.class)) {
            return;
        }
        try {
            h4fVar.getClass();
            FacebookRequestError facebookRequestError = h4fVar.c;
            bjd bjdVar2 = bjd.SUCCESS;
            if (facebookRequestError == null) {
                bjdVar = bjdVar2;
            } else if (facebookRequestError.c == -1) {
                bjdVar = bjd.NO_CONNECTIVITY;
            } else {
                String.format("Failed:\n  Response: %s\n  Error %s", Arrays.copyOf(new Object[]{h4fVar.toString(), facebookRequestError.toString()}, 2));
                bjdVar = bjd.SERVER_ERROR;
            }
            y8c y8cVar = y8c.a;
            y8c.h(ohj.APP_EVENTS);
            srvVar.b(facebookRequestError != null);
            bjd bjdVar3 = bjd.NO_CONNECTIVITY;
            if (bjdVar == bjdVar3) {
                y8c.c().execute(new s41(y6Var, srvVar, (byte) 5));
            }
            if (bjdVar == bjdVar2 || ((bjd) ih3Var.c) == bjdVar3) {
                return;
            }
            bjdVar.getClass();
            ih3Var.c = bjdVar;
        } catch (Throwable th) {
            qp6.a(fn1.class, th);
        }
    }

    public static final ih3 f(ajd ajdVar, an1 an1Var) {
        if (!qp6.a.contains(fn1.class)) {
            try {
                ajdVar.getClass();
                an1Var.getClass();
                ih3 ih3Var = new ih3();
                ih3Var.c = bjd.SUCCESS;
                ArrayList arrayListB = b(an1Var, ih3Var);
                if (!arrayListB.isEmpty()) {
                    ug5 ug5Var = ahj.d;
                    ug5.q(ohj.APP_EVENTS, "fn1", "Flushing %d events due to %s.", Integer.valueOf(ih3Var.b), ajdVar.toString());
                    Iterator it = arrayListB.iterator();
                    while (it.hasNext()) {
                        ((e4f) it.next()).c();
                    }
                    return ih3Var;
                }
            } catch (Throwable th) {
                qp6.a(fn1.class, th);
                return null;
            }
        }
        return null;
    }
}
