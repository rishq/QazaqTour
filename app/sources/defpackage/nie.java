package defpackage;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.y;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.mapbox.maps.MapView;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class nie {
    public static final float[][] a = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    public static final float[][] b = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] c = {95.047f, 100.0f, 108.883f};
    public static final float[][] d = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};
    public static final gh5 e = new gh5(false, 2117361767, new qh5(15));
    public static final gh5 f = new gh5(false, 813989650, new zh5(25));
    public static final gh5 g = new gh5(false, -696832655, new hi5(27));
    public static final gj6 h = new gj6("otel-kotlin-span");
    public static final v540 i = new v540(HttpConstants.CR);

    public static final Object A(AtomicReference atomicReference) {
        return atomicReference.get();
    }

    public static int B() {
        return Integer.hashCode(0);
    }

    public static int C(float f2) {
        if (f2 < 1.0f) {
            return -16777216;
        }
        if (f2 > 99.0f) {
            return -1;
        }
        float f3 = (f2 + 16.0f) / 116.0f;
        float f4 = f2 > 8.0f ? f3 * f3 * f3 : f2 / 903.2963f;
        float f5 = f3 * f3 * f3;
        boolean z = f5 > 0.008856452f;
        float f6 = z ? f5 : ((f3 * 116.0f) - 16.0f) / 903.2963f;
        if (!z) {
            f5 = ((f3 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = c;
        return r05.a(f6 * fArr[0], f4 * fArr[1], f5 * fArr[2]);
    }

    public static float D(int i2) {
        float f2 = i2 / 255.0f;
        return (f2 <= 0.04045f ? f2 / 12.92f : (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    public static void E(wnx wnxVar, int i2, q96 q96Var) {
        long j = wnxVar.j(i2);
        List listD = wnxVar.d(j);
        if (listD.isEmpty()) {
            return;
        }
        if (i2 == wnxVar.k() - 1) {
            ea20.q();
            return;
        }
        long j2 = wnxVar.j(i2 + 1) - wnxVar.j(i2);
        if (j2 > 0) {
            q96Var.accept(new u17(j, j2, listD));
        }
    }

    public static void F(q0e q0eVar, String str) {
        try {
            q0eVar.g(str);
        } catch (SQLiteException e2) {
            y.i("BaseColumns", "SQL error, being ignored", e2);
        }
    }

    public static final o7l G(o7l o7lVar, ozu ozuVar, lbo lboVar, t51 t51Var, boolean z, nbd nbdVar, lgl lglVar, yyo yyoVar) {
        lbo lboVar2 = lbo.Vertical;
        l7l l7lVar = l7l.b;
        return o7lVar.d(lboVar == lboVar2 ? hzg.i(l7lVar, u0g.c) : hzg.i(l7lVar, u0g.b)).d(new bzu(t51Var, yyoVar, nbdVar, lglVar, lboVar, ozuVar, z, false));
    }

    public static o7l H(o7l o7lVar, zyu zyuVar, lbo lboVar, boolean z, lgl lglVar) {
        lbo lboVar2 = lbo.Vertical;
        l7l l7lVar = l7l.b;
        return o7lVar.d(lboVar == lboVar2 ? hzg.i(l7lVar, u0g.c) : hzg.i(l7lVar, u0g.b)).d(new bzu(null, null, null, lglVar, lboVar, zyuVar, z, true));
    }

    public static final void J(AtomicReference atomicReference, Object obj) {
        atomicReference.set(obj);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    public static void K(wnx wnxVar, jox joxVar, q96 q96Var) {
        int iA;
        boolean z;
        long j = joxVar.b;
        if (j == -9223372036854775807L) {
            iA = 0;
        } else {
            iA = wnxVar.a(j);
            if (iA == -1) {
                iA = wnxVar.k();
            }
            if (iA > 0 && wnxVar.j(iA - 1) == j) {
                iA--;
            }
        }
        if (j == -9223372036854775807L || iA >= wnxVar.k()) {
            z = false;
        } else {
            List listD = wnxVar.d(j);
            long j2 = wnxVar.j(iA);
            if (listD.isEmpty()) {
                z = false;
            } else {
                long j3 = joxVar.b;
                if (j3 < j2) {
                    q96Var.accept(new u17(j3, j2 - j3, listD));
                    z = true;
                } else {
                    z = false;
                }
            }
        }
        for (int i2 = iA; i2 < wnxVar.k(); i2++) {
            E(wnxVar, i2, q96Var);
        }
        if (joxVar.a) {
            if (z) {
                iA--;
            }
            for (int i3 = 0; i3 < iA; i3++) {
                E(wnxVar, i3, q96Var);
            }
            if (z) {
                q96Var.accept(new u17(wnxVar.j(iA), j - wnxVar.j(iA), wnxVar.d(j)));
            }
        }
    }

    public static final void L(log logVar, w7l w7lVar) {
        List listP = w52.P(w7lVar.getClass().getDeclaredFields(), new gp6((byte) 6));
        int size = listP.size();
        for (int i2 = 0; i2 < size; i2++) {
            Field field = (Field) listP.get(i2);
            if (!field.getDeclaringClass().isAssignableFrom(w7l.class)) {
                try {
                    field.setAccessible(true);
                    logVar.c.c(field.get(w7lVar), field.getName());
                } catch (IllegalAccessException | SecurityException unused) {
                }
            }
        }
    }

    public static float M() {
        return ((float) Math.pow(0.5689655172413793d, 3.0d)) * 100.0f;
    }

    public static final void a(Class cls, o7l o7lVar, wyd wydVar, Bundle bundle, Function1 function1, rk5 rk5Var, int i2, int i3) {
        int i4;
        wyd wydVarV;
        boolean z;
        wyd wydVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1012439764);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.j(cls) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            if ((i3 & 4) == 0) {
                wydVarV = wydVar;
                int i5 = wceVar.h(wydVarV) ? 256 : 128;
                i4 |= i5;
            } else {
                wydVarV = wydVar;
            }
            i4 |= i5;
        } else {
            wydVarV = wydVar;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar.j(bundle) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= wceVar.j(function1) ? 16384 : 8192;
        }
        if ((i4 & 9363) == 9362 && wceVar.W()) {
            wceVar.w0();
            wydVar2 = wydVarV;
        } else {
            wceVar.y0();
            if ((i2 & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                }
            } else if ((i3 & 4) != 0) {
                wydVarV = oy2.V(wceVar);
                i4 &= -897;
            }
            wyd wydVar3 = wydVarV;
            wceVar.x();
            uhl uhlVarN0 = al6.N0(function1, wceVar);
            int iQ0 = al6.q0(wceVar);
            View view = (View) wceVar.n(AndroidCompositionLocals_androidKt.f);
            wceVar.G0(485393906);
            boolean zH = wceVar.h(view);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = y.G(view);
                wceVar.R0(objO0);
            }
            y yVar = (y) objO0;
            wceVar.w(false);
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            wceVar.G0(485398332);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new bwd(iQ0);
                wceVar.R0(objO1);
            }
            bwd bwdVar = (bwd) objO1;
            wceVar.w(false);
            szr.b(bwdVar, o7lVar, null, wceVar, i4 & SyslogConstants.LOG_ALERT, 4);
            Object[] objArr = {yVar, bwdVar, cls, wydVar3};
            wceVar.G0(485406992);
            boolean zJ = ((((i4 & 896) ^ 384) > 256 && wceVar.h(wydVar3)) || (i4 & 384) == 256) | wceVar.j(yVar) | wceVar.j(bwdVar) | wceVar.j(context) | wceVar.j(cls) | wceVar.j(bundle) | wceVar.f(iQ0) | wceVar.h(uhlVarN0);
            Object objO2 = wceVar.o0();
            if (zJ || objO2 == pk5Var) {
                z = false;
                e61 e61Var = new e61(yVar, bwdVar, context, cls, uhlVarN0, wydVar3, bundle, iQ0);
                wceVar.R0(e61Var);
                objO2 = e61Var;
            } else {
                z = false;
            }
            wceVar.w(z);
            isg.g(objArr, (Function1) objO2, wceVar);
            wydVar2 = wydVar3;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new f61((byte) 0, i2, i3, function1, o7lVar, cls, wydVar2, bundle);
        }
    }

    public static final void b(boolean z, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-837603860);
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar.i(z) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(phw.e(l7lVar, 1.0f), 0.0f, y29.C, 1);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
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
            uvh uvhVarC = sh5.c(wceVar, o7lVarF, wa1Var4, 1.0f, true);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, uvhVarC);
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
            bpy bpyVar = new bpy(R.string.map_download_settings_auto_download_title);
            mx8 mx8Var = zfx.a;
            l29 l29Var = l29.d;
            uiy uiyVar = uiy.Size200;
            float f2 = y29.A;
            vlfVar.I(bpyVar, ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, f2, 7), null, l29Var, uiyVar, 0, 0, null, Boolean.TRUE, null, wceVar, 100687872, 0, 740);
            vlfVar.I(new bpy(R.string.map_download_settings_auto_download_description), ut3.J0(l7lVar, 0.0f, f2, 0.0f, 0.0f, 13), null, o29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 996);
            wceVar.w(true);
            evg.t.j(z, function1, ut3.J0(l7lVar, y29.E, 0.0f, 0.0f, 0.0f, 14), wceVar, i4 & 126, 0);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new tj7(z, function1, o7lVar2, i2, (byte) 1);
        }
    }

    public static final void c(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i3;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-73431071);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            o7lVar2 = l7l.b;
            o7l o7lVarJ0 = ut3.J0(phw.e(o7lVar2, 1.0f), 0.0f, y29.E, 0.0f, 0.0f, 13);
            ja3 ja3Var = jy9.m;
            idu iduVarA = hdu.a(al6.b, ja3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarJ0);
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
            ofj ofjVar = ofj.p;
            tf20 tf20Var = new tf20(ja3Var);
            String strH = cy3.h(R.string.button_back_on_click_label, 0, wceVar);
            put putVar = new put(0);
            boolean z = (i4 & 14) == 4;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new aj(function0, (byte) 21);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = b.c(tf20Var, false, strH, putVar, (Function0) objO0, 9);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ofjVar.o(bx8.l, cy3.h(R.string.button_back_content_description, 0, wceVar), o7lVarC, m8g.Large, null, wceVar, 3072, 16);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(function0, o7lVar2, i2, (byte) 6);
        }
    }

    public static final void d(final u4r u4rVar, final Boolean bool, rk5 rk5Var, final int i2) {
        int i3;
        f6s f6sVarE;
        Function2 function2;
        u4rVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-293924576);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(u4rVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(bool) ? 32 : 16;
        }
        final byte b2 = 1;
        final byte b3 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            if (Build.VERSION.SDK_INT < 31) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: k04
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b4 = b3;
                            rk5 rk5Var2 = (rk5) obj;
                            ((Integer) obj2).intValue();
                            switch (b4) {
                                case 0:
                                    nie.d(u4rVar, bool, rk5Var2, p45.i0(i2 | 1));
                                    break;
                                default:
                                    nie.d(u4rVar, bool, rk5Var2, p45.i0(i2 | 1));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                }
            } else {
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = androidx.compose.runtime.b.a(0.0f);
                    wceVar.R0(objO0);
                }
                fqw fqwVar = (fqw) objO0;
                Continuation continuation = null;
                w5x w5xVarB = ub1.b(fqwVar.g(), uq50.o0(20, 0, null, 6), "blurRadius", wceVar, 3120, 20);
                b3 = (i3 & SyslogConstants.LOG_ALERT) == 32 ? (byte) 1 : (byte) 0;
                Object objO1 = wceVar.o0();
                if (b3 != 0 || objO1 == pk5Var) {
                    objO1 = new fl(bool, fqwVar, continuation, (byte) 14);
                    wceVar.R0(objO1);
                }
                isg.k(wceVar, bool, (Function2) objO1);
                Float fValueOf = Float.valueOf(((Number) w5xVarB.getValue()).floatValue());
                boolean zH = wceVar.h(w5xVarB) | wceVar.j(u4rVar);
                Object objO2 = wceVar.o0();
                if (zH || objO2 == pk5Var) {
                    objO2 = new l04(u4rVar, w5xVarB, null);
                    wceVar.R0(objO2);
                }
                isg.k(wceVar, fValueOf, (Function2) objO2);
            }
            f6sVarE.d = function2;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            function2 = new Function2() { // from class: k04
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b4 = b2;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).intValue();
                    switch (b4) {
                        case 0:
                            nie.d(u4rVar, bool, rk5Var2, p45.i0(i2 | 1));
                            break;
                        default:
                            nie.d(u4rVar, bool, rk5Var2, p45.i0(i2 | 1));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }

    public static final void e(xje xjeVar, String str, mm4 mm4Var, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(333707403);
        b1 b1Var = wceVar.a;
        boolean z = b1Var instanceof toj;
        toj tojVar = z ? (toj) b1Var : null;
        if (tojVar == null) {
            k530.f("Illegal use of CircleLayer inside unsupported composable function");
            return;
        }
        MapView mapView = tojVar.f;
        Object objD = d6e.d(773894976, -492369756, wceVar);
        pk5 pk5Var = qk5.a;
        if (objD == pk5Var) {
            mm5 mm5Var = new mm5(isg.y(h.b, wceVar));
            wceVar.R0(mm5Var);
            objD = mm5Var;
        }
        byte b2 = 0;
        wceVar.w(false);
        to6 to6Var = ((mm5) objD).b;
        wceVar.w(false);
        wceVar.G0(-492369756);
        Object objO0 = wceVar.o0();
        if (objO0 == pk5Var) {
            objO0 = new nth(mapView.getMapboxMapDeprecated(), "circle", str, xjeVar, to6Var);
            wceVar.R0(objO0);
        }
        wceVar.w(false);
        nth nthVar = (nth) objO0;
        wceVar.G0(1157296644);
        boolean zH = wceVar.h(nthVar);
        Object objO1 = wceVar.o0();
        if (zH || objO1 == pk5Var) {
            objO1 = new hm4(nthVar, b2);
            wceVar.R0(objO1);
        }
        wceVar.w(false);
        Function0 function0 = (Function0) objO1;
        wceVar.G0(-548224868);
        if (!z) {
            al6.s0();
            throw null;
        }
        wceVar.B0();
        if (wceVar.S) {
            wceVar.o(function0);
        } else {
            wceVar.U0();
        }
        h7z.h(wceVar, xjeVar, new im4(xjeVar));
        h7z.h(wceVar, str, new jm4(str, b2));
        wceVar.G0(-888879726);
        wceVar.A0(-720421500, mm4Var);
        mm4Var.a(nthVar, wceVar, 6);
        uhl uhlVar = mm4Var.a;
        wceVar.w(false);
        wceVar.w(false);
        wceVar.w(true);
        wceVar.w(false);
        xjeVar.a(wceVar, 8);
        wceVar.A0(1270972251, (vsh) ((nqw) uhlVar).getValue());
        ((vsh) ((nqw) uhlVar).getValue()).f(mapView.getMapboxMapDeprecated(), str, wceVar, 8 | (i2 & SyslogConstants.LOG_ALERT));
        wceVar.w(false);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new km4(xjeVar, str, mm4Var, i2, (byte) 0);
    }

    public static final void f(vt20 vt20Var, o7l o7lVar, rk5 rk5Var, int i2, int i3) {
        o7l o7lVar2;
        int i4;
        wce wceVar;
        vt20Var.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1614532262);
        int i5 = i2 | (wceVar2.h(vt20Var) ? 4 : 2);
        int i6 = i3 & 2;
        if (i6 != 0) {
            i4 = i5 | 48;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i4 = i5 | (wceVar2.h(o7lVar2) ? 32 : 16);
        }
        if (wceVar2.t0(i4 & 1, (i4 & 19) != 18)) {
            o7l o7lVar3 = i6 != 0 ? l7l.b : o7lVar2;
            wceVar = wceVar2;
            vlf.u.t(dpy.e(R.string.community_waypoint_created_at, dpy.f(vt20Var.a)), uiy.Size100, ut3.H0(o7lVar3, y29.G, 0.0f, 2), false, null, null, null, null, null, null, 0, 0, null, 0, wceVar, 48, 0, 32760);
            o7lVar2 = o7lVar3;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia4((byte) 3, i2, i3, vt20Var, o7lVar2);
        }
    }

    public static final void g(int i2, int i3, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        Function0 function1;
        int i4;
        o7l o7lVar2;
        Function0 function2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2037155046);
        int i5 = i2 | 6;
        int i6 = i3 & 2;
        if (i6 != 0) {
            i4 = i2 | 54;
            function1 = function0;
        } else {
            function1 = function0;
            i4 = i5 | (wceVar.j(function1) ? 32 : 16);
        }
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            if (i6 != 0) {
                Object objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new b97((byte) 20);
                    wceVar.R0(objO0);
                }
                function2 = (Function0) objO0;
            } else {
                function2 = function1;
            }
            zfx.b.getClass();
            float f2 = y29.E;
            o7lVar2 = l7l.b;
            eo1.b(a930.v(phw.e(ut3.F0(o7lVar2, f2), 1.0f), null, function2, 3), pwt.b(y29.p), py8.d.d(wceVar), 0L, null, 4.0f, nh60.a, wceVar, 1769472, 24);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            function2 = function1;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ru7(o7lVar2, function2, i2, i3);
        }
    }

    public static final void h(zm9 zm9Var, Function0 function0, Function1 function1, Function1 function2, o7l o7lVar, rk5 rk5Var, int i2) {
        Function1 function3;
        o7l o7lVar2;
        l7l l7lVar;
        zm9Var.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-790360516);
        int i3 = i2 | (wceVar.h(zm9Var) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024) | 24576;
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            l7l l7lVar2 = l7l.b;
            o7l o7lVarV = szr.V(phw.d(l7lVar2, 1.0f), szr.L(wceVar), 14);
            float f2 = y29.G;
            o7l o7lVarH0 = ut3.H0(o7lVarV, f2, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 6);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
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
            c((i3 >> 3) & 14, wceVar, null, function0);
            float f3 = y29.E;
            e78.d(wceVar, phw.g(l7lVar2, f3));
            vlf.u.y(new bpy(R.string.map_download_settings_title), null, null, null, riy.Size400, null, null, 0, 0, Boolean.TRUE, wceVar, 805330944, 0, 494);
            wceVar = wceVar;
            Boolean bool = zm9Var.a;
            if (bool == null) {
                wceVar.F0(1732832905);
                wceVar.w(false);
                l7lVar = l7lVar2;
            } else {
                wceVar.F0(1732832906);
                boolean zBooleanValue = bool.booleanValue();
                l7l l7lVar3 = l7lVar2;
                bpy bpyVarG = jwo.g(l7lVar3, f2, wceVar, R.string.preference_network_wifi_and_mobile_label);
                boolean z = !zBooleanValue;
                int i4 = i3 & 896;
                boolean z2 = i4 == 256;
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (z2 || objO0 == pk5Var) {
                    objO0 = new kp5(function1, (byte) 7);
                    wceVar.R0(objO0);
                }
                l(bpyVarG, z, (Function0) objO0, null, wceVar, 0);
                jy9 jy9Var = jy9.t;
                jy9Var.C(null, null, 0.0f, wceVar, 0, 7);
                bpy bpyVar = new bpy(R.string.preference_network_wifi_only_label);
                boolean z3 = i4 == 256;
                Object objO1 = wceVar.o0();
                if (z3 || objO1 == pk5Var) {
                    objO1 = new kp5(function1, (byte) 8);
                    wceVar.R0(objO1);
                }
                l(bpyVar, zBooleanValue, (Function0) objO1, null, wceVar, 0);
                jy9Var.C(null, null, 0.0f, wceVar, 0, 7);
                wceVar.w(false);
                l7lVar = l7lVar3;
            }
            Boolean bool2 = zm9Var.b;
            if (bool2 == null) {
                wceVar.F0(1733503435);
                wceVar.w(false);
                function3 = function2;
            } else {
                wceVar.F0(1733503436);
                boolean zBooleanValue2 = bool2.booleanValue();
                e78.d(wceVar, phw.g(l7lVar, f3));
                function3 = function2;
                b(zBooleanValue2, function3, null, wceVar, (i3 >> 6) & SyslogConstants.LOG_ALERT);
                wceVar.w(false);
            }
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            function3 = function2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mb(zm9Var, function0, function1, function3, o7lVar2, i2);
        }
    }

    public static final void i(String str, m4g m4gVar, Function0 function0, o7l o7lVar, String str2, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        m4gVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(6692221);
        int i3 = i2 | (wceVar.h(str) ? 4 : 2) | (wceVar.j(m4gVar) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | 3072 | (wceVar.h(str2) ? 16384 : 8192);
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarD, c19.d.d(wceVar), bb20.k);
            ka3 ka3Var = jy9.c;
            mok mokVarC = rj3.c(ka3Var, false);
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
            h7z.f(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            x2t x2tVar = x2t.ResetAndPause;
            yh6 yh6Var = ofj.h;
            wu9.c.getClass();
            wg20.a(str, e, x2tVar, false, false, yh6Var, m4gVar, str2, null, null, null, null, null, null, false, wu9.d, null, wceVar, (i3 & 14) | 200112 | ((i3 << 15) & 3670016) | ((i3 << 9) & 29360128), 0, 98064);
            wceVar = wceVar;
            vlf vlfVar = vlf.j;
            o7l o7lVarT = o41.T(l7lVar);
            zfx.b.getClass();
            o7l o7lVarA = fk3.a.a(ut3.F0(o7lVarT, y29.E), ka3Var);
            mx8 mx8Var2 = mx8.a;
            bx8 bx8Var = bx8.D;
            a8g a8gVar = a8g.SMALL;
            vlfVar.o(true, bx8Var, uq50.d0(wceVar, R.string.close), uq50.d0(wceVar, R.string.close), l29.d, py8.d, a8gVar, c9g.b, y7g.b, o7lVarA, function0, wceVar, 920125446, (i3 >> 3) & SyslogConstants.LOG_ALERT);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mb(str, m4gVar, function0, o7lVar2, str2, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0070  */
    /* JADX WARN: Code duplicated, block: B:45:0x0078  */
    /* JADX WARN: Code duplicated, block: B:46:0x007b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:53:0x008b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0094  */
    /* JADX WARN: Code duplicated, block: B:58:0x009e  */
    /* JADX WARN: Code duplicated, block: B:65:0x00af A[PHI: r0 r1 r2
  0x00af: PHI (r0v15 int) = (r0v9 int), (r0v16 int) binds: [B:76:0x00d1, B:64:0x00ad] A[DONT_GENERATE, DONT_INLINE]
  0x00af: PHI (r1v7 o7l) = (r1v4 o7l), (r1v9 o7l) binds: [B:76:0x00d1, B:64:0x00ad] A[DONT_GENERATE, DONT_INLINE]
  0x00af: PHI (r2v11 kotlin.jvm.functions.Function0) = (r2v5 kotlin.jvm.functions.Function0), (r2v12 kotlin.jvm.functions.Function0) binds: [B:76:0x00d1, B:64:0x00ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:79:0x0105  */
    /* JADX WARN: Code duplicated, block: B:82:0x010f  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    public static final void j(Function0 function0, Function0 function1, o7l o7lVar, Function0 function2, boolean z, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        int i5;
        Function0 function3;
        int i6;
        boolean z2;
        boolean z3;
        o7l o7lVar3;
        f6s f6sVarE;
        o7l o7lVar4;
        Function0 function4;
        boolean zD;
        Object objO0;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-410765491);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.j(function0) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.j(function1) ? 32 : 16;
        }
        int i7 = i3 & 4;
        if (i7 == 0) {
            if ((i2 & 384) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    function3 = function2;
                    if (wceVar.j(function3)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                if ((i2 & 24576) == 0) {
                    if ((i3 & 16) == 0) {
                        z2 = z;
                        int i8 = wceVar.i(z2) ? 16384 : 8192;
                        i4 |= i8;
                    } else {
                        z2 = z;
                    }
                    i4 |= i8;
                } else {
                    z2 = z;
                }
                if ((i4 & 9363) != 9362) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar.t0(i4 & 1, z3)) {
                    wceVar.y0();
                    if ((i2 & 1) != 0 || wceVar.R()) {
                        if (i7 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == qk5.a) {
                                objO0 = new a7f(HttpConstants.CR);
                                wceVar.R0(objO0);
                            }
                            function4 = (Function0) objO0;
                        } else {
                            function4 = function3;
                        }
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                            zD = szr.D(wceVar);
                        }
                        wceVar.x();
                        b39.b(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), zD, null, szr.K(719553244, wceVar, new kk7(function4, o7lVar4, function0, function1)), wceVar, 3072 | ((i4 >> 9) & SyslogConstants.LOG_ALERT), 4);
                        o7lVar3 = o7lVar4;
                        function3 = function4;
                        z2 = zD;
                    } else {
                        wceVar.w0();
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                        }
                        o7lVar4 = o7lVar2;
                        function4 = function3;
                    }
                    zD = z2;
                    wceVar.x();
                    b39.b(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), zD, null, szr.K(719553244, wceVar, new kk7(function4, o7lVar4, function0, function1)), wceVar, 3072 | ((i4 >> 9) & SyslogConstants.LOG_ALERT), 4);
                    o7lVar3 = o7lVar4;
                    function3 = function4;
                    z2 = zD;
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new v73(function0, function1, o7lVar3, function3, z2, i2, i3);
                }
            }
            i4 |= 3072;
            function3 = function2;
            if ((i2 & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    z2 = z;
                    if (wceVar.i(z2)) {
                    }
                    i4 |= i8;
                } else {
                    z2 = z;
                }
                i4 |= i8;
            } else {
                z2 = z;
            }
            if ((i4 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i4 & 1, z3)) {
                wceVar.y0();
                if ((i2 & 1) != 0) {
                    if (i7 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == qk5.a) {
                            objO0 = new a7f(HttpConstants.CR);
                            wceVar.R0(objO0);
                        }
                        function4 = (Function0) objO0;
                    } else {
                        function4 = function3;
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        zD = szr.D(wceVar);
                    } else {
                        zD = z2;
                    }
                } else {
                    if (i7 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == qk5.a) {
                            objO0 = new a7f(HttpConstants.CR);
                            wceVar.R0(objO0);
                        }
                        function4 = (Function0) objO0;
                    } else {
                        function4 = function3;
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        zD = szr.D(wceVar);
                    } else {
                        zD = z2;
                    }
                }
                wceVar.x();
                b39.b(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), zD, null, szr.K(719553244, wceVar, new kk7(function4, o7lVar4, function0, function1)), wceVar, 3072 | ((i4 >> 9) & SyslogConstants.LOG_ALERT), 4);
                o7lVar3 = o7lVar4;
                function3 = function4;
                z2 = zD;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new v73(function0, function1, o7lVar3, function3, z2, i2, i3);
            }
        }
        i4 |= 384;
        o7lVar2 = o7lVar;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                function3 = function2;
                if (wceVar.j(function3)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            if ((i2 & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    z2 = z;
                    if (wceVar.i(z2)) {
                    }
                    i4 |= i8;
                } else {
                    z2 = z;
                }
                i4 |= i8;
            } else {
                z2 = z;
            }
            if ((i4 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i4 & 1, z3)) {
                wceVar.y0();
                if ((i2 & 1) != 0) {
                    if (i7 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == qk5.a) {
                            objO0 = new a7f(HttpConstants.CR);
                            wceVar.R0(objO0);
                        }
                        function4 = (Function0) objO0;
                    } else {
                        function4 = function3;
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        zD = szr.D(wceVar);
                    } else {
                        zD = z2;
                    }
                } else {
                    if (i7 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == qk5.a) {
                            objO0 = new a7f(HttpConstants.CR);
                            wceVar.R0(objO0);
                        }
                        function4 = (Function0) objO0;
                    } else {
                        function4 = function3;
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        zD = szr.D(wceVar);
                    } else {
                        zD = z2;
                    }
                }
                wceVar.x();
                b39.b(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), zD, null, szr.K(719553244, wceVar, new kk7(function4, o7lVar4, function0, function1)), wceVar, 3072 | ((i4 >> 9) & SyslogConstants.LOG_ALERT), 4);
                o7lVar3 = o7lVar4;
                function3 = function4;
                z2 = zD;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new v73(function0, function1, o7lVar3, function3, z2, i2, i3);
            }
        }
        i4 |= 3072;
        function3 = function2;
        if ((i2 & 24576) == 0) {
            if ((i3 & 16) == 0) {
                z2 = z;
                if (wceVar.i(z2)) {
                }
                i4 |= i8;
            } else {
                z2 = z;
            }
            i4 |= i8;
        } else {
            z2 = z;
        }
        if ((i4 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar.t0(i4 & 1, z3)) {
            wceVar.y0();
            if ((i2 & 1) != 0) {
                if (i7 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == qk5.a) {
                        objO0 = new a7f(HttpConstants.CR);
                        wceVar.R0(objO0);
                    }
                    function4 = (Function0) objO0;
                } else {
                    function4 = function3;
                }
                if ((i3 & 16) != 0) {
                    i4 &= -57345;
                    zD = szr.D(wceVar);
                } else {
                    zD = z2;
                }
            } else {
                if (i7 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == qk5.a) {
                        objO0 = new a7f(HttpConstants.CR);
                        wceVar.R0(objO0);
                    }
                    function4 = (Function0) objO0;
                } else {
                    function4 = function3;
                }
                if ((i3 & 16) != 0) {
                    i4 &= -57345;
                    zD = szr.D(wceVar);
                } else {
                    zD = z2;
                }
            }
            wceVar.x();
            b39.b(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), zD, null, szr.K(719553244, wceVar, new kk7(function4, o7lVar4, function0, function1)), wceVar, 3072 | ((i4 >> 9) & SyslogConstants.LOG_ALERT), 4);
            o7lVar3 = o7lVar4;
            function3 = function4;
            z2 = zD;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v73(function0, function1, o7lVar3, function3, z2, i2, i3);
        }
    }

    public static final void k(o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-104019388);
        int i3 = i2 | 6;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            mx8 mx8Var = zfx.a;
            long jD = ry8.d.d(wceVar);
            owt owtVar = pwt.a;
            l7l l7lVar = l7l.b;
            o7l o7lVarN = yg8.n(l7lVar, jD, owtVar);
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
            ofj ofjVar = ofj.p;
            zfx.b.getClass();
            o7l o7lVarF0 = ut3.F0(l7lVar, y29.D);
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            ofjVar.o(dx8.t, null, o7lVarF0, null, null, wceVar, 48, 24);
            wceVar.w(true);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mg(o7lVar, i2, (byte) 22);
        }
    }

    public static final void l(bpy bpyVar, boolean z, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2077755501);
        int i3 = i2 | (wceVar.h(bpyVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | 3072;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            fb20 fb20Var = fb20.n;
            l7l l7lVar = l7l.b;
            int i4 = i3 >> 3;
            fb20Var.w(z, function0, ut3.H0(phw.e(l7lVar, 1.0f), 0.0f, y29.E, 1), false, al6.h, null, false, szr.K(39781027, wceVar, new an9(bpyVar)), wceVar, (i4 & 14) | 12607488 | (i4 & SyslogConstants.LOG_ALERT), SyslogConstants.LOG_AUDIT);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new og4(bpyVar, z, function0, o7lVar2, i2, (byte) 1);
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
    public static final void m(wt20 wt20Var, o7l o7lVar, Function0 function0, Function0 function1, rk5 rk5Var, int i2, int i3) {
        o7l o7lVar2;
        int i4;
        wce wceVar;
        boolean z;
        wt20Var.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-799166673);
        int i5 = i2 | (wceVar2.h(wt20Var) ? 4 : 2);
        int i6 = i3 & 2;
        if (i6 != 0) {
            i4 = i5 | 48;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i4 = i5 | (wceVar2.h(o7lVar2) ? 32 : 16);
        }
        int i7 = i4 | (wceVar2.j(function0) ? 256 : 128) | (wceVar2.j(function1) ? 2048 : 1024);
        if (wceVar2.t0(i7 & 1, (i7 & 1171) != 1170)) {
            l7l l7lVar = l7l.b;
            o7l o7lVar3 = i6 != 0 ? l7lVar : o7lVar2;
            String str = wt20Var.a;
            if (str == null || StringsKt.T(str)) {
                str = null;
            }
            if (str == null) {
                wceVar2.F0(-970324854);
                wceVar2.w(false);
                wceVar = wceVar2;
            } else {
                jwo.q(wceVar2, -970324853, l7lVar, 16.0f, wceVar2);
                gjk gjkVar = gjk.g;
                float f2 = y29.G;
                o7l o7lVarH0 = ut3.H0(o7lVar3, f2, 0.0f, 2);
                apy apyVar = new apy(str);
                bpy bpyVar = new bpy(R.string.expandable_text_more_2);
                boolean z2 = wt20Var.b;
                tiy tiyVar = tiy.Size200;
                viy viyVar = viy.Size200;
                l7l l7lVar2 = l7lVar;
                gjkVar.T0(apyVar, bpyVar, z2, function0, tiyVar, viyVar, o7lVarH0, null, null, null, 2, null, wceVar2, ((i7 << 3) & 7168) | 221184, 2944);
                wceVar = wceVar2;
                if (wt20Var.b) {
                    jwo.q(wceVar, -1956244649, l7lVar2, 16.0f, wceVar);
                    o7l o7lVarC = b.c(l7lVar2, false, null, null, function1, 15);
                    idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarC);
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
                    vlf vlfVar = vlf.u;
                    bpy bpyVar2 = new bpy(R.string.expandable_text_less_2);
                    o7l o7lVarH1 = ut3.H0(o7lVar3, f2, 0.0f, 2);
                    mx8 mx8Var = zfx.a;
                    l7lVar2 = l7lVar2;
                    vlfVar.t(bpyVar2, viyVar, o7lVarH1, false, null, null, null, l29.d, null, null, 0, 1, ujy.c, 0, wceVar, 48, 3456, 20216);
                    wceVar = wceVar;
                    wceVar.w(true);
                    z = false;
                    wceVar.w(false);
                } else {
                    z = false;
                    wceVar.F0(-1955600779);
                    wceVar.w(false);
                }
                jwo.t(l7lVar2, 16.0f, wceVar, z);
            }
            o7lVar2 = o7lVar3;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n49((byte) 0, i2, i3, wt20Var, o7lVar2, function0, function1);
        }
    }

    public static final void n(si8 si8Var) {
        oi8 oi8Var = oi8.a;
        si8Var.a(ggz.ACTIVITY, "Activity set in the filters screen", oi8Var);
        si8Var.a(ggz.FEATURE, "Feature to set in the filters screen", oi8Var);
        si8Var.a("suitability", "Suitability to set in the filters screen", oi8Var);
    }

    public static final String o(m2f m2fVar) {
        int i2 = x2f.a[m2fVar.ordinal()];
        if (i2 == 1) {
            return "low";
        }
        if (i2 == 2) {
            return "no_gps";
        }
        if (i2 == 3 || i2 == 4 || i2 == 5) {
            return "unknown";
        }
        k530.a();
        return null;
    }

    public static final boolean p(Object obj, Object obj2) {
        return obj.getClass() == obj2.getClass();
    }

    public static IOException q(File file, IOException iOException) {
        StringBuilder sb = new StringBuilder("Inoperable file:");
        try {
            sb.append(" canonical[" + file.getCanonicalPath() + "] freeSpace[" + file.getFreeSpace() + ']');
        } catch (IOException unused) {
            sb.append(" failed to attach additional metadata");
        }
        return new IOException(sb.toString(), iOException);
    }

    public static IOException r(File file, IOException iOException) {
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            return q(file, iOException);
        }
        if (!parentFile.exists()) {
            return q(file, iOException);
        }
        if (parentFile.isFile()) {
            if (parentFile.canRead()) {
                return parentFile.canWrite() ? q(file, iOException) : q(file, iOException);
            }
            return parentFile.canWrite() ? q(file, iOException) : q(file, iOException);
        }
        if (parentFile.canRead()) {
            return parentFile.canWrite() ? q(file, iOException) : q(file, iOException);
        }
        return parentFile.canWrite() ? q(file, iOException) : q(file, iOException);
    }

    public static final Class s(n7l n7lVar) {
        return n7lVar.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final px3 t(i6h i6hVar, boolean z) {
        Field fieldH = i6hVar.E().H();
        byte b2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        if (Modifier.isStatic(fieldH.getModifiers())) {
            byte b3 = 2;
            return z ? new fx3(fieldH, objArr3 == true ? 1 : 0, b3) : new jx3(fieldH, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, b3);
        }
        boolean z2 = true;
        if (z) {
            return fos.H(i6hVar) ? new dx3(fieldH, fos.y(i6hVar.E())) : new fx3(fieldH, z2, b2);
        }
        return fos.H(i6hVar) ? new hx3(fieldH, false, fos.y(i6hVar.E())) : new jx3(fieldH, objArr5 == true ? 1 : 0, z2, objArr4 == true ? 1 : 0);
    }

    public static final y9a u(l6h l6hVar) {
        if (Modifier.isStatic(l6hVar.H().getModifiers())) {
            return y9a.b;
        }
        bwm.s(l6hVar.H(), "Only static properties are supported for now: ");
        return null;
    }

    public static final esa v(String str, Enum[] enumArr, String[] strArr, Annotation[][] annotationArr) {
        enumArr.getClass();
        vra vraVar = new vra(str, enumArr.length);
        int length = enumArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            Enum r5 = enumArr[i2];
            int i4 = i3 + 1;
            String strName = (String) w52.C(i3, strArr);
            if (strName == null) {
                strName = r5.name();
            }
            vraVar.k(strName, false);
            Annotation[] annotationArr2 = (Annotation[]) w52.C(i3, annotationArr);
            if (annotationArr2 != null) {
                for (Annotation annotation : annotationArr2) {
                    annotation.getClass();
                    int i5 = vraVar.d;
                    List[] listArr = vraVar.f;
                    List arrayList = listArr[i5];
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                        listArr[vraVar.d] = arrayList;
                    }
                    arrayList.add(annotation);
                }
            }
            i2++;
            i3 = i4;
        }
        esa esaVar = new esa(str, enumArr);
        esaVar.b = vraVar;
        return esaVar;
    }

    public static final esa w(String str, Enum[] enumArr) {
        enumArr.getClass();
        return new esa(str, enumArr);
    }

    public static final void x(mxc mxcVar, oqp oqpVar) throws IOException {
        try {
            IOException iOException = null;
            for (oqp oqpVar2 : mxcVar.i(oqpVar)) {
                try {
                    if (mxcVar.j(oqpVar2).c) {
                        x(mxcVar, oqpVar2);
                    }
                    mxcVar.f(oqpVar2);
                } catch (IOException e2) {
                    if (iOException == null) {
                        iOException = e2;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    public static final boolean y(int i2) {
        return i2 == 0;
    }

    public static jg9 z(long j, String str, String str2, String str3) {
        oeg oegVar = new oeg(str, d6e.j(j, "v4/maps/", "/static_map"), new ydg(342, 342), new sdg(2), str2, false, null, false, false, null, null, null, null, null, null, 65504);
        String strConcat = "updated_at=".concat(str3 == null ? "" : str3);
        String str4 = oegVar.p;
        return new jg9(str4, CollectionsKt.b0(iz4.j(strConcat, rr4.l("url=", str4)), "&", null, null, null, 62));
    }
}
