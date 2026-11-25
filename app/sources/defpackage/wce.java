package defpackage;

import android.os.Trace;
import androidx.compose.runtime.a;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wce implements rk5 {
    public int A;
    public int B;
    public boolean C;
    public final vce D;
    public final ArrayList E;
    public boolean F;
    public zjw G;
    public bkw H;
    public ekw I;
    public boolean J;
    public q2q K;
    public eg4 L;
    public final sk5 M;
    public rce N;
    public o5d O;
    public g8w P;
    public final am5 Q;
    public final CoroutineContext R;
    public boolean S;
    public long T;
    public xce U;
    public final b1 a;
    public final wl5 b;
    public final bkw c;
    public final qhl d;
    public final eg4 e;
    public final eg4 f;
    public final s0f g;
    public final cm5 h;
    public zce j;
    public int k;
    public int l;
    public int m;
    public int[] o;
    public hgl p;
    public boolean q;
    public boolean r;
    public jgl v;
    public boolean w;
    public boolean y;
    public final ArrayList i = new ArrayList();
    public final vug n = new vug();
    public final ArrayList s = new ArrayList();
    public final vug t = new vug();
    public q2q u = q2q.h;
    public final vug x = new vug();
    public int z = -1;

    public wce(b1 b1Var, wl5 wl5Var, bkw bkwVar, qhl qhlVar, eg4 eg4Var, eg4 eg4Var2, s0f s0fVar, cm5 cm5Var) {
        this.a = b1Var;
        this.b = wl5Var;
        this.c = bkwVar;
        this.d = qhlVar;
        this.e = eg4Var;
        this.f = eg4Var2;
        this.g = s0fVar;
        this.h = cm5Var;
        this.C = wl5Var.g() || wl5Var.e();
        this.D = new vce(this);
        this.E = new ArrayList();
        zjw zjwVarV = bkwVar.v();
        zjwVarV.c();
        this.G = zjwVarV;
        bkw bkwVar2 = new bkw();
        if (wl5Var.g()) {
            bkwVar2.l();
        }
        if (wl5Var.e()) {
            bkwVar2.k();
        }
        this.H = bkwVar2;
        ekw ekwVarX = bkwVar2.x();
        ekwVarX.e(true);
        this.I = ekwVarX;
        this.M = new sk5(this, eg4Var);
        zjw zjwVarV2 = this.H.v();
        try {
            rce rceVarA = zjwVarV2.a(0);
            zjwVarV2.c();
            this.N = rceVarA;
            this.O = new o5d();
            this.Q = new am5(this);
            CoroutineContext coroutineContextK = wl5Var.k();
            CoroutineContext coroutineContextT = T();
            this.R = coroutineContextK.plus(coroutineContextT == null ? h.b : coroutineContextT);
        } catch (Throwable th) {
            zjwVarV2.c();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0030  */
    public static final ecl q0(wce wceVar, int i) {
        ArrayList arrayList;
        int i2 = wceVar.G.i(i);
        zjw zjwVar = wceVar.G;
        Object objP = zjwVar.p(i, zjwVar.b);
        if (i2 != 126665345 || !(objP instanceof ccl)) {
            return null;
        }
        if (wceVar.G.d(i)) {
            ArrayList arrayList2 = new ArrayList();
            r0(wceVar, arrayList2, i);
            if (arrayList2.isEmpty()) {
                arrayList = null;
            } else {
                arrayList = arrayList2;
            }
        } else {
            arrayList = null;
        }
        zjw zjwVar2 = wceVar.G;
        Object objP2 = zjwVar2.p(i, zjwVar2.b);
        objP2.getClass();
        ccl cclVar = (ccl) objP2;
        Object objH = wceVar.G.h(i, 0);
        rce rceVarA = wceVar.G.a(i);
        int i3 = wceVar.G.b[(i * 5) + 3] + i;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = wceVar.s;
        int iW = c5q.w(i, arrayList4);
        if (iW < 0) {
            iW = -(iW + 1);
        }
        while (iW < arrayList4.size()) {
            tzg tzgVar = (tzg) arrayList4.get(iW);
            if (tzgVar.b >= i3) {
                break;
            }
            arrayList3.add(new Pair(tzgVar.a, tzgVar.c));
            iW++;
        }
        return new ecl(cclVar, objH, wceVar.h, wceVar.c, rceVarA, arrayList3, wceVar.q(i), arrayList);
    }

    public static final void r0(wce wceVar, ArrayList arrayList, int i) {
        int i2 = wceVar.G.b[(i * 5) + 3] + i;
        int i3 = i + 1;
        while (i3 < i2) {
            if (wceVar.G.j(i3)) {
                ecl eclVarQ0 = q0(wceVar, i3);
                if (eclVarQ0 != null) {
                    arrayList.add(eclVarQ0);
                }
            } else if (wceVar.G.d(i3)) {
                r0(wceVar, arrayList, i3);
            }
            i3 += wceVar.G.b[(i3 * 5) + 3];
        }
    }

    public static final int s0(wce wceVar, int i, int i2, boolean z, int i3) {
        int i4;
        long[] jArr;
        Object[] objArr;
        int i5;
        Object[] objArr2;
        int i6;
        zjw zjwVar = wceVar.G;
        int i7 = 0;
        if (zjwVar.j(i2)) {
            int i8 = zjwVar.i(i2);
            Object objP = zjwVar.p(i2, zjwVar.b);
            if (i8 == 126665345 && (objP instanceof ccl)) {
                ecl eclVarQ0 = q0(wceVar, i2);
                if (eclVarQ0 != null) {
                    wceVar.b.c(eclVarQ0);
                    wceVar.M.e();
                    sk5 sk5Var = wceVar.M;
                    cm5 cm5Var = wceVar.h;
                    wl5 wl5Var = wceVar.b;
                    rao raoVar = sk5Var.b.a;
                    raoVar.w0(x9o.d);
                    u2j.O(raoVar, cm5Var, wl5Var, eclVarQ0);
                }
                if (!z || i2 == i) {
                    return zjwVar.o(i2);
                }
                sk5 sk5Var2 = wceVar.M;
                sk5Var2.c();
                sk5Var2.b();
                wce wceVar2 = sk5Var2.a;
                int iO = wceVar2.G.l(i2) ? 1 : wceVar2.G.o(i2);
                if (iO > 0) {
                    sk5Var2.f(i3, iO);
                }
                return 0;
            }
            if (i8 == 206 && Intrinsics.f(objP, wk5.e)) {
                Object objH = zjwVar.h(i2, 0);
                uxs uxsVar = objH instanceof uxs ? (uxs) objH : null;
                txs txsVar = uxsVar != null ? ((ade) uxsVar).a : null;
                uce uceVar = txsVar instanceof uce ? (uce) txsVar : null;
                if (uceVar != null) {
                    ohl ohlVar = uceVar.b.e;
                    Object[] objArr3 = ohlVar.b;
                    long[] jArr2 = ohlVar.a;
                    int length = jArr2.length - 2;
                    if (length >= 0) {
                        int i9 = 0;
                        while (true) {
                            long j = jArr2[i9];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i10 = 8;
                                int i11 = 8 - ((~(i9 - length)) >>> 31);
                                int i12 = i7;
                                while (i12 < i11) {
                                    if ((255 & j) < 128) {
                                        wce wceVar3 = (wce) objArr3[(i9 << 3) + i12];
                                        bkw bkwVar = wceVar3.c;
                                        if (bkwVar.c <= 0 || (bkwVar.b[1] & 67108864) == 0) {
                                            objArr2 = objArr3;
                                            i6 = i7;
                                        } else {
                                            cm5 cm5Var2 = wceVar3.h;
                                            synchronized (cm5Var2.e) {
                                                cm5Var2.r();
                                                nhl nhlVar = cm5Var2.o;
                                                cm5Var2.o = hzg.l();
                                                try {
                                                    cm5Var2.w.N0(nhlVar);
                                                    Unit unit = Unit.a;
                                                } catch (Throwable th) {
                                                    cm5Var2.o = nhlVar;
                                                    throw th;
                                                }
                                            }
                                            eg4 eg4Var = new eg4();
                                            wceVar3.L = eg4Var;
                                            zjw zjwVarV = wceVar3.c.v();
                                            try {
                                                wceVar3.G = zjwVarV;
                                                sk5 sk5Var3 = wceVar3.M;
                                                eg4 eg4Var2 = sk5Var3.b;
                                                try {
                                                    sk5Var3.b = eg4Var;
                                                    wceVar3.p0(0);
                                                    sk5 sk5Var4 = wceVar3.M;
                                                    sk5Var4.b();
                                                    if (sk5Var4.c) {
                                                        objArr2 = objArr3;
                                                        sk5Var4.b.a.w0(eao.d);
                                                        if (sk5Var4.c) {
                                                            sk5Var4.d(false);
                                                            sk5Var4.d(false);
                                                            sk5Var4.b.a.w0(n9o.d);
                                                            i6 = 0;
                                                            sk5Var4.c = false;
                                                        }
                                                        sk5Var3.b = eg4Var2;
                                                        zjwVarV.c();
                                                    } else {
                                                        objArr2 = objArr3;
                                                    }
                                                    i6 = 0;
                                                    sk5Var3.b = eg4Var2;
                                                    zjwVarV.c();
                                                } catch (Throwable th2) {
                                                    sk5Var3.b = eg4Var2;
                                                    throw th2;
                                                }
                                            } catch (Throwable th3) {
                                                zjwVarV.c();
                                                throw th3;
                                            }
                                        }
                                        wceVar.b.u(wceVar3.h);
                                    } else {
                                        jArr2 = jArr2;
                                        objArr2 = objArr3;
                                        i6 = i7;
                                        i10 = i10;
                                    }
                                    j >>= i10;
                                    i12++;
                                    i10 = i10;
                                    objArr3 = objArr2;
                                    i7 = i6;
                                    jArr2 = jArr2;
                                }
                                jArr = jArr2;
                                objArr = objArr3;
                                i5 = i7;
                                if (i11 != i10) {
                                    break;
                                }
                            } else {
                                jArr = jArr2;
                                objArr = objArr3;
                                i5 = i7;
                            }
                            if (i9 == length) {
                                break;
                            }
                            i9++;
                            objArr3 = objArr;
                            i7 = i5;
                            jArr2 = jArr;
                        }
                    }
                }
                return zjwVar.o(i2);
            }
            i4 = 1;
            if (!zjwVar.l(i2)) {
                return zjwVar.o(i2);
            }
        } else {
            i4 = 1;
            if (zjwVar.d(i2)) {
                int i13 = zjwVar.b[(i2 * 5) + 3] + i2;
                int iS0 = 0;
                for (int i14 = i2 + 1; i14 < i13; i14 += zjwVar.b[(i14 * 5) + 3]) {
                    boolean zL = zjwVar.l(i14);
                    if (zL) {
                        wceVar.M.c();
                        sk5 sk5Var5 = wceVar.M;
                        Object objN = zjwVar.n(i14);
                        sk5Var5.c();
                        sk5Var5.h.add(objN);
                    }
                    iS0 += s0(wceVar, i, i14, zL || z, zL ? 0 : i3 + iS0);
                    if (zL) {
                        wceVar.M.c();
                        wceVar.M.a();
                    }
                }
                if (!zjwVar.l(i2)) {
                    return iS0;
                }
            } else if (!zjwVar.l(i2)) {
                return zjwVar.o(i2);
            }
        }
        return i4;
    }

    public final void A() {
        w(false);
        w(false);
        this.w = this.x.b() != 0;
        this.K = null;
    }

    public final void A0(int i, Object obj) {
        x0(i, 0, obj, null);
    }

    public final void B() {
        w(false);
        w(false);
        this.w = this.x.b() != 0;
        this.K = null;
    }

    public final void B0() {
        x0(125, 1, null, null);
        this.r = true;
    }

    public final void C() {
        w(false);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void C0(cor corVar) {
        ec20 ec20Var;
        q2q q2qVarP = p();
        z0(201, wk5.b);
        Object objO0 = o0();
        if (Intrinsics.f(objO0, qk5.a)) {
            ec20Var = null;
        } else {
            objO0.getClass();
            ec20Var = (ec20) objO0;
        }
        bor borVar = corVar.a;
        ec20 ec20VarC = borVar.c(corVar, ec20Var);
        boolean zEquals = ec20VarC.equals(ec20Var);
        if (!zEquals) {
            R0(ec20VarC);
        }
        boolean z = true;
        if (!this.S) {
            zjw zjwVar = this.G;
            Object objB = zjwVar.b(zjwVar.g, zjwVar.b);
            objB.getClass();
            q2q q2qVar = (q2q) objB;
            if (!(W() && zEquals) && (corVar.f || !q2qVarP.containsKey(borVar))) {
                q2qVarP = q2qVarP.j(borVar, ec20VarC);
            } else if ((zEquals && !this.w) || !this.w) {
                q2qVarP = q2qVar;
            }
            if (!this.y && q2qVar == q2qVarP) {
            }
            if (z && !this.S) {
                k0(q2qVarP);
            }
            this.x.c(this.w ? 1 : 0);
            this.w = z;
            this.K = q2qVarP;
            x0(202, 0, wk5.c, q2qVarP);
        }
        if (corVar.f || !q2qVarP.containsKey(borVar)) {
            q2qVarP = q2qVarP.j(borVar, ec20VarC);
        }
        this.J = true;
        z = false;
        if (z) {
            k0(q2qVarP);
        }
        this.x.c(this.w ? 1 : 0);
        this.w = z;
        this.K = q2qVarP;
        x0(202, 0, wk5.c, q2qVarP);
    }

    public final void D() {
        w(false);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void D0(cor[] corVarArr) {
        q2q q2qVarQ0;
        q2q q2qVarP = p();
        z0(201, wk5.b);
        boolean z = true;
        if (this.S) {
            q2qVarQ0 = Q0(q2qVarP, hzg.e0(corVarArr, q2qVarP, q2q.h));
            this.J = true;
        } else {
            zjw zjwVar = this.G;
            Object objH = zjwVar.h(zjwVar.g, 0);
            objH.getClass();
            q2q q2qVar = (q2q) objH;
            zjw zjwVar2 = this.G;
            Object objH2 = zjwVar2.h(zjwVar2.g, 1);
            objH2.getClass();
            q2q q2qVar2 = (q2q) objH2;
            q2q q2qVarE0 = hzg.e0(corVarArr, q2qVarP, q2qVar2);
            if (!W() || this.y || !q2qVar2.equals(q2qVarE0)) {
                q2qVarQ0 = Q0(q2qVarP, q2qVarE0);
                if (!this.y && q2qVarQ0.equals(q2qVar)) {
                }
                if (z && !this.S) {
                    k0(q2qVarQ0);
                }
                this.x.c(this.w ? 1 : 0);
                this.w = z;
                this.K = q2qVarQ0;
                x0(202, 0, wk5.c, q2qVarQ0);
            }
            this.l = this.G.s() + this.l;
            q2qVarQ0 = q2qVar;
        }
        z = false;
        if (z) {
            k0(q2qVarQ0);
        }
        this.x.c(this.w ? 1 : 0);
        this.w = z;
        this.K = q2qVarQ0;
        x0(202, 0, wk5.c, q2qVarQ0);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x007f A[LOOP:0: B:15:0x003e->B:27:0x007f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0082 A[EDGE_INSN: B:28:0x0082->B:29:0x0083 BREAK  A[LOOP:0: B:15:0x003e->B:27:0x007f]] */
    /* JADX WARN: Code duplicated, block: B:57:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:62:0x0082 A[SYNTHETIC] */
    public final f6s E() {
        f6s f6sVar;
        rce rceVarA;
        Function1 function1;
        ArrayList arrayList = this.E;
        final f6s f6sVar2 = !arrayList.isEmpty() ? (f6s) arrayList.remove(arrayList.size() - 1) : null;
        if (f6sVar2 != null) {
            f6sVar2.b &= -9;
            this.g.q();
            final int i = this.B;
            final ugl uglVar = f6sVar2.f;
            if (uglVar == null || (f6sVar2.b & 16) != 0) {
                function1 = null;
                break;
            }
            Object[] objArr = uglVar.b;
            int[] iArr = uglVar.c;
            long[] jArr = uglVar.a;
            int length = jArr.length - 2;
            if (length < 0) {
                function1 = null;
                break;
            }
            int i2 = 0;
            loop0: while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((j & 255) < 128) {
                            int i5 = (i2 << 3) + i4;
                            Object obj = objArr[i5];
                            if (iArr[i5] != i) {
                                function1 = new Function1() { // from class: e6s
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        vl5 vl5Var;
                                        vl5 vl5Var2;
                                        int i6;
                                        vl5 vl5Var3 = (vl5) obj2;
                                        f6s f6sVar3 = f6sVar2;
                                        int i7 = f6sVar3.e;
                                        int i8 = i;
                                        if (i7 == i8) {
                                            ugl uglVar2 = f6sVar3.f;
                                            ugl uglVar3 = uglVar;
                                            if (Intrinsics.f(uglVar3, uglVar2) && (vl5Var3 instanceof cm5)) {
                                                long[] jArr2 = uglVar3.a;
                                                int length2 = jArr2.length - 2;
                                                if (length2 >= 0) {
                                                    int i9 = 0;
                                                    while (true) {
                                                        long j2 = jArr2[i9];
                                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i10 = 8;
                                                            int i11 = 8 - ((~(i9 - length2)) >>> 31);
                                                            int i12 = 0;
                                                            while (i12 < i11) {
                                                                if ((255 & j2) < 128) {
                                                                    int i13 = (i9 << 3) + i12;
                                                                    Object obj3 = uglVar3.b[i13];
                                                                    boolean z = uglVar3.c[i13] != i8;
                                                                    if (z) {
                                                                        cm5 cm5Var = (cm5) vl5Var3;
                                                                        i6 = i10;
                                                                        nhl nhlVar = cm5Var.h;
                                                                        hzg.Q(nhlVar, obj3, f6sVar3);
                                                                        vl5Var2 = vl5Var3;
                                                                        if (obj3 instanceof k49) {
                                                                            k49 k49Var = (k49) obj3;
                                                                            if (!nhlVar.c(k49Var)) {
                                                                                hzg.R(cm5Var.k, k49Var);
                                                                            }
                                                                            nhl nhlVar2 = f6sVar3.g;
                                                                            if (nhlVar2 != null) {
                                                                                nhlVar2.j(obj3);
                                                                            }
                                                                        }
                                                                    } else {
                                                                        vl5Var2 = vl5Var3;
                                                                        i6 = i10;
                                                                    }
                                                                    if (z) {
                                                                        uglVar3.f(i13);
                                                                    }
                                                                } else {
                                                                    vl5Var2 = vl5Var3;
                                                                    i6 = i10;
                                                                }
                                                                j2 >>= i6;
                                                                i12++;
                                                                i10 = i6;
                                                                vl5Var3 = vl5Var2;
                                                            }
                                                            vl5Var = vl5Var3;
                                                            if (i11 != i10) {
                                                                break;
                                                            }
                                                        } else {
                                                            vl5Var = vl5Var3;
                                                        }
                                                        if (i9 == length2) {
                                                            break;
                                                        }
                                                        i9++;
                                                        vl5Var3 = vl5Var;
                                                    }
                                                }
                                            }
                                        }
                                        return Unit.a;
                                    }
                                };
                                break loop0;
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 == 8) {
                        if (i2 == length) {
                            i2++;
                        }
                    }
                    function1 = null;
                    break;
                }
                if (i2 == length) {
                    function1 = null;
                    break;
                }
                i2++;
            }
            sk5 sk5Var = this.M;
            if (function1 != null) {
                rao raoVar = sk5Var.b.a;
                raoVar.w0(m9o.d);
                u2j.N(raoVar, 0, function1, 1, this.h);
            }
            int i6 = f6sVar2.b;
            if ((i6 & 512) != 0) {
                f6sVar2.b = i6 & (-513);
                rao raoVar2 = sk5Var.b.a;
                raoVar2.w0(p9o.d);
                u2j.M(raoVar2, 0, f6sVar2);
                int i7 = f6sVar2.b;
                f6sVar2.b = i7 & (-129);
                if ((i7 & 1024) != 0) {
                    f6sVar2.b = i7 & (-1153);
                    if (this.z == this.G.i) {
                        this.y = false;
                        this.z = -1;
                    }
                }
            }
        }
        if (f6sVar2 != null) {
            int i8 = f6sVar2.b;
            if ((i8 & 16) == 0 && ((i8 & 1) != 0 || this.q)) {
                if (f6sVar2.c == null) {
                    if (this.S) {
                        ekw ekwVar = this.I;
                        rceVarA = ekwVar.b(ekwVar.v);
                    } else {
                        zjw zjwVar = this.G;
                        rceVarA = zjwVar.a(zjwVar.i);
                    }
                    f6sVar2.c = rceVarA;
                }
                f6sVar2.b &= -5;
                f6sVar = f6sVar2;
            } else {
                f6sVar = null;
            }
        } else {
            f6sVar = null;
        }
        w(false);
        return f6sVar;
    }

    public final void E0(Object obj, boolean z) {
        if (z) {
            zjw zjwVar = this.G;
            if (zjwVar.k <= 0) {
                if ((zjwVar.b[(zjwVar.g * 5) + 1] & Pow2.MAX_POW2) == 0) {
                    fyq.a("Expected a node group");
                }
                zjwVar.u();
                return;
            }
            return;
        }
        if (obj != null && this.G.f() != obj) {
            sk5 sk5Var = this.M;
            sk5Var.getClass();
            sk5Var.d(false);
            rao raoVar = sk5Var.b.a;
            raoVar.w0(kao.d);
            u2j.M(raoVar, 0, obj);
        }
        this.G.u();
    }

    public final void F() {
        if (this.y && this.G.i == this.z) {
            this.z = -1;
            this.y = false;
        }
        w(false);
    }

    public final void F0(int i) {
        int i2;
        int i3;
        if (this.j != null) {
            x0(i, 0, null, null);
            return;
        }
        if (this.r) {
            wk5.a("A call to createNode(), emitNode() or useNode() expected");
        }
        this.T = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) i), 3) ^ ((long) this.m);
        this.m++;
        zjw zjwVar = this.G;
        boolean z = this.S;
        pk5 pk5Var = qk5.a;
        if (z) {
            zjwVar.k++;
            this.I.Y(i, pk5Var);
            I(false, null);
            return;
        }
        if (zjwVar.g() == i && ((i3 = zjwVar.g) >= zjwVar.h || (zjwVar.b[(i3 * 5) + 1] & 536870912) == 0)) {
            zjwVar.u();
            I(false, null);
            return;
        }
        if (zjwVar.k <= 0 && (i2 = zjwVar.g) != zjwVar.h) {
            int i4 = this.k;
            j0();
            this.M.f(i4, zjwVar.s());
            c5q.J(i2, zjwVar.g, this.s);
        }
        zjwVar.k++;
        this.S = true;
        this.K = null;
        if (this.I.w) {
            ekw ekwVarX = this.H.x();
            this.I = ekwVarX;
            ekwVarX.T();
            this.J = false;
            this.K = null;
        }
        ekw ekwVar = this.I;
        ekwVar.d();
        int i5 = ekwVar.t;
        ekwVar.Y(i, pk5Var);
        this.N = ekwVar.b(i5);
        I(false, null);
    }

    public final void G() {
        if (this.F || this.z != 0) {
            fyq.a("Cannot disable reuse from root if it was caused by other groups");
        }
        this.z = -1;
        this.y = false;
    }

    public final void G0(int i) {
        x0(i, 0, null, null);
    }

    public final void H() {
        w(false);
        this.b.d();
        w(false);
        sk5 sk5Var = this.M;
        if (sk5Var.c) {
            sk5Var.d(false);
            sk5Var.d(false);
            sk5Var.b.a.w0(n9o.d);
            sk5Var.c = false;
        }
        sk5Var.b();
        if (sk5Var.d.b != 0) {
            wk5.a("Missed recording an endGroup()");
        }
        if (!this.i.isEmpty()) {
            wk5.a("Start/end imbalance");
        }
        l();
        this.G.c();
        this.w = this.x.b() != 0;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    public final wce H0(int i) {
        f6s f6sVar;
        boolean z;
        F0(i);
        boolean z2 = this.S;
        s0f s0fVar = this.g;
        ArrayList arrayList = this.E;
        cm5 cm5Var = this.h;
        if (z2) {
            f6s f6sVar2 = new f6s(cm5Var);
            arrayList.add(f6sVar2);
            S0(f6sVar2);
            f6sVar2.e = this.B;
            f6sVar2.b &= -17;
            s0fVar.q();
            return this;
        }
        int i2 = this.G.i;
        ArrayList arrayList2 = this.s;
        int iW = c5q.w(i2, arrayList2);
        tzg tzgVar = iW >= 0 ? (tzg) arrayList2.remove(iW) : null;
        Object objM = this.G.m();
        if (Intrinsics.f(objM, qk5.a)) {
            f6sVar = new f6s(cm5Var);
            S0(f6sVar);
        } else {
            objM.getClass();
            f6sVar = (f6s) objM;
        }
        if (tzgVar == null) {
            int i3 = f6sVar.b;
            boolean z3 = (i3 & 64) != 0;
            if (z3) {
                f6sVar.b = i3 & (-65);
            }
            if (z3) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        int i4 = f6sVar.b;
        f6sVar.b = z ? i4 | 8 : i4 & (-9);
        arrayList.add(f6sVar);
        f6sVar.e = this.B;
        f6sVar.b &= -17;
        s0fVar.q();
        int i5 = f6sVar.b;
        if ((i5 & 256) != 0) {
            f6sVar.b = (i5 & (-257)) | 512;
            rao raoVar = this.M.b.a;
            raoVar.w0(fao.d);
            u2j.M(raoVar, 0, f6sVar);
            if (!this.y) {
                int i6 = f6sVar.b;
                if ((i6 & 128) != 0) {
                    this.y = true;
                    this.z = this.G.i;
                    f6sVar.b = i6 | 1024;
                }
            }
        }
        return this;
    }

    public final void I(boolean z, zce zceVar) {
        this.i.add(this.j);
        this.j = zceVar;
        int i = this.l;
        vug vugVar = this.n;
        vugVar.c(i);
        vugVar.c(this.m);
        vugVar.c(this.k);
        if (z) {
            this.k = 0;
        }
        this.l = 0;
        this.m = 0;
    }

    public final void I0(Object obj) {
        if (!this.S && this.G.g() == 207 && !Intrinsics.f(this.G.f(), obj) && this.z < 0) {
            this.z = this.G.g;
            this.y = true;
        }
        x0(207, 0, null, obj);
    }

    public final void J() {
        bkw bkwVar = new bkw();
        if (this.C) {
            bkwVar.l();
        }
        if (this.b.e()) {
            bkwVar.k();
        }
        this.H = bkwVar;
        ekw ekwVarX = bkwVar.x();
        ekwVarX.e(true);
        this.I = ekwVarX;
    }

    public final void J0() {
        x0(125, 2, null, null);
        this.r = true;
    }

    public final dr1 K() {
        return this.a;
    }

    public final void K0() {
        this.z = 0;
        this.y = true;
    }

    public final CoroutineContext L() {
        return this.R;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void L0() {
        this.m = 0;
        this.G = this.c.v();
        x0(100, 0, null, null);
        wl5 wl5Var = this.b;
        wl5Var.w();
        q2q q2qVarJ = wl5Var.j();
        this.x.c(this.w ? 1 : 0);
        this.w = h(q2qVarJ);
        this.K = null;
        if (!this.q) {
            this.q = wl5Var.f();
        }
        boolean zG = this.C;
        if (!zG) {
            zG = wl5Var.g();
            this.C = zG;
        }
        if (zG) {
            bx9 bx9Var = bm5.a;
            bx9Var.getClass();
            q2qVarJ = q2qVarJ.j(bx9Var, new e7x(T()));
        }
        this.u = q2qVarJ;
        Set set = (Set) hzg.N(q2qVarJ, kog.a);
        if (set != null) {
            set.add(O());
            wl5Var.r(set);
        }
        x0(Long.hashCode(wl5Var.h()), 0, null, null);
    }

    public final boolean M() {
        return this.A > 0;
    }

    public final boolean M0(f6s f6sVar, Object obj) {
        rce rceVar = f6sVar.c;
        if (rceVar == null) {
            return false;
        }
        int iD = this.G.a.d(nat.A(rceVar));
        if (!this.F || iD < this.G.g) {
            return false;
        }
        ArrayList arrayList = this.s;
        int iW = c5q.w(iD, arrayList);
        if (iW < 0) {
            int i = -(iW + 1);
            if (!(obj instanceof k49)) {
                obj = null;
            }
            arrayList.add(i, new tzg(f6sVar, iD, obj));
            return true;
        }
        tzg tzgVar = (tzg) arrayList.get(iW);
        if (!(obj instanceof k49)) {
            tzgVar.c = null;
            return true;
        }
        Object obj2 = tzgVar.c;
        if (obj2 == null) {
            tzgVar.c = obj;
            return true;
        }
        if (obj2 instanceof ohl) {
            ((ohl) obj2).a(obj);
            return true;
        }
        ohl ohlVar = kuu.a;
        ohl ohlVar2 = new ohl(2);
        ohlVar2.k(obj2);
        ohlVar2.k(obj);
        tzgVar.c = ohlVar2;
        return true;
    }

    public final long N() {
        return this.T;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0093 A[LOOP:1: B:20:0x0043->B:35:0x0093, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0096 A[EDGE_INSN: B:43:0x0096->B:36:0x0096 BREAK  A[LOOP:1: B:20:0x0043->B:35:0x0093], SYNTHETIC] */
    public final void N0(nhl nhlVar) {
        ArrayList arrayList = this.s;
        for (int i = iz4.i(arrayList); -1 < i; i--) {
            tzg tzgVar = (tzg) arrayList.get(i);
            rce rceVar = tzgVar.a.c;
            rce rceVarA = rceVar != null ? nat.A(rceVar) : null;
            if (rceVarA == null || !rceVarA.a()) {
                arrayList.remove(i);
            } else {
                int i2 = tzgVar.b;
                int i3 = rceVarA.a;
                if (i2 != i3) {
                    tzgVar.b = i3;
                }
            }
        }
        Object[] objArr = nhlVar.b;
        Object[] objArr2 = nhlVar.c;
        long[] jArr = nhlVar.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j = jArr[i4];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i4 != length) {
                        break;
                        break;
                    }
                    i4++;
                } else {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j) < 128) {
                            int i7 = (i4 << 3) + i6;
                            Object obj = objArr[i7];
                            Object obj2 = objArr2[i7];
                            obj.getClass();
                            f6s f6sVar = (f6s) obj;
                            rce rceVar2 = f6sVar.c;
                            if (rceVar2 != null) {
                                int i8 = nat.A(rceVar2).a;
                                if (obj2 == s2l.s) {
                                    obj2 = null;
                                }
                                arrayList.add(new tzg(f6sVar, i8, obj2));
                            }
                        }
                        j >>= 8;
                    }
                    if (i5 != 8) {
                        break;
                    } else if (i4 != length) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
        nz4.u(c5q.h, arrayList);
    }

    public final yl5 O() {
        xce xceVar = this.U;
        if (xceVar != null) {
            return xceVar;
        }
        xce xceVar2 = new xce(this.h);
        this.U = xceVar2;
        return xceVar2;
    }

    public final void O0(int i, int i2) {
        if (T0(i) != i2) {
            if (i < 0) {
                hgl hglVar = this.p;
                if (hglVar == null) {
                    hglVar = new hgl();
                    this.p = hglVar;
                }
                hglVar.f(i, i2);
                return;
            }
            int[] iArr = this.o;
            if (iArr == null) {
                int i3 = this.G.c;
                int[] iArr2 = new int[i3];
                Arrays.fill(iArr2, 0, i3, -1);
                this.o = iArr2;
                iArr = iArr2;
            }
            iArr[i] = i2;
        }
    }

    public final q2q P() {
        return p();
    }

    public final void P0(int i, int i2) {
        int iT0 = T0(i);
        if (iT0 != i2) {
            int i3 = i2 - iT0;
            ArrayList arrayList = this.i;
            int size = arrayList.size() - 1;
            while (i != -1) {
                int iT1 = T0(i) + i3;
                O0(i, iT1);
                for (int i4 = size; -1 < i4; i4--) {
                    zce zceVar = (zce) arrayList.get(i4);
                    if (zceVar != null && zceVar.a(i, iT1)) {
                        size = i4 - 1;
                        break;
                    }
                }
                zjw zjwVar = this.G;
                if (i < 0) {
                    i = zjwVar.i;
                } else if (zjwVar.l(i)) {
                    return;
                } else {
                    i = this.G.q(i);
                }
            }
        }
    }

    public final f6s Q() {
        if (this.A != 0) {
            return null;
        }
        ArrayList arrayList = this.E;
        if (arrayList.isEmpty()) {
            return null;
        }
        return (f6s) u.f(1, arrayList);
    }

    public final q2q Q0(q2q q2qVar, q2q q2qVar2) {
        q2qVar.getClass();
        p2q p2qVar = new p2q(q2qVar);
        p2qVar.h = q2qVar;
        p2qVar.putAll(q2qVar2);
        q2q q2qVarJ = p2qVar.g();
        z0(204, wk5.d);
        c0();
        S0(q2qVarJ);
        c0();
        S0(q2qVar2);
        w(false);
        return q2qVarJ;
    }

    public final boolean R() {
        if (!W() || this.w) {
            return true;
        }
        f6s f6sVarQ = Q();
        return (f6sVarQ == null || (f6sVarQ.b & 4) == 0) ? false : true;
    }

    public final void R0(Object obj) {
        if (obj instanceof txs) {
            ade adeVar = new ade((txs) obj, this.m - 1);
            if (this.S) {
                rao raoVar = this.M.b.a;
                raoVar.w0(y9o.d);
                u2j.M(raoVar, 0, adeVar);
            }
            this.d.add(obj);
            obj = adeVar;
        }
        S0(obj);
    }

    public final eg4 S() {
        return this.L;
    }

    public final void S0(Object obj) {
        if (this.S) {
            this.I.b0(obj);
            return;
        }
        zjw zjwVar = this.G;
        boolean z = zjwVar.n;
        sk5 sk5Var = this.M;
        if (!z) {
            rce rceVarA = zjwVar.a(zjwVar.i);
            rao raoVar = sk5Var.b.a;
            raoVar.w0(f9o.d);
            u2j.N(raoVar, 0, rceVarA, 1, obj);
            return;
        }
        int iD = (zjwVar.l - dkw.d(zjwVar.i, zjwVar.b)) - 1;
        if (sk5Var.a.G.i - sk5Var.f >= 0) {
            sk5Var.d(true);
            rao raoVar2 = sk5Var.b.a;
            raoVar2.w0(s9o.h);
            u2j.M(raoVar2, 0, obj);
            raoVar2.d[raoVar2.e - raoVar2.b[raoVar2.c - 1].b] = iD;
            return;
        }
        zjw zjwVar2 = this.G;
        rce rceVarA2 = zjwVar2.a(zjwVar2.i);
        rao raoVar3 = sk5Var.b.a;
        raoVar3.w0(s9o.g);
        u2j.N(raoVar3, 0, obj, 1, rceVarA2);
        raoVar3.d[raoVar3.e - raoVar3.b[raoVar3.c - 1].b] = iD;
    }

    public final am5 T() {
        if (this.b.l()) {
            return this.Q;
        }
        return null;
    }

    public final int T0(int i) {
        int i2;
        if (i >= 0) {
            int[] iArr = this.o;
            return (iArr == null || (i2 = iArr[i]) < 0) ? this.G.o(i) : i2;
        }
        hgl hglVar = this.p;
        if (hglVar == null || hglVar.c(i) < 0) {
            return 0;
        }
        int iC = hglVar.c(i);
        if (iC >= 0) {
            return hglVar.c[iC];
        }
        tsi.O("Cannot find value for key " + i);
        throw null;
    }

    public final boolean U() {
        return this.S;
    }

    public final void U0() {
        if (!this.r) {
            wk5.a("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.r = false;
        if (this.S) {
            wk5.a("useNode() called while inserting");
        }
        zjw zjwVar = this.G;
        Object objN = zjwVar.n(zjwVar.i);
        sk5 sk5Var = this.M;
        sk5Var.c();
        sk5Var.h.add(objN);
        if (this.y && (objN instanceof sj5)) {
            sk5Var.b();
            sk5Var.b.a.w0(nao.d);
        }
    }

    public final f6s V() {
        return Q();
    }

    public final boolean W() {
        f6s f6sVarQ;
        return (this.S || this.y || this.w || (f6sVarQ = Q()) == null || (f6sVarQ.b & 8) != 0) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x012f A[Catch: all -> 0x00aa, TryCatch #3 {all -> 0x00aa, blocks: (B:3:0x000a, B:5:0x001b, B:7:0x0053, B:14:0x0066, B:21:0x00a0, B:84:0x0209, B:28:0x00b2, B:29:0x00b5, B:10:0x0058, B:12:0x005e, B:13:0x0063, B:30:0x00b6, B:32:0x00bc, B:35:0x00c6, B:38:0x00d0, B:40:0x00d4, B:41:0x00d9, B:45:0x00e3, B:47:0x00f0, B:53:0x0110, B:55:0x0126, B:57:0x012f, B:59:0x013a, B:61:0x014b, B:66:0x0163, B:83:0x0206, B:112:0x025a, B:113:0x025d, B:64:0x0150, B:115:0x025f, B:116:0x0262, B:52:0x010e, B:48:0x00fe, B:44:0x00de, B:117:0x0263, B:54:0x011d), top: B:128:0x000a, inners: #13 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x013a A[Catch: all -> 0x00aa, TryCatch #3 {all -> 0x00aa, blocks: (B:3:0x000a, B:5:0x001b, B:7:0x0053, B:14:0x0066, B:21:0x00a0, B:84:0x0209, B:28:0x00b2, B:29:0x00b5, B:10:0x0058, B:12:0x005e, B:13:0x0063, B:30:0x00b6, B:32:0x00bc, B:35:0x00c6, B:38:0x00d0, B:40:0x00d4, B:41:0x00d9, B:45:0x00e3, B:47:0x00f0, B:53:0x0110, B:55:0x0126, B:57:0x012f, B:59:0x013a, B:61:0x014b, B:66:0x0163, B:83:0x0206, B:112:0x025a, B:113:0x025d, B:64:0x0150, B:115:0x025f, B:116:0x0262, B:52:0x010e, B:48:0x00fe, B:44:0x00de, B:117:0x0263, B:54:0x011d), top: B:128:0x000a, inners: #13 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0149  */
    /* JADX WARN: Code duplicated, block: B:63:0x014f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0150 A[Catch: all -> 0x00aa, TryCatch #3 {all -> 0x00aa, blocks: (B:3:0x000a, B:5:0x001b, B:7:0x0053, B:14:0x0066, B:21:0x00a0, B:84:0x0209, B:28:0x00b2, B:29:0x00b5, B:10:0x0058, B:12:0x005e, B:13:0x0063, B:30:0x00b6, B:32:0x00bc, B:35:0x00c6, B:38:0x00d0, B:40:0x00d4, B:41:0x00d9, B:45:0x00e3, B:47:0x00f0, B:53:0x0110, B:55:0x0126, B:57:0x012f, B:59:0x013a, B:61:0x014b, B:66:0x0163, B:83:0x0206, B:112:0x025a, B:113:0x025d, B:64:0x0150, B:115:0x025f, B:116:0x0262, B:52:0x010e, B:48:0x00fe, B:44:0x00de, B:117:0x0263, B:54:0x011d), top: B:128:0x000a, inners: #13 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0161  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f4 A[Catch: all -> 0x021c, TRY_LEAVE, TryCatch #11 {all -> 0x021c, blocks: (B:79:0x01e9, B:81:0x01f4, B:104:0x0248, B:105:0x024a), top: B:143:0x01e9 }] */
    public final void X(ArrayList arrayList) {
        dcl dclVar;
        s01 rceVar;
        rce rceVarA;
        ArrayList arrayList2;
        zjw zjwVarV;
        zjw zjwVarV2;
        zjw zjwVar;
        zjw zjwVar2;
        int[] iArr;
        jgl jglVar;
        jgl jglVar2;
        int[] iArr2;
        eg4 eg4Var;
        eg4 eg4Var2;
        eg4 eg4Var3;
        boolean z;
        boolean z2;
        eg4 eg4Var4;
        bkw bkwVar;
        zjw zjwVar3;
        wce wceVar = this;
        wl5 wl5Var = wceVar.b;
        eg4 eg4Var5 = wceVar.f;
        sk5 sk5Var = wceVar.M;
        eg4 eg4Var6 = sk5Var.b;
        try {
            sk5Var.b = eg4Var5;
            eg4Var5.a.w0(cao.d);
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Pair pair = (Pair) arrayList.get(i2);
                ecl eclVar = (ecl) pair.b;
                ecl eclVar2 = (ecl) pair.c;
                rce rceVarA2 = nat.A(eclVar.e);
                bkw bkwVarA = dkw.a(eclVar.d);
                int iD = bkwVarA.d(rceVarA2);
                rug rugVar = new rug();
                sk5Var.b();
                rao raoVar = sk5Var.b.a;
                raoVar.w0(k9o.d);
                u2j.N(raoVar, i, rugVar, 1, rceVarA2);
                if (eclVar2 == null) {
                    if (bkwVarA == wceVar.H) {
                        if (!wceVar.I.w) {
                            wk5.a("Check failed");
                        }
                        wceVar.J();
                    }
                    zjw zjwVarV3 = bkwVarA.v();
                    try {
                        zjwVarV3.r(iD);
                        sk5Var.f = iD;
                        eg4 eg4Var7 = new eg4();
                        f32 f32Var = new f32(wceVar, eg4Var7, zjwVarV3, eclVar, (byte) 10);
                        zjwVar3 = zjwVarV3;
                        try {
                            wceVar = this;
                            wceVar.h0(null, null, null, y9a.b, f32Var);
                            eg4 eg4Var8 = sk5Var.b;
                            eg4Var8.getClass();
                            if (eg4Var7.P()) {
                                rao raoVar2 = eg4Var8.a;
                                raoVar2.w0(g9o.d);
                                u2j.N(raoVar2, i, eg4Var7, 1, rugVar);
                            }
                            Unit unit = Unit.a;
                            zjwVar3.c();
                            wl5Var = wl5Var;
                        } catch (Throwable th) {
                            th = th;
                            zjwVar3.c();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        zjwVar3 = zjwVarV3;
                    }
                } else {
                    dcl dclVarP = wl5Var.p(eclVar2);
                    bkw bkwVarA2 = dclVarP != null ? dkw.a(dclVarP.a) : null;
                    bkw bkwVarA3 = bkwVarA2 == null ? dkw.a(eclVar2.d) : bkwVarA2;
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                if (bkwVarA2 != null) {
                                                                    if (bkwVarA2.h) {
                                                                        wk5.a("use active SlotWriter to create an anchor location instead");
                                                                    }
                                                                    if (bkwVarA2.c <= 0) {
                                                                        fyq.a("Parameter index is out of range");
                                                                    }
                                                                    ArrayList arrayList3 = bkwVarA2.j;
                                                                    dclVar = dclVarP;
                                                                    int iC = dkw.c(arrayList3, 0, bkwVarA2.c);
                                                                    if (iC < 0) {
                                                                        rceVar = new rce(0);
                                                                        arrayList3.add(-(iC + 1), rceVar);
                                                                    } else {
                                                                        rceVar = (rce) arrayList3.get(iC);
                                                                    }
                                                                    if (rceVar != null) {
                                                                    }
                                                                    rceVarA = nat.A(rceVar);
                                                                    arrayList2 = new ArrayList();
                                                                    zjwVarV = bkwVarA3.v();
                                                                    c5q.u(zjwVarV, arrayList2, bkwVarA3.d(rceVarA));
                                                                    Unit unit2 = Unit.a;
                                                                    zjwVarV.c();
                                                                    if (arrayList2.isEmpty()) {
                                                                        rceVarA = rceVarA;
                                                                    } else {
                                                                        eg4Var4 = sk5Var.b;
                                                                        eg4Var4.getClass();
                                                                        if (!arrayList2.isEmpty()) {
                                                                            rao raoVar3 = eg4Var4.a;
                                                                            raoVar3.w0(h9o.d);
                                                                            u2j.N(raoVar3, 1, arrayList2, 0, rugVar);
                                                                        }
                                                                        bkwVar = wceVar.c;
                                                                        if (bkwVarA != bkwVar) {
                                                                            int iD2 = bkwVar.d(rceVarA2);
                                                                            wceVar.O0(iD2, wceVar.T0(iD2) + arrayList2.size());
                                                                        }
                                                                    }
                                                                    rao raoVar4 = sk5Var.b.a;
                                                                    raoVar4.w0(i9o.d);
                                                                    int i3 = raoVar4.g - raoVar4.b[raoVar4.c - 1].c;
                                                                    Object[] objArr = raoVar4.f;
                                                                    objArr[i3] = dclVar;
                                                                    objArr[i3 + 1] = wl5Var;
                                                                    objArr[i3 + 3] = eclVar;
                                                                    objArr[i3 + 2] = eclVar2;
                                                                    zjwVarV2 = bkwVarA3.v();
                                                                    zjwVar2 = wceVar.G;
                                                                    iArr = wceVar.o;
                                                                    jglVar = wceVar.v;
                                                                    wceVar.o = null;
                                                                    wceVar.v = null;
                                                                    wceVar.G = zjwVarV2;
                                                                    int iD3 = bkwVarA3.d(nat.A(rceVarA));
                                                                    zjwVarV2.r(iD3);
                                                                    sk5Var.f = iD3;
                                                                    eg4Var = new eg4();
                                                                    eg4Var2 = sk5Var.b;
                                                                    sk5Var.b = eg4Var;
                                                                    z = sk5Var.e;
                                                                    sk5Var.e = false;
                                                                    cm5 cm5Var = eclVar2.c;
                                                                    cm5 cm5Var2 = eclVar.c;
                                                                    Integer numValueOf = Integer.valueOf(zjwVarV2.g);
                                                                    zjwVar = zjwVarV2;
                                                                    iArr2 = iArr;
                                                                    jglVar2 = jglVar;
                                                                    z2 = z;
                                                                    eg4Var3 = eg4Var2;
                                                                    wceVar.h0(cm5Var, cm5Var2, numValueOf, eclVar2.f, new y2e((Object) wceVar, (Object) eclVar, (byte) 3));
                                                                    sk5Var.e = z2;
                                                                    sk5Var.b = eg4Var3;
                                                                    eg4Var3.getClass();
                                                                    if (eg4Var.P()) {
                                                                        rao raoVar5 = eg4Var3.a;
                                                                        raoVar5.w0(g9o.d);
                                                                        u2j.N(raoVar5, 0, eg4Var, 1, rugVar);
                                                                    }
                                                                    wceVar.G = zjwVar2;
                                                                    wceVar.o = iArr2;
                                                                    wceVar.v = jglVar2;
                                                                    zjwVar.c();
                                                                } else {
                                                                    dclVar = dclVarP;
                                                                    wl5Var = wl5Var;
                                                                }
                                                                wceVar.G = zjwVar2;
                                                                wceVar.o = iArr2;
                                                                wceVar.v = jglVar2;
                                                                zjwVar.c();
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                zjwVar.c();
                                                                throw th;
                                                            }
                                                            sk5Var.b = eg4Var3;
                                                            eg4Var3.getClass();
                                                            if (eg4Var.P()) {
                                                                rao raoVar6 = eg4Var3.a;
                                                                raoVar6.w0(g9o.d);
                                                                u2j.N(raoVar6, 0, eg4Var, 1, rugVar);
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            wceVar.G = zjwVar2;
                                                            wceVar.o = iArr2;
                                                            wceVar.v = jglVar2;
                                                            throw th;
                                                        }
                                                        sk5Var.e = z2;
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        sk5Var.b = eg4Var3;
                                                        throw th;
                                                    }
                                                    wceVar.h0(cm5Var, cm5Var2, numValueOf, eclVar2.f, new y2e((Object) wceVar, (Object) eclVar, (byte) 3));
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    sk5Var.e = z2;
                                                    throw th;
                                                }
                                                zjwVar = zjwVarV2;
                                                iArr2 = iArr;
                                                jglVar2 = jglVar;
                                                z2 = z;
                                                eg4Var3 = eg4Var2;
                                            } catch (Throwable th7) {
                                                th = th7;
                                                eg4Var3 = eg4Var2;
                                                zjwVar = zjwVarV2;
                                                iArr2 = iArr;
                                                jglVar2 = jglVar;
                                                z2 = z;
                                            }
                                            cm5 cm5Var3 = eclVar.c;
                                            Integer numValueOf2 = Integer.valueOf(zjwVarV2.g);
                                        } catch (Throwable th8) {
                                            th = th8;
                                            eg4Var3 = eg4Var2;
                                            z2 = z;
                                            zjwVar = zjwVarV2;
                                            iArr2 = iArr;
                                            jglVar2 = jglVar;
                                        }
                                        sk5Var.e = false;
                                        cm5 cm5Var4 = eclVar2.c;
                                    } catch (Throwable th9) {
                                        th = th9;
                                        jglVar2 = jglVar;
                                        eg4Var3 = eg4Var2;
                                        z2 = z;
                                        zjwVar = zjwVarV2;
                                        iArr2 = iArr;
                                    }
                                    sk5Var.b = eg4Var;
                                    z = sk5Var.e;
                                } catch (Throwable th10) {
                                    th = th10;
                                    jglVar2 = jglVar;
                                    eg4Var3 = eg4Var2;
                                    zjwVar = zjwVarV2;
                                    iArr2 = iArr;
                                }
                                wceVar.G = zjwVarV2;
                                int iD4 = bkwVarA3.d(nat.A(rceVarA));
                                zjwVarV2.r(iD4);
                                sk5Var.f = iD4;
                                eg4Var = new eg4();
                                eg4Var2 = sk5Var.b;
                            } catch (Throwable th11) {
                                th = th11;
                                jglVar2 = jglVar;
                                zjwVar = zjwVarV2;
                                iArr2 = iArr;
                            }
                            zjwVar2 = wceVar.G;
                            iArr = wceVar.o;
                            jglVar = wceVar.v;
                            wceVar.o = null;
                            wceVar.v = null;
                        } catch (Throwable th12) {
                            th = th12;
                            zjwVar = zjwVarV2;
                        }
                        c5q.u(zjwVarV, arrayList2, bkwVarA3.d(rceVarA));
                        Unit unit3 = Unit.a;
                        zjwVarV.c();
                        if (arrayList2.isEmpty()) {
                            eg4Var4 = sk5Var.b;
                            eg4Var4.getClass();
                            if (!arrayList2.isEmpty()) {
                                rao raoVar7 = eg4Var4.a;
                                raoVar7.w0(h9o.d);
                                u2j.N(raoVar7, 1, arrayList2, 0, rugVar);
                            }
                            bkwVar = wceVar.c;
                            if (bkwVarA != bkwVar) {
                                int iD5 = bkwVar.d(rceVarA2);
                                wceVar.O0(iD5, wceVar.T0(iD5) + arrayList2.size());
                            }
                        } else {
                            rceVarA = rceVarA;
                        }
                        rao raoVar8 = sk5Var.b.a;
                        raoVar8.w0(i9o.d);
                        int i4 = raoVar8.g - raoVar8.b[raoVar8.c - 1].c;
                        Object[] objArr2 = raoVar8.f;
                        objArr2[i4] = dclVar;
                        objArr2[i4 + 1] = wl5Var;
                        objArr2[i4 + 3] = eclVar;
                        objArr2[i4 + 2] = eclVar2;
                        zjwVarV2 = bkwVarA3.v();
                    } catch (Throwable th13) {
                        zjwVarV.c();
                        throw th13;
                    }
                    rceVar = eclVar2.e;
                    rceVarA = nat.A(rceVar);
                    arrayList2 = new ArrayList();
                    zjwVarV = bkwVarA3.v();
                }
                sk5Var.b.a.w0(eao.d);
                i2++;
                size = size;
                wl5Var = wl5Var;
                i = 0;
            }
            sk5Var.b();
            sk5Var.b.a.w0(o9o.d);
            sk5Var.f = 0;
            sk5Var.b = eg4Var6;
        } catch (Throwable th14) {
            sk5Var.b = eg4Var6;
            throw th14;
        }
    }

    public final void Y(ArrayList arrayList) {
        Trace.beginSection("Compose:insertMovableContent");
        try {
            try {
                X(arrayList);
                l();
                Unit unit = Unit.a;
                Trace.endSection();
            } catch (Throwable th) {
                a();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final void Z(ccl cclVar, q2q q2qVar, Object obj, boolean z) {
        A0(126665345, cclVar);
        c0();
        S0(obj);
        long j = this.T;
        byte b = 1;
        try {
            this.T = 126665345L;
            if (this.S) {
                ekw.D(this.I);
            }
            boolean z2 = (this.S || Intrinsics.f(this.G.f(), q2qVar)) ? false : true;
            if (z2) {
                k0(q2qVar);
            }
            x0(202, 0, wk5.c, q2qVar);
            this.K = null;
            if (!this.S || z) {
                boolean z3 = this.w;
                this.w = z2;
                zvz.G(this, new gh5(true, -59194059, new r07(cclVar, obj)));
                this.w = z3;
            } else {
                this.J = true;
                ekw ekwVar = this.I;
                this.b.m(new ecl(cclVar, obj, this.h, this.H, ekwVar.b(ekwVar.L(ekwVar.v, ekwVar.b)), y9a.b, p(), null));
            }
            w(false);
            this.K = null;
            this.T = j;
            w(false);
        } catch (Throwable th) {
            try {
                si3.Q(new tce(this, b), th);
                throw th;
            } catch (Throwable th2) {
                w(false);
                this.K = null;
                this.T = j;
                w(false);
                throw th2;
            }
        }
    }

    public final void a() {
        l();
        this.i.clear();
        this.n.b = 0;
        this.t.b = 0;
        this.x.b = 0;
        this.v = null;
        o5d o5dVar = this.O;
        o5dVar.c.t0();
        o5dVar.b.t0();
        this.T = 0L;
        this.A = 0;
        this.r = false;
        this.S = false;
        this.y = false;
        this.F = false;
        this.z = -1;
        zjw zjwVar = this.G;
        if (!zjwVar.f) {
            zjwVar.c();
        }
        if (this.I.w) {
            return;
        }
        J();
    }

    public final boolean a0() {
        return this.F;
    }

    public final void b(Object obj, Function2 function2) {
        if (this.S) {
            rao raoVar = this.O.b;
            raoVar.w0(lao.d);
            u2j.M(raoVar, 0, obj);
            function2.getClass();
            p310.e(2, function2);
            u2j.M(raoVar, 1, function2);
            return;
        }
        sk5 sk5Var = this.M;
        sk5Var.b();
        rao raoVar2 = sk5Var.b.a;
        raoVar2.w0(lao.d);
        function2.getClass();
        p310.e(2, function2);
        u2j.N(raoVar2, 0, obj, 1, function2);
    }

    public final Object b0(Object obj, Object obj2) {
        zjw zjwVar = this.G;
        int i = zjwVar.g;
        Object objY = c5q.y(i < zjwVar.h ? zjwVar.p(i, zjwVar.b) : null, obj, obj2);
        return objY == null ? new o8h(obj, obj2) : objY;
    }

    public final a c() {
        wce wceVar;
        z0(206, wk5.e);
        if (this.S) {
            ekw.D(this.I);
        }
        Object objC0 = c0();
        uxs qdtVar = objC0 instanceof uxs ? (uxs) objC0 : null;
        if (qdtVar == null) {
            wceVar = this;
            qdtVar = new qdt(new uce(new a(wceVar, this.T, this.q, this.C, this.h.u)), -1);
            wceVar.S0(qdtVar);
        } else {
            wceVar = this;
        }
        a aVar = ((uce) ((ade) qdtVar).a).b;
        ((nqw) aVar.f).setValue(wceVar.p());
        wceVar.w(false);
        return aVar;
    }

    public final Object c0() {
        boolean z = this.S;
        pk5 pk5Var = qk5.a;
        if (!z) {
            Object objM = this.G.m();
            if (!this.y || (objM instanceof qdt)) {
                return objM;
            }
        } else if (this.r) {
            wk5.a("A call to createNode(), emitNode() or useNode() expected");
            return pk5Var;
        }
        return pk5Var;
    }

    public final boolean d(double d) {
        Object objC0 = c0();
        if ((objC0 instanceof Double) && d == ((Number) objC0).doubleValue()) {
            return false;
        }
        S0(Double.valueOf(d));
        return true;
    }

    public final List d0() {
        wl5 wl5Var = this.b;
        vl5 vl5VarI = wl5Var.i();
        cm5 cm5Var = vl5VarI != null ? (cm5) vl5VarI : null;
        if (cm5Var == null) {
            return y9a.b;
        }
        bkw bkwVar = cm5Var.g;
        zjw zjwVarV = dkw.a(bkwVar).v();
        try {
            Integer numE = oy2.E(zjwVarV, wl5Var, 0, zjwVarV.c);
            zjwVarV.c();
            if (numE == null) {
                return y9a.b;
            }
            zjw zjwVarV2 = dkw.a(bkwVar).v();
            try {
                return CollectionsKt.s0(oy2.Z(zjwVarV2, numE.intValue(), 0), cm5Var.w.d0());
            } finally {
                zjwVarV2.c();
            }
        } catch (Throwable th) {
            zjwVarV.c();
            throw th;
        }
    }

    public final boolean e(float f) {
        Object objC0 = c0();
        if ((objC0 instanceof Float) && f == ((Number) objC0).floatValue()) {
            return false;
        }
        S0(Float.valueOf(f));
        return true;
    }

    public final void e0(ngr ngrVar) {
        if (this.F) {
            wk5.a("Preparing a composition while composing is not supported");
        }
        this.F = true;
        try {
            ngrVar.invoke();
        } finally {
            this.F = false;
        }
    }

    public final boolean f(int i) {
        Object objC0 = c0();
        if ((objC0 instanceof Integer) && i == ((Number) objC0).intValue()) {
            return false;
        }
        S0(Integer.valueOf(i));
        return true;
    }

    public final int f0(int i) {
        int iQ = this.G.q(i) + 1;
        int i2 = 0;
        while (iQ < i) {
            if (!this.G.k(iQ)) {
                i2++;
            }
            iQ += this.G.b[(iQ * 5) + 3];
        }
        return i2;
    }

    public final boolean g(long j) {
        Object objC0 = c0();
        if ((objC0 instanceof Long) && j == ((Number) objC0).longValue()) {
            return false;
        }
        S0(Long.valueOf(j));
        return true;
    }

    public final boolean g0(nhl nhlVar, g8w g8wVar) {
        eg4 eg4Var = this.e;
        if (!eg4Var.a.v0()) {
            wk5.a("Expected applyChanges() to have been called");
        }
        if (nhlVar.e <= 0 && this.s.isEmpty()) {
            return false;
        }
        this.P = g8wVar;
        try {
            u(nhlVar, null);
            return eg4Var.P();
        } finally {
            this.P = null;
        }
    }

    public final boolean h(Object obj) {
        if (Intrinsics.f(c0(), obj)) {
            return false;
        }
        S0(obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005c A[Catch: all -> 0x0027, TRY_LEAVE, TryCatch #1 {all -> 0x0027, blocks: (B:3:0x0005, B:6:0x0015, B:8:0x0023, B:12:0x002c, B:11:0x0029, B:15:0x0033, B:18:0x003b, B:21:0x0043, B:23:0x004b, B:25:0x0051, B:26:0x0055, B:27:0x0056, B:29:0x005c, B:22:0x0047), top: B:36:0x0005, inners: #0 }] */
    public final Object h0(cm5 cm5Var, cm5 cm5Var2, Integer num, List list, Function0 function0) {
        Object objInvoke;
        boolean z = this.F;
        int i = this.k;
        try {
            this.F = true;
            this.k = 0;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                Pair pair = (Pair) list.get(i2);
                f6s f6sVar = (f6s) pair.b;
                Object obj = pair.c;
                if (obj != null) {
                    M0(f6sVar, obj);
                } else {
                    M0(f6sVar, null);
                }
            }
            if (cm5Var == null) {
                objInvoke = function0.invoke();
            } else {
                int iIntValue = num != null ? num.intValue() : -1;
                if (cm5Var2 == null || cm5Var2.equals(cm5Var) || iIntValue < 0) {
                    objInvoke = function0.invoke();
                } else {
                    cm5Var.s = cm5Var2;
                    cm5Var.t = iIntValue;
                    try {
                        objInvoke = function0.invoke();
                        cm5Var.s = null;
                        cm5Var.t = 0;
                    } catch (Throwable th) {
                        cm5Var.s = null;
                        cm5Var.t = 0;
                        throw th;
                    }
                }
                if (objInvoke == null) {
                    objInvoke = function0.invoke();
                }
            }
            this.F = z;
            this.k = i;
            return objInvoke;
        } catch (Throwable th2) {
            this.F = z;
            this.k = i;
            throw th2;
        }
    }

    public final boolean i(boolean z) {
        Object objC0 = c0();
        if ((objC0 instanceof Boolean) && z == ((Boolean) objC0).booleanValue()) {
            return false;
        }
        S0(Boolean.valueOf(z));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003e  */
    /* JADX WARN: Code duplicated, block: B:203:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0120 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0122 A[LOOP:7: B:37:0x00cb->B:56:0x0122, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x012b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0139  */
    /* JADX WARN: Code duplicated, block: B:68:0x0164  */
    /* JADX WARN: Code duplicated, block: B:69:0x0166  */
    /* JADX WARN: Code duplicated, block: B:72:0x016b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:73:0x0177
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void i0() {
        /*
            Method dump skipped, instruction units count: 892
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wce.i0():void");
    }

    public final boolean j(Object obj) {
        if (c0() == obj) {
            return false;
        }
        S0(obj);
        return true;
    }

    public final void j0() {
        p0(this.G.g);
        sk5 sk5Var = this.M;
        sk5Var.d(false);
        sk5Var.e();
        sk5Var.b.a.w0(aao.d);
        int i = sk5Var.f;
        zjw zjwVar = sk5Var.a.G;
        sk5Var.f = zjwVar.b[(zjwVar.g * 5) + 3] + i;
    }

    public final void k() {
        this.v = null;
    }

    public final void k0(q2q q2qVar) {
        jgl jglVar = this.v;
        if (jglVar == null) {
            jglVar = new jgl();
            this.v = jglVar;
        }
        jglVar.i(this.G.g, q2qVar);
    }

    public final void l() {
        this.j = null;
        this.k = 0;
        this.l = 0;
        this.T = 0L;
        this.r = false;
        sk5 sk5Var = this.M;
        sk5Var.c = false;
        sk5Var.d.b = 0;
        sk5Var.f = 0;
        sk5Var.e = true;
        sk5Var.g = 0;
        sk5Var.h.clear();
        sk5Var.i = -1;
        sk5Var.j = -1;
        sk5Var.k = -1;
        sk5Var.l = 0;
        this.E.clear();
        this.o = null;
        this.p = null;
    }

    public final void l0(Function0 function0) {
        rao raoVar = this.M.b.a;
        raoVar.w0(dao.d);
        u2j.M(raoVar, 0, function0);
    }

    public final void m(nhl nhlVar, Function2 function2, g8w g8wVar) {
        if (!this.e.a.v0()) {
            wk5.a("Expected applyChanges() to have been called");
        }
        this.P = g8wVar;
        try {
            u(nhlVar, function2);
        } finally {
            this.P = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001a  */
    public final void m0(int i, int i2, int i3) {
        zjw zjwVar = this.G;
        if (i == i2) {
            i3 = i;
        } else if (i != i3 && i2 != i3) {
            if (zjwVar.q(i) == i2) {
                i3 = i2;
            } else if (zjwVar.q(i2) == i) {
                i3 = i;
            } else if (zjwVar.q(i) == zjwVar.q(i2)) {
                i3 = zjwVar.q(i);
            } else {
                int iQ = i;
                int i4 = 0;
                while (iQ > 0 && iQ != i3) {
                    iQ = zjwVar.q(iQ);
                    i4++;
                }
                int iQ2 = i2;
                int i5 = 0;
                while (iQ2 > 0 && iQ2 != i3) {
                    iQ2 = zjwVar.q(iQ2);
                    i5++;
                }
                int i6 = i4 - i5;
                int iQ3 = i;
                for (int i7 = 0; i7 < i6; i7++) {
                    iQ3 = zjwVar.q(iQ3);
                }
                int i8 = i5 - i4;
                int iQ4 = i2;
                for (int i9 = 0; i9 < i8; i9++) {
                    iQ4 = zjwVar.q(iQ4);
                }
                i3 = iQ3;
                for (int iQ5 = iQ4; i3 != iQ5; iQ5 = zjwVar.q(iQ5)) {
                    i3 = zjwVar.q(i3);
                }
            }
        }
        while (i > 0 && i != i3) {
            if (zjwVar.l(i)) {
                this.M.a();
            }
            i = zjwVar.q(i);
        }
        v(i2, i3);
    }

    public final Object n(bor borVar) {
        return hzg.N(p(), borVar);
    }

    public final void n0(f6s f6sVar) {
        f6sVar.b |= 1;
    }

    public final void o(Function0 function0) {
        if (!this.r) {
            wk5.a("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.r = false;
        if (!this.S) {
            wk5.a("createNode() can only be called when inserting");
        }
        vug vugVar = this.n;
        int i = vugVar.a[vugVar.b - 1];
        ekw ekwVar = this.I;
        rce rceVarB = ekwVar.b(ekwVar.v);
        this.l++;
        o5d o5dVar = this.O;
        rao raoVar = o5dVar.b;
        raoVar.w0(s9o.e);
        u2j.M(raoVar, 0, function0);
        raoVar.d[raoVar.e - raoVar.b[raoVar.c - 1].b] = i;
        u2j.M(raoVar, 1, rceVarB);
        rao raoVar2 = o5dVar.c;
        raoVar2.w0(s9o.f);
        raoVar2.d[raoVar2.e - raoVar2.b[raoVar2.c - 1].b] = i;
        u2j.M(raoVar2, 0, rceVarB);
    }

    public final Object o0() {
        boolean z = this.S;
        pk5 pk5Var = qk5.a;
        if (!z) {
            Object objM = this.G.m();
            if (!this.y || (objM instanceof qdt)) {
                return objM instanceof uxs ? ((ade) ((uxs) objM)).a : objM;
            }
        } else if (this.r) {
            wk5.a("A call to createNode(), emitNode() or useNode() expected");
            return pk5Var;
        }
        return pk5Var;
    }

    public final q2q p() {
        q2q q2qVar = this.K;
        return q2qVar != null ? q2qVar : q(this.G.i);
    }

    public final void p0(int i) {
        boolean zL = this.G.l(i);
        sk5 sk5Var = this.M;
        if (zL) {
            sk5Var.c();
            Object objN = this.G.n(i);
            sk5Var.c();
            sk5Var.h.add(objN);
        }
        s0(this, i, i, zL, 0);
        sk5Var.c();
        if (zL) {
            sk5Var.a();
        }
    }

    public final q2q q(int i) {
        q2q q2qVar;
        boolean z = this.S;
        q8o q8oVar = wk5.c;
        if (z && this.J) {
            int iL = this.I.v;
            while (iL > 0) {
                if (this.I.v(iL) == 202 && Intrinsics.f(this.I.w(iL), q8oVar)) {
                    Object objT = this.I.t(iL);
                    objT.getClass();
                    q2q q2qVar2 = (q2q) objT;
                    this.K = q2qVar2;
                    return q2qVar2;
                }
                ekw ekwVar = this.I;
                iL = ekwVar.L(iL, ekwVar.b);
            }
        }
        if (this.G.c > 0) {
            while (i > 0) {
                if (this.G.i(i) == 202) {
                    zjw zjwVar = this.G;
                    if (Intrinsics.f(zjwVar.p(i, zjwVar.b), q8oVar)) {
                        jgl jglVar = this.v;
                        if (jglVar == null || (q2qVar = (q2q) jglVar.b(i)) == null) {
                            zjw zjwVar2 = this.G;
                            Object objB = zjwVar2.b(i, zjwVar2.b);
                            objB.getClass();
                            q2qVar = (q2q) objB;
                        }
                        this.K = q2qVar;
                        return q2qVar;
                    }
                }
                i = this.G.q(i);
            }
        }
        q2q q2qVar3 = this.u;
        this.K = q2qVar3;
        return q2qVar3;
    }

    public final ak5 r() {
        Collection collection;
        if (!this.b.l()) {
            return null;
        }
        vei veiVarB = kotlin.collections.a.b();
        ekw ekwVar = this.I;
        veiVarB.addAll(oy2.z(ekwVar, null, ekwVar.t, null));
        zjw zjwVar = this.G;
        boolean z = zjwVar.f;
        int[] iArr = zjwVar.b;
        if (z || zjwVar.c == 0) {
            collection = y9a.b;
        } else {
            c1s c1sVar = new c1s(zjwVar);
            int iQ = zjwVar.i;
            Object objValueOf = Integer.valueOf(zjwVar.l - dkw.d(iQ, iArr));
            while (iQ >= 0) {
                c1sVar.e(zjwVar.i(iQ), zjwVar.k(iQ) ? zjwVar.p(iQ, iArr) : qk5.a, zjwVar.a.B(iQ), objValueOf);
                objValueOf = zjwVar.a(iQ);
                iQ = zjwVar.q(iQ);
            }
            collection = c1sVar.a;
        }
        veiVarB.addAll(collection);
        veiVarB.addAll(d0());
        return new ak5(kotlin.collections.a.a(veiVarB), this.C);
    }

    public final void s() {
        this.E.clear();
        this.s.clear();
        this.e.C();
        this.v = null;
    }

    public final void t() {
        Trace.beginSection("Compose:Composer.dispose");
        try {
            this.b.x(this);
            s();
            this.a.g();
            Unit unit = Unit.a;
        } finally {
            Trace.endSection();
        }
    }

    public final boolean t0(int i, boolean z) {
        f6s f6sVarQ;
        if ((i & 1) == 0 && (this.S || this.y)) {
            g8w g8wVar = this.P;
            if (g8wVar != null && (f6sVarQ = Q()) != null && g8wVar.g()) {
                int i2 = f6sVarQ.b;
                if ((i2 & 512) != 0) {
                    return true;
                }
                int i3 = i2 | 1;
                f6sVarQ.b = i3;
                f6sVarQ.b = (this.y ? i2 | 129 : i3 & (-129)) | 256;
                rao raoVar = this.M.b.a;
                raoVar.w0(z9o.d);
                u2j.M(raoVar, 0, f6sVarQ);
                this.b.t(f6sVarQ);
                return false;
            }
        } else if (!z && W()) {
            return false;
        }
        return true;
    }

    public final void u(nhl nhlVar, Function2 function2) {
        ArrayList arrayList = this.s;
        if (this.F) {
            wk5.a("Reentrant composition is not supported");
        }
        this.g.q();
        Trace.beginSection("Compose:recompose");
        try {
            this.B = Long.hashCode(cqw.h().g());
            this.v = null;
            N0(nhlVar);
            byte b = 0;
            this.k = 0;
            this.F = true;
            try {
                L0();
                Object objC0 = c0();
                if (objC0 != function2 && function2 != null) {
                    S0(function2);
                }
                vce vceVar = this.D;
                cil cilVarA = pqw.a();
                try {
                    cilVarA.c(vceVar);
                    q8o q8oVar = wk5.a;
                    if (function2 != null) {
                        z0(200, q8oVar);
                        zvz.G(this, function2);
                        w(false);
                    } else if (!this.w || objC0 == null || objC0.equals(qk5.a)) {
                        u0();
                    } else {
                        z0(200, q8oVar);
                        p310.e(2, objC0);
                        zvz.G(this, (Function2) objC0);
                        w(false);
                    }
                    cilVarA.n(cilVarA.d - 1);
                    H();
                    this.F = false;
                    arrayList.clear();
                    if (!this.I.w) {
                        wk5.a("Check failed");
                    }
                    J();
                    Unit unit = Unit.a;
                    Trace.endSection();
                } catch (Throwable th) {
                    cilVarA.n(cilVarA.d - 1);
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    si3.Q(new tce(this, b), th2);
                    throw th2;
                } catch (Throwable th3) {
                    this.F = false;
                    arrayList.clear();
                    a();
                    if (!this.I.w) {
                        wk5.a("Check failed");
                    }
                    J();
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            Trace.endSection();
            throw th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0093  */
    /* JADX WARN: Code duplicated, block: B:30:0x009f  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ea  */
    public final void u0() {
        long jRotateLeft;
        if (this.s.isEmpty()) {
            this.l = this.G.s() + this.l;
            return;
        }
        zjw zjwVar = this.G;
        int iG = zjwVar.g();
        int[] iArr = zjwVar.b;
        int i = zjwVar.g;
        Object objP = i < zjwVar.h ? zjwVar.p(i, iArr) : null;
        Object objF = zjwVar.f();
        int i2 = this.m;
        pk5 pk5Var = qk5.a;
        if (objP == null) {
            if (objF == null || iG != 207 || objF.equals(pk5Var)) {
                jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) iG), 3) ^ ((long) i2);
            } else {
                this.T = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) objF.hashCode()), 3) ^ ((long) i2);
            }
            E0(null, (iArr[(zjwVar.g * 5) + 1] & Pow2.MAX_POW2) != 0);
            i0();
            zjwVar.e();
            if (objP != null) {
                if (objP instanceof Enum) {
                    this.T = Long.rotateRight(Long.rotateRight(this.T, 3) ^ ((long) ((Enum) objP).ordinal()), 3);
                } else {
                    this.T = Long.rotateRight(Long.rotateRight(this.T, 3) ^ ((long) objP.hashCode()), 3);
                }
            }
            if (objF == null && iG == 207 && !objF.equals(pk5Var)) {
                this.T = Long.rotateRight(Long.rotateRight(this.T ^ ((long) i2), 3) ^ ((long) objF.hashCode()), 3);
                return;
            } else {
                this.T = Long.rotateRight(((long) iG) ^ Long.rotateRight(this.T ^ ((long) i2), 3), 3);
            }
        }
        jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) (objP instanceof Enum ? ((Enum) objP).ordinal() : objP.hashCode())), 3);
        this.T = jRotateLeft;
        E0(null, (iArr[(zjwVar.g * 5) + 1] & Pow2.MAX_POW2) != 0);
        i0();
        zjwVar.e();
        if (objP != null) {
            if (objF == null) {
            }
            this.T = Long.rotateRight(((long) iG) ^ Long.rotateRight(this.T ^ ((long) i2), 3), 3);
        } else if (objP instanceof Enum) {
            this.T = Long.rotateRight(Long.rotateRight(this.T, 3) ^ ((long) ((Enum) objP).ordinal()), 3);
        } else {
            this.T = Long.rotateRight(Long.rotateRight(this.T, 3) ^ ((long) objP.hashCode()), 3);
        }
    }

    public final void v(int i, int i2) {
        if (i <= 0 || i == i2) {
            return;
        }
        v(this.G.q(i), i2);
        if (this.G.l(i)) {
            Object objN = this.G.n(i);
            sk5 sk5Var = this.M;
            sk5Var.c();
            sk5Var.h.add(objN);
        }
    }

    public final void v0() {
        zjw zjwVar = this.G;
        int i = zjwVar.i;
        this.l = i >= 0 ? zjwVar.b[(i * 5) + 1] & 67108863 : 0;
        zjwVar.t();
    }

    /* JADX WARN: Code duplicated, block: B:150:0x039c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void w(boolean z) {
        long jRotateRight;
        vug vugVar;
        int i;
        ArrayList arrayList;
        int i2;
        ?? r5;
        int i3;
        vug vugVar2;
        int i4;
        ohl ohlVar;
        int i5;
        int i6;
        ArrayList arrayList2;
        ArrayList arrayList3;
        HashSet hashSet;
        int i7;
        int i8;
        Object[] objArr;
        long[] jArr;
        int i9;
        Object[] objArr2;
        long[] jArr2;
        int i10;
        Object[] objArr3;
        long[] jArr3;
        int i11;
        Object[] objArr4;
        long[] jArr4;
        long jRotateRight2;
        vug vugVar3 = this.n;
        int i12 = vugVar3.a[vugVar3.b - 2] - 1;
        boolean z2 = this.S;
        pk5 pk5Var = qk5.a;
        if (z2) {
            ekw ekwVar = this.I;
            int i13 = ekwVar.v;
            int iV = ekwVar.v(i13);
            Object objW = this.I.w(i13);
            Object objT = this.I.t(i13);
            if (objW != null) {
                jRotateRight2 = Long.rotateRight(this.T, 3) ^ ((long) (objW instanceof Enum ? ((Enum) objW).ordinal() : objW.hashCode()));
            } else if (objT == null || iV != 207 || objT.equals(pk5Var)) {
                jRotateRight2 = Long.rotateRight(this.T ^ ((long) i12), 3) ^ ((long) iV);
            } else {
                this.T = Long.rotateRight(Long.rotateRight(this.T ^ ((long) i12), 3) ^ ((long) objT.hashCode()), 3);
            }
            this.T = Long.rotateRight(jRotateRight2, 3);
        } else {
            zjw zjwVar = this.G;
            int i14 = zjwVar.i;
            int i15 = zjwVar.i(i14);
            zjw zjwVar2 = this.G;
            Object objP = zjwVar2.p(i14, zjwVar2.b);
            zjw zjwVar3 = this.G;
            Object objB = zjwVar3.b(i14, zjwVar3.b);
            if (objP != null) {
                jRotateRight = Long.rotateRight(this.T, 3) ^ ((long) (objP instanceof Enum ? ((Enum) objP).ordinal() : objP.hashCode()));
            } else if (objB == null || i15 != 207 || objB.equals(pk5Var)) {
                jRotateRight = Long.rotateRight(this.T ^ ((long) i12), 3) ^ ((long) i15);
            } else {
                this.T = Long.rotateRight(Long.rotateRight(this.T ^ ((long) i12), 3) ^ ((long) objB.hashCode()), 3);
            }
            this.T = Long.rotateRight(jRotateRight, 3);
        }
        int i16 = this.l;
        zce zceVar = this.j;
        ArrayList arrayList4 = this.s;
        sk5 sk5Var = this.M;
        if (zceVar != null) {
            jgl jglVar = zceVar.e;
            int i17 = zceVar.b;
            ArrayList arrayList5 = zceVar.a;
            if (arrayList5.size() > 0) {
                ArrayList arrayList6 = zceVar.d;
                HashSet hashSet2 = new HashSet(arrayList6.size());
                int size = arrayList6.size();
                for (int i18 = 0; i18 < size; i18++) {
                    hashSet2.add(arrayList6.get(i18));
                }
                i2 = -1;
                ohl ohlVar2 = kuu.a;
                ohl ohlVar3 = new ohl();
                int size2 = arrayList6.size();
                int size3 = arrayList5.size();
                i = 1;
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                while (i19 < size3) {
                    mhh mhhVar = (mhh) arrayList5.get(i19);
                    if (hashSet2.contains(mhhVar)) {
                        vugVar2 = vugVar3;
                        i4 = i19;
                        if (!ohlVar3.c(mhhVar)) {
                            int i22 = i20;
                            if (i22 < size2) {
                                mhh mhhVar2 = (mhh) arrayList6.get(i22);
                                if (mhhVar2 != mhhVar) {
                                    z7f z7fVar = (z7f) jglVar.b(mhhVar2.c);
                                    int i23 = z7fVar != null ? z7fVar.b : -1;
                                    ohlVar3.a(mhhVar2);
                                    i7 = i21;
                                    if (i23 != i7) {
                                        z7f z7fVar2 = (z7f) jglVar.b(mhhVar2.c);
                                        int i24 = z7fVar2 != null ? z7fVar2.c : mhhVar2.d;
                                        ohlVar = ohlVar3;
                                        int i25 = i23 + i17;
                                        i5 = size2;
                                        int i26 = i7 + i17;
                                        if (i24 > 0) {
                                            i6 = i17;
                                            int i27 = sk5Var.l;
                                            if (i27 > 0) {
                                                arrayList2 = arrayList5;
                                                if (sk5Var.j == i25 - i27 && sk5Var.k == i26 - i27) {
                                                    sk5Var.l = i27 + i24;
                                                }
                                            } else {
                                                arrayList2 = arrayList5;
                                            }
                                            sk5Var.c();
                                            sk5Var.j = i25;
                                            sk5Var.k = i26;
                                            sk5Var.l = i24;
                                        } else {
                                            i6 = i17;
                                            arrayList2 = arrayList5;
                                            sk5Var.getClass();
                                        }
                                        if (i23 <= i7) {
                                            int i28 = i24;
                                            arrayList4 = arrayList4;
                                            arrayList3 = arrayList6;
                                            hashSet = hashSet2;
                                            if (i7 > i23) {
                                                Object[] objArr5 = jglVar.c;
                                                long[] jArr5 = jglVar.a;
                                                int length = jArr5.length - 2;
                                                if (length >= 0) {
                                                    int i29 = 0;
                                                    while (true) {
                                                        long j = jArr5[i29];
                                                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i30 = 8 - ((~(i29 - length)) >>> 31);
                                                            int i31 = 0;
                                                            while (i31 < i30) {
                                                                if ((j & 255) < 128) {
                                                                    objArr2 = objArr5;
                                                                    z7f z7fVar3 = (z7f) objArr5[(i29 << 3) + i31];
                                                                    jArr2 = jArr5;
                                                                    int i32 = z7fVar3.b;
                                                                    i10 = i23;
                                                                    if (i23 <= i32 && i32 < i10 + i28) {
                                                                        z7fVar3.b = (i32 - i10) + i7;
                                                                    } else if (i10 + 1 <= i32 && i32 < i7) {
                                                                        z7fVar3.b = i32 - i28;
                                                                    }
                                                                } else {
                                                                    objArr2 = objArr5;
                                                                    jArr2 = jArr5;
                                                                    i10 = i23;
                                                                }
                                                                j >>= 8;
                                                                i31++;
                                                                jArr5 = jArr2;
                                                                objArr5 = objArr2;
                                                                i23 = i10;
                                                            }
                                                            objArr = objArr5;
                                                            jArr = jArr5;
                                                            i9 = i23;
                                                            if (i30 != 8) {
                                                                break;
                                                            }
                                                        } else {
                                                            objArr = objArr5;
                                                            jArr = jArr5;
                                                            i9 = i23;
                                                        }
                                                        if (i29 == length) {
                                                            break;
                                                        }
                                                        i29++;
                                                        jArr5 = jArr;
                                                        objArr5 = objArr;
                                                        i23 = i9;
                                                    }
                                                }
                                            }
                                        } else {
                                            Object[] objArr6 = jglVar.c;
                                            long[] jArr6 = jglVar.a;
                                            int length2 = jArr6.length - 2;
                                            if (length2 >= 0) {
                                                arrayList3 = arrayList6;
                                                hashSet = hashSet2;
                                                int i33 = 0;
                                                while (true) {
                                                    long j2 = jArr6[i33];
                                                    int i34 = i24;
                                                    arrayList4 = arrayList4;
                                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i35 = 8 - ((~(i33 - length2)) >>> 31);
                                                        int i36 = 0;
                                                        while (i36 < i35) {
                                                            if ((j2 & 255) < 128) {
                                                                i11 = i36;
                                                                z7f z7fVar4 = (z7f) objArr6[(i33 << 3) + i36];
                                                                objArr4 = objArr6;
                                                                int i37 = z7fVar4.b;
                                                                jArr4 = jArr6;
                                                                if (i23 <= i37 && i37 < i23 + i34) {
                                                                    z7fVar4.b = (i37 - i23) + i7;
                                                                } else if (i7 <= i37 && i37 < i23) {
                                                                    z7fVar4.b = i37 + i34;
                                                                }
                                                            } else {
                                                                i11 = i36;
                                                                objArr4 = objArr6;
                                                                jArr4 = jArr6;
                                                            }
                                                            j2 >>= 8;
                                                            i36 = i11 + 1;
                                                            objArr6 = objArr4;
                                                            jArr6 = jArr4;
                                                        }
                                                        objArr3 = objArr6;
                                                        jArr3 = jArr6;
                                                        if (i35 != 8) {
                                                            break;
                                                        }
                                                    } else {
                                                        objArr3 = objArr6;
                                                        jArr3 = jArr6;
                                                    }
                                                    if (i33 == length2) {
                                                        break;
                                                    }
                                                    i33++;
                                                    arrayList4 = arrayList4;
                                                    i24 = i34;
                                                    objArr6 = objArr3;
                                                    jArr6 = jArr3;
                                                }
                                            }
                                        }
                                        i8 = i4;
                                    } else {
                                        ohlVar = ohlVar3;
                                        i5 = size2;
                                        i6 = i17;
                                        arrayList2 = arrayList5;
                                    }
                                    arrayList3 = arrayList6;
                                    hashSet = hashSet2;
                                    i8 = i4;
                                } else {
                                    arrayList4 = arrayList4;
                                    ohlVar = ohlVar3;
                                    i5 = size2;
                                    i6 = i17;
                                    arrayList2 = arrayList5;
                                    arrayList3 = arrayList6;
                                    hashSet = hashSet2;
                                    i7 = i21;
                                    i8 = i4 + 1;
                                }
                                i20 = i22 + 1;
                                z7f z7fVar5 = (z7f) jglVar.b(mhhVar2.c);
                                int i38 = i7 + (z7fVar5 != null ? z7fVar5.c : mhhVar2.d);
                                i19 = i8;
                                zceVar = zceVar;
                                ohlVar3 = ohlVar;
                                size2 = i5;
                                i17 = i6;
                                arrayList5 = arrayList2;
                                arrayList6 = arrayList3;
                                hashSet2 = hashSet;
                                arrayList4 = arrayList4;
                                i21 = i38;
                                vugVar3 = vugVar2;
                            } else {
                                i20 = i22;
                                vugVar3 = vugVar2;
                                i19 = i4;
                            }
                        }
                    } else {
                        vugVar2 = vugVar3;
                        z7f z7fVar6 = (z7f) jglVar.b(mhhVar.c);
                        int i39 = z7fVar6 != null ? z7fVar6.b : -1;
                        int i40 = mhhVar.c;
                        i4 = i19;
                        sk5Var.f(i39 + i17, mhhVar.d);
                        zceVar.a(i40, 0);
                        sk5Var.f = (i40 - sk5Var.a.G.g) + sk5Var.f;
                        this.G.r(i40);
                        j0();
                        this.G.s();
                        c5q.J(i40, this.G.b[(i40 * 5) + 3] + i40, arrayList4);
                    }
                    i19 = i4 + 1;
                    vugVar3 = vugVar2;
                }
                vugVar = vugVar3;
                arrayList = arrayList4;
                sk5Var.c();
                if (arrayList5.size() > 0) {
                    zjw zjwVar4 = this.G;
                    sk5Var.f = (zjwVar4.h - sk5Var.a.G.g) + sk5Var.f;
                    zjwVar4.t();
                }
            } else {
                vugVar = vugVar3;
                i = 1;
                arrayList = arrayList4;
                i2 = -1;
            }
        } else {
            vugVar = vugVar3;
            i = 1;
            arrayList = arrayList4;
            i2 = -1;
        }
        boolean z3 = this.S;
        if (!z3) {
            zjw zjwVar5 = this.G;
            int i41 = zjwVar5.m - zjwVar5.l;
            if (i41 > 0) {
                if (i41 > 0) {
                    sk5Var.d(false);
                    sk5Var.e();
                    rao raoVar = sk5Var.b.a;
                    raoVar.w0(jao.d);
                    raoVar.d[raoVar.e - raoVar.b[raoVar.c - 1].b] = i41;
                } else {
                    sk5Var.getClass();
                }
            }
        }
        int i42 = this.k;
        while (true) {
            zjw zjwVar6 = this.G;
            if (zjwVar6.k > 0 || (i3 = zjwVar6.g) == zjwVar6.h) {
                break;
            }
            j0();
            sk5Var.f(i42, this.G.s());
            c5q.J(i3, this.G.g, arrayList);
        }
        if (z3) {
            if (z) {
                o5d o5dVar = this.O;
                rao raoVar2 = o5dVar.c;
                if (raoVar2.c == 0) {
                    wk5.a("Cannot end node insertion, there are no pending operations that can be realized.");
                }
                rao raoVar3 = o5dVar.b;
                oao[] oaoVarArr = raoVar2.b;
                int i43 = raoVar2.c - 1;
                raoVar2.c = i43;
                oao oaoVar = oaoVarArr[i43];
                oaoVarArr[i43] = null;
                raoVar3.w0(oaoVar);
                Object[] objArr7 = raoVar2.f;
                Object[] objArr8 = raoVar3.f;
                int i44 = raoVar3.g;
                int i45 = oaoVar.c;
                int i46 = raoVar2.g;
                int i47 = i46 - i45;
                System.arraycopy(objArr7, i47, objArr8, i44 - i45, i46 - i47);
                Object[] objArr9 = raoVar2.f;
                int i48 = raoVar2.g;
                Arrays.fill(objArr9, i48 - i45, i48, (Object) null);
                int[] iArr = raoVar2.d;
                int[] iArr2 = raoVar3.d;
                int i49 = raoVar3.e;
                int i50 = oaoVar.b;
                int i51 = raoVar2.e;
                t52.f(iArr, i49 - i50, i51 - i50, iArr2, i51);
                raoVar2.g -= i45;
                raoVar2.e -= i50;
                i16 = i;
            }
            zjw zjwVar7 = this.G;
            if (zjwVar7.k <= 0) {
                fyq.a("Unbalanced begin/end empty");
            }
            zjwVar7.k--;
            ekw ekwVar2 = this.I;
            int i52 = ekwVar2.v;
            ekwVar2.i();
            if (this.G.k <= 0) {
                int i53 = (-2) - i52;
                this.I.j();
                this.I.e(i);
                rce rceVar = this.N;
                boolean zV0 = this.O.b.v0();
                bkw bkwVar = this.H;
                if (zV0) {
                    sk5Var.b();
                    r5 = 0;
                    sk5Var.d(false);
                    sk5Var.e();
                    sk5Var.c();
                    rao raoVar4 = sk5Var.b.a;
                    raoVar4.w0(t9o.d);
                    u2j.N(raoVar4, 0, rceVar, 1, bkwVar);
                } else {
                    o5d o5dVar2 = this.O;
                    sk5Var.b();
                    sk5Var.d(false);
                    sk5Var.e();
                    sk5Var.c();
                    rao raoVar5 = sk5Var.b.a;
                    raoVar5.w0(u9o.d);
                    u2j.O(raoVar5, rceVar, bkwVar, o5dVar2);
                    this.O = new o5d();
                    r5 = 0;
                }
                this.S = r5;
                if (!this.c.isEmpty()) {
                    O0(i53, r5);
                    P0(i53, i16);
                }
            }
        } else {
            if (z) {
                sk5Var.a();
            }
            int i54 = sk5Var.a.G.i;
            vug vugVar4 = sk5Var.d;
            int i55 = i2;
            if (vugVar4.a(i55) > i54) {
                wk5.a("Missed recording an endGroup");
            }
            if (vugVar4.a(i55) == i54) {
                sk5Var.d(false);
                vugVar4.b();
                sk5Var.b.a.w0(n9o.d);
            }
            int i56 = this.G.i;
            if (i16 != T0(i56)) {
                P0(i56, i16);
            }
            if (z) {
                i16 = 1;
            }
            this.G.e();
            sk5Var.c();
        }
        ArrayList arrayList7 = this.i;
        zce zceVar2 = (zce) arrayList7.remove(arrayList7.size() - 1);
        if (zceVar2 != null && !z3) {
            zceVar2.c++;
        }
        this.j = zceVar2;
        this.k = vugVar.b() + i16;
        this.m = vugVar.b();
        this.l = vugVar.b() + i16;
    }

    public final void w0() {
        if (this.l != 0) {
            wk5.a("No nodes can be emitted before calling skipAndEndGroup");
        }
        if (this.S) {
            return;
        }
        f6s f6sVarQ = Q();
        if (f6sVarQ != null) {
            int i = f6sVarQ.b;
            if ((i & 128) == 0) {
                f6sVarQ.b = i | 16;
            }
        }
        if (this.s.isEmpty()) {
            v0();
        } else {
            i0();
        }
    }

    public final void x() {
        w(false);
        f6s f6sVarQ = Q();
        if (f6sVarQ != null) {
            int i = f6sVarQ.b;
            if ((i & 1) != 0) {
                f6sVarQ.b = i | 2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:162:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:165:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:168:0x0315  */
    /* JADX WARN: Code duplicated, block: B:169:0x031a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:170:0x031c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:172:0x0320  */
    /* JADX WARN: Code duplicated, block: B:174:0x0327 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:176:0x032a  */
    /* JADX WARN: Code duplicated, block: B:180:0x0357  */
    /* JADX WARN: Code duplicated, block: B:181:0x0359  */
    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:25:0x007a  */
    /* JADX WARN: Code duplicated, block: B:26:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0082  */
    /* JADX WARN: Code duplicated, block: B:31:0x008f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0097  */
    /* JADX WARN: Code duplicated, block: B:36:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:66:0x010b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0111  */
    /* JADX WARN: Code duplicated, block: B:71:0x0125  */
    /* JADX WARN: Code duplicated, block: B:72:0x0129  */
    /* JADX WARN: Code duplicated, block: B:77:0x014d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0155  */
    /* JADX WARN: Code duplicated, block: B:80:0x015f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0173  */
    /* JADX WARN: Code duplicated, block: B:84:0x0175  */
    /* JADX WARN: Code duplicated, block: B:86:0x0179  */
    /* JADX WARN: Code duplicated, block: B:88:0x0186  */
    /* JADX WARN: Code duplicated, block: B:91:0x018e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0197  */
    public final void x0(int i, int i2, Object obj, Object obj2) {
        long jRotateLeft;
        boolean z;
        boolean z2;
        boolean z3;
        zce zceVar;
        zce zceVar2;
        ArrayList arrayList;
        jgl jglVar;
        int i3;
        Object objValueOf;
        nhl nhlVar;
        Object objG;
        ygl yglVar;
        ekw ekwVar;
        int i4;
        int i5;
        Object[] objArr;
        Object[] objArr2;
        int i6;
        int i7;
        zjw zjwVar;
        int[] iArr;
        ArrayList arrayList2;
        int i8;
        int i9;
        int i10;
        zjw zjwVar2;
        int i11;
        Object objP;
        ekw ekwVar2;
        int i12;
        zce zceVar3;
        Object obj3 = obj;
        if (this.r) {
            wk5.a("A call to createNode(), emitNode() or useNode() expected");
        }
        int i13 = this.m;
        Object obj4 = qk5.a;
        if (obj3 == null) {
            if (obj2 == null || i != 207 || obj2.equals(obj4)) {
                jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) i), 3) ^ ((long) i13);
            } else {
                this.T = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) obj2.hashCode()), 3) ^ ((long) i13);
            }
            if (obj3 == null) {
                this.m++;
            }
            if (i2 != 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.S) {
                this.G.k++;
                ekwVar2 = this.I;
                i12 = ekwVar2.t;
                if (z) {
                    ekwVar2.Z(i, obj4, true, obj4);
                } else if (obj2 != null) {
                    if (obj3 == null) {
                        obj3 = obj4;
                    }
                    ekwVar2.Z(i, obj3, false, obj2);
                } else {
                    if (obj3 == null) {
                        obj3 = obj4;
                    }
                    ekwVar2.Y(i, obj3);
                }
                zceVar3 = this.j;
                if (zceVar3 != null) {
                    int i14 = (-2) - i12;
                    mhh mhhVar = new mhh(-1, i, i14, -1);
                    zceVar3.e.i(i14, new z7f(-1, this.k - zceVar3.b, 0));
                    zceVar3.d.add(mhhVar);
                }
                I(z, null);
                return;
            }
            if (i2 != 1 && this.y) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.j == null) {
                int iG = this.G.g();
                if (!z2 && iG == i) {
                    zjwVar2 = this.G;
                    i11 = zjwVar2.g;
                    if (i11 < zjwVar2.h) {
                        objP = zjwVar2.p(i11, zjwVar2.b);
                    } else {
                        objP = null;
                    }
                    if (Intrinsics.f(obj3, objP)) {
                        E0(obj2, z);
                        z3 = z2;
                    }
                }
                zjwVar = this.G;
                iArr = zjwVar.b;
                arrayList2 = new ArrayList();
                if (zjwVar.k <= 0) {
                    i8 = zjwVar.g;
                    while (i8 < zjwVar.h) {
                        int i15 = i8 * 5;
                        int i16 = iArr[i15];
                        Object objP2 = zjwVar.p(i8, iArr);
                        i9 = iArr[i15 + 1];
                        if ((i9 & Pow2.MAX_POW2) != 0) {
                            i10 = 1;
                        } else {
                            i10 = i9 & 67108863;
                        }
                        arrayList2.add(new mhh(objP2, i16, i8, i10));
                        i8 += iArr[i15 + 3];
                        z2 = z2;
                    }
                }
                z3 = z2;
                this.j = new zce(this.k, arrayList2);
            } else {
                z3 = z2;
            }
            zceVar = this.j;
            if (zceVar != null) {
                arrayList = zceVar.d;
                jglVar = zceVar.e;
                i3 = zceVar.b;
                if (obj3 != null) {
                    objValueOf = new o8h(Integer.valueOf(i), obj3);
                } else {
                    objValueOf = Integer.valueOf(i);
                }
                nhlVar = ((rfl) zceVar.f.getValue()).a;
                objG = nhlVar.g(objValueOf);
                if (objG == null) {
                    objG = null;
                } else if (objG instanceof ygl) {
                    yglVar = (ygl) objG;
                    Object objM = yglVar.m(0);
                    if (yglVar.j()) {
                        nhlVar.j(objValueOf);
                    }
                    if (yglVar.b == 1) {
                        nhlVar.l(objValueOf, yglVar.f());
                    }
                    objG = objM;
                } else {
                    nhlVar.j(objValueOf);
                }
                mhh mhhVar2 = (mhh) objG;
                if (!z3 || mhhVar2 == null) {
                    this.G.k++;
                    this.S = true;
                    this.K = null;
                    if (this.I.w) {
                        ekw ekwVarX = this.H.x();
                        this.I = ekwVarX;
                        ekwVarX.T();
                        this.J = false;
                        this.K = null;
                    }
                    this.I.d();
                    ekwVar = this.I;
                    int i17 = ekwVar.t;
                    if (z) {
                        ekwVar.Z(i, obj4, true, obj4);
                    } else if (obj2 != null) {
                        if (obj != null) {
                            obj4 = obj;
                        }
                        ekwVar.Z(i, obj4, false, obj2);
                    } else {
                        if (obj != null) {
                            obj4 = obj;
                        }
                        ekwVar.Y(i, obj4);
                    }
                    this.N = this.I.b(i17);
                    int i18 = (-2) - i17;
                    mhh mhhVar3 = new mhh(-1, i, i18, -1);
                    jglVar.i(i18, new z7f(-1, this.k - i3, 0));
                    arrayList.add(mhhVar3);
                    ArrayList arrayList3 = new ArrayList();
                    if (z) {
                        i4 = 0;
                    } else {
                        i4 = this.k;
                    }
                    zceVar2 = new zce(i4, arrayList3);
                } else {
                    int i19 = mhhVar2.c;
                    arrayList.add(mhhVar2);
                    z7f z7fVar = (z7f) jglVar.b(i19);
                    this.k = (z7fVar != null ? z7fVar.b : -1) + i3;
                    z7f z7fVar2 = (z7f) jglVar.b(i19);
                    int i20 = z7fVar2 != null ? z7fVar2.a : -1;
                    int i21 = zceVar.c;
                    int i22 = i20 - i21;
                    int i23 = 8;
                    if (i20 <= i21) {
                        i5 = i22;
                        if (i21 > i20) {
                            Object[] objArr3 = jglVar.c;
                            long[] jArr = jglVar.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i24 = 0;
                                while (true) {
                                    long j = jArr[i24];
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i25 = 8 - ((~(i24 - length)) >>> 31);
                                        int i26 = 0;
                                        while (i26 < i25) {
                                            if ((j & 255) >= 128) {
                                                objArr2 = objArr3;
                                            } else {
                                                z7f z7fVar3 = (z7f) objArr3[(i24 << 3) + i26];
                                                int i27 = z7fVar3.a;
                                                if (i27 == i20) {
                                                    z7fVar3.a = i21;
                                                    objArr2 = objArr3;
                                                } else {
                                                    objArr2 = objArr3;
                                                    if (i20 + 1 <= i27 && i27 < i21) {
                                                        z7fVar3.a = i27 - 1;
                                                    }
                                                }
                                            }
                                            j >>= 8;
                                            i26++;
                                            objArr3 = objArr2;
                                        }
                                        objArr = objArr3;
                                        if (i25 != 8) {
                                            break;
                                        }
                                    } else {
                                        objArr = objArr3;
                                    }
                                    if (i24 == length) {
                                        break;
                                    }
                                    i24++;
                                    objArr3 = objArr;
                                }
                            }
                        }
                    } else {
                        Object[] objArr4 = jglVar.c;
                        long[] jArr2 = jglVar.a;
                        int length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            int i28 = 0;
                            while (true) {
                                long j2 = jArr2[i28];
                                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i29 = 8 - ((~(i28 - length2)) >>> 31);
                                    int i30 = 0;
                                    while (i30 < i29) {
                                        if ((j2 & 255) < 128) {
                                            i7 = i23;
                                            z7f z7fVar4 = (z7f) objArr4[(i28 << 3) + i30];
                                            i6 = i22;
                                            int i31 = z7fVar4.a;
                                            if (i31 == i20) {
                                                z7fVar4.a = i21;
                                            } else if (i21 <= i31 && i31 < i20) {
                                                z7fVar4.a = i31 + 1;
                                            }
                                        } else {
                                            i6 = i22;
                                            i7 = i23;
                                        }
                                        j2 >>= i7;
                                        i30++;
                                        i22 = i6;
                                        i23 = i7;
                                    }
                                    i5 = i22;
                                    if (i29 != i23) {
                                        break;
                                    }
                                } else {
                                    i5 = i22;
                                }
                                if (i28 == length2) {
                                    break;
                                }
                                i28++;
                                i22 = i5;
                                i23 = 8;
                            }
                        } else {
                            i5 = i22;
                        }
                    }
                    sk5 sk5Var = this.M;
                    sk5Var.f = (i19 - sk5Var.a.G.g) + sk5Var.f;
                    this.G.r(i19);
                    if (i5 > 0) {
                        sk5Var.d(false);
                        sk5Var.e();
                        rao raoVar = sk5Var.b.a;
                        raoVar.w0(v9o.d);
                        raoVar.d[raoVar.e - raoVar.b[raoVar.c - 1].b] = i5;
                    }
                    E0(obj2, z);
                    zceVar2 = null;
                }
            } else {
                zceVar2 = null;
            }
            I(z, zceVar2);
        }
        jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) (obj3 instanceof Enum ? ((Enum) obj3).ordinal() : obj3.hashCode())), 3);
        this.T = jRotateLeft;
        if (obj3 == null) {
            this.m++;
        }
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.S) {
            this.G.k++;
            ekwVar2 = this.I;
            i12 = ekwVar2.t;
            if (z) {
                ekwVar2.Z(i, obj4, true, obj4);
            } else if (obj2 != null) {
                if (obj3 == null) {
                    obj3 = obj4;
                }
                ekwVar2.Z(i, obj3, false, obj2);
            } else {
                if (obj3 == null) {
                    obj3 = obj4;
                }
                ekwVar2.Y(i, obj3);
            }
            zceVar3 = this.j;
            if (zceVar3 != null) {
                int i110 = (-2) - i12;
                mhh mhhVar4 = new mhh(-1, i, i110, -1);
                zceVar3.e.i(i110, new z7f(-1, this.k - zceVar3.b, 0));
                zceVar3.d.add(mhhVar4);
            }
            I(z, null);
            return;
        }
        if (i2 != 1) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (this.j == null) {
            int iG2 = this.G.g();
            if (!z2) {
                zjwVar2 = this.G;
                i11 = zjwVar2.g;
                if (i11 < zjwVar2.h) {
                    objP = zjwVar2.p(i11, zjwVar2.b);
                } else {
                    objP = null;
                }
                if (Intrinsics.f(obj3, objP)) {
                    E0(obj2, z);
                    z3 = z2;
                }
            }
            zjwVar = this.G;
            iArr = zjwVar.b;
            arrayList2 = new ArrayList();
            if (zjwVar.k <= 0) {
                i8 = zjwVar.g;
                while (i8 < zjwVar.h) {
                    int i111 = i8 * 5;
                    int i112 = iArr[i111];
                    Object objP3 = zjwVar.p(i8, iArr);
                    i9 = iArr[i111 + 1];
                    if ((i9 & Pow2.MAX_POW2) != 0) {
                        i10 = 1;
                    } else {
                        i10 = i9 & 67108863;
                    }
                    arrayList2.add(new mhh(objP3, i112, i8, i10));
                    i8 += iArr[i111 + 3];
                    z2 = z2;
                }
            }
            z3 = z2;
            this.j = new zce(this.k, arrayList2);
        } else {
            z3 = z2;
        }
        zceVar = this.j;
        if (zceVar != null) {
            arrayList = zceVar.d;
            jglVar = zceVar.e;
            i3 = zceVar.b;
            if (obj3 != null) {
                objValueOf = new o8h(Integer.valueOf(i), obj3);
            } else {
                objValueOf = Integer.valueOf(i);
            }
            nhlVar = ((rfl) zceVar.f.getValue()).a;
            objG = nhlVar.g(objValueOf);
            if (objG == null) {
                objG = null;
            } else if (objG instanceof ygl) {
                yglVar = (ygl) objG;
                Object objM2 = yglVar.m(0);
                if (yglVar.j()) {
                    nhlVar.j(objValueOf);
                }
                if (yglVar.b == 1) {
                    nhlVar.l(objValueOf, yglVar.f());
                }
                objG = objM2;
            } else {
                nhlVar.j(objValueOf);
            }
            mhh mhhVar5 = (mhh) objG;
            if (z3) {
            }
            this.G.k++;
            this.S = true;
            this.K = null;
            if (this.I.w) {
                ekw ekwVarX2 = this.H.x();
                this.I = ekwVarX2;
                ekwVarX2.T();
                this.J = false;
                this.K = null;
            }
            this.I.d();
            ekwVar = this.I;
            int i113 = ekwVar.t;
            if (z) {
                ekwVar.Z(i, obj4, true, obj4);
            } else if (obj2 != null) {
                if (obj != null) {
                    obj4 = obj;
                }
                ekwVar.Z(i, obj4, false, obj2);
            } else {
                if (obj != null) {
                    obj4 = obj;
                }
                ekwVar.Y(i, obj4);
            }
            this.N = this.I.b(i113);
            int i114 = (-2) - i113;
            mhh mhhVar6 = new mhh(-1, i, i114, -1);
            jglVar.i(i114, new z7f(-1, this.k - i3, 0));
            arrayList.add(mhhVar6);
            ArrayList arrayList4 = new ArrayList();
            if (z) {
                i4 = 0;
            } else {
                i4 = this.k;
            }
            zceVar2 = new zce(i4, arrayList4);
        } else {
            zceVar2 = null;
        }
        I(z, zceVar2);
    }

    public final void y() {
        w(false);
    }

    public final void y0() {
        x0(-127, 0, null, null);
    }

    public final void z() {
        w(true);
    }

    public final void z0(int i, q8o q8oVar) {
        x0(i, 0, q8oVar, null);
    }
}
