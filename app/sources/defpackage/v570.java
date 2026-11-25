package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class v570 extends x570 implements Comparable {
    public final int f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final boolean n;

    public v570(int i, ri40 ri40Var, int i2, t570 t570Var, int i3, String str) {
        int iA;
        super(i, ri40Var, i2);
        int i4 = 0;
        this.g = v060.b(i3, false);
        int i5 = this.e.e;
        t570Var.getClass();
        o160 o160Var = t570Var.g;
        this.h = 1 == (i5 & 1);
        this.i = (i5 & 2) != 0;
        o160 o160VarV = o160Var.isEmpty() ? o160.v("") : o160Var;
        int i6 = 0;
        while (true) {
            if (i6 >= o160VarV.size()) {
                iA = 0;
                i6 = Integer.MAX_VALUE;
                break;
            } else {
                iA = z570.a(this.e, (String) o160VarV.get(i6), false);
                if (iA > 0) {
                    break;
                } else {
                    i6++;
                }
            }
        }
        this.j = i6;
        this.k = iA;
        int i7 = this.e.f;
        short s = t570Var.h;
        int iBitCount = (i7 == 0 || i7 != s) ? Integer.bitCount(i7 & s) : Integer.MAX_VALUE;
        this.l = iBitCount;
        this.n = (this.e.f & 1088) != 0;
        int iA2 = z570.a(this.e, str, z570.b(str) == null);
        this.m = iA2;
        boolean z = iA > 0 || (o160Var.isEmpty() && iBitCount > 0) || this.h || (this.i && iA2 > 0);
        if (v060.b(i3, t570Var.p) && z) {
            i4 = 1;
        }
        this.f = i4;
    }

    @Override // defpackage.x570
    public final int a() {
        return this.f;
    }

    @Override // defpackage.x570
    public final /* bridge */ /* synthetic */ boolean b(x570 x570Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(v570 v570Var) {
        h160 h160VarD = h160.a.d(this.g, v570Var.g);
        Integer numValueOf = Integer.valueOf(this.j);
        Integer numValueOf2 = Integer.valueOf(v570Var.j);
        e260 e260Var = e260.c;
        e260 e260Var2 = e260.d;
        h160 h160VarC = h160VarD.c(numValueOf, numValueOf2, e260Var2);
        int i = v570Var.k;
        int i2 = this.k;
        h160 h160VarB = h160VarC.b(i2, i);
        int i3 = v570Var.l;
        int i4 = this.l;
        h160 h160VarD2 = h160VarB.b(i4, i3).d(this.h, v570Var.h);
        Boolean boolValueOf = Boolean.valueOf(this.i);
        Boolean boolValueOf2 = Boolean.valueOf(v570Var.i);
        if (i2 != 0) {
            e260Var = e260Var2;
        }
        h160 h160VarB2 = h160VarD2.c(boolValueOf, boolValueOf2, e260Var).b(this.m, v570Var.m);
        if (i4 == 0) {
            h160VarB2 = h160VarB2.e(this.n, v570Var.n);
        }
        return h160VarB2.a();
    }
}
