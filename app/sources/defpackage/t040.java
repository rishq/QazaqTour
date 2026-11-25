package defpackage;

import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import androidx.media3.common.a;
import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class t040 implements jb3, m9i, rr30, g750 {
    public static final yj30 f = new yj30(10);
    public final /* synthetic */ byte b;
    public Object c;
    public int d;
    public Object e;

    public t040(byte b) {
        this.b = b;
        switch (b) {
            case 2:
                Object[] objArr = new Object[5];
                this.c = objArr;
                this.e = objArr;
                break;
            case 4:
                this.c = new q6d();
                this.e = uq50.f();
                this.d = -1;
                break;
            case 15:
                this.c = new Object();
                this.e = new LinkedList();
                break;
            case 18:
                this.c = new Object[8];
                this.d = 0;
                break;
            default:
                this.c = new ArrayList();
                this.e = new ArrayList(64);
                this.d = 0;
                break;
        }
    }

    public void A(z540 z540Var) {
        synchronized (this.c) {
            try {
                if (((LinkedList) this.e).size() >= 10) {
                    zvz.R("Queue is full, current size = " + ((LinkedList) this.e).size());
                    ((LinkedList) this.e).remove(0);
                }
                int i = this.d;
                this.d = i + 1;
                z540Var.l = i;
                synchronized (z540Var.g) {
                    try {
                        int i2 = z540Var.k;
                        int i3 = z540Var.l;
                        int i4 = z540Var.b;
                        if (!z540Var.d) {
                            i4 = (i3 * i4) + (i2 * z540Var.a);
                        }
                        if (i4 > z540Var.n) {
                            z540Var.n = i4;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ((LinkedList) this.e).add(z540Var);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public synchronized void B(byte[] bArr) {
        if (bArr != null) {
            int length = bArr.length;
            if (length <= 4096) {
                ((ArrayList) this.c).add(bArr);
                int iBinarySearch = Collections.binarySearch((ArrayList) this.e, bArr, f);
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 1;
                }
                ((ArrayList) this.e).add(iBinarySearch, bArr);
                this.d += length;
                synchronized (this) {
                    while (this.d > 4096) {
                        byte[] bArr2 = (byte[]) ((ArrayList) this.c).remove(0);
                        ((ArrayList) this.e).remove(bArr2);
                        this.d -= bArr2.length;
                    }
                }
            }
        }
    }

    public xt40 C() {
        im40 im40Var = (im40) this.e;
        if (im40Var != null) {
            throw im40Var.a();
        }
        xt40 xt40VarE = xt40.e(this.d, (Object[]) this.c, this);
        im40 im40Var2 = (im40) this.e;
        if (im40Var2 == null) {
            return xt40VarE;
        }
        throw im40Var2.a();
    }

    public void D(z540 z540Var) {
        synchronized (this.c) {
            try {
                Iterator it = ((LinkedList) this.e).iterator();
                while (it.hasNext()) {
                    z540 z540Var2 = (z540) it.next();
                    g470 g470Var = g470.A;
                    if (g470Var.g.d().i()) {
                        if (!g470Var.g.d().j() && !z540Var.equals(z540Var2) && z540Var2.q.equals(z540Var.q)) {
                            it.remove();
                            return;
                        }
                    } else if (!z540Var.equals(z540Var2) && z540Var2.o.equals(z540Var.o)) {
                        it.remove();
                        return;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized byte[] E(int i) {
        for (int i2 = 0; i2 < ((ArrayList) this.e).size(); i2++) {
            byte[] bArr = (byte[]) ((ArrayList) this.e).get(i2);
            int length = bArr.length;
            if (length >= i) {
                this.d -= length;
                ((ArrayList) this.e).remove(i2);
                ((ArrayList) this.c).remove(bArr);
                return bArr;
            }
        }
        return new byte[i];
    }

    public long G(ds30 ds30Var) {
        int iC;
        s5d s5dVar = (s5d) this.e;
        u5d u5dVar = (u5d) this.c;
        while (ds30Var.c() < ds30Var.k() - 6) {
            int i = this.d;
            long jC = ds30Var.c();
            byte[] bArr = new byte[2];
            int i2 = 0;
            ds30Var.F(bArr, 0, 2);
            if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i) {
                ds30Var.j();
                ds30Var.y((int) (jC - ds30Var.d()));
            } else {
                rd50 rd50Var = new rd50(16);
                System.arraycopy(bArr, 0, rd50Var.a, 0, 2);
                byte[] bArr2 = rd50Var.a;
                while (i2 < 14 && (iC = ds30Var.C(bArr2, 2 + i2, 14 - i2)) != -1) {
                    i2 += iC;
                }
                rd50Var.i(i2);
                ds30Var.j();
                ds30Var.y((int) (jC - ds30Var.d()));
                if (t2j.i0(rd50Var, u5dVar, i, s5dVar)) {
                    break;
                }
            }
            ds30Var.y(1);
        }
        if (ds30Var.c() < ds30Var.k() - 6) {
            return s5dVar.b;
        }
        ds30Var.y((int) (ds30Var.k() - ds30Var.c()));
        return u5dVar.j;
    }

    public l260 H() {
        p160 p160Var = (p160) this.e;
        if (p160Var != null) {
            throw p160Var.a();
        }
        l260 l260VarE = l260.e(this.d, (Object[]) this.c, this);
        p160 p160Var2 = (p160) this.e;
        if (p160Var2 == null) {
            return l260VarE;
        }
        throw p160Var2.a();
    }

    @Override // defpackage.g750
    /* JADX INFO: renamed from: a */
    public void mo635a(Object obj) {
        ow60 ow60Var = (ow60) obj;
        int i = fq60.Z;
        ld40 ld40Var = (ld40) this.e;
        int i2 = this.d;
        ld40 ld40Var2 = (ld40) this.c;
        if (i2 == 1) {
            ow60Var.i = false;
            i2 = 1;
        }
        k3l k3lVar = ow60Var.d;
        x0 x0Var = ow60Var.g;
        x0Var.getClass();
        k3lVar.f = k3l.S(x0Var, (o160) k3lVar.d, (z270) k3lVar.g, (tg40) k3lVar.c);
        gu60 gu60VarG = ow60Var.g();
        ow60Var.i(gu60VarG, 11, new ad2(gu60VarG, i2, ld40Var2, ld40Var));
    }

    @Override // defpackage.jb3
    public ib3 b(d7c d7cVar, long j) {
        long j2;
        long position = d7cVar.getPosition();
        int iMin = (int) Math.min(112800L, d7cVar.getLength() - position);
        lop lopVar = (lop) this.e;
        lopVar.J(iMin);
        d7cVar.J(lopVar.a, 0, iMin);
        int i = lopVar.c;
        long j3 = -1;
        long j4 = -1;
        long j5 = -9223372036854775807L;
        while (true) {
            if (lopVar.a() < 188) {
                j2 = -9223372036854775807L;
                break;
            }
            byte[] bArr = lopVar.a;
            int i2 = lopVar.b;
            while (true) {
                if (i2 >= i) {
                    j2 = -9223372036854775807L;
                    break;
                }
                j2 = -9223372036854775807L;
                if (bArr[i2] == 71) {
                    break;
                }
                i2++;
            }
            int i3 = i2 + 188;
            if (i3 > i) {
                break;
            }
            long jU = isi.U(lopVar, i2, this.d);
            if (jU != j2) {
                long jB = ((pvy) this.c).b(jU);
                if (jB > j) {
                    return j5 == j2 ? new ib3(jB, -1, position) : new ib3(-9223372036854775807L, 0, position + j4);
                }
                j5 = jB;
                if (100000 + j5 > j) {
                    return new ib3(-9223372036854775807L, 0, position + ((long) i2));
                }
                j4 = i2;
            }
            lopVar.M(i3);
            j3 = i3;
        }
        return j5 != j2 ? new ib3(j5, -2, position + j3) : ib3.d;
    }

    public boolean c(mzn mznVar) {
        Object obj;
        Object obj2 = this.c;
        while (true) {
            Object[] objArr = obj2;
            if (objArr == null) {
                return false;
            }
            for (int i = 0; i < 4 && (obj = objArr[i]) != null; i++) {
                if (o9n.acceptFull(obj, mznVar)) {
                    return true;
                }
            }
            obj2 = objArr[4];
        }
    }

    @Override // defpackage.rr30
    public ib3 d(ds30 ds30Var, long j) {
        long j2;
        switch (this.b) {
            case 12:
                long jD = ds30Var.d();
                long jG = G(ds30Var);
                long jC = ds30Var.c();
                ds30Var.y(Math.max(6, ((u5d) this.c).c));
                long jG2 = G(ds30Var);
                long jC2 = ds30Var.c();
                if (jG > j || jG2 <= j) {
                    return jG2 <= j ? new ib3(jG2, -2, jC2) : new ib3(jG, -1, jD);
                }
                return new ib3(-9223372036854775807L, 0, jC);
            default:
                long jD2 = ds30Var.d();
                int iMin = (int) Math.min(112800L, ds30Var.k() - jD2);
                rd50 rd50Var = (rd50) this.e;
                rd50Var.g(iMin);
                ds30Var.F(rd50Var.a, 0, iMin);
                int i = rd50Var.c;
                long j3 = -1;
                long j4 = -1;
                long j5 = -9223372036854775807L;
                while (true) {
                    if (rd50Var.n() >= 188) {
                        byte[] bArr = rd50Var.a;
                        int i2 = rd50Var.b;
                        while (true) {
                            if (i2 < i) {
                                j2 = -9223372036854775807L;
                                if (bArr[i2] != 71) {
                                    i2++;
                                }
                            } else {
                                j2 = -9223372036854775807L;
                            }
                        }
                        int i3 = i2 + 188;
                        if (i3 <= i) {
                            long jL0 = x9j.l0(rd50Var, i2, this.d);
                            if (jL0 != j2) {
                                long jB = ((uh50) this.c).b(jL0);
                                if (jB > j) {
                                    return j5 == j2 ? new ib3(jB, -1, jD2) : new ib3(-9223372036854775807L, 0, jD2 + j4);
                                }
                                long j6 = i2;
                                if (100000 + jB > j) {
                                    return new ib3(-9223372036854775807L, 0, jD2 + j6);
                                }
                                j5 = jB;
                                j4 = j6;
                            }
                            rd50Var.j(i3);
                            j3 = i3;
                        }
                    } else {
                        j2 = -9223372036854775807L;
                    }
                }
                return j5 != j2 ? new ib3(j5, -2, jD2 + j3) : ib3.e;
        }
    }

    @Override // defpackage.m9i
    public void e() {
        synchronized (this.e) {
            this.d = 0;
            Unit unit = Unit.a;
        }
    }

    @Override // defpackage.m9i
    public boolean f() {
        synchronized (this.e) {
            if (this.d >= ((Number) ((Function0) this.c).invoke()).intValue()) {
                return false;
            }
            this.d++;
            return true;
        }
    }

    @Override // defpackage.rr30
    public void g() {
        switch (this.b) {
            case 12:
                break;
            default:
                byte[] bArr = vi50.f;
                int length = bArr.length;
                ((rd50) this.e).h(0, bArr);
                break;
        }
    }

    public boolean h(xhx xhxVar) {
        Object obj;
        Object obj2 = this.c;
        while (true) {
            Object[] objArr = obj2;
            if (objArr == null) {
                return false;
            }
            for (int i = 0; i < 4 && (obj = objArr[i]) != null; i++) {
                if (o9n.acceptFull(obj, xhxVar)) {
                    return true;
                }
            }
            obj2 = objArr[4];
        }
    }

    public void i(Object obj) {
        int i = this.d;
        if (i == 4) {
            Object[] objArr = new Object[5];
            ((Object[]) this.e)[4] = objArr;
            this.e = objArr;
            i = 0;
        }
        ((Object[]) this.e)[i] = obj;
        this.d = i + 1;
    }

    public void j(String str, Object... objArr) {
        if (this.d <= 3) {
            String str2 = (String) this.c;
            if (objArr.length > 0) {
                str = String.format(Locale.US, str, objArr);
            }
            Log.d(str2, ((String) this.e).concat(str));
        }
    }

    public void k(op1 op1Var) {
        Object obj;
        for (Object[] objArr = (Object[]) this.c; objArr != null; objArr = objArr[4]) {
            for (int i = 0; i < 4 && (obj = objArr[i]) != null; i++) {
                if (op1Var.test(obj)) {
                    return;
                }
            }
        }
    }

    public Object l(int i) {
        SparseArray sparseArray = (SparseArray) this.c;
        if (this.d == -1) {
            this.d = 0;
        }
        while (true) {
            int i2 = this.d;
            if (i2 <= 0 || i >= sparseArray.keyAt(i2)) {
                break;
            }
            this.d--;
        }
        while (this.d < sparseArray.size() - 1 && i >= sparseArray.keyAt(this.d + 1)) {
            this.d++;
        }
        return sparseArray.valueAt(this.d);
    }

    public List m() {
        return (ArrayList) this.c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Serializable n(yk6 yk6Var) {
        n6d n6dVar;
        oil oilVar;
        if (yk6Var instanceof n6d) {
            n6dVar = (n6d) yk6Var;
            int i = n6dVar.k;
            if ((i & Level.ALL_INT) != 0) {
                n6dVar.k = i - Level.ALL_INT;
            } else {
                n6dVar = new n6d(this, yk6Var);
            }
        } else {
            n6dVar = new n6d(this, yk6Var);
        }
        Object obj = n6dVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = n6dVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            oil oilVar2 = (oil) this.e;
            n6dVar.h = oilVar2;
            n6dVar.k = 1;
            if (oilVar2.a(n6dVar) == vo6Var) {
                return vo6Var;
            }
            oilVar = oilVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oilVar = n6dVar.h;
            hzg.W(obj);
        }
        try {
            List listB = ((q6d) this.c).b();
            int size = (this.d - listB.size()) + 1;
            List list = listB;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            int i3 = 0;
            for (Object obj2 : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    iz4.p();
                    throw null;
                }
                arrayList.add(new IndexedValue(i3 + size, (sso) obj2));
                i3 = i4;
            }
            oilVar.c(null);
            return arrayList;
        } catch (Throwable th) {
            oilVar.c(null);
            throw th;
        }
    }

    public void o(int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2, boolean z3, int i7) {
        long[] jArr = (long[]) this.c;
        int i8 = this.d;
        int i9 = i8 + 3;
        this.d = i9;
        int length = jArr.length;
        if (length <= i9) {
            int iMax = Math.max(length * 2, i9);
            this.c = Arrays.copyOf(jArr, iMax);
            this.e = Arrays.copyOf((long[]) this.e, iMax);
        }
        long[] jArr2 = (long[]) this.c;
        jArr2[i8] = (((long) i2) << 32) | (((long) i3) & 4294967295L);
        jArr2[i8 + 1] = (((long) i4) << 32) | (((long) i5) & 4294967295L);
        int i10 = i6 & 33554431;
        jArr2[i8 + 2] = ((z3 ? 1L : 0L) << 63) | ((z2 ? 1L : 0L) << 62) | ((z ? 1L : 0L) << 61) | 1152921504606846976L | (((long) Math.min(0, 1023)) << 50) | (((long) i10) << 25) | ((long) (i & 33554431));
        if (i6 < 0) {
            return;
        }
        for (int i11 = i7 != -1 ? i7 : i8 - 3; i11 >= 0; i11 -= 3) {
            int i12 = i11 + 2;
            long j = jArr2[i12];
            if ((((int) j) & 33554431) == i10) {
                jArr2[i12] = (((long) Math.min((i8 - i11) / 3, 1023)) << 50) | (j & ajs.a);
                return;
            }
        }
    }

    @Override // defpackage.jb3
    public void p() {
        lop lopVar = (lop) this.e;
        byte[] bArr = va20.b;
        lopVar.K(bArr.length, bArr);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object r(IndexedValue indexedValue, yk6 yk6Var) {
        o6d o6dVar;
        oil oilVar;
        if (yk6Var instanceof o6d) {
            o6dVar = (o6d) yk6Var;
            int i = o6dVar.l;
            if ((i & Level.ALL_INT) != 0) {
                o6dVar.l = i - Level.ALL_INT;
            } else {
                o6dVar = new o6d(this, yk6Var);
            }
        } else {
            o6dVar = new o6d(this, yk6Var);
        }
        Object obj = o6dVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = o6dVar.l;
        if (i2 == 0) {
            hzg.W(obj);
            oilVar = (oil) this.e;
            o6dVar.h = indexedValue;
            o6dVar.i = oilVar;
            o6dVar.l = 1;
            if (oilVar.a(o6dVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oil oilVar2 = o6dVar.i;
            IndexedValue indexedValue2 = o6dVar.h;
            hzg.W(obj);
            oilVar = oilVar2;
            indexedValue = indexedValue2;
        }
        try {
            this.d = indexedValue.a;
            ((q6d) this.c).a((sso) indexedValue.b);
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            oilVar.c(null);
        }
    }

    public void s(Object obj) {
        ((Object[]) this.c)[0] = obj;
    }

    public void t(int i, boolean z) {
        int i2 = i & 33554431;
        long[] jArr = (long[]) this.c;
        int i3 = this.d;
        for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
            int i5 = i4 + 2;
            long j = jArr[i5];
            if ((((int) j) & 33554431) == i2) {
                long j2 = 8070450532247928831L & j;
                long j3 = z ? 1L : 0L;
                jArr[i5] = j2 | (1152921504606846976L * j3) | (j3 * Long.MIN_VALUE);
                return;
            }
        }
    }

    public void u(int i, int i2, long j) {
        int i3;
        char c;
        char c2;
        long[] jArr = (long[]) this.c;
        long[] jArr2 = (long[]) this.e;
        jArr2[0] = j;
        int i4 = 1;
        while (i4 > 0) {
            i4--;
            long j2 = jArr2[i4];
            int i5 = 33554431;
            int i6 = ((int) j2) & 33554431;
            char c3 = 25;
            int i7 = ((int) (j2 >> 25)) & 33554431;
            char c4 = '2';
            int i8 = ((int) (j2 >> 50)) & 1023;
            int i9 = i8 == 1023 ? this.d : (i8 * 3) + i7;
            if (i7 < 0) {
                return;
            }
            while (i7 < jArr.length - 2 && i7 < i9) {
                int i10 = i7 + 2;
                long j3 = jArr[i10];
                if ((((int) (j3 >> c3)) & i5) == i6) {
                    long j4 = jArr[i7];
                    int i11 = i7 + 1;
                    i3 = i5;
                    c = c3;
                    long j5 = jArr[i11];
                    c2 = c4;
                    jArr[i7] = (((long) (((int) j4) + i2)) & 4294967295L) | (((long) (((int) (j4 >> 32)) + i)) << 32);
                    jArr[i11] = (((long) (((int) j5) + i2)) & 4294967295L) | (((long) (((int) (j5 >> 32)) + i)) << 32);
                    jArr[i10] = (((j3 >> 63) & 1) << 60) | j3;
                    if ((((int) (j3 >> c2)) & 1023) > 0) {
                        jArr2[i4] = (ajs.b & j3) | (((long) ((i7 + 3) & i3)) << c);
                        i4++;
                    }
                } else {
                    i3 = i5;
                    c = c3;
                    c2 = c4;
                }
                i7 += 3;
                i5 = i3;
                c3 = c;
                c4 = c2;
            }
        }
    }

    public void v(int i, a4e a4eVar) {
        int i2 = i & 33554431;
        long[] jArr = (long[]) this.c;
        int i3 = this.d;
        for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
            if ((((int) jArr[i4 + 2]) & 33554431) == i2) {
                long j = jArr[i4];
                long j2 = jArr[i4 + 1];
                a4eVar.invoke(Integer.valueOf((int) (j >> 32)), Integer.valueOf((int) j), Integer.valueOf((int) (j2 >> 32)), Integer.valueOf((int) j2));
                return;
            }
        }
    }

    public int w() {
        int i = this.d;
        if (i != 2) {
            return i != 3 ? 0 : 512;
        }
        return 2048;
    }

    public Object x(int i) {
        SparseArray sparseArray = (SparseArray) this.c;
        if (this.d == -1) {
            this.d = 0;
        }
        while (true) {
            int i2 = this.d;
            if (i2 <= 0 || i >= sparseArray.keyAt(i2)) {
                break;
            }
            this.d--;
        }
        while (this.d < sparseArray.size() - 1 && i >= sparseArray.keyAt(this.d + 1)) {
            this.d++;
        }
        return sparseArray.valueAt(this.d);
    }

    public void y(Integer num, n740 n740Var) {
        int i = this.d + 1;
        Object[] objArrCopyOf = (Object[]) this.c;
        int length = objArrCopyOf.length;
        int i2 = i + i;
        if (i2 > length) {
            if (i2 > length) {
                length = length + (length >> 1) + 1;
                if (length < i2) {
                    int iHighestOneBit = Integer.highestOneBit(i2 - 1);
                    length = iHighestOneBit + iHighestOneBit;
                }
                if (length < 0) {
                    length = Integer.MAX_VALUE;
                }
            }
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, length);
            this.c = objArrCopyOf;
        }
        int i3 = this.d;
        int i4 = i3 + i3;
        objArrCopyOf[i4] = num;
        objArrCopyOf[i4 + 1] = n740Var;
        this.d = i3 + 1;
    }

    public void z(Object obj, Object obj2) {
        int i = this.d + 1;
        Object[] objArr = (Object[]) this.c;
        int length = objArr.length;
        int i2 = i + i;
        if (i2 > length) {
            this.c = Arrays.copyOf(objArr, i160.d(length, i2));
        }
        v060.c(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i3 = this.d;
        int i4 = i3 + i3;
        objArr2[i4] = obj;
        objArr2[i4 + 1] = obj2;
        this.d = i3 + 1;
    }

    private final /* synthetic */ void F() {
    }

    public t040(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = (byte) 17;
        this.d = i;
        this.e = str;
        this.c = arrayList;
    }

    public /* synthetic */ t040(int i, ld40 ld40Var, ld40 ld40Var2) {
        this.b = (byte) 20;
        this.d = i;
        this.c = ld40Var;
        this.e = ld40Var2;
    }

    public t040(u5d u5dVar, int i) {
        this.b = (byte) 12;
        this.c = u5dVar;
        this.d = i;
        this.e = new s5d();
    }

    public /* synthetic */ t040(wgw wgwVar, byte[] bArr) {
        this.b = (byte) 16;
        this.e = wgwVar;
        this.c = bArr;
    }

    public /* synthetic */ t040(byte b, boolean z) {
        this.b = b;
    }

    public t040(int i, String str, int i2, ArrayList arrayList, byte[] bArr) {
        this.b = (byte) 14;
        this.d = i2;
        this.c = arrayList == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(arrayList);
        this.e = bArr;
    }

    public t040(int i, uh50 uh50Var) {
        this.b = HttpConstants.CR;
        this.d = i;
        this.c = uh50Var;
        this.e = new rd50();
    }

    public t040(String str, String[] strArr) {
        String string;
        this.b = (byte) 5;
        if (strArr.length == 0) {
            string = "";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            for (String str2 : strArr) {
                if (sb.length() > 1) {
                    sb.append(",");
                }
                sb.append(str2);
            }
            sb.append("] ");
            string = sb.toString();
        }
        this.e = string;
        this.c = str;
        cn1.q(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        int i = 2;
        while (i <= 7 && !Log.isLoggable((String) this.c, i)) {
            i++;
        }
        this.d = i;
    }

    public t040(int i) {
        this.b = (byte) 19;
        this.c = new Object[i + i];
        this.d = 0;
    }

    public t040(sz50 sz50Var) {
        this.b = (byte) 21;
        this.c = new SparseArray();
        this.e = sz50Var;
        this.d = -1;
    }

    public t040(Function0 function0) {
        this.b = (byte) 10;
        this.c = function0;
        this.e = new Object();
    }

    public t040(ArrayList arrayList, int i, MotionEvent motionEvent) {
        this.b = (byte) 1;
        this.c = arrayList;
        this.d = i;
        this.e = motionEvent;
        if (arrayList.isEmpty()) {
            k530.l("changes cannot be empty");
            throw null;
        }
    }

    public t040(p7t p7tVar) {
        this.b = (byte) 8;
        this.c = new SparseArray();
        this.e = p7tVar;
        this.d = -1;
    }

    public t040(int i, pvy pvyVar) {
        this.b = (byte) 9;
        this.d = i;
        this.c = pvyVar;
        this.e = new lop();
    }

    public t040(yna ynaVar) {
        this.b = (byte) 3;
        this.e = uwm.I(150, new xi50((Object) this, (byte) 19));
        this.c = ynaVar;
    }

    public t040(a aVar, int i, String str) {
        this.b = (byte) 6;
        this.c = aVar;
        this.d = i;
        this.e = str;
    }
}
