package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class t5g {
    public final xef a;
    public final s7c b;
    public final cr4 c;
    public final ufy d;
    public final xef e;
    public final z4g f;
    public final long g;
    public final s5g h;
    public final s5g i;
    public final s5g j;
    public final AtomicLong k;
    public final AtomicBoolean l;

    public t5g(HttpsURLConnection httpsURLConnection, xef xefVar, s7c s7cVar, cr4 cr4Var, ufy ufyVar, xef xefVar2, z4g z4gVar) {
        ufyVar.getClass();
        z4gVar.getClass();
        this.a = xefVar;
        this.b = s7cVar;
        this.c = cr4Var;
        this.d = ufyVar;
        this.e = xefVar2;
        this.f = z4gVar;
        this.g = cr4Var.d();
        this.h = new s5g(httpsURLConnection, (byte) 0);
        this.i = new s5g(httpsURLConnection, (byte) 1);
        this.j = new s5g(httpsURLConnection, (byte) 2);
        this.k = new AtomicLong(-1L);
        this.l = new AtomicBoolean(false);
    }

    public final void a(int i) {
        b(new cs((Object) this, i, (byte) 6));
    }

    public final void b(Function1 function1) {
        Object fctVar;
        try {
            ect ectVar = gct.c;
            if (this.l.compareAndSet(false, true)) {
                z4g z4gVar = this.f;
                String requestMethod = this.i.c.getRequestMethod();
                requestMethod.getClass();
                String str = (String) this.h.invoke();
                str.getClass();
                ggl gglVar = new ggl();
                gglVar.a = requestMethod;
                gglVar.b = str;
                Iterator it = z4gVar.b.iterator();
                while (it.hasNext()) {
                    fbu.u(it.next());
                    try {
                        throw null;
                    } catch (Exception e) {
                        if (z4gVar.c.compareAndSet(false, true)) {
                            ((zxg) z4gVar.a).c(swg.d, e);
                        }
                    }
                }
                Pattern pattern = q0n.a;
                String strA = q0n.a(gglVar.b);
                if (strA != null) {
                    if (((Boolean) this.a.invoke(strA)).booleanValue()) {
                        function1.invoke(gglVar);
                    } else {
                        this.b.invoke();
                    }
                }
            }
            fctVar = Unit.a;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            this.e.invoke(thB);
        }
    }

    public final void c() {
        Object fctVar;
        try {
            ect ectVar = gct.c;
            fctVar = Boolean.valueOf(this.k.compareAndSet(-1L, this.c.d()));
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            this.e.invoke(thB);
        }
    }
}
