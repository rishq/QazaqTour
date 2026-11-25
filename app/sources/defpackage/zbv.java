package defpackage;

import android.content.Context;
import java.time.Month;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zbv implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ zbv(vmd vmdVar, String str, iu00 iu00Var, boolean z) {
        this.b = (byte) 8;
        this.e = vmdVar;
        this.f = str;
        this.d = iu00Var;
        this.c = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        l7l l7lVar = l7l.b;
        boolean z = this.c;
        Object obj3 = this.d;
        Object obj4 = this.f;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                iaj.c((wbv) obj5, this.c, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                qej.E(this.c, (lf7) obj5, (o7l) obj3, (Function1) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 2:
                ((Integer) obj2).getClass();
                f9j.n((ybx) obj5, this.c, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 3:
                ((Integer) obj2).getClass();
                wgj.x((i8y) obj5, (Function1) obj4, (List) obj3, this.c, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 4:
                ((Integer) obj2).getClass();
                ((vlf) obj5).E((cpy) obj4, (tiy) obj3, this.c, (rk5) obj, p45.i0(3073));
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                shz.e((yiz) obj5, this.c, (ahz) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 6:
                final azz azzVar = (azz) obj5;
                final jvz jvzVar = (jvz) obj4;
                final xyz xyzVar = (xyz) obj3;
                fhx fhxVar = (fhx) obj;
                b96 b96Var = (b96) obj2;
                fhxVar.getClass();
                mvz mvzVar = azzVar.b;
                if (!z) {
                    mvzVar = null;
                }
                int iN = fhxVar.N(y29.D);
                long j = b96Var.a;
                int iH = (b96.h(j) - iN) / 2;
                if (iH < 0) {
                    iH = 0;
                }
                int iB = gmk.b(iH * jvzVar.a);
                if (!((iH >= 0) & (iB >= 0))) {
                    img.a("width and height must be >= 0");
                }
                long jH = e96.h(iH, iH, iB, iB);
                if (mvzVar != null) {
                    final byte b2 = 1;
                    jdq jdqVarS = ((znk) CollectionsKt.U(fhxVar.j(yjw.Preview, new gh5(true, -678756370, new Function2() { // from class: zyz
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj6, Object obj7) {
                            byte b3 = b2;
                            pk5 pk5Var2 = qk5.a;
                            final xyz xyzVar2 = xyzVar;
                            final azz azzVar2 = azzVar;
                            Object[] objArr = 0;
                            final byte b4 = 1;
                            rk5 rk5Var = (rk5) obj6;
                            int iIntValue = ((Integer) obj7).intValue();
                            switch (b3) {
                                case 0:
                                    wce wceVar = (wce) rk5Var;
                                    if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                        mvz mvzVar2 = azzVar2.a;
                                        boolean zH = wceVar.h(xyzVar2) | wceVar.h(azzVar2);
                                        Object objO0 = wceVar.o0();
                                        if (zH || objO0 == pk5Var2) {
                                            final Object[] objArr2 = objArr == true ? 1 : 0;
                                            objO0 = new Function0() { // from class: yyz
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    switch (objArr2) {
                                                        case 0:
                                                            xyzVar2.b(azzVar2);
                                                            break;
                                                        default:
                                                            xyzVar2.b(azzVar2);
                                                            break;
                                                    }
                                                    return Unit.a;
                                                }
                                            };
                                            wceVar.R0(objO0);
                                        }
                                        jvz jvzVar2 = jvz.g;
                                        syi.q(mvzVar2, jvzVar, (Function0) objO0, null, wceVar, 64);
                                    } else {
                                        wceVar.w0();
                                    }
                                    break;
                                default:
                                    wce wceVar2 = (wce) rk5Var;
                                    if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                        mvz mvzVar3 = azzVar2.a;
                                        boolean zH2 = wceVar2.h(xyzVar2) | wceVar2.h(azzVar2);
                                        Object objO1 = wceVar2.o0();
                                        if (zH2 || objO1 == pk5Var2) {
                                            objO1 = new Function0() { // from class: yyz
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    switch (b4) {
                                                        case 0:
                                                            xyzVar2.b(azzVar2);
                                                            break;
                                                        default:
                                                            xyzVar2.b(azzVar2);
                                                            break;
                                                    }
                                                    return Unit.a;
                                                }
                                            };
                                            wceVar2.R0(objO1);
                                        }
                                        jvz jvzVar3 = jvz.g;
                                        syi.q(mvzVar3, jvzVar, (Function0) objO1, null, wceVar2, 64);
                                    } else {
                                        wceVar2.w0();
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    })))).S(jH);
                    jdq jdqVarS2 = ((znk) CollectionsKt.U(fhxVar.j(yjw.PhotoTour, new gh5(true, 608385360, new zgy((Object) mvzVar, (Object) jvzVar, (Object) xyzVar, (byte) 14))))).S(jH);
                    return ook.w0(fhxVar, b96.h(j), Math.max(jdqVarS.c, jdqVarS2.c), new wx(jdqVarS, jdqVarS2, iH, iN));
                }
                int iH2 = b96.h(j);
                if (!((iH2 >= 0) & (iB >= 0))) {
                    img.a("width and height must be >= 0");
                }
                final byte b3 = 0;
                jdq jdqVarS3 = ((znk) CollectionsKt.U(fhxVar.j(yjw.Preview, new gh5(true, -414790761, new Function2() { // from class: zyz
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj6, Object obj7) {
                        byte b4 = b3;
                        pk5 pk5Var2 = qk5.a;
                        final xyz xyzVar2 = xyzVar;
                        final azz azzVar2 = azzVar;
                        Object[] objArr = 0;
                        final byte b5 = 1;
                        rk5 rk5Var = (rk5) obj6;
                        int iIntValue = ((Integer) obj7).intValue();
                        switch (b4) {
                            case 0:
                                wce wceVar = (wce) rk5Var;
                                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    mvz mvzVar2 = azzVar2.a;
                                    boolean zH = wceVar.h(xyzVar2) | wceVar.h(azzVar2);
                                    Object objO0 = wceVar.o0();
                                    if (zH || objO0 == pk5Var2) {
                                        final byte objArr2 = objArr == true ? 1 : 0;
                                        objO0 = new Function0() { // from class: yyz
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                switch (objArr2) {
                                                    case 0:
                                                        xyzVar2.b(azzVar2);
                                                        break;
                                                    default:
                                                        xyzVar2.b(azzVar2);
                                                        break;
                                                }
                                                return Unit.a;
                                            }
                                        };
                                        wceVar.R0(objO0);
                                    }
                                    jvz jvzVar2 = jvz.g;
                                    syi.q(mvzVar2, jvzVar, (Function0) objO0, null, wceVar, 64);
                                } else {
                                    wceVar.w0();
                                }
                                break;
                            default:
                                wce wceVar2 = (wce) rk5Var;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    mvz mvzVar3 = azzVar2.a;
                                    boolean zH2 = wceVar2.h(xyzVar2) | wceVar2.h(azzVar2);
                                    Object objO1 = wceVar2.o0();
                                    if (zH2 || objO1 == pk5Var2) {
                                        objO1 = new Function0() { // from class: yyz
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                switch (b5) {
                                                    case 0:
                                                        xyzVar2.b(azzVar2);
                                                        break;
                                                    default:
                                                        xyzVar2.b(azzVar2);
                                                        break;
                                                }
                                                return Unit.a;
                                            }
                                        };
                                        wceVar2.R0(objO1);
                                    }
                                    jvz jvzVar3 = jvz.g;
                                    syi.q(mvzVar3, jvzVar, (Function0) objO1, null, wceVar2, 64);
                                } else {
                                    wceVar2.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                })))).S(e96.h(iH2, iH2, iB, iB));
                return ook.w0(fhxVar, b96.h(j), jdqVarS3.c, new wwz(jdqVarS3, (byte) 1));
            case 7:
                ((Integer) obj2).getClass();
                qri.n((ham) obj5, this.c, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(385));
                return Unit.a;
            case 8:
                vmd vmdVar = (vmd) obj5;
                String str = (String) obj4;
                iu00 iu00Var = (iu00) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    zfx.b.getClass();
                    x05 x05VarA = v05.a(new j42(y29.E, true, new b31((byte) 25)), jy9.o, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    vlf vlfVar = vlf.v;
                    o7l o7lVarH = p45.H(ut3.H0(phw.e(l7lVar, 1.0f), y29.G, 0.0f, 2), vmdVar);
                    if (str == null) {
                        str = "";
                    }
                    boolean zJ = wceVar.j(iu00Var);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == pk5Var) {
                        ylx ylxVar = new ylx(1, iu00Var, iu00.class, "onQueryTextChange", "onQueryTextChange(Ljava/lang/String;)V", 0, (byte) 27);
                        wceVar.R0(ylxVar);
                        objO0 = ylxVar;
                    }
                    dfh dfhVar = (dfh) objO0;
                    fih fihVar = new fih(0, 0, 6, 119);
                    boolean zI = wceVar.i(z) | wceVar.j(iu00Var);
                    Object objO1 = wceVar.o0();
                    if (zI || objO1 == pk5Var) {
                        objO1 = new le2(z, iu00Var, (byte) 14);
                        wceVar.R0(objO1);
                    }
                    vlfVar.L(o7lVarH, null, str, null, fihVar, new dih(null, null, (Function1) objO1, null, 59), 1, null, false, (Function1) dfhVar, null, null, wceVar, 12779520, 0, 6938);
                    boolean zJ2 = wceVar.j(iu00Var);
                    Object objO2 = wceVar.o0();
                    if (zJ2 || objO2 == pk5Var) {
                        ylx ylxVar2 = new ylx(1, iu00Var, iu00.class, "onQueryTextChange", "onQueryTextChange(Ljava/lang/String;)V", 0, (byte) 28);
                        wceVar.R0(ylxVar2);
                        objO2 = ylxVar2;
                    }
                    cv00.b(0, wceVar, null, (Function1) ((dfh) objO2));
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 9:
                ((Integer) obj2).getClass();
                qej.g((Month) obj5, this.c, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 10:
                dv00 dv00Var = (dv00) obj5;
                Function0 function0 = (Function0) obj4;
                Function0 function1 = (Function0) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    zfx.b.getClass();
                    pv00.a(dv00Var, this.c, function0, function1, ut3.J0(ut3.H0(l7lVar, y29.G, 0.0f, 2), 0.0f, 0.0f, 0.0f, y29.H, 7), wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 11:
                ((Integer) obj2).getClass();
                scj.r((iy5) obj5, this.c, (Function0) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            default:
                Context context = (Context) obj5;
                Function1 function2 = (Function1) obj4;
                Function1 function3 = (Function1) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    jy9 jy9Var = jy9.r;
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    apy apyVar = new apy("Open Purchase Sandbox");
                    boolean zI2 = wceVar3.i(z) | wceVar3.j(context) | wceVar3.h(function2);
                    Object objO3 = wceVar3.o0();
                    if (zI2 || objO3 == pk5Var) {
                        objO3 = new rb2(z, context, function2, (byte) 12);
                        wceVar3.R0(objO3);
                    }
                    jy9Var.E(apyVar, null, (Function0) objO3, o7lVarE, null, false, false, null, null, 0, 0, wceVar3, 3120, 4080);
                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                    apy apyVar2 = new apy("Mock REI Membership State");
                    boolean zH = wceVar3.h(function2);
                    Object objO4 = wceVar3.o0();
                    if (zH || objO4 == pk5Var) {
                        objO4 = new hv00(function2, (byte) 28);
                        wceVar3.R0(objO4);
                    }
                    jy9Var.E(apyVar2, null, (Function0) objO4, o7lVarE2, null, false, false, null, null, 0, 0, wceVar3, 3120, 4080);
                    o7l o7lVarE3 = phw.e(l7lVar, 1.0f);
                    apy apyVar3 = new apy("Premium Badge Showcase");
                    boolean zH2 = wceVar3.h(function2);
                    Object objO5 = wceVar3.o0();
                    if (zH2 || objO5 == pk5Var) {
                        objO5 = new hv00(function2, (byte) 29);
                        wceVar3.R0(objO5);
                    }
                    jy9Var.E(apyVar3, null, (Function0) objO5, o7lVarE3, null, false, false, null, null, 0, 0, wceVar3, 3120, 4080);
                    go10.c(function3, wceVar3, 0);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ zbv(azz azzVar, jvz jvzVar, boolean z, xyz xyzVar) {
        this.b = (byte) 6;
        this.e = azzVar;
        this.f = jvzVar;
        this.c = z;
        this.d = xyzVar;
    }

    public /* synthetic */ zbv(dv00 dv00Var, boolean z, Function0 function0, Function0 function1) {
        this.b = (byte) 10;
        this.e = dv00Var;
        this.c = z;
        this.f = function0;
        this.d = function1;
    }

    public /* synthetic */ zbv(Object obj, Object obj2, Object obj3, boolean z, int i, byte b) {
        this.b = b;
        this.e = obj;
        this.f = obj2;
        this.d = obj3;
        this.c = z;
    }

    public /* synthetic */ zbv(Object obj, boolean z, Object obj2, Object obj3, int i, byte b) {
        this.b = b;
        this.e = obj;
        this.c = z;
        this.f = obj2;
        this.d = obj3;
    }

    public /* synthetic */ zbv(boolean z, lf7 lf7Var, o7l o7lVar, Function1 function1, int i) {
        this.b = (byte) 1;
        this.c = z;
        this.e = lf7Var;
        this.d = o7lVar;
        this.f = function1;
    }

    public /* synthetic */ zbv(boolean z, Context context, Function1 function1, Function1 function2) {
        this.b = (byte) 12;
        this.c = z;
        this.e = context;
        this.f = function1;
        this.d = function2;
    }
}
