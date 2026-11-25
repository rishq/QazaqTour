package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pwh implements nok {
    public final rwh a;
    public final int b;
    public final boolean c;
    public final float d;
    public final nok e;
    public final float f;
    public final boolean g;
    public final to6 h;
    public final j39 i;
    public final int j;
    public final Function1 k;
    public final Function1 l;
    public final List m;
    public final int n;
    public final int o;
    public final int p;
    public final lbo q;
    public final int r;
    public final int s;

    public pwh(rwh rwhVar, int i, boolean z, float f, nok nokVar, float f2, boolean z2, to6 to6Var, j39 j39Var, int i2, Function1 function1, Function1 function2, List list, int i3, int i4, int i5, lbo lboVar, int i6, int i7) {
        this.a = rwhVar;
        this.b = i;
        this.c = z;
        this.d = f;
        this.e = nokVar;
        this.f = f2;
        this.g = z2;
        this.h = to6Var;
        this.i = j39Var;
        this.j = i2;
        this.k = function1;
        this.l = function2;
        this.m = list;
        this.n = i3;
        this.o = i4;
        this.p = i5;
        this.q = lboVar;
        this.r = i6;
        this.s = i7;
    }

    @Override // defpackage.nok
    public final Map a() {
        return this.e.a();
    }

    @Override // defpackage.nok
    public final void b() {
        this.e.b();
    }

    @Override // defpackage.nok
    public final Function1 c() {
        return this.e.c();
    }

    @Override // defpackage.nok
    public final int d() {
        return this.e.d();
    }

    public final pwh e(int i, boolean z) {
        rwh rwhVar;
        if (this.g) {
            return null;
        }
        List list = this.m;
        if (list.isEmpty() || (rwhVar = this.a) == null) {
            return null;
        }
        int i2 = rwhVar.g;
        int i3 = this.b - i;
        if (i3 < 0 || i3 >= i2) {
            return null;
        }
        qwh qwhVar = (qwh) CollectionsKt.U(list);
        qwh qwhVar2 = (qwh) CollectionsKt.d0(list);
        if (qwhVar.w || qwhVar2.w) {
            return null;
        }
        int i4 = this.o;
        int i5 = this.n;
        lbo lboVar = this.q;
        if (i < 0) {
            if (Math.min((wv7.C(qwhVar, lboVar) + qwhVar.o) - i5, (wv7.C(qwhVar2, lboVar) + qwhVar2.o) - i4) <= (-i)) {
                return null;
            }
        } else if (Math.min(i5 - wv7.C(qwhVar, lboVar), i4 - wv7.C(qwhVar2, lboVar)) <= i) {
            return null;
        }
        int size = list.size();
        int i6 = 0;
        while (i6 < size) {
            qwh qwhVar3 = (qwh) list.get(i6);
            qwhVar3.getClass();
            if (!qwhVar3.w) {
                long j = qwhVar3.t;
                qwhVar3.t = (((long) (((int) (j & 4294967295L)) + i)) & 4294967295L) | (((long) ((int) (j >> 32))) << 32);
                if (z) {
                    int size2 = qwhVar3.g.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        zyh zyhVarA = qwhVar3.j.a(i7, qwhVar3.b);
                        if (zyhVarA != null) {
                            long j2 = zyhVarA.l;
                            zyhVarA.l = (((long) (((int) (j2 & 4294967295L)) + i)) & 4294967295L) | (((long) ((int) (j2 >> 32))) << 32);
                        }
                        i7++;
                        i6 = i6;
                    }
                }
            }
            i6++;
        }
        return new pwh(this.a, i3, this.c || i > 0, i, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s);
    }

    public final long f() {
        nok nokVar = this.e;
        return (((long) nokVar.getWidth()) << 32) | (((long) nokVar.d()) & 4294967295L);
    }

    @Override // defpackage.nok
    public final int getWidth() {
        return this.e.getWidth();
    }
}
