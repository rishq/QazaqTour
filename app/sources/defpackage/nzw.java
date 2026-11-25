package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nzw {
    public final xp30 d;
    public float a = 0.0f;
    public float b = Float.MAX_VALUE;
    public boolean c = false;
    public boolean e = false;
    public float f = Float.MAX_VALUE;
    public float g = -3.4028235E38f;
    public long h = 0;
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public float i = 1.0f;
    public ozw l = null;
    public float m = Float.MAX_VALUE;

    public nzw(qv3 qv3Var) {
        this.d = new xp30(qv3Var);
    }

    public final void a(float f) {
        if (this.e) {
            this.m = f;
            return;
        }
        ozw ozwVar = this.l;
        if (ozwVar == null) {
            ozwVar = new ozw(f);
            this.l = ozwVar;
        }
        double d = f;
        ozwVar.i = d;
        double d2 = (float) d;
        if (d2 > this.f) {
            k530.o("Final position of the spring cannot be greater than the max value.");
            return;
        }
        if (d2 < this.g) {
            k530.o("Final position of the spring cannot be less than the min value.");
            return;
        }
        double dAbs = Math.abs(this.i * 0.75f);
        ozwVar.d = dAbs;
        ozwVar.e = dAbs * 62.5d;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        boolean z = this.e;
        if (z || z) {
            return;
        }
        this.e = true;
        if (!this.c) {
            this.b = ((qv3) this.d.b).a;
        }
        float f2 = this.b;
        if (f2 > this.f || f2 < this.g) {
            k530.l("Starting value need to be in between min value and max value");
            return;
        }
        ThreadLocal threadLocal = le1.f;
        if (threadLocal.get() == null) {
            threadLocal.set(new le1());
        }
        le1 le1Var = (le1) threadLocal.get();
        ArrayList arrayList = le1Var.b;
        if (arrayList.size() == 0) {
            pl40 pl40Var = le1Var.d;
            if (pl40Var == null) {
                pl40Var = new pl40(le1Var.c);
                le1Var.d = pl40Var;
            }
            ((Choreographer) pl40Var.d).postFrameCallback((ke1) pl40Var.e);
        }
        if (arrayList.contains(this)) {
            return;
        }
        arrayList.add(this);
    }

    public final void b(float f) {
        ArrayList arrayList;
        ((qv3) this.d.b).a = f;
        int i = 0;
        while (true) {
            arrayList = this.k;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                fp00 fp00Var = (fp00) arrayList.get(i);
                float f2 = this.b;
                aq00 aq00Var = fp00Var.h;
                long jMax = Math.max(-1L, Math.min(aq00Var.z + 1, Math.round(f2)));
                aq00Var.G(jMax, fp00Var.a);
                fp00Var.a = jMax;
            }
            i++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }
}
