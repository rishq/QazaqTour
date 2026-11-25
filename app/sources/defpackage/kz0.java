package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.track.util.MapVerifier;
import java.util.ArrayList;
import kotlin.coroutines.f;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class kz0 implements dor {
    public static void a(jy9 jy9Var, gb0 gb0Var) {
        gb0Var.getClass();
    }

    public static va0 b(jy9 jy9Var, Context context) {
        String str = p7v.a;
        String strT = x2j.T();
        int integer = context.getResources().getInteger(R.integer.amplitude_batch_ms);
        vu9 vu9Var = wu9.c;
        jt5 jt5Var = new jt5(strT, context, integer, wu9.f(bb20.H0(30L, cv9.MINUTES)));
        t5x t5xVar = new t5x();
        new ArrayList();
        mj6 mj6VarJ = al6.J(ln1.f());
        pi9 pi9Var = pi9.a;
        yn8 yn8Var = yn8.b;
        io6 io6VarLimitedParallelism = yn8Var.limitedParallelism(1);
        io6 io6VarLimitedParallelism2 = yn8Var.limitedParallelism(1);
        io6VarLimitedParallelism.getClass();
        io6VarLimitedParallelism2.getClass();
        return new va0(jt5Var, t5xVar, mj6VarJ, yn8Var, io6VarLimitedParallelism, io6VarLimitedParallelism2);
    }

    public static void c(jy9 jy9Var, gb0 gb0Var) {
        gb0Var.getClass();
    }

    public static iz0 d(jy9 jy9Var, un8 un8Var, gb0 gb0Var, gb0 gb0Var2, s0f s0fVar, c9j c9jVar, cgg cggVar) {
        gb0Var.getClass();
        gb0Var2.getClass();
        cggVar.getClass();
        return new iz0(un8Var, gb0Var, gb0Var2, s0fVar, c9jVar, cggVar);
    }

    public static mj6 e(ofj ofjVar) {
        return al6.J(f.d(ln1.f(), new yp1(jo6.b, (byte) 0)));
    }

    public static ConnectivityManager f(c66 c66Var, Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        cn3.D(connectivityManager);
        return connectivityManager;
    }

    public static ype g(c66 c66Var, Context context) {
        return new ype(context);
    }

    public static zpe h(c66 c66Var, ConnectivityManager connectivityManager, Context context) {
        connectivityManager.getClass();
        return new zpe(connectivityManager, context);
    }

    public static io6 i(c56 c56Var) {
        pi9 pi9Var = pi9.a;
        yn8 yn8Var = yn8.b;
        cn3.D(yn8Var);
        return yn8Var;
    }

    public static r7s j(pk5 pk5Var, g0r g0rVar, hm2 hm2Var, c7s c7sVar, sfk sfkVar, gvi gviVar, ti00 ti00Var, MapVerifier mapVerifier, k8r k8rVar, io6 io6Var, to6 to6Var, ez6 ez6Var, afz afzVar, vge vgeVar, ofy ofyVar, und undVar) {
        g0rVar.getClass();
        hm2Var.getClass();
        c7sVar.getClass();
        sfkVar.getClass();
        gviVar.getClass();
        ti00Var.getClass();
        mapVerifier.getClass();
        k8rVar.getClass();
        io6Var.getClass();
        to6Var.getClass();
        ofyVar.getClass();
        undVar.getClass();
        return new r7s(g0rVar, hm2Var, c7sVar, sfkVar, gviVar, ti00Var, mapVerifier, k8rVar, io6Var, to6Var, ez6Var, afzVar, vgeVar, ofyVar, undVar);
    }

    public static Resources k(c66 c66Var, Context context) {
        Resources resources = context.getResources();
        cn3.D(resources);
        return resources;
    }

    public static qty l(ug5 ug5Var, cgn cgnVar) {
        cgnVar.getClass();
        qty qtyVarD = cgnVar.e;
        if (qtyVarD == null) {
            synchronized (cgn.i) {
                try {
                    qtyVarD = cgnVar.e;
                    if (qtyVarD == null) {
                        y.e("OTCStorageManager", "Using internal download store - user preference");
                        qtyVarD = cgnVar.d();
                        cgnVar.e = qtyVarD;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        qtyVarD.getClass();
        return qtyVarD;
    }
}
