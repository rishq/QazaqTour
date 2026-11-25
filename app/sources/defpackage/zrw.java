package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zrw implements Comparable {
    public boolean b;
    public float f;
    public yrw j;
    public int c = -1;
    public int d = -1;
    public int e = 0;
    public boolean g = false;
    public final float[] h = new float[9];
    public final float[] i = new float[9];
    public n52[] k = new n52[16];
    public int l = 0;
    public int m = 0;

    public zrw(yrw yrwVar) {
        this.j = yrwVar;
    }

    public final void a(n52 n52Var) {
        int i = 0;
        while (true) {
            int i2 = this.l;
            n52[] n52VarArr = this.k;
            if (i >= i2) {
                if (i2 >= n52VarArr.length) {
                    n52VarArr = (n52[]) Arrays.copyOf(n52VarArr, n52VarArr.length * 2);
                    this.k = n52VarArr;
                }
                int i3 = this.l;
                n52VarArr[i3] = n52Var;
                this.l = i3 + 1;
                return;
            }
            if (n52VarArr[i] == n52Var) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void b(n52 n52Var) {
        int i = this.l;
        int i2 = 0;
        while (i2 < i) {
            if (this.k[i2] == n52Var) {
                while (i2 < i - 1) {
                    n52[] n52VarArr = this.k;
                    int i3 = i2 + 1;
                    n52VarArr[i2] = n52VarArr[i3];
                    i2 = i3;
                }
                this.l--;
                return;
            }
            i2++;
        }
    }

    public final void c() {
        this.j = yrw.UNKNOWN;
        this.e = 0;
        this.c = -1;
        this.d = -1;
        this.f = 0.0f;
        this.g = false;
        int i = this.l;
        for (int i2 = 0; i2 < i; i2++) {
            this.k[i2] = null;
        }
        this.l = 0;
        this.m = 0;
        this.b = false;
        Arrays.fill(this.i, 0.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.c - ((zrw) obj).c;
    }

    public final void d(xci xciVar, float f) {
        this.f = f;
        this.g = true;
        int i = this.l;
        this.d = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.k[i2].h(xciVar, this, false);
        }
        this.l = 0;
    }

    public final void e(xci xciVar, n52 n52Var) {
        int i = this.l;
        for (int i2 = 0; i2 < i; i2++) {
            this.k[i2].i(xciVar, n52Var, false);
        }
        this.l = 0;
    }

    public final String toString() {
        return "" + this.c;
    }
}
