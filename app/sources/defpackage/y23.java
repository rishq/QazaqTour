package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y23 implements d98 {
    public final boolean b;
    public final ArrayList c = new ArrayList(1);
    public int d;
    public j98 e;

    public y23(boolean z) {
        this.b = z;
    }

    public final void a(int i) {
        j98 j98Var = this.e;
        String str = va20.a;
        for (int i2 = 0; i2 < this.d; i2++) {
            nl8 nl8Var = (nl8) this.c.get(i2);
            boolean z = this.b;
            synchronized (nl8Var) {
                cqs cqsVar = nl8.p;
                if (z && (j98Var.i & 8) != 8) {
                    nl8Var.i += (long) i;
                }
            }
        }
    }

    public final void b() {
        j98 j98Var = this.e;
        String str = va20.a;
        for (int i = 0; i < this.d; i++) {
            nl8 nl8Var = (nl8) this.c.get(i);
            boolean z = this.b;
            synchronized (nl8Var) {
                try {
                    cqs cqsVar = nl8.p;
                    if (z && (j98Var.i & 8) != 8) {
                        ln1.F(nl8Var.g > 0);
                        nl8Var.d.getClass();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        int i2 = (int) (jElapsedRealtime - nl8Var.h);
                        nl8Var.j += (long) i2;
                        long j = nl8Var.k;
                        long j2 = nl8Var.i;
                        nl8Var.k = j + j2;
                        if (i2 > 0) {
                            nl8Var.f.a((int) Math.sqrt(j2), (j2 * 8000.0f) / i2);
                            if (nl8Var.j >= 2000 || nl8Var.k >= 524288) {
                                nl8Var.l = (long) nl8Var.f.j();
                            }
                            nl8Var.d(nl8Var.i, i2, nl8Var.l);
                            nl8Var.h = jElapsedRealtime;
                            nl8Var.i = 0L;
                        }
                        nl8Var.g--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.e = null;
    }

    public final void c() {
        for (int i = 0; i < this.d; i++) {
            ((nl8) this.c.get(i)).getClass();
        }
    }

    public final void d(j98 j98Var) {
        this.e = j98Var;
        for (int i = 0; i < this.d; i++) {
            nl8 nl8Var = (nl8) this.c.get(i);
            boolean z = this.b;
            synchronized (nl8Var) {
                try {
                    cqs cqsVar = nl8.p;
                    if (z && (j98Var.i & 8) != 8) {
                        if (nl8Var.g == 0) {
                            nl8Var.d.getClass();
                            nl8Var.h = SystemClock.elapsedRealtime();
                        }
                        nl8Var.g++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // defpackage.d98
    public final void n(nl8 nl8Var) {
        nl8Var.getClass();
        ArrayList arrayList = this.c;
        if (arrayList.contains(nl8Var)) {
            return;
        }
        arrayList.add(nl8Var);
        this.d++;
    }
}
