package defpackage;

import com.alltrails.alltrails.R;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ae1 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ae1(tfg tfgVar, String str, int i, Function1 function1, boolean z) {
        this.b = HttpConstants.CR;
        this.g = tfgVar;
        this.e = str;
        this.f = i;
        this.d = function1;
        this.c = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function0 function0;
        int i;
        int i2;
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        boolean z = this.c;
        int i3 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.g;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                hvo.a((uvb) obj5, this.c, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(i3 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                gn1.d(this.c, (os1) obj5, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(i3 | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                ak2.a((zg2) obj5, this.c, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(i3 | 1));
                break;
            case 3:
                ((Integer) obj2).intValue();
                u84.e(this.c, (bxy) obj5, (o7l) obj3, (ss4) obj4, (rk5) obj, p45.i0(i3 | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                u84.q((s6w) obj5, (Function1) obj4, this.c, (Function0) obj3, (rk5) obj, p45.i0(i3 | 1));
                break;
            case 5:
                ((Integer) obj2).intValue();
                j62.m((String) obj5, this.c, (vmd) obj3, (Function1) obj4, (rk5) obj, p45.i0(i3 | 1));
                break;
            case 6:
                ((Integer) obj2).intValue();
                oy2.p((tn5) obj5, (Function0) obj4, (Function0) obj3, this.c, (rk5) obj, p45.i0(i3 | 1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                yrd.a((ncr) obj5, (Function0) obj4, this.c, (o7l) obj3, (rk5) obj, p45.i0(i3 | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                z0v.n(p45.i0(i3 | 1), (rk5) obj, (o7l) obj3, (String) obj5, (Function0) obj4, this.c);
                break;
            case 9:
                ((Integer) obj2).getClass();
                khg.i((String) obj5, this.c, (ofy) obj4, (cmf) obj3, (rk5) obj, p45.i0(i3 | 1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                hj30.F((cpy) obj5, (o7) obj4, this.c, (o7l) obj3, (rk5) obj, p45.i0(i3 | 1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                hj30.j((pm9) obj5, this.c, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(i3 | 1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                tqi.c((tfg) obj5, this.c, (Function0) obj3, (Function1) obj4, (rk5) obj, p45.i0(i3 | 1));
                break;
            case 13:
                List<ua4> list = ((tfg) obj5).b;
                String str = (String) obj3;
                Function1 function1 = (Function1) obj4;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (!wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    wceVar.w0();
                } else if (list.isEmpty()) {
                    wceVar.F0(-1433332429);
                    zfj.u(str, wceVar, 0);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-1433235368);
                    wceVar.w(false);
                    o7l o7lVarE = phw.e(l7l.b, 1.0f);
                    zfx.b.getClass();
                    x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarE);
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
                    wceVar.F0(1318123979);
                    for (ua4 ua4Var : list) {
                        if (function1 == null) {
                            wceVar.F0(262157258);
                            wceVar.w(false);
                            function0 = null;
                            i = 0;
                        } else {
                            wceVar.F0(262157259);
                            boolean zH = wceVar.h(function1) | wceVar.j(ua4Var);
                            Object objO0 = wceVar.o0();
                            if (zH || objO0 == pk5Var) {
                                objO0 = new xfi((Object) function1, (Object) ua4Var, (byte) 12);
                                wceVar.R0(objO0);
                            }
                            function0 = (Function0) objO0;
                            i = 0;
                            wceVar.w(false);
                        }
                        i3z.d(ua4Var, function0, z, wceVar, i);
                    }
                    wceVar.w(false);
                    if (i3 > 0) {
                        wceVar.F0(-2087563288);
                        zfj.u(Marker.ANY_NON_NULL_MARKER + i3 + " more — copy the full report for the complete list", wceVar, 0);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-2087446046);
                        wceVar.w(false);
                    }
                    wceVar.w(true);
                }
                break;
            case 14:
                ((Integer) obj2).intValue();
                lwi.q(this.c, (Function1) obj4, (wm9) obj5, (Function0) obj3, (rk5) obj, p45.i0(i3 | 1));
                break;
            case 15:
                ((Integer) obj2).getClass();
                waj.j((File) obj5, this.c, (Function0) obj4, (Function0) obj3, (rk5) obj, p45.i0(i3 | 1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                wgj.g((xqo) obj5, (aoz) obj4, this.c, (o7l) obj3, (rk5) obj, p45.i0(i3 | 1));
                break;
            case 17:
                ((Integer) obj2).getClass();
                ((e0t) obj5).x(this.c, (ufx) obj4, (o7l) obj3, (rk5) obj, p45.i0(i3 | 1));
                break;
            case 18:
                ((Integer) obj2).getClass();
                afp.b((vn9) obj5, this.c, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(i3 | 1));
                break;
            case 19:
                ((Integer) obj2).getClass();
                chj.l((String) obj5, this.c, (o7l) obj3, (gh5) obj4, (rk5) obj, p45.i0(i3 | 1));
                break;
            case 20:
                ((Integer) obj2).getClass();
                h1q.d((e1q) obj5, this.c, (i1q) obj3, (Function1) obj4, (rk5) obj, p45.i0(i3 | 1));
                break;
            case 21:
                ((Integer) obj2).getClass();
                ghj.l(this.c, (Function0) obj5, (v1o) obj4, (o7l) obj3, (rk5) obj, p45.i0(i3 | 1));
                break;
            case 22:
                ((Integer) obj2).getClass();
                scj.a((uws) obj5, this.c, (Function0) obj4, (Function0) obj3, (rk5) obj, p45.i0(i3 | 1));
                break;
            case 23:
                ((Integer) obj2).getClass();
                scj.i((tjt) obj5, (Function1) obj4, (o7l) obj3, this.c, (rk5) obj, p45.i0(i3 | 1));
                break;
            case 24:
                final ykt yktVar = (ykt) obj5;
                y3e y3eVar = (y3e) obj3;
                final Function1 function2 = (Function1) obj4;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    l7l l7lVar = l7l.b;
                    o7l o7lVarJ0 = ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                    mx8 mx8Var = zfx.a;
                    o7l o7lVarN = yg8.n(o7lVarJ0, py8.d.d(wceVar2), bb20.k);
                    x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar2, 0);
                    int iHashCode2 = Long.hashCode(wceVar2.T);
                    q2q q2qVarP2 = wceVar2.p();
                    o7l o7lVarF2 = e78.F(wceVar2, o7lVarN);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar2);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, x05VarA2, ik5.g);
                    h7z.f(wceVar2, q2qVarP2, ik5.f);
                    h7z.b(wceVar2, Integer.valueOf(iHashCode2), ik5.j);
                    h7z.e(wceVar2, ik5.k);
                    h7z.f(wceVar2, o7lVarF2, ik5.d);
                    String str2 = yktVar.f;
                    wkt wktVar = yktVar.j;
                    String str3 = yktVar.c;
                    String str4 = yktVar.e;
                    String str5 = yktVar.t;
                    xlt xltVar = yktVar.b;
                    Integer num = xltVar.b;
                    boolean z2 = yktVar.a;
                    cpy cpyVar = xltVar.a;
                    boolean z3 = xltVar.c;
                    boolean z4 = y3eVar != null && yktVar.w;
                    if (y3eVar == null) {
                        y3eVar = nn1.g;
                    }
                    y3e y3eVar2 = y3eVar;
                    boolean zI = wceVar2.i(z) | wceVar2.h(function2) | wceVar2.h(yktVar);
                    Object objO1 = wceVar2.o0();
                    if (zI || objO1 == pk5Var) {
                        objO1 = new rb2(z, function2, yktVar, (byte) 11);
                        wceVar2.R0(objO1);
                    }
                    Function0 function3 = (Function0) objO1;
                    boolean zH2 = wceVar2.h(function2) | wceVar2.h(yktVar);
                    Object objO2 = wceVar2.o0();
                    if (zH2 || objO2 == pk5Var) {
                        final byte b2 = 0;
                        objO2 = new Function0() { // from class: amt
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b3 = b2;
                                ykt yktVar2 = yktVar;
                                Function1 function4 = function2;
                                switch (b3) {
                                    case 0:
                                        cot cotVar = yktVar2.v;
                                        function4.invoke(new jlt(cotVar.a, cotVar.c));
                                        break;
                                    case 1:
                                        function4.invoke(new flt(yktVar2.v.f));
                                        break;
                                    case 2:
                                        function4.invoke(new klt(yktVar2.v.a));
                                        break;
                                    case 3:
                                        cot cotVar2 = yktVar2.v;
                                        function4.invoke(new alt(cotVar2.a, cotVar2.e));
                                        break;
                                    default:
                                        cot cotVar3 = yktVar2.v;
                                        function4.invoke(new llt(cotVar3.a, cotVar3.e));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar2.R0(objO2);
                    }
                    Function0 function4 = (Function0) objO2;
                    boolean zH3 = wceVar2.h(function2);
                    Object objO3 = wceVar2.o0();
                    if (zH3 || objO3 == pk5Var) {
                        objO3 = new jrr(function2, (byte) 12);
                        wceVar2.R0(objO3);
                    }
                    int i4 = this.f;
                    egj.A(str2, str3, str4, str5, num, z2, cpyVar, z3, z4, function3, function4, (Function0) objO3, y3eVar2, i4, wceVar2, 0, 0);
                    Float f = yktVar.d;
                    if (f == null) {
                        wceVar2.F0(-2063209025);
                        i2 = 0;
                        wceVar2.w(false);
                    } else {
                        wceVar2.F0(-2063209024);
                        float fFloatValue = f.floatValue();
                        w2l.o.O0(fFloatValue, ut3.J0(l7lVar, 0.0f, y29.G, 0.0f, 0.0f, 13).d(i4 >= 0 ? e78.T(l7lVar, "trail_details_review_star_rating_" + i4) : l7lVar), 24.0f, null, wceVar2, 384, 8);
                        Unit unit = Unit.a;
                        i2 = 0;
                        wceVar2.w(false);
                    }
                    float f2 = y29.E;
                    rzi.m(yktVar.p, ut3.J0(l7lVar, 0.0f, f2, 0.0f, 0.0f, 13), wceVar2, i2, i2);
                    f9j.h(wktVar.a, wktVar.b, yktVar.k, yktVar.l, wktVar.e, ut3.J0(l7lVar, 0.0f, f2, 0.0f, 0.0f, 13).d(i4 >= 0 ? e78.T(l7lVar, "trail_details_review_text_" + i4) : l7lVar), wceVar2, 0);
                    x9j.p(wktVar.a, yktVar.m, wktVar.e, ut3.J0(l7lVar, 0.0f, f2, 0.0f, 0.0f, 13), wceVar2, 0);
                    d8j.r(wktVar.c, yktVar.h, yktVar.n, ut3.J0(l7lVar, 0.0f, f2, 0.0f, 0.0f, 13), wceVar2, 0);
                    float f3 = y29.G;
                    c8j.h(R.string.review_compose_conditions, yktVar.r, ut3.J0(l7lVar, 0.0f, f3, 0.0f, 0.0f, 13), wceVar2, 0);
                    c8j.h(R.string.review_compose_parking, yktVar.q, ut3.J0(l7lVar, 0.0f, f3, 0.0f, 0.0f, 13), wceVar2, 0);
                    c8j.h(R.string.review_compose_difficulty, yktVar.s, ut3.J0(l7lVar, 0.0f, f3, 0.0f, 0.0f, 13), wceVar2, 0);
                    ylt yltVar = yktVar.x;
                    boolean z5 = !z && yktVar.o;
                    String str6 = yktVar.g;
                    boolean z6 = wktVar.d;
                    int i5 = wktVar.f;
                    boolean zH4 = wceVar2.h(function2) | wceVar2.h(yktVar);
                    Object objO4 = wceVar2.o0();
                    if (zH4 || objO4 == pk5Var) {
                        final byte b3 = 1;
                        objO4 = new Function0() { // from class: amt
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b4 = b3;
                                ykt yktVar2 = yktVar;
                                Function1 function5 = function2;
                                switch (b4) {
                                    case 0:
                                        cot cotVar = yktVar2.v;
                                        function5.invoke(new jlt(cotVar.a, cotVar.c));
                                        break;
                                    case 1:
                                        function5.invoke(new flt(yktVar2.v.f));
                                        break;
                                    case 2:
                                        function5.invoke(new klt(yktVar2.v.a));
                                        break;
                                    case 3:
                                        cot cotVar2 = yktVar2.v;
                                        function5.invoke(new alt(cotVar2.a, cotVar2.e));
                                        break;
                                    default:
                                        cot cotVar3 = yktVar2.v;
                                        function5.invoke(new llt(cotVar3.a, cotVar3.e));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar2.R0(objO4);
                    }
                    Function0 function5 = (Function0) objO4;
                    boolean zH5 = wceVar2.h(function2) | wceVar2.h(yktVar);
                    Object objO5 = wceVar2.o0();
                    if (zH5 || objO5 == pk5Var) {
                        final byte b4 = 2;
                        objO5 = new Function0() { // from class: amt
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b5 = b4;
                                ykt yktVar2 = yktVar;
                                Function1 function6 = function2;
                                switch (b5) {
                                    case 0:
                                        cot cotVar = yktVar2.v;
                                        function6.invoke(new jlt(cotVar.a, cotVar.c));
                                        break;
                                    case 1:
                                        function6.invoke(new flt(yktVar2.v.f));
                                        break;
                                    case 2:
                                        function6.invoke(new klt(yktVar2.v.a));
                                        break;
                                    case 3:
                                        cot cotVar2 = yktVar2.v;
                                        function6.invoke(new alt(cotVar2.a, cotVar2.e));
                                        break;
                                    default:
                                        cot cotVar3 = yktVar2.v;
                                        function6.invoke(new llt(cotVar3.a, cotVar3.e));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar2.R0(objO5);
                    }
                    Function0 function6 = (Function0) objO5;
                    boolean zH6 = wceVar2.h(function2) | wceVar2.h(yktVar);
                    Object objO6 = wceVar2.o0();
                    if (zH6 || objO6 == pk5Var) {
                        final byte b5 = 3;
                        objO6 = new Function0() { // from class: amt
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b6 = b5;
                                ykt yktVar2 = yktVar;
                                Function1 function7 = function2;
                                switch (b6) {
                                    case 0:
                                        cot cotVar = yktVar2.v;
                                        function7.invoke(new jlt(cotVar.a, cotVar.c));
                                        break;
                                    case 1:
                                        function7.invoke(new flt(yktVar2.v.f));
                                        break;
                                    case 2:
                                        function7.invoke(new klt(yktVar2.v.a));
                                        break;
                                    case 3:
                                        cot cotVar2 = yktVar2.v;
                                        function7.invoke(new alt(cotVar2.a, cotVar2.e));
                                        break;
                                    default:
                                        cot cotVar3 = yktVar2.v;
                                        function7.invoke(new llt(cotVar3.a, cotVar3.e));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar2.R0(objO6);
                    }
                    Function0 function7 = (Function0) objO6;
                    boolean zH7 = wceVar2.h(function2) | wceVar2.h(yktVar);
                    Object objO7 = wceVar2.o0();
                    if (zH7 || objO7 == pk5Var) {
                        final byte b6 = 4;
                        objO7 = new Function0() { // from class: amt
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b7 = b6;
                                ykt yktVar2 = yktVar;
                                Function1 function8 = function2;
                                switch (b7) {
                                    case 0:
                                        cot cotVar = yktVar2.v;
                                        function8.invoke(new jlt(cotVar.a, cotVar.c));
                                        break;
                                    case 1:
                                        function8.invoke(new flt(yktVar2.v.f));
                                        break;
                                    case 2:
                                        function8.invoke(new klt(yktVar2.v.a));
                                        break;
                                    case 3:
                                        cot cotVar2 = yktVar2.v;
                                        function8.invoke(new alt(cotVar2.a, cotVar2.e));
                                        break;
                                    default:
                                        cot cotVar3 = yktVar2.v;
                                        function8.invoke(new llt(cotVar3.a, cotVar3.e));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar2.R0(objO7);
                    }
                    waj.r(z5, str6, z6, i5, yltVar, function5, function6, function7, (Function0) objO7, wceVar2, 0);
                    wceVar2.w(true);
                } else {
                    wceVar2.w0();
                }
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                isi.i((ek3) obj5, (String) obj4, (Function0) obj3, this.c, (rk5) obj, p45.i0(i3 | 1));
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj2).getClass();
                mri.n((lj00) obj5, this.c, (Function0) obj4, (Function0) obj3, (rk5) obj, p45.i0(i3 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                swi.o((wl00) obj5, (Function0) obj4, (o7l) obj3, this.c, (rk5) obj, p45.i0(i3 | 1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ae1(o7l o7lVar, boolean z, String str, Function0 function0, int i) {
        this.b = (byte) 8;
        this.e = o7lVar;
        this.g = str;
        this.c = z;
        this.d = function0;
        this.f = i;
    }

    public /* synthetic */ ae1(ykt yktVar, y3e y3eVar, boolean z, Function1 function1, int i) {
        this.b = (byte) 24;
        this.g = yktVar;
        this.e = y3eVar;
        this.c = z;
        this.d = function1;
        this.f = i;
    }

    public /* synthetic */ ae1(Object obj, Object obj2, Object obj3, boolean z, int i, byte b) {
        this.b = b;
        this.g = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = z;
        this.f = i;
    }

    public /* synthetic */ ae1(Object obj, Object obj2, boolean z, Object obj3, int i, byte b) {
        this.b = b;
        this.g = obj;
        this.d = obj2;
        this.c = z;
        this.e = obj3;
        this.f = i;
    }

    public /* synthetic */ ae1(Object obj, boolean z, Object obj2, b4e b4eVar, int i, byte b) {
        this.b = b;
        this.g = obj;
        this.c = z;
        this.e = obj2;
        this.d = b4eVar;
        this.f = i;
    }

    public /* synthetic */ ae1(Object obj, boolean z, Object obj2, Object obj3, int i, byte b) {
        this.b = b;
        this.g = obj;
        this.c = z;
        this.d = obj2;
        this.e = obj3;
        this.f = i;
    }

    public /* synthetic */ ae1(boolean z, bxy bxyVar, o7l o7lVar, ss4 ss4Var, int i) {
        this.b = (byte) 3;
        this.c = z;
        this.g = bxyVar;
        this.e = o7lVar;
        this.d = ss4Var;
        this.f = i;
    }

    public /* synthetic */ ae1(boolean z, Object obj, Object obj2, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = z;
        this.g = obj;
        this.d = obj2;
        this.e = o7lVar;
        this.f = i;
    }

    public /* synthetic */ ae1(boolean z, Function1 function1, wm9 wm9Var, Function0 function0, int i) {
        this.b = (byte) 14;
        this.c = z;
        this.d = function1;
        this.g = wm9Var;
        this.e = function0;
        this.f = i;
    }
}
