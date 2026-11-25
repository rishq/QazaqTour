package defpackage;

import android.os.SystemClock;
import androidx.media3.common.a;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w63 implements x2b {
    public static final p g = new p((byte) 3);
    public final gbz a;
    public final int b;
    public final int[] c;
    public final a[] d;
    public final long[] e;
    public int f;

    public w63(int i, gbz gbzVar, int[] iArr) {
        a[] aVarArr;
        int i2 = 0;
        ln1.F(iArr.length > 0);
        gbzVar.getClass();
        this.a = gbzVar;
        int length = iArr.length;
        this.b = length;
        this.d = new a[length];
        int i3 = 0;
        while (true) {
            int length2 = iArr.length;
            aVarArr = this.d;
            if (i3 >= length2) {
                break;
            }
            aVarArr[i3] = gbzVar.d[iArr[i3]];
            i3++;
        }
        Arrays.sort(aVarArr, g);
        this.c = new int[this.b];
        while (true) {
            int i4 = this.b;
            if (i2 >= i4) {
                this.e = new long[i4];
                return;
            } else {
                this.c[i2] = gbzVar.a(this.d[i2]);
                i2++;
            }
        }
    }

    @Override // defpackage.x2b
    public final boolean a(int i, long j) {
        return this.e[i] > j;
    }

    @Override // defpackage.x2b
    public final void c() {
        Arrays.fill(this.e, 0L);
    }

    @Override // defpackage.x2b
    public final a e(int i) {
        return this.d[i];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            w63 w63Var = (w63) obj;
            if (this.a.equals(w63Var.a) && Arrays.equals(this.c, w63Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.x2b
    public final int f(int i) {
        return this.c[i];
    }

    @Override // defpackage.x2b
    public final boolean h(int i, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zA = a(i, jElapsedRealtime);
        int i2 = 0;
        while (i2 < this.b && !zA) {
            zA = (i2 == i || a(i2, jElapsedRealtime)) ? false : true;
            i2++;
        }
        if (!zA) {
            return false;
        }
        long[] jArr = this.e;
        jArr[i] = Math.max(jArr[i], va20.a(jElapsedRealtime, j));
        return true;
    }

    public final int hashCode() {
        int i = this.f;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.c) + (System.identityHashCode(this.a) * 31);
        this.f = iHashCode;
        return iHashCode;
    }

    @Override // defpackage.x2b
    public final int l(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.x2b
    public final int length() {
        return this.c.length;
    }

    @Override // defpackage.x2b
    public final gbz n() {
        return this.a;
    }

    @Override // defpackage.x2b
    public final int q() {
        return this.c[b()];
    }

    @Override // defpackage.x2b
    public final a r() {
        return this.d[b()];
    }

    @Override // defpackage.x2b
    public int u(List list, long j) {
        return list.size();
    }

    @Override // defpackage.x2b
    public void g() {
    }

    @Override // defpackage.x2b
    public void p() {
    }

    @Override // defpackage.x2b
    public void i(float f) {
    }

    @Override // defpackage.x2b
    public final void o(boolean z) {
    }
}
