package defpackage;

import android.content.Context;
import android.view.View;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class j450 extends x0 implements s540 {
    public final WeakHashMap d;
    public final Context e;
    public final fp50 f;

    public j450(Context context, Set set, fp50 fp50Var) {
        super(set);
        this.d = new WeakHashMap(1);
        this.e = context;
        this.f = fp50Var;
    }

    @Override // defpackage.s540
    public final synchronized void H(r540 r540Var) {
        R1(new qvy((Object) r540Var, (byte) 20));
    }

    public final synchronized void V1(View view) {
        try {
            t540 t540Var = (t540) this.d.get(view);
            if (t540Var == null) {
                t540 t540Var2 = new t540(this.e, view);
                t540Var2.m.add(this);
                t540Var2.c(3);
                this.d.put(view, t540Var2);
                t540Var = t540Var2;
            }
            if (this.f.X) {
                qa40 qa40Var = xa40.o1;
                qb40 qb40Var = qb40.d;
                if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                    long jLongValue = ((Long) qb40Var.c.a(xa40.n1)).longValue();
                    yy3 yy3Var = t540Var.j;
                    synchronized (yy3Var.d) {
                        yy3Var.b = jLongValue;
                    }
                    return;
                }
                throw th;
            }
            yy3 yy3Var2 = t540Var.j;
            long j = t540.p;
            synchronized (yy3Var2.d) {
                yy3Var2.b = j;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
