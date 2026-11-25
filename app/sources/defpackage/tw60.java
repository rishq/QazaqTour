package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tw60 {
    public final String a;
    public int b;
    public long c;
    public final z270 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ ww60 g;

    public tw60(ww60 ww60Var, String str, int i, z270 z270Var) {
        this.g = ww60Var;
        this.a = str;
        this.b = i;
        this.c = z270Var == null ? -1L : z270Var.d;
        if (z270Var == null || !z270Var.b()) {
            return;
        }
        this.d = z270Var;
    }

    public final boolean a(gu60 gu60Var) {
        z270 z270Var = gu60Var.d;
        if (z270Var == null) {
            return this.b != gu60Var.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (z270Var.d > j) {
            return true;
        }
        z270 z270Var2 = this.d;
        if (z270Var2 == null) {
            return false;
        }
        int i = z270Var2.b;
        ci40 ci40Var = gu60Var.b;
        int iA = ci40Var.a(z270Var.a);
        int iA2 = ci40Var.a(z270Var2.a);
        if (z270Var.d < z270Var2.d || iA < iA2) {
            return false;
        }
        if (iA > iA2) {
            return true;
        }
        if (!z270Var.b()) {
            int i2 = z270Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = z270Var.b;
        int i4 = z270Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > z270Var2.c;
        }
        return true;
    }

    public final boolean b(ci40 ci40Var, ci40 ci40Var2) {
        z270 z270Var;
        ww60 ww60Var = this.g;
        nh40 nh40Var = ww60Var.a;
        int i = this.b;
        if (i < ci40Var.c()) {
            ci40Var.e(i, nh40Var, 0L);
            int i2 = nh40Var.k;
            while (true) {
                if (i2 > nh40Var.l) {
                    i = -1;
                    break;
                }
                int iA = ci40Var2.a(ci40Var.f(i2));
                if (iA != -1) {
                    i = ci40Var2.d(iA, ww60Var.b, false).c;
                    break;
                }
                i2++;
            }
        } else if (i >= ci40Var2.c()) {
            i = -1;
            break;
        }
        this.b = i;
        return i != -1 && ((z270Var = this.d) == null || ci40Var2.a(z270Var.a) != -1);
    }
}
