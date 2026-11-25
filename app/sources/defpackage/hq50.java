package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hq50 {
    public final fp50 a;
    public final hp50 b;
    public final it50 c;
    public final gt50 d;
    public final hs50 e;
    public final yw40 f;

    public hq50(it50 it50Var, gt50 gt50Var, fp50 fp50Var, hp50 hp50Var, yw40 yw40Var, hs50 hs50Var) {
        this.a = fp50Var;
        this.b = hp50Var;
        this.c = it50Var;
        this.d = gt50Var;
        this.f = yw40Var;
        this.e = hs50Var;
    }

    public final void a(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            fp50 fp50Var = this.a;
            if (fp50Var.i0) {
                String str2 = this.b.b;
                gt50 gt50Var = this.d;
                gt50Var.getClass();
                g470.A.getClass();
                w040 w040Var = new w040(System.currentTimeMillis(), str2, str, 2);
                cf50 cf50Var = gt50Var.a;
                cf50Var.getClass();
                cf50Var.b(new f000((Object) cf50Var, (Object) w040Var, (byte) 21));
            } else {
                hs50 hs50Var = this.e;
                this.c.a(str, fp50Var.x0, hs50Var);
            }
        }
    }

    public final void b(int i, ArrayList arrayList) {
        lpi lpiVarE;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (((Boolean) qb40.d.c.a(xa40.H9)).booleanValue() && yw40.b(str)) {
                lpiVarE = this.f.a(str, ua40.f.e);
            } else {
                lpiVarE = ha50.e(str);
            }
            kz2 kz2Var = new kz2(this, i, (byte) 16);
            lpiVarE.k(new d660(lpiVarE, kz2Var, (byte) 0), qp40.a);
        }
    }
}
