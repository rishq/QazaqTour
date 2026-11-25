package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.handler.codec.http.HttpConstants;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class coj {
    public static volatile Handler a;
    public static final gh5 b = new gh5(false, 1230205507, new xx4((byte) 15));
    public static final gh5 c = new gh5(false, -884476729, new kh5(10));
    public static final gh5 d = new gh5(false, 688778708, new kh5(23));
    public static final gh5 e = new gh5(false, 2083492899, new gi5(1));
    public static final gh5 f = new gh5(false, -1034531738, new li5(7));
    public static final int[] g = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};
    public static final pry h = new pry(0, new long[0], new Object[0]);
    public static final v540 i = new v540((byte) 28);

    public static final float A(float f2, float f3, float f4) {
        return ((((((f2 - f3) + 0.33333334f) * f4) + (f3 - (2.0f * f2))) * f4) + f2) * 3.0f * f4;
    }

    public static final float B(float f2, float f3, float f4, float f5) {
        float f6;
        float f7;
        double d2 = f2;
        double d3 = ((d2 - (((double) f3) * 2.0d)) + ((double) f4)) * 3.0d;
        double d4 = ((double) (f3 - f2)) * 3.0d;
        double d5 = (((double) (f3 - f4)) * 3.0d) + ((double) (-f2)) + ((double) f5);
        if (Math.abs(d5 - 0.0d) < 1.0E-7d) {
            if (Math.abs(d3 - 0.0d) < 1.0E-7d) {
                if (Math.abs(d4 - 0.0d) < 1.0E-7d) {
                    return Float.NaN;
                }
                float f8 = (float) ((-d2) / d4);
                f6 = f8 >= 0.0f ? f8 : 0.0f;
                f7 = f6 <= 1.0f ? f6 : 1.0f;
                if (Math.abs(f7 - f8) > 1.05E-6f) {
                    return Float.NaN;
                }
                return f7;
            }
            double dSqrt = Math.sqrt((d4 * d4) - ((4.0d * d3) * d2));
            double d6 = d3 * 2.0d;
            float f9 = (float) ((dSqrt - d4) / d6);
            float f10 = f9 < 0.0f ? 0.0f : f9;
            if (f10 > 1.0f) {
                f10 = 1.0f;
            }
            if (Math.abs(f10 - f9) > 1.05E-6f) {
                f10 = Float.NaN;
            }
            if (!Float.isNaN(f10)) {
                return f10;
            }
            float f11 = (float) (((-d4) - dSqrt) / d6);
            f6 = f11 >= 0.0f ? f11 : 0.0f;
            f7 = f6 <= 1.0f ? f6 : 1.0f;
            if (Math.abs(f7 - f11) > 1.05E-6f) {
                return Float.NaN;
            }
            return f7;
        }
        double d7 = d3 / d5;
        double d8 = d4 / d5;
        double d9 = d2 / d5;
        double d10 = ((d8 * 3.0d) - (d7 * d7)) / 9.0d;
        double d11 = ((d9 * 27.0d) + ((((2.0d * d7) * d7) * d7) - ((9.0d * d7) * d8))) / 54.0d;
        double d12 = d10 * d10 * d10;
        double d13 = (d11 * d11) + d12;
        double d14 = d7 / 3.0d;
        if (d13 >= 0.0d) {
            if (d13 != 0.0d) {
                double dSqrt2 = Math.sqrt(d13);
                float F = (float) (((double) (p45.F((float) ((-d11) + dSqrt2)) - p45.F((float) (d11 + dSqrt2)))) - d14);
                f6 = F >= 0.0f ? F : 0.0f;
                f7 = f6 <= 1.0f ? f6 : 1.0f;
                if (Math.abs(f7 - F) > 1.05E-6f) {
                    return Float.NaN;
                }
                return f7;
            }
            float f12 = -p45.F((float) d11);
            float f13 = (float) d14;
            float f14 = (2.0f * f12) - f13;
            float f15 = f14 < 0.0f ? 0.0f : f14;
            if (f15 > 1.0f) {
                f15 = 1.0f;
            }
            if (Math.abs(f15 - f14) > 1.05E-6f) {
                f15 = Float.NaN;
            }
            if (!Float.isNaN(f15)) {
                return f15;
            }
            float f16 = (-f12) - f13;
            f6 = f16 >= 0.0f ? f16 : 0.0f;
            f7 = f6 <= 1.0f ? f6 : 1.0f;
            if (Math.abs(f7 - f16) > 1.05E-6f) {
                return Float.NaN;
            }
            return f7;
        }
        double dSqrt3 = Math.sqrt(-d12);
        double d15 = (-d11) / dSqrt3;
        if (d15 < -1.0d) {
            d15 = -1.0d;
        }
        if (d15 > 1.0d) {
            d15 = 1.0d;
        }
        double dAcos = Math.acos(d15);
        double dF = p45.F((float) dSqrt3) * 2.0f;
        float fCos = (float) ((Math.cos(dAcos / 3.0d) * dF) - d14);
        float f17 = fCos < 0.0f ? 0.0f : fCos;
        if (f17 > 1.0f) {
            f17 = 1.0f;
        }
        if (Math.abs(f17 - fCos) > 1.05E-6f) {
            f17 = Float.NaN;
        }
        if (!Float.isNaN(f17)) {
            return f17;
        }
        float fCos2 = (float) ((Math.cos((6.283185307179586d + dAcos) / 3.0d) * dF) - d14);
        float f18 = fCos2 < 0.0f ? 0.0f : fCos2;
        if (f18 > 1.0f) {
            f18 = 1.0f;
        }
        if (Math.abs(f18 - fCos2) > 1.05E-6f) {
            f18 = Float.NaN;
        }
        if (!Float.isNaN(f18)) {
            return f18;
        }
        float fCos3 = (float) ((Math.cos((dAcos + 12.566370614359172d) / 3.0d) * dF) - d14);
        f6 = fCos3 >= 0.0f ? fCos3 : 0.0f;
        f7 = f6 <= 1.0f ? f6 : 1.0f;
        if (Math.abs(f7 - fCos3) > 1.05E-6f) {
            return Float.NaN;
        }
        return f7;
    }

    public static final SurfaceView C(View view) {
        view.getClass();
        if (view != null) {
            if (view instanceof SurfaceView) {
                return (SurfaceView) view;
            }
            if (view instanceof ViewGroup) {
                Iterator it = new kk20((ViewGroup) view).iterator();
                while (it.hasNext()) {
                    SurfaceView surfaceViewC = C((View) it.next());
                    if (surfaceViewC != null) {
                        return surfaceViewC;
                    }
                }
            }
        }
        y.c("FindSurfaceView", "Could not find map SurfaceView", true);
        return null;
    }

    public static Handler D() {
        if (a != null) {
            return a;
        }
        synchronized (coj.class) {
            try {
                if (a == null) {
                    a = Handler.createAsync(Looper.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return a;
    }

    public static final do4 E(eh8 eh8Var) {
        eh8 eh8VarH = eh8Var.h();
        if (eh8VarH == null || (eh8Var instanceof nro)) {
            return null;
        }
        if (!(eh8VarH.h() instanceof nro)) {
            return E(eh8VarH);
        }
        if (eh8VarH instanceof do4) {
            return (do4) eh8VarH;
        }
        return null;
    }

    public static o7l F(o7l o7lVar, ks ksVar) {
        f7w f7wVar = f7w.Expanded;
        o7lVar.getClass();
        ksVar.getClass();
        f7wVar.getClass();
        return ksVar.k().ordinal() >= f7wVar.ordinal() ? yhv.b(o7lVar, new z9((byte) 17)) : o7lVar;
    }

    public static final ArrayList G(List list, n5y n5yVar, i1r i1rVar) {
        ith ethVar;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((b3k) obj).a == n5yVar) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            yfg yfgVar = ((b3k) it.next()).i;
            ArrayList arrayList3 = new ArrayList(yfgVar.b.size());
            for (Map.Entry entry : yfgVar.b.entrySet()) {
                r2k r2kVar = (r2k) entry.getKey();
                ith ithVar = (ith) entry.getValue();
                if (i1rVar != null && (ithVar.a() instanceof hpe)) {
                    hpe hpeVar = new hpe(i1rVar);
                    if (ithVar instanceof dth) {
                        dth dthVar = (dth) ithVar;
                        o3x o3xVar = dthVar.a;
                        cpy cpyVar = dthVar.b;
                        cpy cpyVar2 = dthVar.c;
                        cpy cpyVar3 = dthVar.d;
                        uiy uiyVar = dthVar.e;
                        jba jbaVar = dthVar.f;
                        boolean z = dthVar.g;
                        ufx ufxVar = dthVar.h;
                        o7 o7Var = dthVar.i;
                        boolean z2 = dthVar.j;
                        boolean z3 = dthVar.k;
                        boolean z4 = dthVar.l;
                        int i2 = dthVar.m;
                        o3xVar.getClass();
                        uiyVar.getClass();
                        jbaVar.getClass();
                        ufxVar.getClass();
                        o7Var.getClass();
                        ethVar = new dth(o3xVar, cpyVar, cpyVar2, cpyVar3, uiyVar, jbaVar, z, ufxVar, o7Var, z2, z3, z4, i2, hpeVar);
                    } else if (ithVar instanceof fth) {
                        fth fthVar = (fth) ithVar;
                        o3x o3xVar2 = fthVar.a;
                        cpy cpyVar4 = fthVar.b;
                        cpy cpyVar5 = fthVar.c;
                        cpy cpyVar6 = fthVar.d;
                        uiy uiyVar2 = fthVar.e;
                        jba jbaVar2 = fthVar.f;
                        boolean z5 = fthVar.g;
                        ufx ufxVar2 = fthVar.h;
                        o7 o7Var2 = fthVar.i;
                        boolean z6 = fthVar.j;
                        boolean z7 = fthVar.k;
                        boolean z8 = fthVar.l;
                        int i3 = fthVar.m;
                        o3xVar2.getClass();
                        uiyVar2.getClass();
                        jbaVar2.getClass();
                        ufxVar2.getClass();
                        o7Var2.getClass();
                        ethVar = new fth(o3xVar2, cpyVar4, cpyVar5, cpyVar6, uiyVar2, jbaVar2, z5, ufxVar2, o7Var2, z6, z7, z8, i3, hpeVar);
                    } else {
                        if (!(ithVar instanceof eth)) {
                            k530.a();
                            return null;
                        }
                        eth ethVar2 = (eth) ithVar;
                        o3x o3xVar3 = ethVar2.a;
                        cpy cpyVar7 = ethVar2.b;
                        cpy cpyVar8 = ethVar2.c;
                        cpy cpyVar9 = ethVar2.d;
                        uiy uiyVar3 = ethVar2.e;
                        jba jbaVar3 = ethVar2.f;
                        boolean z9 = ethVar2.g;
                        ufx ufxVar3 = ethVar2.h;
                        o7 o7Var3 = ethVar2.i;
                        boolean z10 = ethVar2.j;
                        boolean z11 = ethVar2.k;
                        boolean z12 = ethVar2.l;
                        int i4 = ethVar2.m;
                        o3xVar3.getClass();
                        uiyVar3.getClass();
                        jbaVar3.getClass();
                        ufxVar3.getClass();
                        o7Var3.getClass();
                        ethVar = new eth(o3xVar3, cpyVar7, cpyVar8, cpyVar9, uiyVar3, jbaVar3, z9, ufxVar3, o7Var3, z10, z11, z12, i4, hpeVar);
                    }
                    ithVar = ethVar;
                }
                arrayList3.add(new p5f(r2kVar, ithVar));
                i1rVar = i1rVar;
            }
            oz4.w(arrayList2, arrayList3);
        }
        return arrayList2;
    }

    public static sk9 H(String str) {
        x0 x0Var;
        c2g c2gVar = new c2g();
        StringReader stringReader = new StringReader(str);
        hpk hpkVar = new hpk(c2gVar);
        sk9 sk9Var = new sk9("");
        c2gVar.d = sk9Var;
        sk9Var.l = hpkVar;
        c2gVar.a = hpkVar;
        c2gVar.h = qop.d;
        vi4 vi4Var = new vi4(stringReader, 32768);
        c2gVar.b = vi4Var;
        g0a g0aVar = (g0a) hpkVar.c;
        vi4Var.i = null;
        c2gVar.g = null;
        c2gVar.c = new qxy(c2gVar.b, g0aVar);
        c2gVar.e = new ArrayList(32);
        c2gVar.i = new HashMap();
        c2gVar.f = "";
        c2gVar.l = c3g.Initial;
        c2gVar.m = null;
        c2gVar.n = false;
        c2gVar.o = null;
        c2gVar.p = null;
        c2gVar.q = new ArrayList();
        c2gVar.r = new ArrayList();
        c2gVar.s = new ArrayList();
        c2gVar.t = new hxy();
        c2gVar.u = true;
        c2gVar.v = false;
        qxy qxyVar = c2gVar.c;
        kxy kxyVar = kxy.EOF;
        do {
            dxy dxyVar = qxyVar.l;
            while (!qxyVar.e) {
                qxyVar.c.c(qxyVar, qxyVar.a);
            }
            StringBuilder sb = qxyVar.g;
            if (sb.length() != 0) {
                String string = sb.toString();
                sb.delete(0, sb.length());
                dxyVar.d = string;
                qxyVar.f = null;
                x0Var = dxyVar;
            } else {
                String str2 = qxyVar.f;
                if (str2 != null) {
                    dxyVar.d = str2;
                    qxyVar.f = null;
                    x0Var = dxyVar;
                } else {
                    qxyVar.e = false;
                    x0Var = qxyVar.d;
                }
            }
            c2gVar.D(x0Var);
            x0Var.x1();
        } while (((kxy) x0Var.c) != kxyVar);
        c2gVar.b.d();
        c2gVar.b = null;
        c2gVar.c = null;
        c2gVar.e = null;
        c2gVar.i = null;
        return c2gVar.d;
    }

    public static final x9l I(z9l z9lVar, evd evdVar, y3n y3nVar) {
        kuk kukVarG0;
        z9lVar.getClass();
        evdVar.getClass();
        y3nVar.getClass();
        fvd fvdVar = evdVar.a;
        if (!fvdVar.c()) {
            do4 do4VarC = z9lVar.I(evdVar.b()).i.c(fvdVar.g(), y3nVar);
            x9l x9lVar = do4VarC instanceof x9l ? (x9l) do4VarC : null;
            if (x9lVar != null) {
                return x9lVar;
            }
            x9l x9lVarI = I(z9lVar, evdVar.b(), y3nVar);
            do4 do4VarC2 = (x9lVarI == null || (kukVarG0 = x9lVarI.g0()) == null) ? null : kukVarG0.c(fvdVar.g(), y3nVar);
            if (do4VarC2 instanceof x9l) {
                return (x9l) do4VarC2;
            }
        }
        return null;
    }

    public static boolean J(n410 n410Var, cut cutVar, cut cutVar2) {
        if (n410Var.X(cutVar) == n410Var.X(cutVar2) && n410Var.C0(cutVar) == n410Var.C0(cutVar2) && n410Var.z(cutVar) == n410Var.z(cutVar2) && n410Var.r0(n410Var.h0(cutVar), n410Var.h0(cutVar2))) {
            if (n410Var.q0(cutVar, cutVar2)) {
                return true;
            }
            int iX = n410Var.X(cutVar);
            for (int i2 = 0; i2 < iX; i2++) {
                s210 s210VarR = n410Var.R(cutVar, i2);
                s210 s210VarR2 = n410Var.R(cutVar2, i2);
                if (n410Var.Y(s210VarR) == n410Var.Y(s210VarR2)) {
                    if (!n410Var.Y(s210VarR)) {
                        if (n410Var.Z(s210VarR) == n410Var.Z(s210VarR2)) {
                            zmh zmhVarK = n410Var.k(s210VarR);
                            zmhVarK.getClass();
                            zmh zmhVarK2 = n410Var.k(s210VarR2);
                            zmhVarK2.getClass();
                            if (!L(n410Var, zmhVarK, zmhVarK2)) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean K(n410 n410Var, zmh zmhVar, zmh zmhVar2) {
        n410Var.getClass();
        zmhVar.getClass();
        zmhVar2.getClass();
        return L(n410Var, zmhVar, zmhVar2);
    }

    public static boolean L(n410 n410Var, zmh zmhVar, zmh zmhVar2) {
        if (zmhVar == zmhVar2) {
            return true;
        }
        cut cutVarN = n410Var.N(zmhVar);
        cut cutVarN2 = n410Var.N(zmhVar2);
        if (cutVarN != null && cutVarN2 != null) {
            return J(n410Var, cutVarN, cutVarN2);
        }
        cbd cbdVarT0 = n410Var.t0(zmhVar);
        cbd cbdVarT1 = n410Var.t0(zmhVar2);
        return cbdVarT0 != null && cbdVarT1 != null && J(n410Var, n410Var.e(cbdVarT0), n410Var.e(cbdVarT1)) && J(n410Var, n410Var.f(cbdVarT0), n410Var.f(cbdVarT1));
    }

    public static final int M(float f2, float[] fArr, int i2) {
        float f3 = f2 >= 0.0f ? f2 : 0.0f;
        if (f3 > 1.0f) {
            f3 = 1.0f;
        }
        if (Math.abs(f3 - f2) > 1.05E-6f) {
            f3 = Float.NaN;
        }
        fArr[i2] = f3;
        return !Float.isNaN(f3) ? 1 : 0;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x0084  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:53:0x0090  */
    /* JADX WARN: Code duplicated, block: B:55:0x009d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    public static final void a(x1a x1aVar, o7l o7lVar, nq4 nq4Var, Function1 function1, rk5 rk5Var, int i2, int i3) {
        int i4;
        Function1 function2;
        boolean z;
        nq4 nq4Var2;
        Function1 function3;
        f6s f6sVarE;
        nq4 nq4Var3;
        Function1 function4;
        Object objO0;
        x1aVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1291619335);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.f(x1aVar.ordinal()) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        int i5 = i3 & 4;
        if (i5 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= wceVar.f(nq4Var == null ? -1 : nq4Var.ordinal()) ? 256 : 128;
        }
        int i6 = i3 & 8;
        if (i6 == 0) {
            if ((i2 & 3072) == 0) {
                function2 = function1;
                i4 |= wceVar.j(function2) ? 2048 : 1024;
            }
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                if (i5 != 0) {
                    nq4Var3 = nq4.Check;
                } else {
                    nq4Var3 = nq4Var;
                }
                if (i6 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == qk5.a) {
                        objO0 = new xi4((byte) 3);
                        wceVar.R0(objO0);
                    }
                    function4 = (Function1) objO0;
                } else {
                    function4 = function2;
                }
                b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-658102737, wceVar, new oa(o7lVar, (Object) function4, (Object) x1aVar, (Object) nq4Var3, HttpConstants.CR)), wceVar, 3120, 4);
                function3 = function4;
                nq4Var2 = nq4Var3;
            } else {
                wceVar.w0();
                nq4Var2 = nq4Var;
                function3 = function2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new oq4((byte) 0, i2, i3, (Object) x1aVar, (Object) o7lVar, (Object) nq4Var2, (Object) function3);
            }
        }
        i4 |= 3072;
        function2 = function1;
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i4 & 1, z)) {
            if (i5 != 0) {
                nq4Var3 = nq4.Check;
            } else {
                nq4Var3 = nq4Var;
            }
            if (i6 != 0) {
                objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new xi4((byte) 3);
                    wceVar.R0(objO0);
                }
                function4 = (Function1) objO0;
            } else {
                function4 = function2;
            }
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-658102737, wceVar, new oa(o7lVar, (Object) function4, (Object) x1aVar, (Object) nq4Var3, HttpConstants.CR)), wceVar, 3120, 4);
            function3 = function4;
            nq4Var2 = nq4Var3;
        } else {
            wceVar.w0();
            nq4Var2 = nq4Var;
            function3 = function2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oq4((byte) 0, i2, i3, (Object) x1aVar, (Object) o7lVar, (Object) nq4Var2, (Object) function3);
        }
    }

    public static final void b(final eq5 eq5Var, final Function1 function1, final o7l o7lVar, rk5 rk5Var, final int i2) {
        int i3;
        f6s f6sVarE;
        Function2 function2;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(421812575);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(eq5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            tfg tfgVar = eq5Var.a;
            if (tfgVar.b.isEmpty()) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                }
                final byte b3 = 0;
                function2 = new Function2() { // from class: aq5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        byte b4 = b3;
                        int i4 = i2;
                        o7l o7lVar2 = o7lVar;
                        Function1 function3 = function1;
                        eq5 eq5Var2 = eq5Var;
                        rk5 rk5Var2 = (rk5) obj;
                        ((Integer) obj2).getClass();
                        switch (b4) {
                            case 0:
                                coj.b(eq5Var2, function3, o7lVar2, rk5Var2, p45.i0(i4 | 1));
                                break;
                            default:
                                coj.b(eq5Var2, function3, o7lVar2, rk5Var2, p45.i0(i4 | 1));
                                break;
                        }
                        return Unit.a;
                    }
                };
            } else {
                Object[] objArr = new Object[0];
                Object objO0 = wceVar.o0();
                byte b4 = 3;
                pk5 pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = new nj5(b4);
                    wceVar.R0(objO0);
                }
                uhl uhlVar = (uhl) al6.M0(objArr, (Function0) objO0, wceVar, 48);
                List listF0 = ((Boolean) uhlVar.getValue()).booleanValue() ? tfgVar : CollectionsKt.F0(4, tfgVar);
                j42 j42Var = new j42(y29.E, true, new b31((byte) 25));
                o7l o7lVarR = ut3.R(o7lVar, null, 3);
                x05 x05VarA = v05.a(j42Var, jy9.o, wceVar, 0);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarR);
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
                wceVar.F0(867363482);
                Iterator it = listF0.iterator();
                while (it.hasNext()) {
                    o((dq5) it.next(), wceVar, 0);
                }
                wceVar.w(false);
                if (tfgVar.b.size() > 4) {
                    wceVar.F0(1118580139);
                    boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
                    boolean zH = ((i3 & SyslogConstants.LOG_ALERT) == 32) | wceVar.h(uhlVar);
                    Object objO1 = wceVar.o0();
                    if (zH || objO1 == pk5Var) {
                        objO1 = new bq5(function1, uhlVar, b2);
                        wceVar.R0(objO1);
                    }
                    g(zBooleanValue, (Function0) objO1, wceVar, 0);
                    wceVar.w(false);
                } else {
                    wceVar.F0(1118766573);
                    wceVar.w(false);
                }
                wceVar.w(true);
            }
            f6sVarE.d = function2;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b5 = 1;
            function2 = new Function2() { // from class: aq5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b6 = b5;
                    int i4 = i2;
                    o7l o7lVar2 = o7lVar;
                    Function1 function3 = function1;
                    eq5 eq5Var2 = eq5Var;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).getClass();
                    switch (b6) {
                        case 0:
                            coj.b(eq5Var2, function3, o7lVar2, rk5Var2, p45.i0(i4 | 1));
                            break;
                        default:
                            coj.b(eq5Var2, function3, o7lVar2, rk5Var2, p45.i0(i4 | 1));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0070  */
    /* JADX WARN: Code duplicated, block: B:44:0x0075  */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:49:0x0084  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:57:0x0099  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b2 A[PHI: r0 r3 r5
  0x00b2: PHI (r0v23 int) = (r0v11 int), (r0v9 int), (r0v24 int) binds: [B:71:0x00c1, B:63:0x00ae, B:64:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x00b2: PHI (r3v14 ufx) = (r3v4 ufx), (r3v2 ufx), (r3v2 ufx) binds: [B:71:0x00c1, B:63:0x00ae, B:64:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x00b2: PHI (r5v9 float) = (r5v5 float), (r5v2 float), (r5v2 float) binds: [B:71:0x00c1, B:63:0x00ae, B:64:0x00b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x010b  */
    /* JADX WARN: Code duplicated, block: B:76:0x010f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0135  */
    /* JADX WARN: Code duplicated, block: B:81:0x0139  */
    /* JADX WARN: Code duplicated, block: B:84:0x0142  */
    /* JADX WARN: Code duplicated, block: B:85:0x0150  */
    /* JADX WARN: Code duplicated, block: B:88:0x0171  */
    /* JADX WARN: Code duplicated, block: B:89:0x017f  */
    /* JADX WARN: Code duplicated, block: B:91:0x018b  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:95:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:98:0x0203  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v2, types: [wce] */
    /* JADX WARN: Type inference failed for: r12v4, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r12v6, types: [wce] */
    /* JADX WARN: Type inference failed for: r12v7, types: [wce] */
    /* JADX WARN: Type inference failed for: r12v8, types: [wce] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r3v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r7v20, types: [vlf] */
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
    public static final void c(final jdu jduVar, z110 z110Var, ufx ufxVar, float f2, int i2, rk5 rk5Var, final int i3, final int i4) {
        int i5;
        final z110 z110Var2;
        final ufx ufxVar2;
        float f3;
        int i6;
        int i7;
        int i8;
        boolean z;
        final float f4;
        final int i9;
        ?? r12;
        f6s f6sVarE;
        int i10;
        ?? r13;
        vuh vuhVar;
        riy riyVar;
        riy riyVar2;
        cpy cpyVarC;
        ?? r15;
        cpy cpyVarB;
        boolean z2;
        ufx ufxVar3;
        int i11;
        ?? r14;
        ?? r3;
        ?? r16;
        z110Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1136805406);
        if ((i3 & 6) == 0) {
            i5 = (wceVar.h(jduVar) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            z110Var2 = z110Var;
            i5 |= wceVar.h(z110Var2) ? 32 : 16;
        } else {
            z110Var2 = z110Var;
        }
        if ((i3 & 384) == 0) {
            if ((i4 & 2) == 0) {
                ufxVar2 = ufxVar;
                int i12 = wceVar.h(ufxVar2) ? 256 : 128;
                i5 |= i12;
            } else {
                ufxVar2 = ufxVar;
            }
            i5 |= i12;
        } else {
            ufxVar2 = ufxVar;
        }
        int i13 = i4 & 4;
        if (i13 == 0) {
            if ((i3 & 3072) == 0) {
                f3 = f2;
                i5 |= wceVar.e(f3) ? 2048 : 1024;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 24576) == 0) {
                    i7 = i2;
                    if (wceVar.f(i7)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i5 |= i8;
                }
                if ((i5 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i5 & 1, z)) {
                    wceVar.y0();
                    if ((i3 & 1) != 0 || wceVar.R()) {
                        if ((i4 & 2) != 0) {
                            mx8 mx8Var = zfx.a;
                            ufxVar2 = l29.d;
                            i5 &= -897;
                        }
                        if (i13 != 0) {
                            f3 = 1.0f;
                        }
                        if (i6 != 0) {
                            i10 = Integer.MAX_VALUE;
                        }
                        wceVar.x();
                        m17 m17VarD = z110Var2.d();
                        m8g m8gVar = m8g.ExtraLarge;
                        l7l l7lVar = l7l.b;
                        u8o.e(m17VarD, m8gVar, a930.k(l7lVar, f3), wceVar, 48, 0);
                        r13 = wceVar;
                        jy9 jy9Var = al6.f;
                        o7l o7lVarA = jduVar.a(1.0f, l7lVar, true);
                        x05 x05VarA = v05.a(jy9Var, jy9.o, r13, 6);
                        int iHashCode = Long.hashCode(r13.T);
                        q2q q2qVarP = r13.p();
                        o7l o7lVarF = e78.F(r13, o7lVarA);
                        jk5.j0.getClass();
                        vuhVar = ik5.b;
                        r13.J0();
                        if (r13.S) {
                            r13.o(vuhVar);
                        } else {
                            r13.U0();
                        }
                        h7z.f(r13, x05VarA, ik5.g);
                        h7z.f(r13, q2qVarP, ik5.f);
                        h7z.b(r13, Integer.valueOf(iHashCode), ik5.j);
                        h7z.e(r13, ik5.k);
                        h7z.f(r13, o7lVarF, ik5.d);
                        if (z110Var2.b() == null) {
                            riyVar = riy.Size300;
                        } else {
                            riyVar = riy.Size400;
                        }
                        riyVar2 = riyVar;
                        cpyVarC = z110Var2.c();
                        if (cpyVarC == null) {
                            r13.F0(-1424582858);
                            r13.w(false);
                            r15 = 0;
                        } else {
                            r13.F0(-1424582857);
                            r15 = 0;
                            d(cpyVarC, riyVar2, null, null, 1, r13, 24576, 12);
                            r13.w(false);
                        }
                        cpyVarB = z110Var2.b();
                        if (cpyVarB == null) {
                            r13.F0(-1424345119);
                            r13.w(r15);
                            ufxVar3 = ufxVar2;
                            i11 = i10;
                            z2 = true;
                            r16 = r13;
                        } else {
                            r13.F0(-1424345118);
                            if (z110Var2.c() == null) {
                                r13.F0(-81852282);
                                ufxVar3 = ufxVar2;
                                i11 = i10;
                                d(cpyVarB, riy.Size300, null, ufxVar3, i11, r13, ((i5 << 3) & 7168) | 48 | (i5 & 57344), 4);
                                r13.w(r15);
                                r3 = r15;
                                z2 = true;
                                r14 = r13;
                            } else {
                                ufx ufxVar4 = ufxVar2;
                                int i14 = i10;
                                r13.F0(-81608622);
                                ?? r7 = vlf.u;
                                viy viyVar = viy.Size150;
                                Boolean bool = Boolean.TRUE;
                                tbi tbiVar = new tbi(r15, qbi.b, r15);
                                int i15 = ((i5 << 3) & 7168) | 100884480 | ((i5 << 6) & 3670016);
                                boolean z3 = r15 == true ? 1 : 0;
                                z2 = true;
                                r7.J(cpyVarB, null, null, ufxVar4, viyVar, 2, i14, null, bool, tbiVar, r13, i15, 134);
                                ufxVar3 = ufxVar4;
                                i11 = i14;
                                ?? r17 = r13;
                                r17.w(z3);
                                r3 = z3;
                                r14 = r17;
                            }
                            r14.w(r3);
                            r16 = r14;
                        }
                        r16.w(z2);
                        f4 = f3;
                        ufxVar2 = ufxVar3;
                        i9 = i11;
                        r12 = r16;
                    } else {
                        wceVar.w0();
                        if ((i4 & 2) != 0) {
                            i5 &= -897;
                        }
                    }
                    i10 = i7;
                    wceVar.x();
                    m17 m17VarD2 = z110Var2.d();
                    m8g m8gVar2 = m8g.ExtraLarge;
                    l7l l7lVar2 = l7l.b;
                    u8o.e(m17VarD2, m8gVar2, a930.k(l7lVar2, f3), wceVar, 48, 0);
                    r13 = wceVar;
                    jy9 jy9Var2 = al6.f;
                    o7l o7lVarA2 = jduVar.a(1.0f, l7lVar2, true);
                    x05 x05VarA2 = v05.a(jy9Var2, jy9.o, r13, 6);
                    int iHashCode2 = Long.hashCode(r13.T);
                    q2q q2qVarP2 = r13.p();
                    o7l o7lVarF2 = e78.F(r13, o7lVarA2);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    r13.J0();
                    if (r13.S) {
                        r13.o(vuhVar);
                    } else {
                        r13.U0();
                    }
                    h7z.f(r13, x05VarA2, ik5.g);
                    h7z.f(r13, q2qVarP2, ik5.f);
                    h7z.b(r13, Integer.valueOf(iHashCode2), ik5.j);
                    h7z.e(r13, ik5.k);
                    h7z.f(r13, o7lVarF2, ik5.d);
                    if (z110Var2.b() == null) {
                        riyVar = riy.Size300;
                    } else {
                        riyVar = riy.Size400;
                    }
                    riyVar2 = riyVar;
                    cpyVarC = z110Var2.c();
                    if (cpyVarC == null) {
                        r13.F0(-1424582858);
                        r13.w(false);
                        r15 = 0;
                    } else {
                        r13.F0(-1424582857);
                        r15 = 0;
                        d(cpyVarC, riyVar2, null, null, 1, r13, 24576, 12);
                        r13.w(false);
                    }
                    cpyVarB = z110Var2.b();
                    if (cpyVarB == null) {
                        r13.F0(-1424345119);
                        r13.w(r15);
                        ufxVar3 = ufxVar2;
                        i11 = i10;
                        z2 = true;
                        r16 = r13;
                    } else {
                        r13.F0(-1424345118);
                        if (z110Var2.c() == null) {
                            r13.F0(-81852282);
                            ufxVar3 = ufxVar2;
                            i11 = i10;
                            d(cpyVarB, riy.Size300, null, ufxVar3, i11, r13, ((i5 << 3) & 7168) | 48 | (i5 & 57344), 4);
                            r13.w(r15);
                            r3 = r15;
                            z2 = true;
                            r14 = r13;
                        } else {
                            ufx ufxVar5 = ufxVar2;
                            int i16 = i10;
                            r13.F0(-81608622);
                            ?? r8 = vlf.u;
                            viy viyVar2 = viy.Size150;
                            Boolean bool2 = Boolean.TRUE;
                            tbi tbiVar2 = new tbi(r15, qbi.b, r15);
                            int i17 = ((i5 << 3) & 7168) | 100884480 | ((i5 << 6) & 3670016);
                            boolean z4 = r15 == true ? 1 : 0;
                            z2 = true;
                            r8.J(cpyVarB, null, null, ufxVar5, viyVar2, 2, i16, null, bool2, tbiVar2, r13, i17, 134);
                            ufxVar3 = ufxVar5;
                            i11 = i16;
                            ?? r18 = r13;
                            r18.w(z4);
                            r3 = z4;
                            r14 = r18;
                        }
                        r14.w(r3);
                        r16 = r14;
                    }
                    r16.w(z2);
                    f4 = f3;
                    ufxVar2 = ufxVar3;
                    i9 = i11;
                    r12 = r16;
                } else {
                    wceVar.w0();
                    f4 = f3;
                    i9 = i7;
                    r12 = wceVar;
                }
                f6sVarE = r12.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: c07
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            coj.c(jduVar, z110Var2, ufxVar2, f4, i9, (rk5) obj, p45.i0(i3 | 1), i4);
                            return Unit.a;
                        }
                    };
                }
            }
            i5 |= 24576;
            i7 = i2;
            if ((i5 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i5 & 1, z)) {
                wceVar.y0();
                if ((i3 & 1) != 0) {
                    if ((i4 & 2) != 0) {
                        mx8 mx8Var2 = zfx.a;
                        ufxVar2 = l29.d;
                        i5 &= -897;
                    }
                    if (i13 != 0) {
                        f3 = 1.0f;
                    }
                    if (i6 != 0) {
                        i10 = Integer.MAX_VALUE;
                    } else {
                        i10 = i7;
                    }
                } else {
                    if ((i4 & 2) != 0) {
                        mx8 mx8Var3 = zfx.a;
                        ufxVar2 = l29.d;
                        i5 &= -897;
                    }
                    if (i13 != 0) {
                        f3 = 1.0f;
                    }
                    if (i6 != 0) {
                        i10 = Integer.MAX_VALUE;
                    } else {
                        i10 = i7;
                    }
                }
                wceVar.x();
                m17 m17VarD3 = z110Var2.d();
                m8g m8gVar3 = m8g.ExtraLarge;
                l7l l7lVar3 = l7l.b;
                u8o.e(m17VarD3, m8gVar3, a930.k(l7lVar3, f3), wceVar, 48, 0);
                r13 = wceVar;
                jy9 jy9Var3 = al6.f;
                o7l o7lVarA3 = jduVar.a(1.0f, l7lVar3, true);
                x05 x05VarA3 = v05.a(jy9Var3, jy9.o, r13, 6);
                int iHashCode3 = Long.hashCode(r13.T);
                q2q q2qVarP3 = r13.p();
                o7l o7lVarF3 = e78.F(r13, o7lVarA3);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                r13.J0();
                if (r13.S) {
                    r13.o(vuhVar);
                } else {
                    r13.U0();
                }
                h7z.f(r13, x05VarA3, ik5.g);
                h7z.f(r13, q2qVarP3, ik5.f);
                h7z.b(r13, Integer.valueOf(iHashCode3), ik5.j);
                h7z.e(r13, ik5.k);
                h7z.f(r13, o7lVarF3, ik5.d);
                if (z110Var2.b() == null) {
                    riyVar = riy.Size300;
                } else {
                    riyVar = riy.Size400;
                }
                riyVar2 = riyVar;
                cpyVarC = z110Var2.c();
                if (cpyVarC == null) {
                    r13.F0(-1424582858);
                    r13.w(false);
                    r15 = 0;
                } else {
                    r13.F0(-1424582857);
                    r15 = 0;
                    d(cpyVarC, riyVar2, null, null, 1, r13, 24576, 12);
                    r13.w(false);
                }
                cpyVarB = z110Var2.b();
                if (cpyVarB == null) {
                    r13.F0(-1424345119);
                    r13.w(r15);
                    ufxVar3 = ufxVar2;
                    i11 = i10;
                    z2 = true;
                    r16 = r13;
                } else {
                    r13.F0(-1424345118);
                    if (z110Var2.c() == null) {
                        r13.F0(-81852282);
                        ufxVar3 = ufxVar2;
                        i11 = i10;
                        d(cpyVarB, riy.Size300, null, ufxVar3, i11, r13, ((i5 << 3) & 7168) | 48 | (i5 & 57344), 4);
                        r13.w(r15);
                        r3 = r15;
                        z2 = true;
                        r14 = r13;
                    } else {
                        ufx ufxVar6 = ufxVar2;
                        int i18 = i10;
                        r13.F0(-81608622);
                        ?? r9 = vlf.u;
                        viy viyVar3 = viy.Size150;
                        Boolean bool3 = Boolean.TRUE;
                        tbi tbiVar3 = new tbi(r15, qbi.b, r15);
                        int i19 = ((i5 << 3) & 7168) | 100884480 | ((i5 << 6) & 3670016);
                        boolean z5 = r15 == true ? 1 : 0;
                        z2 = true;
                        r9.J(cpyVarB, null, null, ufxVar6, viyVar3, 2, i18, null, bool3, tbiVar3, r13, i19, 134);
                        ufxVar3 = ufxVar6;
                        i11 = i18;
                        ?? r19 = r13;
                        r19.w(z5);
                        r3 = z5;
                        r14 = r19;
                    }
                    r14.w(r3);
                    r16 = r14;
                }
                r16.w(z2);
                f4 = f3;
                ufxVar2 = ufxVar3;
                i9 = i11;
                r12 = r16;
            } else {
                wceVar.w0();
                f4 = f3;
                i9 = i7;
                r12 = wceVar;
            }
            f6sVarE = r12.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: c07
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        coj.c(jduVar, z110Var2, ufxVar2, f4, i9, (rk5) obj, p45.i0(i3 | 1), i4);
                        return Unit.a;
                    }
                };
            }
        }
        i5 |= 3072;
        f3 = f2;
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 24576) == 0) {
                i7 = i2;
                if (wceVar.f(i7)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i5 |= i8;
            }
            if ((i5 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i5 & 1, z)) {
                wceVar.y0();
                if ((i3 & 1) != 0) {
                    if ((i4 & 2) != 0) {
                        mx8 mx8Var4 = zfx.a;
                        ufxVar2 = l29.d;
                        i5 &= -897;
                    }
                    if (i13 != 0) {
                        f3 = 1.0f;
                    }
                    if (i6 != 0) {
                        i10 = Integer.MAX_VALUE;
                    } else {
                        i10 = i7;
                    }
                } else {
                    if ((i4 & 2) != 0) {
                        mx8 mx8Var5 = zfx.a;
                        ufxVar2 = l29.d;
                        i5 &= -897;
                    }
                    if (i13 != 0) {
                        f3 = 1.0f;
                    }
                    if (i6 != 0) {
                        i10 = Integer.MAX_VALUE;
                    } else {
                        i10 = i7;
                    }
                }
                wceVar.x();
                m17 m17VarD4 = z110Var2.d();
                m8g m8gVar4 = m8g.ExtraLarge;
                l7l l7lVar4 = l7l.b;
                u8o.e(m17VarD4, m8gVar4, a930.k(l7lVar4, f3), wceVar, 48, 0);
                r13 = wceVar;
                jy9 jy9Var4 = al6.f;
                o7l o7lVarA4 = jduVar.a(1.0f, l7lVar4, true);
                x05 x05VarA4 = v05.a(jy9Var4, jy9.o, r13, 6);
                int iHashCode4 = Long.hashCode(r13.T);
                q2q q2qVarP4 = r13.p();
                o7l o7lVarF4 = e78.F(r13, o7lVarA4);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                r13.J0();
                if (r13.S) {
                    r13.o(vuhVar);
                } else {
                    r13.U0();
                }
                h7z.f(r13, x05VarA4, ik5.g);
                h7z.f(r13, q2qVarP4, ik5.f);
                h7z.b(r13, Integer.valueOf(iHashCode4), ik5.j);
                h7z.e(r13, ik5.k);
                h7z.f(r13, o7lVarF4, ik5.d);
                if (z110Var2.b() == null) {
                    riyVar = riy.Size300;
                } else {
                    riyVar = riy.Size400;
                }
                riyVar2 = riyVar;
                cpyVarC = z110Var2.c();
                if (cpyVarC == null) {
                    r13.F0(-1424582858);
                    r13.w(false);
                    r15 = 0;
                } else {
                    r13.F0(-1424582857);
                    r15 = 0;
                    d(cpyVarC, riyVar2, null, null, 1, r13, 24576, 12);
                    r13.w(false);
                }
                cpyVarB = z110Var2.b();
                if (cpyVarB == null) {
                    r13.F0(-1424345119);
                    r13.w(r15);
                    ufxVar3 = ufxVar2;
                    i11 = i10;
                    z2 = true;
                    r16 = r13;
                } else {
                    r13.F0(-1424345118);
                    if (z110Var2.c() == null) {
                        r13.F0(-81852282);
                        ufxVar3 = ufxVar2;
                        i11 = i10;
                        d(cpyVarB, riy.Size300, null, ufxVar3, i11, r13, ((i5 << 3) & 7168) | 48 | (i5 & 57344), 4);
                        r13.w(r15);
                        r3 = r15;
                        z2 = true;
                        r14 = r13;
                    } else {
                        ufx ufxVar7 = ufxVar2;
                        int i110 = i10;
                        r13.F0(-81608622);
                        ?? r10 = vlf.u;
                        viy viyVar4 = viy.Size150;
                        Boolean bool4 = Boolean.TRUE;
                        tbi tbiVar4 = new tbi(r15, qbi.b, r15);
                        int i111 = ((i5 << 3) & 7168) | 100884480 | ((i5 << 6) & 3670016);
                        boolean z6 = r15 == true ? 1 : 0;
                        z2 = true;
                        r10.J(cpyVarB, null, null, ufxVar7, viyVar4, 2, i110, null, bool4, tbiVar4, r13, i111, 134);
                        ufxVar3 = ufxVar7;
                        i11 = i110;
                        ?? r110 = r13;
                        r110.w(z6);
                        r3 = z6;
                        r14 = r110;
                    }
                    r14.w(r3);
                    r16 = r14;
                }
                r16.w(z2);
                f4 = f3;
                ufxVar2 = ufxVar3;
                i9 = i11;
                r12 = r16;
            } else {
                wceVar.w0();
                f4 = f3;
                i9 = i7;
                r12 = wceVar;
            }
            f6sVarE = r12.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: c07
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        coj.c(jduVar, z110Var2, ufxVar2, f4, i9, (rk5) obj, p45.i0(i3 | 1), i4);
                        return Unit.a;
                    }
                };
            }
        }
        i5 |= 24576;
        i7 = i2;
        if ((i5 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i5 & 1, z)) {
            wceVar.y0();
            if ((i3 & 1) != 0) {
                if ((i4 & 2) != 0) {
                    mx8 mx8Var6 = zfx.a;
                    ufxVar2 = l29.d;
                    i5 &= -897;
                }
                if (i13 != 0) {
                    f3 = 1.0f;
                }
                if (i6 != 0) {
                    i10 = Integer.MAX_VALUE;
                } else {
                    i10 = i7;
                }
            } else {
                if ((i4 & 2) != 0) {
                    mx8 mx8Var7 = zfx.a;
                    ufxVar2 = l29.d;
                    i5 &= -897;
                }
                if (i13 != 0) {
                    f3 = 1.0f;
                }
                if (i6 != 0) {
                    i10 = Integer.MAX_VALUE;
                } else {
                    i10 = i7;
                }
            }
            wceVar.x();
            m17 m17VarD5 = z110Var2.d();
            m8g m8gVar5 = m8g.ExtraLarge;
            l7l l7lVar5 = l7l.b;
            u8o.e(m17VarD5, m8gVar5, a930.k(l7lVar5, f3), wceVar, 48, 0);
            r13 = wceVar;
            jy9 jy9Var5 = al6.f;
            o7l o7lVarA5 = jduVar.a(1.0f, l7lVar5, true);
            x05 x05VarA5 = v05.a(jy9Var5, jy9.o, r13, 6);
            int iHashCode5 = Long.hashCode(r13.T);
            q2q q2qVarP5 = r13.p();
            o7l o7lVarF5 = e78.F(r13, o7lVarA5);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            r13.J0();
            if (r13.S) {
                r13.o(vuhVar);
            } else {
                r13.U0();
            }
            h7z.f(r13, x05VarA5, ik5.g);
            h7z.f(r13, q2qVarP5, ik5.f);
            h7z.b(r13, Integer.valueOf(iHashCode5), ik5.j);
            h7z.e(r13, ik5.k);
            h7z.f(r13, o7lVarF5, ik5.d);
            if (z110Var2.b() == null) {
                riyVar = riy.Size300;
            } else {
                riyVar = riy.Size400;
            }
            riyVar2 = riyVar;
            cpyVarC = z110Var2.c();
            if (cpyVarC == null) {
                r13.F0(-1424582858);
                r13.w(false);
                r15 = 0;
            } else {
                r13.F0(-1424582857);
                r15 = 0;
                d(cpyVarC, riyVar2, null, null, 1, r13, 24576, 12);
                r13.w(false);
            }
            cpyVarB = z110Var2.b();
            if (cpyVarB == null) {
                r13.F0(-1424345119);
                r13.w(r15);
                ufxVar3 = ufxVar2;
                i11 = i10;
                z2 = true;
                r16 = r13;
            } else {
                r13.F0(-1424345118);
                if (z110Var2.c() == null) {
                    r13.F0(-81852282);
                    ufxVar3 = ufxVar2;
                    i11 = i10;
                    d(cpyVarB, riy.Size300, null, ufxVar3, i11, r13, ((i5 << 3) & 7168) | 48 | (i5 & 57344), 4);
                    r13.w(r15);
                    r3 = r15;
                    z2 = true;
                    r14 = r13;
                } else {
                    ufx ufxVar8 = ufxVar2;
                    int i112 = i10;
                    r13.F0(-81608622);
                    ?? r11 = vlf.u;
                    viy viyVar5 = viy.Size150;
                    Boolean bool5 = Boolean.TRUE;
                    tbi tbiVar5 = new tbi(r15, qbi.b, r15);
                    int i113 = ((i5 << 3) & 7168) | 100884480 | ((i5 << 6) & 3670016);
                    boolean z7 = r15 == true ? 1 : 0;
                    z2 = true;
                    r11.J(cpyVarB, null, null, ufxVar8, viyVar5, 2, i112, null, bool5, tbiVar5, r13, i113, 134);
                    ufxVar3 = ufxVar8;
                    i11 = i112;
                    ?? r111 = r13;
                    r111.w(z7);
                    r3 = z7;
                    r14 = r111;
                }
                r14.w(r3);
                r16 = r14;
            }
            r16.w(z2);
            f4 = f3;
            ufxVar2 = ufxVar3;
            i9 = i11;
            r12 = r16;
        } else {
            wceVar.w0();
            f4 = f3;
            i9 = i7;
            r12 = wceVar;
        }
        f6sVarE = r12.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: c07
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    coj.c(jduVar, z110Var2, ufxVar2, f4, i9, (rk5) obj, p45.i0(i3 | 1), i4);
                    return Unit.a;
                }
            };
        }
    }

    public static final void d(cpy cpyVar, riy riyVar, o7l o7lVar, ufx ufxVar, int i2, rk5 rk5Var, int i3, int i4) {
        int i5;
        ufx ufxVar2;
        wce wceVar;
        o7l o7lVar2;
        ufx ufxVar3;
        ufx ufxVar4;
        o7l o7lVar3;
        riyVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-438845041);
        if ((i3 & 6) == 0) {
            i5 = (wceVar2.h(cpyVar) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= wceVar2.f(riyVar.ordinal()) ? 32 : 16;
        }
        int i6 = i5 | 384;
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                ufxVar2 = ufxVar;
                int i7 = wceVar2.h(ufxVar2) ? 2048 : 1024;
                i6 |= i7;
            } else {
                ufxVar2 = ufxVar;
            }
            i6 |= i7;
        } else {
            ufxVar2 = ufxVar;
        }
        if ((i3 & 24576) == 0) {
            i6 |= wceVar2.f(i2) ? 16384 : 8192;
        }
        if (wceVar2.t0(i6 & 1, (i6 & 9363) != 9362)) {
            wceVar2.y0();
            if ((i3 & 1) == 0 || wceVar2.R()) {
                if ((i4 & 8) != 0) {
                    mx8 mx8Var = zfx.a;
                    ufxVar2 = l29.d;
                    i6 &= -7169;
                }
                ufxVar4 = ufxVar2;
                o7lVar3 = l7l.b;
            } else {
                wceVar2.w0();
                if ((i4 & 8) != 0) {
                    i6 &= -7169;
                }
                o7lVar3 = o7lVar;
                ufxVar4 = ufxVar2;
            }
            wceVar2.x();
            wceVar = wceVar2;
            vlf.u.y(cpyVar, o7lVar3, null, ufxVar4, riyVar, null, new tbi(0, qbi.b, 0), 2, i2, Boolean.TRUE, wceVar, (i6 & 14) | 817889280 | ((i6 >> 3) & SyslogConstants.LOG_ALERT) | (i6 & 7168) | ((i6 << 9) & 57344) | ((i6 << 12) & 234881024), 0, 36);
            o7lVar2 = o7lVar3;
            ufxVar3 = ufxVar4;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
            ufxVar3 = ufxVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d07(cpyVar, riyVar, o7lVar2, ufxVar3, i2, i3, i4);
        }
    }

    public static final void e(v48 v48Var, o7l o7lVar, rk5 rk5Var, int i2) {
        v48Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1193499352);
        int i3 = (wceVar.h(v48Var) ? 4 : 2) | i2 | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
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
            vlf.u.y(v48Var.getTitle(), ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, y29.E, 7), null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
            if (v48Var instanceof r48) {
                wceVar.F0(-1005360504);
                doj.f((r48) v48Var, null, wceVar, i3 & 14);
                wceVar.w(false);
            } else {
                if (!(v48Var instanceof u48)) {
                    throw yjx.p(wceVar, -1005362998, false);
                }
                wceVar.F0(-1005357242);
                yqk.a((u48) v48Var, null, wceVar, i3 & 14);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lk7(v48Var, o7lVar, i2, (byte) 4);
        }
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
    public static final void f(yi10 yi10Var, Function0 function0, Function0 function1, rk5 rk5Var, int i2) {
        int i3;
        boolean z;
        ss4 ss4Var = ss4.i;
        yi10Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-804020534);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(yi10Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            boolean z2 = yi10Var instanceof qi10;
            byte b2 = 9;
            pk5 pk5Var = qk5.a;
            if (z2) {
                wceVar.F0(457139320);
                qi10 qi10Var = (qi10) yi10Var;
                apy apyVarF = dpy.f(qi10Var.a);
                apy apyVarF2 = dpy.f(qi10Var.b);
                bpy bpyVar = new bpy(R.string.pro_upsell_error_purchasing_button_dialog);
                z = (i3 & 896) == 256;
                Object objO0 = wceVar.o0();
                if (z || objO0 == pk5Var) {
                    objO0 = new hua(function1, (byte) 0);
                    wceVar.R0(objO0);
                }
                ss4Var.k(apyVarF, new tb60(bpyVar, (Function0) objO0), null, apyVarF2, null, function1, null, null, wceVar, (i3 << 9) & 458752, 212);
                wceVar = wceVar;
                wceVar.w(false);
            } else if (yi10Var instanceof hi10) {
                bpy bpyVarH = yjx.h(457638482, R.string.pro_upsell_error_purchasing_dialog_title, wceVar);
                bpy bpyVar2 = new bpy(R.string.pro_upsell_error_purchasing_message);
                bpy bpyVar3 = new bpy(R.string.pro_upsell_error_purchasing_button_dialog);
                int i4 = i3 & SyslogConstants.LOG_ALERT;
                boolean z3 = i4 == 32;
                Object objO1 = wceVar.o0();
                if (z3 || objO1 == pk5Var) {
                    objO1 = new hua(function0, (byte) 1);
                    wceVar.R0(objO1);
                }
                tb60 tb60Var = new tb60(bpyVar3, (Function0) objO1);
                z = i4 == 32;
                Object objO2 = wceVar.o0();
                if (z || objO2 == pk5Var) {
                    objO2 = new hua(function0, (byte) 2);
                    wceVar.R0(objO2);
                }
                ss4Var.k(bpyVarH, tb60Var, null, bpyVar2, null, (Function0) objO2, null, null, wceVar, 0, 212);
                wceVar = wceVar;
                wceVar.w(false);
            } else if (yi10Var instanceof vi10) {
                ss4Var.e(yjx.h(458188298, R.string.pro_upsell_remind_me_offline_title, wceVar), null, new bpy(R.string.pro_upsell_remind_me_message), null, szr.K(-2007858872, wceVar, new zw(function1, b2)), null, null, function1, null, null, wceVar, ((i3 << 15) & 29360128) | 24576, 0, 874);
                wceVar.w(false);
            } else if (yi10Var instanceof ii10) {
                wceVar.F0(458883380);
                boolean z4 = ((i3 & 896) == 256) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
                Object objO3 = wceVar.o0();
                if (z4 || objO3 == pk5Var) {
                    objO3 = new z87(function0, function1, (byte) 6);
                    wceVar.R0(objO3);
                }
                Function0 function2 = (Function0) objO3;
                ss4Var.e(new bpy(R.string.pro_upsell_logout_needed_title), null, new bpy(R.string.pro_upsell_logout_needed_message), null, szr.K(1584512585, wceVar, new zw(function2, (byte) 10)), null, null, function2, null, null, wceVar, 24576, 0, 874);
                wceVar.w(false);
            } else if (yi10Var instanceof wi10) {
                ss4Var.s(yjx.h(459757518, R.string.pro_upsell_remind_me_confirmation_title, wceVar), null, new bpy(R.string.pro_upsell_remind_me_confirmation_message), null, function1, null, null, wceVar, (i3 << 6) & 57344, 106);
                wceVar.w(false);
            } else if (yi10Var instanceof ji10) {
                bpy bpyVarH2 = yjx.h(460145855, R.string.pro_upsell_remind_me_offline_title, wceVar);
                bpy bpyVar4 = new bpy(R.string.pro_upsell_remind_me_message);
                bpy bpyVar5 = new bpy(R.string.pro_upsell_remind_me_button);
                int i5 = i3 & 896;
                boolean z5 = ((i3 & SyslogConstants.LOG_ALERT) == 32) | (i5 == 256);
                Object objO4 = wceVar.o0();
                if (z5 || objO4 == pk5Var) {
                    objO4 = new z87(function0, function1, (byte) 7);
                    wceVar.R0(objO4);
                }
                tb60 tb60Var2 = new tb60(bpyVar5, (Function0) objO4);
                bpy bpyVar6 = new bpy(R.string.cancel);
                boolean z6 = i5 == 256;
                Object objO5 = wceVar.o0();
                if (z6 || objO5 == pk5Var) {
                    objO5 = new aj(function1, (byte) 25);
                    wceVar.R0(objO5);
                }
                ss4Var.a(bpyVarH2, tb60Var2, new tb60(bpyVar6, (Function0) objO5), null, null, bpyVar4, null, function1, null, null, wceVar, (i3 << 15) & 29360128, 0, 856);
                wceVar.w(false);
            } else {
                boolean z7 = yi10Var instanceof xi10;
                if (z7 || yi10Var.equals(fi10.INSTANCE)) {
                    int i6 = i3;
                    wceVar.F0(460995286);
                    bpy bpyVar7 = z7 ? new bpy(R.string.satellite_warning_header) : new bpy(R.string.bandwidth_warning_header);
                    bpy bpyVar8 = new bpy(R.string.satellite_purchase_error_body);
                    bpy bpyVar9 = new bpy(R.string.pro_upsell_remind_me_button);
                    int i7 = i6 & 896;
                    boolean z8 = ((i6 & SyslogConstants.LOG_ALERT) == 32) | (i7 == 256);
                    Object objO6 = wceVar.o0();
                    if (z8 || objO6 == pk5Var) {
                        objO6 = new z87(function0, function1, (byte) 5);
                        wceVar.R0(objO6);
                    }
                    tb60 tb60Var3 = new tb60(bpyVar9, (Function0) objO6);
                    bpy bpyVar10 = new bpy(R.string.cancel);
                    boolean z9 = i7 == 256;
                    Object objO7 = wceVar.o0();
                    if (z9 || objO7 == pk5Var) {
                        objO7 = new aj(function1, (byte) 27);
                        wceVar.R0(objO7);
                    }
                    ss4Var.a(bpyVar7, tb60Var3, new tb60(bpyVar10, (Function0) objO7), null, null, bpyVar8, null, function1, null, null, wceVar, (i6 << 15) & 29360128, 0, 856);
                    wceVar.w(false);
                } else if (yi10Var instanceof ti10) {
                    wceVar.F0(461983504);
                    ti10 ti10Var = (ti10) yi10Var;
                    apy apyVarF3 = dpy.f(ti10Var.a);
                    apy apyVarF4 = dpy.f(ti10Var.b);
                    apy apyVarF5 = dpy.f(ti10Var.c);
                    int i8 = i3 & 896;
                    boolean z10 = (i8 == 256) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
                    Object objO8 = wceVar.o0();
                    if (z10 || objO8 == pk5Var) {
                        objO8 = new z87(function0, function1, (byte) 8);
                        wceVar.R0(objO8);
                    }
                    tb60 tb60Var4 = new tb60(apyVarF5, (Function0) objO8);
                    apy apyVarF6 = dpy.f(ti10Var.d);
                    boolean z11 = i8 == 256;
                    Object objO9 = wceVar.o0();
                    if (z11 || objO9 == pk5Var) {
                        objO9 = new aj(function1, (byte) 28);
                        wceVar.R0(objO9);
                    }
                    ss4Var.a(apyVarF3, tb60Var4, new tb60(apyVarF6, (Function0) objO9), null, null, apyVarF4, null, function1, null, null, wceVar, (i3 << 15) & 29360128, 0, 856);
                    wceVar.w(false);
                } else {
                    int i9 = i3;
                    if (!(yi10Var instanceof ni10)) {
                        throw yjx.p(wceVar, 430391078, false);
                    }
                    wceVar.F0(462760240);
                    ni10 ni10Var = (ni10) yi10Var;
                    apy apyVarF7 = dpy.f(ni10Var.a);
                    apy apyVarF8 = dpy.f(ni10Var.b);
                    apy apyVarF9 = dpy.f(ni10Var.c);
                    int i10 = i9 & 896;
                    boolean z12 = ((i9 & SyslogConstants.LOG_ALERT) == 32) | (i10 == 256);
                    Object objO10 = wceVar.o0();
                    if (z12 || objO10 == pk5Var) {
                        objO10 = new z87(function0, function1, (byte) 9);
                        wceVar.R0(objO10);
                    }
                    tb60 tb60Var5 = new tb60(apyVarF9, (Function0) objO10);
                    apy apyVarF10 = dpy.f(ni10Var.d);
                    boolean z13 = i10 == 256;
                    Object objO11 = wceVar.o0();
                    if (z13 || objO11 == pk5Var) {
                        objO11 = new aj(function1, (byte) 29);
                        wceVar.R0(objO11);
                    }
                    ss4Var.a(apyVarF7, tb60Var5, new tb60(apyVarF10, (Function0) objO11), null, null, apyVarF8, null, function1, null, null, wceVar, (i9 << 15) & 29360128, 0, 856);
                    wceVar.w(false);
                }
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x0a((Object) yi10Var, (Object) function0, (Object) function1, i2, (byte) 2);
        }
    }

    public static final void g(boolean z, Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar;
        Pair pair;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(2021121086);
        int i3 = (wceVar2.i(z) ? 4 : 2) | i2 | (wceVar2.j(function0) ? 32 : 16);
        boolean z2 = false;
        if (wceVar2.t0(i3 & 1, (i3 & 19) != 18)) {
            if (z) {
                mx8 mx8Var = mx8.a;
                pair = new Pair(lx8.o, Integer.valueOf(R.string.trail_advanced_conditions_parameter_list_show_less_button));
            } else {
                mx8 mx8Var2 = mx8.a;
                pair = new Pair(lx8.n, Integer.valueOf(R.string.trail_advanced_conditions_parameter_list_show_more_button));
            }
            x8g x8gVar = (x8g) pair.b;
            int iIntValue = ((Number) pair.c).intValue();
            o7l o7lVarC = b.c(hzg.i(l7l.b, pwt.b(y29.l)), false, null, null, function0, 15);
            idu iduVarA = hdu.a(new j42(y29.E, true, new b31((byte) 25)), jy9.m, wceVar2, 48);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarC);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            l(x8gVar, wceVar2, 0);
            vlf.u.I(new bpy(iIntValue), null, null, null, uiy.Size200, 0, 0, null, null, null, wceVar2, 24576, 0, 1006);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cq5(z, function0, i2, z2);
        }
    }

    public static final void h(bpy bpyVar, x8g x8gVar, boolean z, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        long jD;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1339746559);
        int i3 = i2 | (wceVar.h(bpyVar) ? 4 : 2) | (wceVar.h(x8gVar) ? 32 : 16) | (wceVar.i(z) ? 256 : 128) | (wceVar.j(function0) ? 2048 : 1024) | 24576;
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            if (z) {
                wceVar.F0(-741139197);
                mx8 mx8Var = zfx.a;
                jD = cz8.d.d(wceVar);
                wceVar.w(false);
            } else {
                wceVar.F0(-741069602);
                mx8 mx8Var2 = zfx.a;
                jD = gz8.d.d(wceVar);
                wceVar.w(false);
            }
            l7l l7lVar = l7l.b;
            o7l o7lVarN = yg8.n(phw.e(l7lVar, 1.0f), py8.d.d(wceVar), bb20.k);
            float f2 = y29.m;
            o7l o7lVarC = b.c(uq50.m(hzg.i(o7lVarN, pwt.b(f2)), 1.0f, jD, pwt.b(f2)), false, null, null, function0, 15);
            float f3 = y29.D;
            float f4 = y29.E;
            o7l o7lVarG0 = ut3.G0(o7lVarC, f3, f4);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ofj.p.o(x8gVar, null, null, null, null, wceVar, ((i3 >> 3) & 14) | 48, 28);
            e78.d(wceVar, phw.r(l7lVar, f4));
            vlf.u.J(bpyVar, null, null, null, viy.Size200, 0, 0, null, null, null, wceVar, (i3 & 14) | 24576, 1006);
            wceVar = wceVar;
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wk((Object) bpyVar, (Object) x8gVar, z, (b4e) function0, (Object) o7lVar2, i2, (byte) 7);
        }
    }

    public static final void i(o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1920523068);
        byte b2 = 4;
        int i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            owt owtVar = qdv.a;
            elv elvVar = elv.q;
            tfg tfgVarG = isg.G(new mbv(new apy("")));
            o7l o7lVarH0 = ut3.H0(phw.e(o7lVar, 1.0f), 24.0f, 0.0f, 2);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarH0, py8.d.d(wceVar), pwt.b(24.0f));
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new m1e(b2);
                wceVar.R0(objO0);
            }
            elvVar.N(tfgVarG, 0, (Function1) objO0, o7lVarN, false, true, false, null, wceVar, 197040, 208);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zrd(o7lVar, i2, b2);
        }
    }

    public static final void j(g2o g2oVar, zy zyVar, gh5 gh5Var, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1090171650);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar.h(g2oVar) : wceVar.j(g2oVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(zyVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(gh5Var) ? 256 : 128;
        }
        boolean z = true;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            boolean z2 = (i3 & SyslogConstants.LOG_ALERT) == 32;
            if ((i3 & 14) != 4 && ((i3 & 8) == 0 || !wceVar.h(g2oVar))) {
                z = false;
            }
            boolean z3 = z2 | z;
            Object objO0 = wceVar.o0();
            if (z3 || objO0 == qk5.a) {
                objO0 = new ohf(zyVar, g2oVar);
                wceVar.R0(objO0);
            }
            o81.a((ohf) objO0, null, new fwq(false, pav.Inherit, false), gh5Var, wceVar, ((i3 << 3) & 7168) | 384, 2);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe((Object) g2oVar, (Object) zyVar, (Object) gh5Var, i2, (byte) 4);
        }
    }

    public static final void k(ylt yltVar, Function0 function0, rk5 rk5Var, int i2) {
        long jD;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1740598724);
        int i3 = (wceVar.h(yltVar) ? 4 : 2) | i2 | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            boolean z = yltVar.b;
            int i4 = yltVar.a;
            String strD0 = uq50.d0(wceVar, z ? R.string.review_unmark_helpful : R.string.review_mark_helpful);
            String strV = uq50.V(R.plurals.review_helpful_count_content_description, i4, new Object[]{Integer.valueOf(i4)}, wceVar);
            bx9 bx9Var = lvg.a;
            q4l q4lVar = q4l.c;
            owt owtVar = pwt.a;
            o7l o7lVarI = hzg.i(q4lVar, owtVar);
            if (!yltVar.c) {
                o7lVarI = b.c(o7lVarI, false, strD0, new put(0), function0, 9);
            }
            o7l o7lVarK = a930.k(o7lVarI, yltVar.d);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarK);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            boolean zH = wceVar.h(strV);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new zac(strV, HttpConstants.CR);
                wceVar.R0(objO0);
            }
            o7l o7lVarB = yhv.b(l7l.b, (Function1) objO0);
            y29 y29Var = y29.a;
            if (z) {
                wceVar.F0(-2052708052);
                mx8 mx8Var = zfx.a;
                jD = cz8.d.d(wceVar);
                wceVar.w(false);
            } else {
                wceVar.F0(-2052606713);
                mx8 mx8Var2 = zfx.a;
                jD = gz8.d.d(wceVar);
                wceVar.w(false);
            }
            o7l o7lVarM = uq50.m(o7lVarB, 1.0f, jD, owtVar);
            float f2 = y29.D;
            float f3 = y29.C;
            o7l o7lVarG0 = ut3.G0(o7lVarM, f2, f3);
            idu iduVarA = hdu.a(new j42(f3, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarG0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var3 = mx8.a;
            ofjVar.a(hx8.k, z ? a9g.b : c9g.b, null, null, m8g.Small, null, wceVar, 24960, 40);
            vlf.u.I(dpy.f(String.valueOf(i4)), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
            wceVar = wceVar;
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ydc(yltVar, function0, i2, (byte) 20);
        }
    }

    public static final void l(x8g x8gVar, rk5 rk5Var, int i2) {
        x8g x8gVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(310600650);
        int i3 = (wceVar.h(x8gVar) ? 4 : 2) | i2;
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            owt owtVarB = pwt.b(y29.l);
            l7l l7lVar = l7l.b;
            o7l o7lVarI = hzg.i(l7lVar, owtVarB);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarI, ry8.d.d(wceVar), bb20.k);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            x8gVar2 = x8gVar;
            ofj.p.o(x8gVar2, null, ut3.F0(l7lVar, y29.D), m8g.Medium, null, wceVar, (i3 & 14) | 3120, 16);
            wceVar.w(true);
        } else {
            x8gVar2 = x8gVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new uv1(x8gVar2, i2, b2);
        }
    }

    public static final void m(doh dohVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        Function0 function1 = function0;
        dohVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(158830495);
        int i3 = i2 | (wceVar.h(dohVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            ks ksVarL = doj.L(f7w.MidExpanded, wceVar, 0);
            chg chgVar = chg.d;
            boolean z = (i3 & 14) == 4;
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            boolean z2 = z | (i4 == 32);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new uxd((Object) dohVar, (Object) function1, (byte) 22);
                wceVar.R0(objO0);
            }
            l7l l7lVar = l7l.b;
            chgVar.d(true, ksVarL, function1, l7lVar, null, null, null, null, (Function1) objO0, wceVar, ((i3 << 3) & 896) | 3078, 240);
            function1 = function1;
            boolean z3 = i4 == 32;
            Object objO1 = wceVar.o0();
            if (z3 || objO1 == pk5Var) {
                objO1 = new hua(function1, (byte) 17);
                wceVar.R0(objO1);
            }
            yg8.b(0, 1, wceVar, (Function0) objO1, false);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new boh(dohVar, function1, o7lVar2, i2, (byte) 1);
        }
    }

    public static final void n(w5x w5xVar, Function1 function1, rk5 rk5Var, int i2) {
        w5xVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1596727728);
        int i3 = (wceVar.h(w5xVar) ? 4 : 2) | i2 | (wceVar.j(function1) ? 32 : 16);
        if (!wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            wceVar.w0();
        } else if (((nci) w5xVar.getValue()).a.b.isEmpty()) {
            wceVar.F0(-1352214510);
            wceVar.w(false);
        } else {
            wceVar.F0(-1352747865);
            nci nciVar = (nci) w5xVar.getValue();
            boolean z = ((i3 & 14) == 4) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new d90(function1, w5xVar, null, (byte) 9);
                wceVar.R0(objO0);
            }
            f6j.b(nciVar, (y3e) objO0, wceVar, 0);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new voh(w5xVar, function1, i2, (byte) 7);
        }
    }

    public static final void o(dq5 dq5Var, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1153985930);
        int i3 = i2 | (wceVar.h(dq5Var) ? 4 : 2);
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            byte b2 = 25;
            idu iduVarA = hdu.a(new j42(y29.E, true, new b31(b2)), jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            l(dq5Var.c, wceVar, 0);
            x05 x05VarA = v05.a(new j42(4.0f, true, new b31(b2)), jy9.o, wceVar, 6);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            apy apyVar = dq5Var.a;
            mx8 mx8Var = zfx.a;
            vlfVar.I(apyVar, null, null, o29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            vlfVar.C(dq5Var.b, tiy.Size200, null, null, null, null, 0, 0, null, wceVar, 48, 0, 1020);
            wceVar = wceVar;
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0(dq5Var, i2, (byte) 24);
        }
    }

    public static final void p(final g2o g2oVar, final boolean z, final fat fatVar, final boolean z2, long j, final float f2, final o7l o7lVar, rk5 rk5Var, final int i2) {
        int i3;
        long j2;
        int i4;
        long j3;
        boolean z3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-466280168);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar.h(g2oVar) : wceVar.j(g2oVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.f(fatVar.ordinal()) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.i(z2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= 8192;
        }
        if ((1572864 & i2) == 0) {
            i3 |= wceVar.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (533651 & i3) != 533650)) {
            wceVar.y0();
            if ((i2 & 1) == 0 || wceVar.R()) {
                i4 = i3 & (-57345);
                j3 = 9205357640488583168L;
            } else {
                wceVar.w0();
                i4 = i3 & (-57345);
                j3 = j;
            }
            wceVar.x();
            if (z) {
                liv livVar = egv.a;
                z3 = (fatVar == fat.Ltr && !z2) || (fatVar == fat.Rtl && z2);
            } else {
                liv livVar2 = egv.a;
                z3 = (fatVar != fat.Ltr || z2) && !(fatVar == fat.Rtl && z2);
            }
            ha3 ha3Var = z3 ? pjf.c : pjf.b;
            int i5 = i4 & 14;
            boolean zI = ((i4 & SyslogConstants.LOG_ALERT) == 32) | (i5 == 4 || ((i4 & 8) != 0 && wceVar.j(g2oVar))) | wceVar.i(z3);
            Object objO0 = wceVar.o0();
            if (zI || objO0 == qk5.a) {
                objO0 = new v81(g2oVar, z, z3, b2);
                wceVar.R0(objO0);
            }
            long j4 = j3;
            ha3 ha3Var2 = ha3Var;
            j2 = j4;
            j(g2oVar, ha3Var2, szr.K(1365123137, wceVar, new w81((zj20) wceVar.n(lm5.t), j2, z3, yhv.c(o7lVar, false, (Function1) objO0), g2oVar)), wceVar, i5 | 384);
        } else {
            wceVar.w0();
            j2 = j;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final long j5 = j2;
            f6sVarE.d = new Function2() { // from class: x81
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    coj.p(g2oVar, z, fatVar, z2, j5, f2, o7lVar, (rk5) obj, p45.i0(i2 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void q(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0, boolean z) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2111672474);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | (wceVar.j(function0) ? 32 : 16) | (wceVar.i(z) ? 256 : 128);
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            liv livVar = egv.a;
            e78.d(wceVar, e78.p(phw.o(o7lVar, 25.0f, 25.0f), new tl(function0, z)));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new a91(i2, o7lVar, function0, z);
        }
    }

    public static final o7l r(o7l o7lVar, ks ksVar, ycq ycqVar) {
        o7lVar.getClass();
        return vbh.S(o7lVar, new vr(ycqVar, ksVar, (byte) 1));
    }

    public static final double s(double d2) {
        double dPow = Math.pow(10.0d, 3.0d);
        return Math.rint(d2 * dPow) / dPow;
    }

    public static final o7l t(o7l o7lVar, ks ksVar, t6w t6wVar) {
        o7lVar.getClass();
        int iA = t6wVar.a(ksVar.k());
        o7l o7lVarB = l7l.b;
        if (iA == 0) {
            o7lVarB = yhv.b(o7lVarB, new z9((byte) 18));
        }
        return vbh.S(o7lVar.d(o7lVarB), new vr(t6wVar, ksVar, (byte) 0));
    }

    public static final Map u(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            p5f p5fVar = (p5f) it.next();
            r2k r2kVar = p5fVar.a;
            q2k q2kVar = r2kVar instanceof q2k ? (q2k) r2kVar : null;
            Pair pair = q2kVar != null ? new Pair(q2kVar.getOverlayType(), p5fVar) : null;
            if (pair != null) {
                arrayList2.add(pair);
            }
        }
        return sjk.l(arrayList2);
    }

    public static final long v(float f2, float f3, float[] fArr) {
        int iM;
        float f4 = (f2 - 0.0f) * 3.0f;
        float f5 = (f3 - f2) * 3.0f;
        float f6 = (1.0f - f3) * 3.0f;
        double d2 = f4;
        double d3 = f5;
        double d4 = f6;
        double d5 = d3 * 2.0d;
        double d6 = (d2 - d5) + d4;
        if (d6 == 0.0d) {
            iM = d3 == d4 ? 0 : M((float) ((d5 - d4) / (d5 - (d4 * 2.0d))), fArr, 0);
        } else {
            double d7 = -Math.sqrt((d3 * d3) - (d4 * d2));
            double d8 = (-d2) + d3;
            int iM2 = M((float) ((-(d7 + d8)) / d6), fArr, 0);
            iM = M((float) ((d7 - d8) / d6), fArr, iM2) + iM2;
            if (iM > 1) {
                float f7 = fArr[0];
                float f8 = fArr[1];
                if (f7 > f8) {
                    fArr[0] = f8;
                    fArr[1] = f7;
                } else if (f7 == f8) {
                    iM--;
                }
            }
        }
        float f9 = (f5 - f4) * 2.0f;
        int iM3 = M((-f9) / (((f6 - f5) * 2.0f) - f9), fArr, iM) + iM;
        float fMin = Math.min(0.0f, 1.0f);
        float fMax = Math.max(0.0f, 1.0f);
        for (int i2 = 0; i2 < iM3; i2++) {
            float f10 = fArr[i2];
            float f11 = (((((((((f2 - f3) * 3.0f) + 1.0f) - 0.0f) * f10) + (((f3 - (f2 * 2.0f)) + 0.0f) * 3.0f)) * f10) + f4) * f10) + 0.0f;
            fMin = Math.min(fMin, f11);
            fMax = Math.max(fMax, f11);
        }
        return (((long) Float.floatToRawIntBits(fMin)) << 32) | (((long) Float.floatToRawIntBits(fMax)) & 4294967295L);
    }

    public static boolean w(Object obj, Object[] objArr) {
        int length = objArr != null ? objArr.length : 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (al6.o0(objArr[i2], obj)) {
                if (i2 >= 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static i5c x(nhj nhjVar, ut2 ut2Var, b1v b1vVar) {
        return new i5c(nhjVar, ut2Var, b1vVar);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    public static final l61 y(jt3 jt3Var, float f2) {
        int iCeil = ((int) Math.ceil(f2)) * 2;
        l61 l61VarF = oy2.G;
        d31 d31VarA = oy2.H;
        m74 m74Var = oy2.I;
        if (l61VarF == null || d31VarA == null) {
            l61VarF = eo1.f(iCeil, iCeil, 1, 24);
            oy2.G = l61VarF;
            d31VarA = e31.a(l61VarF);
            oy2.H = d31VarA;
        } else {
            Bitmap bitmap = l61VarF.a;
            if (iCeil > bitmap.getWidth() || iCeil > bitmap.getHeight()) {
                l61VarF = eo1.f(iCeil, iCeil, 1, 24);
                oy2.G = l61VarF;
                d31VarA = e31.a(l61VarF);
                oy2.H = d31VarA;
            }
        }
        l61 l61Var = l61VarF;
        d31 d31Var = d31VarA;
        if (m74Var == null) {
            m74Var = new m74();
            oy2.I = m74Var;
        }
        m74 m74Var2 = m74Var;
        l74 l74Var = m74Var2.b;
        huh layoutDirection = jt3Var.b.getLayoutDirection();
        Bitmap bitmap2 = l61Var.a;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(bitmap2.getWidth())) << 32) | (((long) Float.floatToRawIntBits(bitmap2.getHeight())) & 4294967295L);
        j39 j39Var = l74Var.a;
        huh huhVar = l74Var.b;
        k74 k74Var = l74Var.c;
        long j = l74Var.d;
        l74Var.a = jt3Var;
        l74Var.b = layoutDirection;
        l74Var.c = d31Var;
        l74Var.d = jFloatToRawIntBits;
        d31Var.q();
        yr9.o0(m74Var2, vz4.b, 0L, m74Var2.e(), 0.0f, null, null, 58);
        yr9.o0(m74Var2, uq50.c(4278190080L), 0L, (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), 0.0f, null, null, SyslogConstants.LOG_CLOCK);
        yr9.J0(m74Var2, uq50.c(4278190080L), f2, (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), 0.0f, null, SyslogConstants.LOG_CLOCK);
        d31Var.i();
        l74Var.a = j39Var;
        l74Var.b = huhVar;
        l74Var.c = k74Var;
        l74Var.d = j;
        return l61Var;
    }

    public static void z(qwv qwvVar, yr9 yr9Var, lpp lppVar) {
        qwvVar.getClass();
        float f2 = lppVar.b;
        float f3 = lppVar.a;
        int i2 = lppVar.e;
        float f4 = lppVar.c;
        if (qwvVar.equals(owv.a)) {
            float f5 = f4 / 2.0f;
            yr9.J0(yr9Var, uq50.b(i2), f5, hzg.b(f3 + f5, f2 + f5), 0.0f, null, SyslogConstants.LOG_CLOCK);
        } else if (qwvVar.equals(pwv.a)) {
            yr9.o0(yr9Var, uq50.b(i2), hzg.b(f3, f2), o41.b(f4, lppVar.d), 0.0f, null, null, SyslogConstants.LOG_CLOCK);
        }
    }
}
