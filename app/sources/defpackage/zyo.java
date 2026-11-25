package defpackage;

import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zyo {
    public final swf a;
    public final jgl b;
    public final kgl c;
    public final hgl d;
    public final jgl e;
    public float f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public boolean l;
    public int m;
    public final zzh n;
    public final vge o;

    public zyo(swf swfVar, zzh zzhVar, bg bgVar) {
        this.a = swfVar;
        jgl jglVar = lug.a;
        this.b = new jgl();
        this.c = new kgl();
        int i = fug.a;
        this.d = new hgl();
        this.e = new jgl();
        this.g = -1;
        this.h = Integer.MAX_VALUE;
        this.i = Level.ALL_INT;
        this.n = zzhVar;
        this.o = new vge(bgVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int a(vge vgeVar, int i, boolean z) {
        int i2;
        Object objK;
        List list;
        List list2;
        jgl jglVar = this.e;
        if (jglVar.a(i)) {
            Object objB = jglVar.b(i);
            objB.getClass();
            return ((vu3) objB).b;
        }
        jgl jglVar2 = this.b;
        byte b = 0;
        if (jglVar2.a(i)) {
            if (!z || (list2 = (List) jglVar2.b(i)) == null) {
                return -1;
            }
            int size = list2.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((yzh) list2.get(i3)).a();
            }
            return -1;
        }
        lu3 lu3Var = new lu3(this, vgeVar, b);
        long j = vgeVar.r().u;
        zzh zzhVar = (zzh) vgeVar.e;
        if (zzhVar == null) {
            Intrinsics.l("state");
            throw null;
        }
        agm agmVar = new agm(lu3Var, vgeVar, HttpConstants.CR);
        rc2 rc2Var = zzhVar.c;
        if (rc2Var != null) {
            i2 = i;
            objK = rc2Var.k(i2, j, zzhVar.b, true, agmVar);
        } else {
            i2 = i;
            objK = uu9.a;
        }
        jglVar2.i(i2, a.c(objK));
        if (!z || (list = (List) jglVar2.b(i2)) == null) {
            return -1;
        }
        int size2 = list.size();
        while (b < size2) {
            ((yzh) list.get(b)).a();
            b++;
        }
        return -1;
    }

    public final int b() {
        return this.i;
    }

    public final int c() {
        return this.h;
    }

    public final boolean d() {
        return (this.h == Integer.MAX_VALUE || this.i == Integer.MIN_VALUE) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005c  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void e(vge vgeVar, int i, int i2) {
        int i3;
        int i4;
        jgl jglVar = this.e;
        vu3 vu3Var = (vu3) jglVar.b(i);
        ss4 ss4Var = vu3.c;
        if (vu3Var != null) {
            vu3Var.b = i2;
            vu3Var.a = ss4Var;
        } else {
            vu3Var = new vu3();
            vu3Var.a = ss4Var;
            vu3Var.b = i2;
        }
        jglVar.i(i, vu3Var);
        if (i > this.i) {
            this.i = i;
            this.k -= i2;
        } else if (i < this.h) {
            this.h = i;
            this.j -= i2;
        }
        byte b = 1;
        if (Math.signum(this.f) <= 0.0f) {
            if (this.k > 0) {
                i3 = this.i + 1;
                i4 = i3;
            } else {
                i4 = -1;
            }
        } else if (Math.signum(this.f) <= 0.0f || this.j <= 0) {
            i4 = -1;
        } else {
            i3 = this.h - 1;
            i4 = i3;
        }
        if (i4 > 0 && i4 != -1 && i4 < this.m) {
            lu3 lu3Var = new lu3(this, vgeVar, b);
            long j = vgeVar.r().u;
            zzh zzhVar = (zzh) vgeVar.e;
            if (zzhVar == null) {
                Intrinsics.l("state");
                throw null;
            }
            agm agmVar = new agm(lu3Var, vgeVar, HttpConstants.CR);
            rc2 rc2Var = zzhVar.c;
            this.b.i(i4, a.c(rc2Var != null ? rc2Var.k(i4, j, zzhVar.b, true, agmVar) : uu9.a));
        }
        k();
    }

    public final void f(vge vgeVar, int i, int i2, int i3, int i4, int i5, float f, boolean z) {
        int i6;
        int i7;
        boolean z2 = Math.signum(f) == Math.signum(this.f);
        if (!z) {
            if (!z2 || this.l) {
                this.j = i3 - i5;
                this.h = i;
            } else {
                int iB = gmk.b(Math.abs(f)) + this.j;
                int i8 = i3 - i5;
                if (iB > i8) {
                    iB = i8;
                }
                this.j = iB;
            }
            while (this.j > 0 && (i6 = this.h) > 0) {
                int iA = a(vgeVar, this.h - 1, i6 + (-1) == i + (-1) && ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) != 0) && Math.abs(f) >= ((float) i5));
                if (iA == -1) {
                    return;
                }
                this.h--;
                this.j -= iA;
            }
            return;
        }
        if (!z2 || this.l) {
            this.k = i3 - i4;
            this.i = i2;
        } else {
            int iB2 = gmk.b(Math.abs(f)) + this.k;
            int i9 = i3 - i4;
            if (iB2 > i9) {
                iB2 = i9;
            }
            this.k = iB2;
        }
        while (this.k > 0 && (i7 = this.i) != -1 && i7 < this.m - 1) {
            int iA2 = a(vgeVar, this.i + 1, i7 + 1 == i2 + 1 && ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) != 0) && Math.abs(f) >= ((float) i4));
            if (iA2 == -1) {
                return;
            }
            this.i++;
            this.k -= iA2;
        }
    }

    public final void g(float f, vzo vzoVar) {
        zyo zyoVar;
        boolean z;
        int i;
        int i2;
        int i3;
        vge vgeVar = this.o;
        vgeVar.d = vzoVar;
        vgeVar.e = this.n;
        float f2 = -f;
        k();
        if (vgeVar.p()) {
            aij.A(vgeVar.r());
            vgeVar.r();
            this.m = vgeVar.y();
            int iM = vgeVar.m();
            int iQ = vgeVar.q();
            int iY = vgeVar.y();
            int iV = vgeVar.v();
            int iU = vgeVar.u();
            jgl jglVar = this.e;
            if (f2 <= 0.0f) {
                this.j = 0 - iV;
                this.h = iM;
                while (this.j > 0 && (i3 = this.h) > 0 && jglVar.a(i3 - 1)) {
                    Object objB = jglVar.b(this.h - 1);
                    objB.getClass();
                    int i4 = ((vu3) objB).b;
                    this.h--;
                    this.j -= i4;
                }
                i(0, this.h - 1);
            } else {
                this.k = 0 - iU;
                this.i = iQ;
                while (this.k > 0 && (i2 = this.i) < iY - 1 && jglVar.a(i2 + 1)) {
                    Object objB2 = jglVar.b(this.i + 1);
                    objB2.getClass();
                    int i5 = ((vu3) objB2).b;
                    this.i++;
                    this.k -= i5;
                }
                i(this.i + 1, iY - 1);
            }
        }
        if (vgeVar.p()) {
            aij.A(vgeVar.r());
            if (vgeVar.r().t != null) {
                i = ((h0p) this.a.c).o;
                z = false;
            } else {
                z = false;
                i = 0;
            }
            zyoVar = this;
            zyoVar.f(vgeVar, vgeVar.m(), vgeVar.q(), i, vgeVar.u(), vgeVar.v(), f2, f2 <= 0.0f ? true : z);
        } else {
            zyoVar = this;
        }
        zyoVar.f = f2;
        zyoVar.k();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void h(vzo vzoVar) {
        zyo zyoVar;
        int i;
        Object obj;
        vge vgeVar = this.o;
        vgeVar.d = vzoVar;
        vgeVar.e = this.n;
        int i2 = this.g;
        if (i2 != -1 && i2 != vgeVar.y()) {
            this.l = true;
            if (vgeVar.p()) {
                int i3 = this.h;
                if (i3 < 0) {
                    i3 = 0;
                }
                this.h = i3;
                int iY = vgeVar.r().a.isEmpty() ? -1 : vgeVar.y() - 1;
                if (iY != -1) {
                    int i4 = this.i;
                    if (i4 <= iY) {
                        iY = i4;
                    }
                    this.i = iY;
                }
                if (this.f <= 0.0f) {
                    i(vgeVar.q(), this.m - 1);
                } else {
                    i(0, vgeVar.m());
                }
            }
        }
        this.m = vgeVar.y();
        if (vgeVar.p()) {
            int size = vgeVar.r().r.size() + vgeVar.r().a.size() + vgeVar.r().q.size();
            int i5 = 0;
            while (i5 < size) {
                int size2 = vgeVar.r().q.size();
                int size3 = vgeVar.r().a.size();
                if (i5 < size2) {
                    i = ((qok) vgeVar.r().q.get(i5)).a;
                } else if (i5 < size2 || i5 >= size2 + size3) {
                    i = i5 >= size2 + size3 ? ((qok) vgeVar.r().r.get((i5 - size2) - size3)).a : -1;
                } else {
                    i = ((qok) vgeVar.r().a.get(i5 - size2)).a;
                }
                int size4 = vgeVar.r().q.size();
                int size5 = vgeVar.r().a.size();
                if (i5 < size4) {
                    obj = ((qok) vgeVar.r().q.get(i5)).d;
                } else if (i5 < size4 || i5 >= size4 + size5) {
                    obj = i5 >= size4 + size5 ? ((qok) vgeVar.r().r.get((i5 - size4) - size5)).d : vu3.c;
                } else {
                    obj = ((qok) vgeVar.r().a.get(i5 - size4)).d;
                }
                int i6 = vgeVar.r().b;
                if (i != -1) {
                    jgl jglVar = this.e;
                    if (jglVar.a(i)) {
                        Object objB = jglVar.b(i);
                        objB.getClass();
                        int i7 = ((vu3) objB).b;
                        Object objB2 = jglVar.b(i);
                        objB2.getClass();
                        Object obj2 = ((vu3) objB2).a;
                        if (i7 != i6 || !Intrinsics.f(obj2, obj)) {
                            this.l = true;
                        }
                    }
                    vu3 vu3Var = (vu3) jglVar.b(i);
                    if (vu3Var != null) {
                        vu3Var.b = i6;
                        vu3Var.a = obj;
                    } else {
                        vu3Var = new vu3();
                        vu3Var.a = obj;
                        vu3Var.b = i6;
                    }
                    jglVar.i(i, vu3Var);
                    this.h = Math.min(this.h, i);
                    this.i = Math.max(this.i, i);
                    List list = (List) this.b.g(i);
                    if (list != null) {
                        int size6 = list.size();
                        for (int i8 = 0; i8 < size6; i8++) {
                            ((yzh) list.get(i8)).cancel();
                        }
                    }
                }
                i5++;
            }
            if (this.l) {
                boolean z = this.f <= 0.0f;
                if (vgeVar.p()) {
                    aij.A(vgeVar.r());
                    zyoVar = this;
                    zyoVar.f(vgeVar, vgeVar.m(), vgeVar.q(), vgeVar.r().t != null ? ((h0p) this.a.c).o : 0, vgeVar.u(), vgeVar.v(), 0.0f, z);
                } else {
                    zyoVar = this;
                }
                zyoVar.l = false;
            } else {
                zyoVar = this;
            }
        } else {
            zyoVar = this;
            zyoVar.j();
        }
        zyoVar.g = vgeVar.y();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x00f5 A[EDGE_INSN: B:102:0x00f5->B:59:0x00f5 BREAK  A[LOOP:4: B:45:0x00c1->B:58:0x00f2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0056 A[LOOP:0: B:5:0x0020->B:18:0x0056, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x00f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00f2 A[LOOP:4: B:45:0x00c1->B:58:0x00f2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:88:0x0063 A[EDGE_INSN: B:88:0x0063->B:20:0x0063 BREAK  A[LOOP:0: B:5:0x0020->B:18:0x0056], SYNTHETIC] */
    public final void i(int i, int i2) {
        char c;
        long j;
        long j2;
        long j3;
        char c2;
        int[] iArr;
        long[] jArr;
        int i3;
        char c3;
        int i4;
        kgl kglVar = this.c;
        kglVar.b();
        jgl jglVar = this.b;
        int[] iArr2 = jglVar.b;
        long[] jArr2 = jglVar.a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i5 = 0;
            j = 128;
            j2 = 255;
            while (true) {
                long j4 = jArr2[i5];
                c = 7;
                j3 = -9187201950435737472L;
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i5 != length) {
                        break;
                        break;
                    }
                    i5++;
                } else {
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    for (int i7 = 0; i7 < i6; i7++) {
                        if ((j4 & 255) < 128 && i <= (i4 = iArr2[(i5 << 3) + i7]) && i4 <= i2) {
                            kglVar.a(i4);
                        }
                        j4 >>= 8;
                    }
                    if (i6 != 8) {
                        break;
                    } else if (i5 != length) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
        } else {
            c = 7;
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
        }
        hgl hglVar = this.d;
        int[] iArr3 = hglVar.b;
        long[] jArr3 = hglVar.a;
        int length2 = jArr3.length - 2;
        if (length2 >= 0) {
            int i8 = 0;
            while (true) {
                long j5 = jArr3[i8];
                if ((((~j5) << c) & j5 & j3) != j3) {
                    int i9 = 8 - ((~(i8 - length2)) >>> 31);
                    int i10 = 0;
                    while (i10 < i9) {
                        if ((j5 & j2) < j) {
                            c3 = c;
                            int i11 = iArr3[(i8 << 3) + i10];
                            if (i <= i11 && i11 <= i2) {
                                kglVar.a(i11);
                            }
                        } else {
                            c3 = c;
                        }
                        j5 >>= 8;
                        i10++;
                        c = c3;
                    }
                    c2 = c;
                    if (i9 != 8) {
                        break;
                    }
                } else {
                    c2 = c;
                }
                if (i8 == length2) {
                    break;
                }
                i8++;
                c = c2;
            }
        } else {
            c2 = c;
        }
        jgl jglVar2 = this.e;
        int[] iArr4 = jglVar2.b;
        long[] jArr4 = jglVar2.a;
        int length3 = jArr4.length - 2;
        if (length3 >= 0) {
            int i12 = 0;
            while (true) {
                long j6 = jArr4[i12];
                if ((((~j6) << c2) & j6 & j3) == j3) {
                    if (i12 != length3) {
                        break;
                        break;
                    }
                    i12++;
                } else {
                    int i13 = 8 - ((~(i12 - length3)) >>> 31);
                    for (int i14 = 0; i14 < i13; i14++) {
                        if ((j6 & j2) < j && i <= (i3 = iArr4[(i12 << 3) + i14]) && i3 <= i2) {
                            kglVar.a(i3);
                        }
                        j6 >>= 8;
                    }
                    if (i13 != 8) {
                        break;
                    } else if (i12 != length3) {
                        break;
                    } else {
                        i12++;
                    }
                }
            }
        }
        int[] iArr5 = kglVar.b;
        long[] jArr5 = kglVar.a;
        int length4 = jArr5.length - 2;
        if (length4 < 0) {
            return;
        }
        int i15 = 0;
        while (true) {
            long j7 = jArr5[i15];
            if ((((~j7) << c2) & j7 & j3) != j3) {
                int i16 = 8 - ((~(i15 - length4)) >>> 31);
                int i17 = 0;
                while (i17 < i16) {
                    if ((j7 & j2) < j) {
                        int i18 = iArr5[(i15 << 3) + i17];
                        List list = (List) jglVar.g(i18);
                        if (list != null) {
                            int size = list.size();
                            for (int i19 = 0; i19 < size; i19++) {
                                ((yzh) list.get(i19)).cancel();
                            }
                        }
                        int iC = hglVar.c(i18);
                        if (iC >= 0) {
                            hglVar.e--;
                            long[] jArr6 = hglVar.a;
                            int i20 = hglVar.d;
                            int i21 = iC >> 3;
                            int i22 = (iC & 7) << 3;
                            long j8 = (jArr6[i21] & (~(j2 << i22))) | (254 << i22);
                            jArr6[i21] = j8;
                            jArr6[(((iC - 7) & i20) + (i20 & 7)) >> 3] = j8;
                        }
                        jglVar2.g(i18);
                    } else {
                        iArr5 = iArr5;
                        jArr5 = jArr5;
                    }
                    j7 >>= 8;
                    i17++;
                    iArr5 = iArr5;
                    jArr5 = jArr5;
                }
                iArr = iArr5;
                jArr = jArr5;
                if (i16 != 8) {
                    return;
                }
            } else {
                iArr = iArr5;
                jArr = jArr5;
            }
            if (i15 == length4) {
                return;
            }
            i15++;
            iArr5 = iArr;
            jArr5 = jArr;
        }
    }

    public final void j() {
        this.h = Integer.MAX_VALUE;
        this.i = Level.ALL_INT;
        this.j = 0;
        this.k = 0;
        this.l = false;
        this.d.a();
        this.e.c();
        jgl jglVar = this.b;
        long[] jArr = jglVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        int i5 = jglVar.b[i4];
                        List list = (List) jglVar.c[i4];
                        int size = list.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            ((yzh) list.get(i6)).cancel();
                        }
                        jglVar.h(i4);
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void k() {
        j61.z0(this.j, "prefetchWindowStartExtraSpace");
        j61.z0(this.k, "prefetchWindowEndExtraSpace");
        j61.z0(this.h, "prefetchWindowStartIndex");
        j61.z0(this.i, "prefetchWindowEndIndex");
    }
}
