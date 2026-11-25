package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ac5 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ac5(Double d, String str, String str2, sf9 sf9Var, boolean z, int i) {
        this.b = (byte) 11;
        this.f = d;
        this.e = str;
        this.g = str2;
        this.h = sf9Var;
        this.c = z;
        this.d = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Pair pair;
        int i;
        int i2;
        byte b = this.b;
        int i3 = this.d;
        Object obj3 = this.h;
        Object obj4 = this.g;
        Object obj5 = this.f;
        Object obj6 = this.e;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ec5.a((String) obj6, this.c, (bgg) obj5, (bgg) obj4, (Function1) obj3, (rk5) obj, p45.i0(i3 | 1));
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                j62.g((w5x) obj6, (lf7) obj5, this.c, (Function2) obj4, (Function2) obj3, (rk5) obj, p45.i0(i3 | 1));
                return Unit.a;
            case 2:
                ((Integer) obj2).getClass();
                oy2.t((tn5) obj6, (Function0) obj5, (Function0) obj4, this.c, (o7l) obj3, (rk5) obj, p45.i0(i3 | 1));
                return Unit.a;
            case 3:
                ((Integer) obj2).intValue();
                iym.j((uyb) obj6, (pyb) obj5, this.c, (Function0) obj4, (Function0) obj3, (rk5) obj, p45.i0(i3 | 1));
                return Unit.a;
            case 4:
                ((Integer) obj2).getClass();
                nat.o((mnq) obj6, (Function0) obj5, (Function0) obj4, this.c, (o7l) obj3, (rk5) obj, p45.i0(i3 | 1));
                return Unit.a;
            case 5:
                gh5 gh5Var = (gh5) obj4;
                ja3 ja3Var = (ja3) obj3;
                fhx fhxVar = (fhx) obj;
                b96 b96Var = (b96) obj2;
                fhxVar.getClass();
                long jA = b96.a(b96Var.a, 0, 0, 0, 0, 14);
                jdq jdqVarS = ((znk) CollectionsKt.U(fhxVar.j(y2i.Left, new gh5(true, -2086206129, new ux((gh5) obj6, HttpConstants.CR))))).S(jA);
                jdq jdqVarS2 = ((znk) CollectionsKt.U(fhxVar.j(y2i.Right, new gh5(true, 1072291038, new ux((gh5) obj5, (byte) 14))))).S(jA);
                int iMax = Math.max(jdqVarS.b, jdqVarS2.b);
                long j = b96Var.a;
                int iH = b96.h(j) - ((i3 * 2) + (iMax * 2));
                jdq jdqVarS3 = ((znk) CollectionsKt.U(fhxVar.j(y2i.CenterSymmetric, new gh5(true, 1206359384, new ux(gh5Var, (byte) 15))))).S(b96.a(jA, 0, iH < 0 ? 0 : iH, 0, 0, 13));
                if (this.c && ((i = jdqVarS.b) == 0 || jdqVarS2.b == 0)) {
                    List listJ = iz4.j(Integer.valueOf(i), Integer.valueOf(jdqVarS2.b));
                    int iH2 = b96.h(j) - CollectionsKt.D0(listJ);
                    if ((listJ instanceof Collection) && listJ.isEmpty()) {
                        i2 = 0;
                    } else {
                        Iterator it = listJ.iterator();
                        i2 = 0;
                        while (it.hasNext()) {
                            if (((Number) it.next()).intValue() > 0 && (i2 = i2 + 1) < 0) {
                                iz4.o();
                                throw null;
                            }
                        }
                    }
                    int i4 = iH2 - (i2 * i3);
                    jdq jdqVarS4 = ((znk) CollectionsKt.U(fhxVar.j(y2i.CenterFill, new gh5(true, -1586814182, new ux(gh5Var, (byte) 16))))).S(b96.a(jA, 0, i4 < 0 ? 0 : i4, 0, 0, 13));
                    if (jdqVarS4.b > jdqVarS3.b) {
                        int i5 = jdqVarS.b;
                        pair = new Pair(jdqVarS4, Integer.valueOf(i5 > 0 ? i5 + i3 : (b96.h(j) - (jdqVarS2.b + i3)) - jdqVarS4.b));
                    } else {
                        pair = new Pair(jdqVarS3, Integer.valueOf((b96.h(j) - jdqVarS3.b) / 2));
                    }
                } else {
                    pair = new Pair(jdqVarS3, Integer.valueOf((b96.h(j) - jdqVarS3.b) / 2));
                }
                jdq jdqVar = (jdq) pair.b;
                int iIntValue = ((Number) pair.c).intValue();
                int iMax2 = Math.max(Math.max(jdqVarS.c, jdqVarS2.c), jdqVar.c);
                return ook.w0(fhxVar, b96.h(j), iMax2, new x2i(ja3Var, jdqVarS, iMax2, jdqVarS2, b96Var, jdqVar, iIntValue));
            case 6:
                ((Integer) obj2).intValue();
                e9j.f((b3k) obj6, (Function0) obj5, (Function0) obj4, this.c, (i1r) obj3, (rk5) obj, p45.i0(i3 | 1));
                return Unit.a;
            case 7:
                ((Integer) obj2).getClass();
                e9j.e((Function0) obj6, (Function0) obj5, this.c, (i1r) obj4, (o7l) obj3, (rk5) obj, p45.i0(i3 | 1));
                return Unit.a;
            case 8:
                ((Integer) obj2).intValue();
                d8j.e(this.c, (Function0) obj6, (cqn) obj5, (Function0) obj4, (Function0) obj3, (rk5) obj, p45.i0(i3 | 1));
                return Unit.a;
            case 9:
                ((Integer) obj2).getClass();
                ((e0t) obj6).m(this.c, (i2v) obj5, (x8g) obj4, (p2v) obj3, (rk5) obj, p45.i0(i3 | 1));
                return Unit.a;
            case 10:
                Function0 function0 = (Function0) obj6;
                tcv tcvVar = (tcv) obj5;
                Function0 function1 = (Function0) obj4;
                Function1 function2 = (Function1) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(y29.D)) & 4294967295L);
                    o7l o7lVarR = phw.r(l7l.b, ln1.s0(wceVar, i3));
                    mx8 mx8Var = zfx.a;
                    k71.a(this.c, function0, yg8.n(o7lVarR, py8.d.d(wceVar), pwt.b(y29.m)), jFloatToRawIntBits, null, null, szr.K(1628050927, wceVar, new ggm(tcvVar, function1, function2, (byte) 24)), wceVar, 1572864, 48);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 11:
                ((Integer) obj2).intValue();
                mbj.R((Double) obj5, (String) obj6, (String) obj4, (sf9) obj3, this.c, (rk5) obj, p45.i0(i3 | 1));
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                mri.s((lj00) obj6, this.c, (Function0) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(i3 | 1));
                return Unit.a;
        }
    }

    public /* synthetic */ ac5(int i, boolean z, b4e b4eVar, Object obj, b4e b4eVar2, Object obj2, byte b) {
        this.b = b;
        this.d = i;
        this.c = z;
        this.e = b4eVar;
        this.f = obj;
        this.g = b4eVar2;
        this.h = obj2;
    }

    public /* synthetic */ ac5(Object obj, Object obj2, boolean z, Object obj3, Object obj4, int i, byte b) {
        this.b = b;
        this.e = obj;
        this.f = obj2;
        this.c = z;
        this.g = obj3;
        this.h = obj4;
        this.d = i;
    }

    public /* synthetic */ ac5(Object obj, Function0 function0, Function0 function1, boolean z, Object obj2, int i, byte b) {
        this.b = b;
        this.e = obj;
        this.f = function0;
        this.g = function1;
        this.c = z;
        this.h = obj2;
        this.d = i;
    }

    public /* synthetic */ ac5(Object obj, boolean z, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.b = b;
        this.e = obj;
        this.c = z;
        this.f = obj2;
        this.g = obj3;
        this.h = obj4;
        this.d = i;
    }

    public /* synthetic */ ac5(boolean z, Function0 function0, cqn cqnVar, Function0 function1, Function0 function2, int i) {
        this.b = (byte) 8;
        this.c = z;
        this.e = function0;
        this.f = cqnVar;
        this.g = function1;
        this.h = function2;
        this.d = i;
    }
}
