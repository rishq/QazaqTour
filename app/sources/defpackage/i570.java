package defpackage;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class i570 extends x570 implements Comparable {
    public final int f;
    public final boolean g;
    public final String h;
    public final t570 i;
    public final boolean j;
    public final int k;
    public final int l;
    public final int m;
    public final boolean n;
    public final int o;
    public final int p;
    public final boolean q;
    public final int r;
    public final int s;
    public final int t;
    public final int u;
    public final boolean v;
    public final boolean w;
    public final boolean x;

    public i570(int i, ri40 ri40Var, int i2, t570 t570Var, int i3, boolean z, h570 h570Var) {
        int i4;
        int iA;
        int iHashCode;
        int iA2;
        boolean z2;
        super(i, ri40Var, i2);
        this.i = t570Var;
        boolean z3 = t570Var.n;
        o160 o160Var = t570Var.f;
        o160 o160Var2 = t570Var.e;
        int i5 = 1;
        int i6 = true != z3 ? 16 : 24;
        this.h = z570.b(this.e.d);
        this.j = v060.b(i3, false);
        int i7 = 0;
        while (true) {
            i4 = Integer.MAX_VALUE;
            if (i7 >= o160Var2.size()) {
                iA = 0;
                i7 = Integer.MAX_VALUE;
                break;
            } else {
                iA = z570.a(this.e, (String) o160Var2.get(i7), false);
                if (iA > 0) {
                    break;
                } else {
                    i7++;
                }
            }
        }
        this.l = i7;
        this.k = iA;
        int i8 = this.e.f;
        this.m = (i8 == 0 || i8 != 0) ? Integer.bitCount(0) : Integer.MAX_VALUE;
        r670 r670Var = this.e;
        int i9 = r670Var.f;
        this.n = i9 == 0 || (i9 & 1) != 0;
        this.q = 1 == (r670Var.e & 1);
        String str = r670Var.m;
        this.x = str != null && ((iHashCode = str.hashCode()) == -2123537834 ? str.equals("audio/eac3-joc") : !(iHashCode == 187078297 ? !str.equals("audio/ac4") : !(iHashCode == 1504698186 && str.equals("audio/iamf"))));
        this.r = r670Var.C;
        this.s = r670Var.D;
        this.t = r670Var.i;
        this.g = h570Var.a(r670Var);
        int i10 = vi50.a;
        Configuration configuration = Resources.getSystem().getConfiguration();
        String[] strArrSplit = vi50.a >= 24 ? configuration.getLocales().toLanguageTags().split(",", -1) : new String[]{configuration.locale.toLanguageTag()};
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            strArrSplit[i11] = vi50.a(strArrSplit[i11]);
        }
        int i12 = 0;
        while (true) {
            if (i12 >= strArrSplit.length) {
                iA2 = 0;
                i12 = Integer.MAX_VALUE;
                break;
            } else {
                iA2 = z570.a(this.e, strArrSplit[i12], false);
                if (iA2 > 0) {
                    break;
                } else {
                    i12++;
                }
            }
        }
        this.o = i12;
        this.p = iA2;
        for (int i13 = 0; i13 < o160Var.size(); i13++) {
            String str2 = this.e.m;
            if (str2 != null && str2.equals(o160Var.get(i13))) {
                i4 = i13;
                break;
            }
        }
        this.u = i4;
        this.v = (i3 & 384) == 128;
        this.w = (i3 & 64) == 64;
        t570 t570Var2 = this.i;
        if (!v060.b(i3, t570Var2.p) || (!(z2 = this.g) && !t570Var2.m)) {
            i5 = 0;
        } else if (v060.b(i3, false) && z2 && this.e.i != -1 && ((t570Var2.q || !z) && (i6 & i3) != 0)) {
            i5 = 2;
        }
        this.f = i5;
    }

    @Override // defpackage.x570
    public final int a() {
        return this.f;
    }

    @Override // defpackage.x570
    public final /* bridge */ /* synthetic */ boolean b(x570 x570Var) {
        String str;
        int i;
        i570 i570Var = (i570) x570Var;
        r670 r670Var = i570Var.e;
        this.i.getClass();
        r670 r670Var2 = this.e;
        int i2 = r670Var2.C;
        return i2 != -1 && i2 == r670Var.C && (str = r670Var2.m) != null && TextUtils.equals(str, r670Var.m) && (i = r670Var2.D) != -1 && i == r670Var.D && this.v == i570Var.v && this.w == i570Var.w;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(i570 i570Var) {
        boolean z = this.j;
        boolean z2 = this.g;
        Comparator n260Var = (z2 && z) ? z570.i : new n260();
        h160 h160VarD = h160.a.d(z, i570Var.j);
        Integer numValueOf = Integer.valueOf(this.l);
        Integer numValueOf2 = Integer.valueOf(i570Var.l);
        e260 e260Var = e260.d;
        h160 h160VarC = h160VarD.c(numValueOf, numValueOf2, e260Var).b(this.k, i570Var.k).b(this.m, i570Var.m).d(this.q, i570Var.q).d(this.n, i570Var.n).c(Integer.valueOf(this.o), Integer.valueOf(i570Var.o), e260Var).b(this.p, i570Var.p).d(z2, i570Var.g).c(Integer.valueOf(this.u), Integer.valueOf(i570Var.u), e260Var);
        this.i.getClass();
        h160 h160VarC2 = h160VarC.d(this.v, i570Var.v).d(this.w, i570Var.w).d(this.x, i570Var.x).c(Integer.valueOf(this.r), Integer.valueOf(i570Var.r), n260Var).c(Integer.valueOf(this.s), Integer.valueOf(i570Var.s), n260Var);
        String str = i570Var.h;
        int i = vi50.a;
        if (Objects.equals(this.h, str)) {
            h160VarC2 = h160VarC2.c(Integer.valueOf(this.t), Integer.valueOf(i570Var.t), n260Var);
        }
        return h160VarC2.a();
    }
}
