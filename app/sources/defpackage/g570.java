package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class g570 implements b670 {
    public final ri40 a;
    public final int b;
    public final int[] c;
    public final r670[] d;
    public int e;

    public g570(ri40 ri40Var, int[] iArr) {
        r670[] r670VarArr;
        int length = iArr.length;
        i150.f(length > 0);
        ri40Var.getClass();
        r670[] r670VarArr2 = ri40Var.d;
        this.a = ri40Var;
        this.b = length;
        this.d = new r670[length];
        int i = 0;
        while (true) {
            int length2 = iArr.length;
            r670VarArr = this.d;
            if (i >= length2) {
                break;
            }
            r670VarArr[i] = r670VarArr2[iArr[i]];
            i++;
        }
        Arrays.sort(r670VarArr, new yj30((byte) 16));
        this.c = new int[this.b];
        for (int i2 = 0; i2 < this.b; i2++) {
            int[] iArr2 = this.c;
            r670 r670Var = this.d[i2];
            int i3 = 0;
            while (true) {
                if (i3 >= r670VarArr2.length) {
                    i3 = -1;
                    break;
                } else if (r670Var == r670VarArr2[i3]) {
                    break;
                } else {
                    i3++;
                }
            }
            iArr2[i2] = i3;
        }
    }

    public static void c(ArrayList arrayList, long[] jArr) {
        long j = 0;
        for (int i = 0; i < 2; i++) {
            j += jArr[i];
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            l160 l160Var = (l160) arrayList.get(i2);
            if (l160Var != null) {
                l160Var.a(new f570(j, jArr[i2]));
            }
        }
    }

    @Override // defpackage.b670
    public final int a(int i) {
        return this.c[i];
    }

    @Override // defpackage.b670
    public final int b(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.b670
    public final r670 d() {
        return this.d[0];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            g570 g570Var = (g570) obj;
            if (this.a.equals(g570Var.a) && Arrays.equals(this.c, g570Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.b670
    public final ri40 f() {
        return this.a;
    }

    @Override // defpackage.b670
    public final int g() {
        return this.c[0];
    }

    public final int hashCode() {
        int i = this.e;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.c) + (System.identityHashCode(this.a) * 31);
        this.e = iHashCode;
        return iHashCode;
    }

    @Override // defpackage.b670
    public final int k() {
        return this.c.length;
    }

    @Override // defpackage.b670
    public final r670 v(int i) {
        return this.d[i];
    }
}
