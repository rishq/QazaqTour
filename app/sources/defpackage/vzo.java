package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vzo implements nok {
    public final List a;
    public final int b;
    public final int c;
    public final int d;
    public final lbo e;
    public final int f;
    public final int g;
    public final int h;
    public final qok i;
    public final qok j;
    public final float k;
    public final int l;
    public final boolean m;
    public final gjk n;
    public final nok o;
    public final boolean p;
    public final List q;
    public final List r;
    public final to6 s;
    public final j39 t;
    public final long u;

    public vzo(List list, int i, int i2, int i3, lbo lboVar, int i4, int i5, int i6, qok qokVar, qok qokVar2, float f, int i7, boolean z, gjk gjkVar, nok nokVar, boolean z2, List list2, List list3, to6 to6Var, j39 j39Var, long j) {
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = lboVar;
        this.f = i4;
        this.g = i5;
        this.h = i6;
        this.i = qokVar;
        this.j = qokVar2;
        this.k = f;
        this.l = i7;
        this.m = z;
        this.n = gjkVar;
        this.o = nokVar;
        this.p = z2;
        this.q = list2;
        this.r = list3;
        this.s = to6Var;
        this.t = j39Var;
        this.u = j;
    }

    @Override // defpackage.nok
    public final Map a() {
        return this.o.a();
    }

    @Override // defpackage.nok
    public final void b() {
        this.o.b();
    }

    @Override // defpackage.nok
    public final Function1 c() {
        return this.o.c();
    }

    @Override // defpackage.nok
    public final int d() {
        return this.o.d();
    }

    public final vzo e(int i) {
        int i2;
        int i3 = this.b + this.c;
        if (this.p) {
            return null;
        }
        List list = this.a;
        if (list.isEmpty() || this.i == null || (i2 = this.l - i) < 0 || i2 >= i3) {
            return null;
        }
        float f = this.k - (i3 != 0 ? i / i3 : 0.0f);
        if (this.j == null || f >= 0.5f || f <= -0.5f) {
            return null;
        }
        qok qokVar = (qok) CollectionsKt.U(list);
        qok qokVar2 = (qok) CollectionsKt.d0(list);
        int i4 = this.g;
        int i5 = this.f;
        if (i < 0) {
            if (Math.min((qokVar.j + i3) - i5, (qokVar2.j + i3) - i4) <= (-i)) {
                return null;
            }
        } else if (Math.min(i5 - qokVar.j, i4 - qokVar2.j) <= i) {
            return null;
        }
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((qok) list.get(i6)).a(i);
        }
        List list2 = this.q;
        int size2 = list2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            ((qok) list2.get(i7)).a(i);
        }
        List list3 = this.r;
        int size3 = list3.size();
        for (int i8 = 0; i8 < size3; i8++) {
            ((qok) list3.get(i8)).a(i);
        }
        return new vzo(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, f, i2, this.m || i > 0, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u);
    }

    public final long f() {
        nok nokVar = this.o;
        return (((long) nokVar.getWidth()) << 32) | (((long) nokVar.d()) & 4294967295L);
    }

    @Override // defpackage.nok
    public final int getWidth() {
        return this.o.getWidth();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public vzo(y9a y9aVar, int i, int i2, int i3, lbo lboVar, int i4, int i5, int i6, gjk gjkVar, nok nokVar, to6 to6Var, j39 j39Var, long j) {
        y9a y9aVar2 = y9a.b;
        this(y9aVar, i, i2, i3, lboVar, i4, i5, i6, null, null, 0.0f, 0, false, gjkVar, nokVar, false, y9aVar2, y9aVar2, to6Var, j39Var, j);
    }
}
