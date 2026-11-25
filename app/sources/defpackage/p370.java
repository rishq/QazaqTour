package defpackage;

import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class p370 implements y270, x270 {
    public final y270[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public x270 f;
    public e570 g;
    public y270[] h;
    public o270 i;

    public p370(long[] jArr, y270... y270VarArr) {
        this.b = y270VarArr;
        m160 m160Var = o160.c;
        g260 g260Var = g260.f;
        this.i = new o270(g260Var, g260Var);
        this.c = new IdentityHashMap();
        this.h = new y270[0];
        for (int i = 0; i < y270VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = new d570(y270VarArr[i], j);
            }
        }
    }

    @Override // defpackage.y270
    public final void a() {
        int i = 0;
        while (true) {
            y270[] y270VarArr = this.b;
            if (i >= y270VarArr.length) {
                return;
            }
            y270VarArr[i].a();
            i++;
        }
    }

    @Override // defpackage.y270
    public final long b(b670[] b670VarArr, boolean[] zArr, o470[] o470VarArr, boolean[] zArr2, long j) {
        int length;
        IdentityHashMap identityHashMap;
        int length2 = b670VarArr.length;
        int[] iArr = new int[length2];
        int[] iArr2 = new int[length2];
        int i = 0;
        int i2 = 0;
        while (true) {
            length = b670VarArr.length;
            identityHashMap = this.c;
            if (i2 >= length) {
                break;
            }
            o470 o470Var = o470VarArr[i2];
            Integer num = o470Var == null ? null : (Integer) identityHashMap.get(o470Var);
            iArr[i2] = num == null ? -1 : num.intValue();
            b670 b670Var = b670VarArr[i2];
            if (b670Var != null) {
                String str = b670Var.f().b;
                iArr2[i2] = Integer.parseInt(str.substring(0, str.indexOf(ServerSentEventKt.COLON)));
            } else {
                iArr2[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        o470[] o470VarArr2 = new o470[length];
        o470[] o470VarArr3 = new o470[length];
        b670[] b670VarArr2 = new b670[length];
        y270[] y270VarArr = this.b;
        ArrayList arrayList = new ArrayList(y270VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < y270VarArr.length) {
            int i4 = i;
            while (i4 < b670VarArr.length) {
                o470VarArr3[i4] = iArr[i4] == i3 ? o470VarArr[i4] : null;
                if (iArr2[i4] == i3) {
                    b670 b670Var2 = b670VarArr[i4];
                    b670Var2.getClass();
                    ri40 ri40Var = (ri40) this.e.get(b670Var2.f());
                    ri40Var.getClass();
                    b670VarArr2[i4] = new o370(b670Var2, ri40Var);
                } else {
                    b670VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr2;
                iArr = iArr;
            }
            int[] iArr3 = iArr2;
            int[] iArr4 = iArr;
            ArrayList arrayList2 = arrayList;
            y270[] y270VarArr2 = y270VarArr;
            int i5 = i3;
            long jB = y270VarArr[i3].b(b670VarArr2, zArr, o470VarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = jB;
            } else if (jB != j2) {
                k530.f("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < b670VarArr.length; i6++) {
                if (iArr3[i6] == i5) {
                    o470 o470Var2 = o470VarArr3[i6];
                    o470Var2.getClass();
                    o470VarArr2[i6] = o470Var2;
                    identityHashMap.put(o470Var2, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    i150.f(o470VarArr3[i6] == null);
                }
            }
            if (z) {
                arrayList2.add(y270VarArr2[i5]);
            }
            i3 = i5 + 1;
            arrayList = arrayList2;
            y270VarArr = y270VarArr2;
            iArr2 = iArr3;
            iArr = iArr4;
            i = 0;
        }
        int i7 = i;
        ArrayList arrayList3 = arrayList;
        System.arraycopy(o470VarArr2, i7, o470VarArr, i7, length);
        this.h = (y270[]) arrayList3.toArray(new y270[i7]);
        this.i = new o270(arrayList3, ym40.c(arrayList3, new ew30((byte) 23)));
        return j2;
    }

    @Override // defpackage.y270
    public final long c(long j) {
        long jC = this.h[0].c(j);
        int i = 1;
        while (true) {
            y270[] y270VarArr = this.h;
            if (i >= y270VarArr.length) {
                return jC;
            }
            if (y270VarArr[i].c(jC) != jC) {
                k530.f("Unexpected child seekToUs result.");
                return 0L;
            }
            i++;
        }
    }

    @Override // defpackage.y270
    public final void d(x270 x270Var, long j) {
        this.f = x270Var;
        ArrayList arrayList = this.d;
        y270[] y270VarArr = this.b;
        Collections.addAll(arrayList, y270VarArr);
        for (y270 y270Var : y270VarArr) {
            y270Var.d(this, j);
        }
    }

    @Override // defpackage.y270
    public final void e(long j) {
        for (y270 y270Var : this.h) {
            y270Var.e(j);
        }
    }

    @Override // defpackage.y270
    public final e570 f() {
        e570 e570Var = this.g;
        e570Var.getClass();
        return e570Var;
    }

    @Override // defpackage.p470
    public final long g() {
        return this.i.g();
    }

    @Override // defpackage.p470
    public final boolean h(hs60 hs60Var) {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return this.i.h(hs60Var);
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((y270) arrayList.get(i)).h(hs60Var);
        }
        return false;
    }

    @Override // defpackage.p470
    public final long i() {
        return this.i.i();
    }

    @Override // defpackage.x270
    public final /* bridge */ /* synthetic */ void j(p470 p470Var) {
        x270 x270Var = this.f;
        x270Var.getClass();
        x270Var.j(this);
    }

    @Override // defpackage.y270
    public final long k() {
        long j = -9223372036854775807L;
        for (y270 y270Var : this.h) {
            long jK = y270Var.k();
            if (jK == -9223372036854775807L) {
                if (j != -9223372036854775807L && y270Var.c(j) != j) {
                    k530.f("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else if (j == -9223372036854775807L) {
                for (y270 y270Var2 : this.h) {
                    if (y270Var2 == y270Var) {
                        break;
                    }
                    if (y270Var2.c(jK) != jK) {
                        k530.f("Unexpected child seekToUs result.");
                        return 0L;
                    }
                }
                j = jK;
            } else if (jK != j) {
                k530.f("Conflicting discontinuities.");
                return 0L;
            }
        }
        return j;
    }

    @Override // defpackage.p470
    public final void l(long j) {
        this.i.l(j);
    }

    @Override // defpackage.y270
    public final long m(long j, zt60 zt60Var) {
        y270[] y270VarArr = this.h;
        return (y270VarArr.length > 0 ? y270VarArr[0] : this.b[0]).m(j, zt60Var);
    }

    @Override // defpackage.x270
    public final void n(y270 y270Var) {
        y270[] y270VarArr;
        ArrayList arrayList = this.d;
        arrayList.remove(y270Var);
        if (arrayList.isEmpty()) {
            int i = 0;
            int i2 = 0;
            while (true) {
                y270VarArr = this.b;
                if (i >= y270VarArr.length) {
                    break;
                }
                i2 += y270VarArr[i].f().a;
                i++;
            }
            ri40[] ri40VarArr = new ri40[i2];
            int i3 = 0;
            for (int i4 = 0; i4 < y270VarArr.length; i4++) {
                e570 e570VarF = y270VarArr[i4].f();
                int i5 = e570VarF.a;
                int i6 = 0;
                while (i6 < i5) {
                    ri40 ri40VarA = e570VarF.a(i6);
                    int i7 = ri40VarA.a;
                    r670[] r670VarArr = new r670[i7];
                    for (int i8 = 0; i8 < i7; i8++) {
                        r670 r670Var = ri40VarA.d[i8];
                        r670Var.getClass();
                        r570 r570Var = new r570(r670Var);
                        String str = r670Var.a;
                        if (str == null) {
                            str = "";
                        }
                        r570Var.a = i4 + ServerSentEventKt.COLON + str;
                        r670VarArr[i8] = new r670(r570Var);
                    }
                    ri40 ri40Var = new ri40(i4 + ServerSentEventKt.COLON + ri40VarA.b, r670VarArr);
                    this.e.put(ri40Var, ri40VarA);
                    ri40VarArr[i3] = ri40Var;
                    i6++;
                    i3++;
                }
            }
            this.g = new e570(ri40VarArr);
            x270 x270Var = this.f;
            x270Var.getClass();
            x270Var.n(this);
        }
    }

    @Override // defpackage.p470
    public final boolean s() {
        return this.i.s();
    }
}
