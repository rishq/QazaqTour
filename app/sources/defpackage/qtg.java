package defpackage;

import android.app.Application;
import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qtg {
    public final xs5 a;
    public final ufy b;
    public final xxg c;
    public final cr4 d;
    public final Context e;
    public final Application f;
    public final t7a g;
    public final swf h;
    public final kbo i;
    public final String j;
    public final obr k;
    public final qwl l;
    public final g8a m;
    public final ka30 n;
    public final ysv o;
    public final ilg p;
    public final ilg q;
    public final v2y r;
    public final v2y s;
    public final v2y t;
    public final z4g u;
    public final ConcurrentHashMap v;

    public qtg(xs5 xs5Var, ufy ufyVar, xxg xxgVar, cr4 cr4Var, Context context, Application application, ym6 ym6Var, t7a t7aVar, swf swfVar, kbo kboVar, String str, obr obrVar, qwl qwlVar, g8a g8aVar, ka30 ka30Var, ysv ysvVar, h620 h620Var, ilg ilgVar, ilg ilgVar2, c8a c8aVar) {
        xs5Var.getClass();
        ufyVar.getClass();
        context.getClass();
        t7aVar.getClass();
        kboVar.getClass();
        str.getClass();
        obrVar.getClass();
        qwlVar.getClass();
        ka30Var.getClass();
        ysvVar.getClass();
        h620Var.getClass();
        this.a = xs5Var;
        this.b = ufyVar;
        this.c = xxgVar;
        this.d = cr4Var;
        this.e = context;
        this.f = application;
        this.g = t7aVar;
        this.h = swfVar;
        this.i = kboVar;
        this.j = str;
        this.k = obrVar;
        this.l = qwlVar;
        this.m = g8aVar;
        this.n = ka30Var;
        this.o = ysvVar;
        this.p = ilgVar;
        this.q = ilgVar2;
        this.r = myh.b(new rog(c8aVar, (byte) 2));
        this.s = myh.b(new rog(ym6Var, (byte) 3));
        this.t = myh.b(new qw(this, (byte) 4));
        this.u = new z4g(xxgVar);
        this.v = new ConcurrentHashMap();
    }

    public final Object a(String str) {
        Object fctVar;
        ConcurrentHashMap concurrentHashMap = this.v;
        Object obj = concurrentHashMap.get(str);
        if (obj == null) {
            Context context = this.e;
            try {
                ect ectVar = gct.c;
                fctVar = context.getSystemService(str);
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            if (fctVar instanceof fct) {
                fctVar = null;
            }
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(str, fctVar);
            obj = objPutIfAbsent == null ? fctVar : objPutIfAbsent;
        }
        if (obj == null) {
            return null;
        }
        return obj;
    }
}
