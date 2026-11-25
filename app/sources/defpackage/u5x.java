package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class u5x {
    public static final u5x e = new u5x(mxy.b, 0, 0, 0);
    public final int a;
    public final mxy b;
    public final int c;
    public final int d;

    public u5x(mxy mxyVar, int i, int i2, int i3) {
        this.b = mxyVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
    }

    public final u5x a(int i) {
        int i2;
        mxy tcwVar = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int[] iArr = wpf.b[i3];
            i3 = 0;
            int i5 = iArr[0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            tcwVar.getClass();
            i4 += i7;
            tcwVar = new tcw(tcwVar, i6, i7);
        }
        int i8 = this.c;
        if (i8 == 0 || i8 == 31) {
            i2 = 18;
        } else {
            i2 = i8 == 62 ? 9 : 8;
        }
        int i9 = i8 + 1;
        u5x u5xVar = new u5x(tcwVar, i3, i9, i4 + i2);
        return i9 == 2078 ? u5xVar.b(i + 1) : u5xVar;
    }

    public final u5x b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        mxy mxyVar = this.b;
        mxyVar.getClass();
        return new u5x(new lb3(mxyVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(u5x u5xVar) {
        int i;
        int i2 = this.d + (wpf.b[this.a][u5xVar.a] >> 16);
        int i3 = u5xVar.c;
        if (i3 > 0 && ((i = this.c) == 0 || i > i3)) {
            i2 += 10;
        }
        return i2 <= u5xVar.d;
    }

    public final u5x d(int i, int i2) {
        int i3 = this.d;
        mxy tcwVar = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = wpf.b[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            tcwVar.getClass();
            i3 += i7;
            tcwVar = new tcw(tcwVar, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        tcwVar.getClass();
        return new u5x(new tcw(tcwVar, i2, i8), i, 0, i3 + i8);
    }

    public final u5x e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = wpf.d[i3][i];
        mxy mxyVar = this.b;
        mxyVar.getClass();
        return new u5x(new tcw(new tcw(mxyVar, i5, i4), i2, 5), i3, 0, this.d + i4 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", wpf.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
