package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class s0i implements nok {
    public final t0i a;
    public final int b;
    public final boolean c;
    public final float d;
    public final nok e;
    public final float f;
    public final boolean g;
    public final to6 h;
    public final j39 i;
    public final long j;
    public final List k;
    public final int l;
    public final int m;
    public final int n;
    public final lbo o;
    public final int p;
    public final int q;

    public s0i(t0i t0iVar, int i, boolean z, float f, nok nokVar, float f2, boolean z2, to6 to6Var, j39 j39Var, long j, List list, int i2, int i3, int i4, lbo lboVar, int i5, int i6) {
        this.a = t0iVar;
        this.b = i;
        this.c = z;
        this.d = f;
        this.e = nokVar;
        this.f = f2;
        this.g = z2;
        this.h = to6Var;
        this.i = j39Var;
        this.j = j;
        this.k = list;
        this.l = i2;
        this.m = i3;
        this.n = i4;
        this.o = lboVar;
        this.p = i5;
        this.q = i6;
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

    public final s0i e(int i, boolean z) {
        t0i t0iVar;
        int i2;
        int i3;
        if (this.g) {
            return null;
        }
        List list = this.k;
        if (list.isEmpty() || (t0iVar = this.a) == null) {
            return null;
        }
        int i4 = t0iVar.q;
        int i5 = this.b - i;
        if (i5 < 0 || i5 >= i4) {
            return null;
        }
        t0i t0iVar2 = (t0i) CollectionsKt.U(list);
        t0i t0iVar3 = (t0i) CollectionsKt.d0(list);
        if (t0iVar2.s || t0iVar3.s) {
            return null;
        }
        int i6 = t0iVar2.o;
        int i7 = this.m;
        int i8 = this.l;
        if (i < 0) {
            if (Math.min((i6 + t0iVar2.q) - i8, (t0iVar3.o + t0iVar3.q) - i7) <= (-i)) {
                return null;
            }
        } else if (Math.min(i8 - i6, i7 - t0iVar3.o) <= i) {
            return null;
        }
        int size = list.size();
        int i9 = 0;
        while (i9 < size) {
            t0i t0iVar4 = (t0i) list.get(i9);
            boolean z2 = t0iVar4.c;
            int[] iArr = t0iVar4.w;
            if (!t0iVar4.s) {
                t0iVar4.o += i;
                int length = iArr.length;
                for (int i10 = 0; i10 < length; i10++) {
                    int i11 = i10 & 1;
                    if ((z2 && i11 != 0) || (!z2 && i11 == 0)) {
                        iArr[i10] = iArr[i10] + i;
                    }
                }
                if (z) {
                    int size2 = t0iVar4.b.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        zyh zyhVarA = t0iVar4.m.a(i12, t0iVar4.k);
                        if (zyhVarA != null) {
                            long jF = zyhVarA.f();
                            if (z2) {
                                i2 = (int) (jF >> 32);
                                i3 = ((int) (jF & 4294967295L)) + i;
                            } else {
                                i2 = ((int) (jF >> 32)) + i;
                                i3 = (int) (jF & 4294967295L);
                            }
                            zyhVarA.l((((long) i3) & 4294967295L) | (((long) i2) << 32));
                        } else {
                            i9 = i9;
                        }
                        i12++;
                        i9 = i9;
                    }
                }
            }
            i9++;
        }
        return new s0i(this.a, i5, this.c || i > 0, i, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q);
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
