package defpackage;

import android.os.SystemClock;
import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pvv {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public pvv() {
        this.a = -1L;
        this.f = new pm20(this);
        this.c = new ArrayList();
    }

    public void a() {
        if (this.b) {
            Iterator it = ((ArrayList) this.c).iterator();
            while (it.hasNext()) {
                ((om20) it.next()).b();
            }
            this.b = false;
        }
    }

    public void b(long j) {
        if (j > this.a) {
            this.a = j;
        }
        if (this.b) {
            return;
        }
        this.b = true;
        e();
    }

    public void c(om20 om20Var) {
        if (this.b) {
            return;
        }
        ((ArrayList) this.c).add(om20Var);
    }

    public void d(om20 om20Var, om20 om20Var2) {
        ArrayList arrayList = (ArrayList) this.c;
        arrayList.add(om20Var);
        View view = (View) om20Var.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) om20Var2.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(om20Var2);
    }

    public void e() {
        long jA = (((ovv) this.d).a() + this.a) - SystemClock.uptimeMillis();
        if (jA < 0) {
            jA = 0;
        }
        xp30 xp30Var = (xp30) this.c;
        vke vkeVar = (vke) this.f;
        xp30Var.y().removeCallbacks(vkeVar);
        xp30Var.y().postDelayed(vkeVar, jA);
    }

    public void f() {
        if (this.b) {
            return;
        }
        this.a = 250L;
    }

    public void g(Interpolator interpolator) {
        if (this.b) {
            return;
        }
        this.d = interpolator;
    }

    public void h(rm20 rm20Var) {
        if (this.b) {
            return;
        }
        this.e = rm20Var;
    }

    public void i() {
        View view;
        if (this.b) {
            return;
        }
        for (om20 om20Var : (ArrayList) this.c) {
            long j = this.a;
            if (j >= 0) {
                om20Var.c(j);
            }
            Interpolator interpolator = (Interpolator) this.d;
            if (interpolator != null && (view = (View) om20Var.a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (((qm20) this.e) != null) {
                om20Var.d((pm20) this.f);
            }
            View view2 = (View) om20Var.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    public pvv(xp30 xp30Var, ovv ovvVar, nld nldVar) {
        this.c = xp30Var;
        this.d = ovvVar;
        this.e = nldVar;
        this.f = new vke(this, (byte) 26);
    }
}
