package defpackage;

import android.app.Activity;
import android.content.Context;
import android.hardware.camera2.CaptureResult;
import android.os.Bundle;
import android.util.Log;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.google.gson.JsonObject;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Point;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a0t implements tl6, sv5, sg5, pwl, nfy, nup, dcd, saa, uaa, b24 {
    public static final a0t b = new a0t();
    public static final a0t c = new a0t();
    public static final a0t d = new a0t();
    public static final a0t e = new a0t();
    public static final a0t f = new a0t();
    public static final a0t g = new a0t();
    public static final a0t h = new a0t();
    public static final a0t i = new a0t();
    public static final a0t j = new a0t();
    public static final /* synthetic */ a0t k = new a0t();
    public static final a0t l = new a0t();
    public static final xlo m = new xlo(null);
    public static final a0t n = new a0t();
    public static final a0t o = new a0t();
    public static final a0t p = new a0t();
    public static final a0t q = new a0t();
    public static final a0t r = new a0t();
    public static final a0t s = new a0t();
    public static final a0t t = new a0t();
    public static final /* synthetic */ a0t u = new a0t();
    public static final a0t v = new a0t();

    public static void T(v71 v71Var, wvq wvqVar) {
        float f2 = wvqVar.c;
        float f3 = wvqVar.d;
        float f4 = wvqVar.e;
        float f5 = wvqVar.f;
        float f6 = f4 - f5;
        v71Var.i((-(f2 - f3)) / 2.0f, f6);
        float f7 = -f3;
        v71Var.a.rQuadTo(f7 / 2.0f, f5, f7, 0.0f);
        v71Var.i((-(f2 - f3)) / 2.0f, -f6);
    }

    public static void U(v71 v71Var, wvq wvqVar) {
        float f2 = wvqVar.c;
        float f3 = wvqVar.d;
        float f4 = wvqVar.e;
        float f5 = wvqVar.f;
        float f6 = f4 - f5;
        v71Var.i((f2 - f3) / 2.0f, -f6);
        v71Var.a.rQuadTo(f3 / 2.0f, -f5, f3, 0.0f);
        v71Var.i((f2 - f3) / 2.0f, f6);
    }

    public static final Bundle V(b0t b0tVar, String str, List list) {
        if (!qp6.a.contains(a0t.class)) {
            try {
                b0tVar.getClass();
                list.getClass();
                Bundle bundle = new Bundle();
                bundle.putString("event", b0tVar.toString());
                bundle.putString("app_id", str);
                if (b0t.CUSTOM_APP_EVENTS != b0tVar) {
                    return bundle;
                }
                JSONArray jSONArrayW = b.W(str, list);
                if (jSONArrayW.length() != 0) {
                    bundle.putString("custom_events", jSONArrayW.toString());
                    return bundle;
                }
            } catch (Throwable th) {
                qp6.a(a0t.class, th);
                return null;
            }
        }
        return null;
    }

    public static boolean a0(String str) {
        return str != null && c.t(str, "NoFile-", false);
    }

    public static String b0(String str) {
        str.getClass();
        return "NoFile-".concat(str);
    }

    public static l010 c0(Point point) {
        point.getClass();
        return new l010(point.latitude(), point.longitude());
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:46:0x0092  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    public void A(final gw9 gw9Var, final float f2, final o7l o7lVar, Integer num, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        Integer num2;
        boolean z;
        wce wceVar;
        final Integer num3;
        f6s f6sVarE;
        Integer num4;
        pcg pcgVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-620680724);
        if ((i2 & 6) == 0) {
            i4 = (wceVar2.h(gw9Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar2.e(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        int i5 = i3 & 8;
        if (i5 == 0) {
            if ((i2 & 3072) == 0) {
                num2 = num;
                i4 |= wceVar2.h(num2) ? 2048 : 1024;
            }
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i4 & 1, z)) {
                if (i5 != 0) {
                    num4 = null;
                } else {
                    num4 = num2;
                }
                wceVar2.F0(-864765226);
                wceVar2.w(false);
                pcgVar = new pcg((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b));
                pcgVar.c = gw9Var.a();
                if (num4 != null) {
                    pcgVar.r = Integer.valueOf(num4.intValue());
                }
                wceVar = wceVar2;
                thj.s(pcgVar.a(), null, phw.n(o7lVar, f2), null, null, null, null, null, null, ofj.g, wceVar, 48, 48, 129016);
                num3 = num4;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                num3 = num2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: cw9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.b.A(gw9Var, f2, o7lVar, num3, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 3072;
        num2 = num;
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar2.t0(i4 & 1, z)) {
            if (i5 != 0) {
                num4 = null;
            } else {
                num4 = num2;
            }
            wceVar2.F0(-864765226);
            wceVar2.w(false);
            pcgVar = new pcg((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b));
            pcgVar.c = gw9Var.a();
            if (num4 != null) {
                pcgVar.r = Integer.valueOf(num4.intValue());
            }
            wceVar = wceVar2;
            thj.s(pcgVar.a(), null, phw.n(o7lVar, f2), null, null, null, null, null, null, ofj.g, wceVar, 48, 48, 129016);
            num3 = num4;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            num3 = num2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: cw9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.b.A(gw9Var, f2, o7lVar, num3, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    public void B(float f2, o7l o7lVar, Function1 function1, rk5 rk5Var, int i2, int i3) {
        int i4;
        float f3;
        a0t a0tVar;
        Function1 function2;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-511411069);
        int i5 = (wceVar.e(f2) ? 4 : 2) | i2;
        int i6 = i5 | 48;
        int i7 = i3 & 4;
        if (i7 != 0) {
            i4 = i5 | 432;
        } else {
            i4 = (wceVar.j(function1) ? 256 : 128) | i6;
        }
        int i8 = i4 | (wceVar.h(this) ? 2048 : 1024);
        if (wceVar.t0(i8 & 1, (i8 & 1171) != 1170)) {
            if (i7 != 0) {
                function1 = null;
            }
            Function1 function3 = function1;
            int i9 = i8 << 9;
            l7l l7lVar = l7l.b;
            f3 = f2;
            y(f3, l7lVar, null, null, m8g.ExtraLarge, function3, wceVar, (i8 & 14) | 24624 | (458752 & i9) | (i9 & 3670016));
            a0tVar = this;
            o7lVar2 = l7lVar;
            function2 = function3;
        } else {
            f3 = f2;
            a0tVar = this;
            wceVar.w0();
            function2 = function1;
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee8(a0tVar, f3, o7lVar2, function2, i2, i3);
        }
    }

    public void C(float f2, o7l o7lVar, Function1 function1, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1389245991);
        int i3 = i2 | (wceVar.e(f2) ? 4 : 2) | (wceVar.j(function1) ? 256 : 128) | (wceVar.h(this) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            int i4 = (i3 & 14) | 24624;
            int i5 = i3 << 9;
            y(f2, o7lVar, null, null, m8g.Medium, function1, wceVar, i4 | (458752 & i5) | (i5 & 3670016));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fpt(this, f2, o7lVar, function1, i2, (byte) 1);
        }
    }

    public void D(float f2, o7l o7lVar, Function1 function1, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2053052491);
        int i3 = i2 | (wceVar.e(f2) ? 4 : 2) | (wceVar.h(o7lVar) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.h(this) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            m8g m8gVar = m8g.Large;
            int i4 = (i3 & 14) | 24576 | (i3 & SyslogConstants.LOG_ALERT);
            int i5 = i3 << 9;
            y(f2, o7lVar, null, null, m8gVar, function1, wceVar, i4 | (458752 & i5) | (i5 & 3670016));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fpt(this, f2, o7lVar, function1, i2, (byte) 0);
        }
    }

    public void E(o7l o7lVar, vfx vfxVar, h62 h62Var, gh5 gh5Var, rk5 rk5Var, int i2) {
        int i3;
        vfx vfxVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1766078022);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if ((i2 & 384) == 0) {
            i4 |= (i2 & 512) == 0 ? wceVar.h(h62Var) : wceVar.j(h62Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar.j(gh5Var) ? 2048 : 1024;
        }
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            py8 py8Var = py8.d;
            o7l o7lVarN = yg8.n(hzg.i(phw.b(phw.w(o7lVar, 3), 0.0f, 48.0f, 1), new g3b(h62Var)), py8Var.a(wceVar, (i4 >> 3) & 14).a, bb20.k);
            if (h62Var.equals(c62.a)) {
                ut3.H0(o7lVarN, 0.0f, 8.0f, 1);
            }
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
            hza.i((i4 >> 9) & 14, gh5Var, wceVar, true);
            vfxVar2 = py8Var;
        } else {
            wceVar.w0();
            vfxVar2 = vfxVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s6p(this, o7lVar, vfxVar2, h62Var, gh5Var, i2);
        }
    }

    public void F(vie vieVar, boolean z, rk5 rk5Var, int i2) {
        vieVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1822139088);
        byte b2 = 2;
        int i3 = (wceVar.h(vieVar) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= wceVar.i(z) ? 32 : 16;
        }
        byte b3 = 1;
        byte b4 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            gkg gkgVarU = yg8.U("draggable_point_pulsating_animation", wceVar, 0);
            float f2 = z ? 10.0f : 0.0f;
            float f3 = z ? 30.0f : 0.0f;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new wd1(b3);
                wceVar.R0(objO0);
            }
            oih oihVarN = uq50.N((Function1) objO0);
            y2t y2tVar = y2t.Restart;
            ekg ekgVarH = yg8.h(gkgVarU, f2, f3, uq50.M(oihVarN, y2tVar, 4), "draggable_point_pulsating_radius", wceVar, 28680, 0);
            float f4 = 0.8f;
            float f5 = z ? 0.8f : 0.0f;
            if (z) {
                f4 = 0.0f;
            }
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new wd1(b2);
                wceVar.R0(objO1);
            }
            ekg ekgVarH2 = yg8.h(gkgVarU, f5, f4, uq50.M(uq50.N((Function1) objO1), y2tVar, 4), "draggable_point_pulsating_opacity", wceVar, 28680, 0);
            ekg ekgVarH3 = yg8.h(gkgVarU, z ? 5.0f : 0.0f, z ? 7.0f : 0.0f, uq50.M(uq50.o0(1500, 0, null, 6), y2tVar, 4), "draggable_point_pulsating_stroke_width", wceVar, 28680, 0);
            Feature featureFromGeometry = Feature.fromGeometry(tsi.R(vieVar), (JsonObject) null, "id-pulsating-ring-animation");
            wceVar.G0(-1506905377);
            wceVar.G0(-492369756);
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
            }
            wceVar.w(false);
            Object objK0 = al6.K0(new Object[0], xje.C, null, new he1((String) objO2, b4), wceVar, 72, 0);
            wceVar = wceVar;
            xje xjeVar = (xje) objK0;
            wceVar.w(false);
            featureFromGeometry.getClass();
            xjeVar.j(new lje(featureFromGeometry));
            mx8 mx8Var = zfx.a;
            long jD = d19.d.d(wceVar);
            long jD2 = e19.d.d(wceVar);
            wceVar.G0(305520276);
            wceVar.G0(-492369756);
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = jg3.f(d6e.t("COMPOSE_LAYER_ID_circle", '_'), wceVar);
            }
            wceVar.w(false);
            String str = (String) objO3;
            wceVar.G0(-492369756);
            Object objO4 = wceVar.o0();
            if (objO4 == pk5Var) {
                objO4 = new mm4();
                wceVar.R0(objO4);
            }
            wceVar.w(false);
            mm4 mm4Var = (mm4) objO4;
            ((nqw) mm4Var.f).setValue(new s05(jD));
            ((nqw) mm4Var.o).setValue(new rl9(((Number) ekgVarH.getValue()).floatValue()));
            ((nqw) mm4Var.q).setValue(new s05(jD2));
            ((nqw) mm4Var.v).setValue(new rl9(((Number) ekgVarH3.getValue()).floatValue()));
            ((nqw) mm4Var.t).setValue(new rl9(((Number) ekgVarH2.getValue()).floatValue()));
            ((nqw) mm4Var.u).setValue(new op00());
            Unit unit = Unit.a;
            nie.e(xjeVar, str, mm4Var, wceVar, 8);
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ce1(this, vieVar, z, i2);
        }
    }

    public void G(b5y b5yVar, o7l o7lVar, rk5 rk5Var, int i2) {
        bx8 bx8Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1927708148);
        int i3 = i2 | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVar, py8.d.d(wceVar), bb20.k);
            zfx.b.getClass();
            o7l o7lVarJ0 = ut3.J0(o7lVarN, 0.0f, 0.0f, 0.0f, y29.E, 7);
            mok mokVarC = rj3.c(jy9.g, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ofj ofjVar = ofj.p;
            int i4 = f5y.a[b5yVar.ordinal()];
            if (i4 == 1) {
                zfx.a.getClass();
                mx8 mx8Var2 = mx8.a;
                bx8Var = bx8.y;
            } else if (i4 != 2) {
                k530.a();
                return;
            } else {
                zfx.a.getClass();
                mx8 mx8Var3 = mx8.a;
                bx8Var = bx8.z;
            }
            bx8 bx8Var2 = bx8Var;
            m8g m8gVar = m8g.Small;
            ofjVar.o(bx8Var2, null, phw.k(l7l.b, m8gVar.mo568getMeasurementD9Ej5fM()), m8gVar, l29.d, wceVar, 3120, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zmu((Object) this, (Object) b5yVar, (Object) o7lVar, i2, (byte) 26);
        }
    }

    public void H(final boolean z, final long j2, final long j3, final o7l o7lVar, y3e y3eVar, rk5 rk5Var, final int i2) {
        final y3e y3eVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-315365159);
        int i3 = i2 | (wceVar.i(z) ? 4 : 2) | (wceVar.g(j2) ? 32 : 16) | (wceVar.g(j3) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            o7l o7lVarM = uq50.m(yg8.n(phw.g(phw.e(o7lVar, 1.0f), 48.0f), j2, pwt.b(28.0f)), z ? 1.5f : 1.0f, j3, pwt.b(28.0f));
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarM);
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
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 6);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE);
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
            y3eVar2 = y3eVar;
            y3eVar2.invoke(kdu.a, wceVar, 54);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            y3eVar2 = y3eVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(z, j2, j3, o7lVar, y3eVar2, i2) { // from class: m2v
                public final /* synthetic */ boolean c;
                public final /* synthetic */ long d;
                public final /* synthetic */ long e;
                public final /* synthetic */ o7l f;
                public final /* synthetic */ y3e g;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(221185);
                    this.b.H(this.c, this.d, this.e, this.f, this.g, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public void I(o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-543385025);
        int i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            zfx.b.getClass();
            o7lVar2 = o7lVar;
            o7l o7lVarC = phw.c(ut3.J0(o7lVar, y29.E, 0.0f, 0.0f, 0.0f, 14), 1.0f);
            x05 x05VarA = v05.a(al6.f, jy9.o, wceVar, 6);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ofj ofjVar = ofj.p;
            o7l o7lVarN = phw.n(l7l.b, 20.0f);
            mx8 mx8Var = mx8.a;
            ofjVar.o(ex8.s, null, o7lVarN, null, l29.d, wceVar, 432, 8);
            wceVar.w(true);
        } else {
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y3s(this, o7lVar2, i2, (byte) 17);
        }
    }

    public void J(jdu jduVar, o2v o2vVar, i2v i2vVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        Function1 function2;
        String str;
        int i4;
        pk5 pk5Var;
        i2vVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1448854649);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(jduVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(o2vVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(i2vVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            function2 = function1;
            i3 |= wceVar.j(function2) ? 2048 : 1024;
        } else {
            function2 = function1;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.h(o7lVar) ? 16384 : 8192;
        }
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            zfx.b.getClass();
            o7l o7lVarJ = hzg.j(jduVar.a(1.0f, ut3.J0(o7lVar, y29.D, 0.0f, 0.0f, 0.0f, 14), true));
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarJ);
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
            String str2 = o2vVar.a;
            int i5 = i3 & 896;
            boolean z = i5 == 256;
            Object objO0 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (z || objO0 == pk5Var2) {
                str = str2;
                i4 = i5;
                pk5Var = pk5Var2;
                esu esuVar = new esu(1, i2vVar, i2v.class, "onSearchTextUpdate", "onSearchTextUpdate(Ljava/lang/String;)V", 0, (byte) 5);
                wceVar.R0(esuVar);
                objO0 = esuVar;
            } else {
                str = str2;
                i4 = i5;
                pk5Var = pk5Var2;
            }
            Function1 function3 = (Function1) ((dfh) objO0);
            boolean z2 = i4 == 256;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                fru fruVar = new fru(0, i2vVar, i2v.class, "onKeyboardSearch", "onKeyboardSearch()V", 0, (byte) 21);
                wceVar.R0(fruVar);
                objO1 = fruVar;
            }
            p.S(str, function3, (Function0) ((dfh) objO1), o2vVar.c, o2vVar.d, function2, d19.d.d(wceVar), o2vVar.b, wceVar, ((i3 << 6) & 458752) | 100663296);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yr((Object) this, (Object) jduVar, (Object) o2vVar, (Object) i2vVar, (Object) function1, (Object) o7lVar, i2, (byte) 15);
        }
    }

    public void K(final bpy bpyVar, final bpy bpyVar2, final Function0 function0, final o7l o7lVar, final gw9 gw9Var, int i2, boolean z, boolean z2, final boolean z3, final float f2, float f3, rk5 rk5Var, final int i3) {
        int i4;
        cpy cpyVar;
        Function0 function1;
        o7l o7lVar2;
        gw9 gw9Var2;
        wce wceVar;
        final int i5;
        final boolean z4;
        final boolean z5;
        final float f4;
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1951889263);
        if ((i3 & 6) == 0) {
            i4 = (wceVar2.h(bpyVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            cpyVar = bpyVar2;
            i4 |= wceVar2.h(cpyVar) ? 32 : 16;
        } else {
            cpyVar = bpyVar2;
        }
        if ((i3 & 384) == 0) {
            function1 = function0;
            i4 |= wceVar2.j(function1) ? 256 : 128;
        } else {
            function1 = function0;
        }
        if ((i3 & 3072) == 0) {
            o7lVar2 = o7lVar;
            i4 |= wceVar2.h(o7lVar2) ? 2048 : 1024;
        } else {
            o7lVar2 = o7lVar;
        }
        int i6 = i4 | 24576;
        if ((196608 & i3) == 0) {
            gw9Var2 = gw9Var;
            i6 |= wceVar2.h(gw9Var2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            gw9Var2 = gw9Var;
        }
        int i7 = i6 | 920125440;
        int i8 = (wceVar2.h(this) ? 16384 : 8192) | 3510;
        if (wceVar2.t0(i7 & 1, ((306783379 & i7) == 306783378 && (i8 & 9363) == 9362) ? false : true)) {
            float f5 = hw9.b;
            mx8 mx8Var = zfx.a;
            int i9 = i7 << 6;
            wceVar = wceVar2;
            h(bpyVar, cpyVar, function1, wy8.d, false, o7lVar2, null, gw9Var2, null, null, 3, true, z3, f2, f5, wceVar, (i7 & 14) | 24576 | (i7 & SyslogConstants.LOG_ALERT) | (i7 & 896) | (458752 & i9) | (i9 & 3670016) | (29360128 & i9) | (234881024 & i9) | (i9 & 1879048192), ((i7 >> 24) & 126) | 224640 | ((i8 << 6) & 3670016));
            z4 = true;
            i5 = 3;
            z5 = true;
            f4 = f5;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            i5 = i2;
            z4 = z;
            z5 = z2;
            f4 = f3;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: dw9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i3 | 1);
                    this.b.K(bpyVar, bpyVar2, function0, o7lVar, gw9Var, i5, z4, z5, z3, f2, f4, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public void L(float f2, o7l o7lVar, rk5 rk5Var, int i2, int i3) {
        int i4;
        float f3;
        a0t a0tVar;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1677841329);
        int i5 = (wceVar.e(f2) ? 4 : 2) | i2;
        int i6 = i3 & 2;
        if (i6 != 0) {
            i4 = i5 | 48;
        } else {
            i4 = i5 | (wceVar.h(o7lVar) ? 32 : 16);
        }
        int i7 = i4 | 384 | (wceVar.h(this) ? 2048 : 1024);
        if (wceVar.t0(i7 & 1, (i7 & 1171) != 1170)) {
            if (i6 != 0) {
                o7lVar = l7l.b;
            }
            o7l o7lVar3 = o7lVar;
            f3 = f2;
            y(f3, o7lVar3, null, null, m8g.ExtraSmall, null, wceVar, (i7 & 14) | 24576 | (i7 & SyslogConstants.LOG_ALERT) | 196608 | ((i7 << 9) & 3670016));
            a0tVar = this;
            o7lVar2 = o7lVar3;
        } else {
            f3 = f2;
            a0tVar = this;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sy2(a0tVar, f3, o7lVar2, i2, i3);
        }
    }

    public void M(vfx vfxVar, gh5 gh5Var, gh5 gh5Var2, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-446251786);
        int i3 = i2 | 2 | (wceVar.h(o7lVar) ? 2048 : 1024) | (wceVar.h(this) ? 16384 : 8192);
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            wceVar.y0();
            if ((i2 & 1) == 0 || wceVar.R()) {
                mx8 mx8Var = zfx.a;
                vfxVar = py8.d;
            } else {
                wceVar.w0();
            }
            int i4 = i3 & (-15);
            wceVar.x();
            u(new i0g(u94.None, vfxVar, gh5Var), o7lVar, wceVar, (i4 >> 6) & 1008);
        } else {
            wceVar.w0();
        }
        vfx vfxVar2 = vfxVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqf((Object) this, (Object) vfxVar2, (Object) gh5Var, (Object) o7lVar, i2, (byte) 1);
        }
    }

    public void N(ufx ufxVar, ufx ufxVar2, float f2, m8g m8gVar, o7l o7lVar, rk5 rk5Var, int i2) {
        ufx ufxVar3;
        int i3;
        float f3;
        float f4;
        fk3 fk3Var;
        ka3 ka3Var = jy9.g;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2016102958);
        if ((i2 & 6) == 0) {
            ufxVar3 = ufxVar;
            i3 = (wceVar.h(ufxVar3) ? 4 : 2) | i2;
        } else {
            ufxVar3 = ufxVar;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(ufxVar2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.e(f2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.f(m8gVar.ordinal()) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.h(o7lVar) ? 16384 : 8192;
        }
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            float fMo568getMeasurementD9Ej5fM = m8gVar.mo568getMeasurementD9Ej5fM();
            int i4 = hpt.a[m8gVar.ordinal()];
            if (i4 == 1 || i4 == 2) {
                zfx.b.getClass();
                f3 = y29.A;
            } else if (i4 != 3 && i4 != 4 && i4 != 5) {
                k530.a();
                return;
            } else {
                zfx.b.getClass();
                f3 = y29.C;
            }
            float f5 = fMo568getMeasurementD9Ej5fM + f3;
            o7l o7lVarM = phw.m(o7lVar, f5, f5, 0.0f, 0.0f, 12);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarM);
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
            l7l l7lVar = l7l.b;
            fk3 fk3Var2 = fk3.a;
            if (f2 < 1.0f) {
                wceVar.F0(-462663589);
                f4 = fMo568getMeasurementD9Ej5fM;
                fk3Var = fk3Var2;
                ofj.p.g(new l8g(R.drawable.ic_denali_star), null, phw.m(fk3Var2.a(l7lVar, ka3Var), fMo568getMeasurementD9Ej5fM, fMo568getMeasurementD9Ej5fM, 0.0f, 0.0f, 12), m8gVar, ufxVar2, wceVar, ((i3 << 9) & 57344) | (i3 & 7168) | 48, 0);
                wceVar.w(false);
            } else {
                f4 = fMo568getMeasurementD9Ej5fM;
                fk3Var = fk3Var2;
                wceVar.F0(-462174006);
                wceVar.w(false);
            }
            float f6 = f4;
            iyi.a(f6, m8gVar, f2, ufxVar3, phw.m(fk3Var.a(l7lVar, ka3Var), f6, f4, 0.0f, 0.0f, 12), wceVar, ((i3 >> 6) & SyslogConstants.LOG_ALERT) | (i3 & 896) | ((i3 << 9) & 7168));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new efp(this, ufxVar, ufxVar2, f2, m8gVar, o7lVar, i2);
        }
    }

    public void O(c5y c5yVar, boolean z, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        ufx ufxVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1250947186);
        byte b2 = 16;
        int i3 = i2 | (wceVar.h(c5yVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | 3072;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z2 = (i3 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new vj2(z, b2);
                wceVar.R0(objO0);
            }
            l7l l7lVar = l7l.b;
            o7l o7lVarC = yhv.c(l7lVar, true, (Function1) objO0);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = u.d(wceVar);
            }
            o7l o7lVarB = b.b(o7lVarC, (lgl) objO1, null, false, null, null, function0, 28);
            float f2 = y29.G;
            o7l o7lVarJ0 = ut3.J0(o7lVarB, f2, 0.0f, f2, y29.E, 2);
            mok mokVarC = rj3.c(jy9.g, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            bpy bpyVar = c5yVar.a;
            if (z) {
                mx8 mx8Var = zfx.a;
                ufxVar = l29.d;
            } else {
                mx8 mx8Var2 = zfx.a;
                ufxVar = o29.d;
            }
            vlfVar.J(bpyVar, null, new uhy(3), ufxVar, viy.Size200, 2, 1, null, null, null, wceVar, 1794048, 898);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wk((Object) this, (Object) c5yVar, z, (b4e) function0, (Object) o7lVar2, i2, (byte) 18);
        }
    }

    public void P(final tfg tfgVar, final int i2, final Function1 function1, final d5y d5yVar, final int i3, final long j2, final long j3, final boolean z, final o7l o7lVar, rk5 rk5Var, final int i4) {
        tfg tfgVar2;
        int i5;
        int i6;
        Function1 function2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-93433963);
        if ((i4 & 6) == 0) {
            tfgVar2 = tfgVar;
            i5 = (wceVar.h(tfgVar2) ? 4 : 2) | i4;
        } else {
            tfgVar2 = tfgVar;
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 = i2;
            i5 |= wceVar.f(i6) ? 32 : 16;
        } else {
            i6 = i2;
        }
        if ((i4 & 384) == 0) {
            function2 = function1;
            i5 |= wceVar.j(function2) ? 256 : 128;
        } else {
            function2 = function1;
        }
        if ((i4 & 3072) == 0) {
            i5 |= wceVar.f(d5yVar.ordinal()) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= wceVar.f(i3) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i5 |= wceVar.g(j2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i4) == 0) {
            i5 |= wceVar.g(j3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i4) == 0) {
            i5 |= wceVar.i(z) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i5 |= wceVar.h(o7lVar) ? 67108864 : 33554432;
        }
        if (wceVar.t0(i5 & 1, (i5 & 38347923) != 38347922)) {
            o7l o7lVarC = yhv.c(o7lVar, false, new gru((byte) 23));
            boolean z2 = ((i5 & 14) == 4) | ((i5 & SyslogConstants.LOG_ALERT) == 32) | ((i5 & 896) == 256) | ((57344 & i5) == 16384) | ((i5 & 7168) == 2048) | ((458752 & i5) == 131072) | ((3670016 & i5) == 1048576) | ((i5 & 29360128) == 8388608);
            Object objO0 = wceVar.o0();
            if (z2 || objO0 == qk5.a) {
                final tfg tfgVar3 = tfgVar2;
                final int i7 = i6;
                final Function1 function3 = function2;
                Function2 function4 = new Function2() { // from class: y4y
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        List listC;
                        int i8;
                        int i9;
                        int i10;
                        fhx fhxVar = (fhx) obj;
                        b96 b96Var = (b96) obj2;
                        Integer num = 0;
                        fhxVar.getClass();
                        long jA = b96.a(b96Var.a, 0, Integer.MAX_VALUE, 0, 0, 12);
                        e5y e5yVar = e5y.NaturalTabs;
                        tfg tfgVar4 = tfgVar3;
                        int i11 = i7;
                        Function1 function5 = function3;
                        List listJ = fhxVar.j(e5yVar, new gh5(true, -468818044, new tdf(tfgVar4, i11, function5, (byte) 1)));
                        ArrayList arrayList = new ArrayList(jz4.q(10, listJ));
                        Iterator it = listJ.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((znk) it.next()).S(jA));
                        }
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(Integer.valueOf(((jdq) it2.next()).b));
                        }
                        int iD0 = CollectionsKt.D0(arrayList2);
                        int i12 = i3;
                        boolean z3 = i12 > 0 && iD0 <= i12;
                        d5y d5yVar2 = d5yVar;
                        boolean z4 = z3 && d5yVar2 == d5y.FullWidth;
                        if (z3) {
                            iD0 = i12;
                        }
                        byte b2 = 2;
                        Integer num2 = null;
                        if (z4) {
                            List listJ2 = fhxVar.j(e5y.DisplayTabs, new gh5(true, 139387365, new tdf(tfgVar4, i11, function5, b2)));
                            arrayList = new ArrayList(jz4.q(10, listJ2));
                            Iterator it3 = listJ2.iterator();
                            int i13 = 0;
                            while (it3.hasNext()) {
                                Object next = it3.next();
                                int i14 = i13 + 1;
                                if (i13 < 0) {
                                    iz4.p();
                                    throw null;
                                }
                                znk znkVar = (znk) next;
                                Iterator it4 = it3;
                                Integer num3 = num;
                                long j4 = b96Var.a;
                                b96 b96Var2 = b96Var;
                                int size = tfgVar4.b.size();
                                if (size == 0) {
                                    i9 = 0;
                                } else {
                                    i9 = (i12 / size) + (i13 < i12 % size ? 1 : 0);
                                }
                                int size2 = tfgVar4.b.size();
                                if (size2 == 0) {
                                    i10 = 0;
                                } else {
                                    i10 = (i12 / size2) + (i13 < i12 % size2 ? 1 : 0);
                                }
                                arrayList.add(znkVar.S(b96.a(j4, i9, i10, 0, 0, 12)));
                                num = num3;
                                i13 = i14;
                                it3 = it4;
                                b96Var = b96Var2;
                            }
                        }
                        Integer num4 = num;
                        final ArrayList arrayList3 = arrayList;
                        if (z4) {
                            int size3 = tfgVar4.b.size();
                            arrayList2 = new ArrayList(size3);
                            int i15 = 0;
                            while (i15 < size3) {
                                int size4 = tfgVar4.b.size();
                                if (size4 == 0) {
                                    i8 = 0;
                                } else {
                                    i8 = (i12 / size4) + (i15 < i12 % size4 ? 1 : 0);
                                }
                                arrayList2.add(Integer.valueOf(i8));
                                i15++;
                            }
                        }
                        Integer numValueOf = Integer.valueOf((z3 && d5yVar2 == d5y.Center) ? (i12 - CollectionsKt.D0(arrayList2)) / 2 : 0);
                        int iQ = jz4.q(9, arrayList2);
                        if (iQ == 0) {
                            listC = a.c(numValueOf);
                        } else {
                            ArrayList arrayList4 = new ArrayList(iQ + 1);
                            arrayList4.add(numValueOf);
                            Iterator it5 = arrayList2.iterator();
                            while (it5.hasNext()) {
                                numValueOf = Integer.valueOf(numValueOf.intValue() + ((Number) it5.next()).intValue());
                                arrayList4.add(numValueOf);
                            }
                            listC = arrayList4;
                        }
                        final List listR = CollectionsKt.R(1, listC);
                        Iterator it6 = arrayList3.iterator();
                        if (it6.hasNext()) {
                            Integer numValueOf2 = Integer.valueOf(((jdq) it6.next()).c);
                            while (it6.hasNext()) {
                                Integer numValueOf3 = Integer.valueOf(((jdq) it6.next()).c);
                                if (numValueOf2.compareTo(numValueOf3) < 0) {
                                    numValueOf2 = numValueOf3;
                                }
                            }
                            num2 = numValueOf2;
                        }
                        final int iIntValue = num2 != null ? num2.intValue() : 0;
                        final int iIntValue2 = ((Number) ((i11 < 0 || i11 >= listR.size()) ? num4 : listR.get(i11))).intValue();
                        final int iIntValue3 = ((Number) ((i11 < 0 || i11 >= arrayList2.size()) ? num4 : arrayList2.get(i11))).intValue();
                        zfx.b.getClass();
                        y29 y29Var = y29.a;
                        final int iN = fhxVar.N(1.5f);
                        final int iN2 = fhxVar.N(1.0f);
                        znk znkVar2 = (znk) CollectionsKt.U(fhxVar.j(e5y.Indicator, new gh5(true, 771992555, new qf9(j2, b2))));
                        if (!((iIntValue3 >= 0) & (iN >= 0))) {
                            img.a("width and height must be >= 0");
                        }
                        final jdq jdqVarS = znkVar2.S(e96.h(iIntValue3, iIntValue3, iN, iN));
                        znk znkVar3 = (znk) CollectionsKt.U(fhxVar.j(e5y.Separator, new gh5(true, -1650144063, new qf9(j3, (byte) 3))));
                        if (!((iD0 >= 0) & (iN2 >= 0))) {
                            img.a("width and height must be >= 0");
                        }
                        final jdq jdqVarS2 = znkVar3.S(e96.h(iD0, iD0, iN2, iN2));
                        final boolean z5 = z;
                        return ook.w0(fhxVar, iD0, iIntValue, new Function1() { // from class: a5y
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                idq idqVar = (idq) obj3;
                                idqVar.getClass();
                                int i16 = 0;
                                for (Object obj4 : arrayList3) {
                                    int i17 = i16 + 1;
                                    if (i16 < 0) {
                                        iz4.p();
                                        throw null;
                                    }
                                    idqVar.r((jdq) obj4, ((Number) listR.get(i16)).intValue(), 0, 0.0f);
                                    i16 = i17;
                                }
                                boolean z6 = z5;
                                int i18 = iIntValue;
                                if (z6) {
                                    idqVar.r(jdqVarS2, 0, i18 - iN2, 0.0f);
                                }
                                if (iIntValue3 > 0) {
                                    idqVar.r(jdqVarS, iIntValue2, i18 - iN, 0.0f);
                                }
                                return Unit.a;
                            }
                        });
                    }
                };
                wceVar.R0(function4);
                objO0 = function4;
            }
            jq6.k(o7lVarC, (Function2) objO0, wceVar, 0, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: z4y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i4 | 1);
                    this.b.P(tfgVar, i2, function1, d5yVar, i3, j2, j3, z, o7lVar, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    @Override // defpackage.tl6
    public Object Q(Object obj) {
        return (t6t) obj;
    }

    public void R(int i2, int i3, rk5 rk5Var, o7l o7lVar, cpy cpyVar, cpy cpyVar2) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(241015478);
        int i4 = i3 | (wceVar2.h(cpyVar) ? 4 : 2) | (wceVar2.h(cpyVar2) ? 32 : 16) | (wceVar2.f(i2) ? 256 : 128) | (wceVar2.h(o7lVar) ? 2048 : 1024);
        if (wceVar2.t0(i4 & 1, (i4 & 1171) != 1170)) {
            float f2 = hw9.a;
            x05 x05VarA = v05.a(new j42(4.0f, true, new b31((byte) 25)), jy9.o, wceVar2, 6);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            riy riyVar = riy.Size100;
            mx8 mx8Var = zfx.a;
            vlfVar.y(cpyVar, null, null, l29.d, riyVar, null, null, 2, i2, null, wceVar2, (i4 & 14) | 12607488 | ((i4 << 18) & 234881024), 6, 614);
            wceVar = wceVar2;
            if (cpyVar2 == null) {
                wceVar.F0(-1307096784);
                wceVar.w(false);
            } else {
                wceVar.F0(-1307096783);
                if (cpyVar2.c(wceVar, 0).length() > 0) {
                    wceVar.F0(1533685955);
                    vlfVar.I(cpyVar2, e78.T(l7l.b, "DynamicButton.Subtitle"), null, o29.d, uiy.Size100, 2, 1, null, null, null, wceVar, 1794096, 6, 900);
                    wceVar.w(false);
                } else {
                    wceVar.F0(1534076679);
                    wceVar.w(false);
                }
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee(this, cpyVar, cpyVar2, i2, o7lVar, i3);
        }
    }

    public void S(String str, Function1 function1, Function0 function0, kmd kmdVar, vmd vmdVar, Function1 function2, long j2, cpy cpyVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        str.getClass();
        function1.getClass();
        function0.getClass();
        kmdVar.getClass();
        vmdVar.getClass();
        function2.getClass();
        cpyVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-226380125);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.j(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.j(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? wceVar2.h(kmdVar) : wceVar2.j(kmdVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar2.h(vmdVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar2.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            i3 |= wceVar2.g(j2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i3 |= wceVar2.h(cpyVar) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i3 |= wceVar2.h(this) ? 67108864 : 33554432;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 38347923) != 38347922)) {
            Object[] objArr = new Object[0];
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new usa(str, (byte) 4);
                wceVar2.R0(objO0);
            }
            uhl uhlVarJ0 = al6.J0(objArr, vly.d, (Function0) objO0, wceVar2, 0);
            uhlVarJ0.setValue(vly.b((vly) uhlVarJ0.getValue(), str, 0L, 6));
            o7l o7lVarV = phw.v(ga20.m(phw.e(ln1.q0(l7l.b, -16.0f, 0.0f, 2), 1.0f), 0.0f), 1);
            boolean z2 = (458752 & i3) == 131072;
            Object objO1 = wceVar2.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new dep(function2, (byte) 18);
                wceVar2.R0(objO1);
            }
            o7l o7lVarH = p45.H(uq50.T(o7lVarV, (Function1) objO1), vmdVar);
            vly vlyVar = (vly) uhlVarJ0.getValue();
            mx8 mx8Var = zfx.a;
            long jD = l29.d.d(wceVar2);
            long jD2 = c29.d.d(wceVar2);
            long jD3 = c09.d.d(wceVar2);
            long jD4 = d29.d.d(wceVar2);
            d19 d19Var = d19.d;
            boolean z3 = true;
            mr8 mr8VarL = ofj.L(jD, jD2, j2, jD3, jD4, d19Var.d(wceVar2), d19Var.d(wceVar2), d19Var.d(wceVar2), wceVar2, 2064256);
            tiy tiyVar = tiy.Size200;
            f39 f39Var = f39.LineHeightExtraLoose;
            tiyVar.getClass();
            f39Var.getClass();
            ((uat) tiyVar.getFontStyle().getFont()).getClass();
            grd grdVar = ((uat) tiyVar.getFontStyle().getFont()).b;
            kqd kqdVarZ = hzg.Z(tiyVar.getFontStyle().getFont());
            long jK0 = al6.k0(wceVar2, tiyVar.getSize());
            long jK1 = al6.k0(wceVar2, tiyVar.getSize());
            float fC = qoy.c(f39Var.m407getValueXSAIIZE());
            roy.a(jK1);
            ioy ioyVar = new ioy(0L, jK0, grdVar, new crd(0), kqdVarZ, 0L, null, 0, roy.l(jK1 & 1095216660480L, fC * qoy.c(jK1)), null, null, 0, 16646097);
            fih fihVar = new fih(2, 0, 3, 118);
            boolean z4 = ((i3 & 7168) == 2048 || ((i3 & 4096) != 0 && wceVar2.j(kmdVar))) | ((i3 & 896) == 256);
            Object objO2 = wceVar2.o0();
            if (z4 || objO2 == pk5Var) {
                objO2 = new j2v(kmdVar, function0, (byte) 0);
                wceVar2.R0(objO2);
            }
            dih dihVar = new dih(null, null, null, (Function1) objO2, 47);
            boolean zH = wceVar2.h(uhlVarJ0) | (i4 == 4);
            if ((i3 & SyslogConstants.LOG_ALERT) != 32) {
                z3 = false;
            }
            boolean z5 = zH | z3;
            Object objO3 = wceVar2.o0();
            if (z5 || objO3 == pk5Var) {
                objO3 = new k2v(uhlVarJ0, str, function1, (byte) 0);
                wceVar2.R0(objO3);
            }
            wceVar = wceVar2;
            j740.l(vlyVar, (Function1) objO3, o7lVarH, false, ioyVar, szr.K(1799988382, wceVar2, new yyc(cpyVar)), null, fihVar, dihVar, true, 0, 0, null, mr8VarL, wceVar, 12582912, 495448);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new l2v(this, str, function1, function0, kmdVar, vmdVar, function2, j2, cpyVar, i2);
        }
    }

    public JSONArray W(String str, List list) {
        boolean zF;
        Set set = qp6.a;
        if (set.contains(this)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            ArrayList<zm1> arrayListO0 = CollectionsKt.O0(list);
            gxa.c(arrayListO0);
            boolean z = false;
            if (!set.contains(this)) {
                try {
                    xuc xucVarF = avc.f(str, false);
                    if (xucVarF != null) {
                        z = xucVarF.a;
                    }
                } catch (Throwable th) {
                    qp6.a(this, th);
                }
            }
            for (zm1 zm1Var : arrayListO0) {
                String str2 = zm1Var.f;
                JSONObject jSONObject = zm1Var.b;
                if (str2 == null) {
                    zF = true;
                } else {
                    String string = jSONObject.toString();
                    string.getClass();
                    zF = Intrinsics.f(cb60.F(string), str2);
                }
                if (zF) {
                    boolean z2 = zm1Var.c;
                    if (!z2 || (z2 && z)) {
                        jSONArray.put(jSONObject);
                    }
                } else {
                    Intrinsics.j(zm1Var, "Event with invalid checksum: ");
                    y8c y8cVar = y8c.a;
                }
            }
            return jSONArray;
        } catch (Throwable th2) {
            qp6.a(this, th2);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    public Object X(h12 h12Var, i6t i6tVar, ofy ofyVar, yk6 yk6Var) {
        g12 g12Var;
        ofy ofyVar2;
        Object objK0;
        h12 h12Var2 = h12Var;
        i6t i6tVar2 = i6tVar;
        if (yk6Var instanceof g12) {
            g12Var = (g12) yk6Var;
            int i2 = g12Var.m;
            if ((i2 & Level.ALL_INT) != 0) {
                g12Var.m = i2 - Level.ALL_INT;
            } else {
                g12Var = new g12(this, yk6Var);
            }
        } else {
            g12Var = new g12(this, yk6Var);
        }
        Object obj = g12Var.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = g12Var.m;
        i12 i12Var = null;
        Object[] objArr = 0;
        if (i3 == 0) {
            hzg.W(obj);
            long j2 = h12Var2.a;
            g12Var.h = h12Var2;
            g12Var.i = i6tVar2;
            ofyVar2 = ofyVar;
            g12Var.j = ofyVar2;
            g12Var.m = 1;
            ov9 ov9Var = (ov9) i6tVar2;
            objK0 = ln1.K0((io6) ov9Var.d, new lv8(ov9Var, j2, objArr == true ? 1 : 0, (byte) 11), g12Var);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ofy ofyVar3 = g12Var.j;
            i6tVar2 = g12Var.i;
            h12 h12Var3 = g12Var.h;
            hzg.W(obj);
            ofyVar2 = ofyVar3;
            h12Var2 = h12Var3;
            objK0 = obj;
        }
        a8h a8hVar = (a8h) objK0;
        if (a8hVar != null) {
            tfj.i(ofyVar2.a(), "AreaDownloadWorker", "Hydration 1: JoinModelAreaDownloadRequest: " + a8hVar, null, 12);
        } else {
            a8hVar = null;
        }
        if (a8hVar != null) {
            fc8 fc8Var = a8hVar.a;
            String str = h12Var2.b;
            i6tVar2.getClass();
            m22 m22Var = new m22(fc8Var.a, ((ov9) i6tVar2).u(fc8Var.c), njk.valueOf(fc8Var.d), y50.valueOf(fc8Var.f));
            List list = a8hVar.b;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                phd.g(((gc8) it.next()).b, arrayList);
            }
            i12 i12Var2 = new i12(new n12(str, arrayList, m22Var, fc8Var.h));
            tfj.i(ofyVar2.a(), "AreaDownloadWorker", "Hydration 2: Params: " + i12Var2, null, 12);
            i12Var = i12Var2;
        }
        if (i12Var != null) {
            return i12Var;
        }
        k530.f("AreaDownloadWorker was not started with valid parameters");
        return null;
    }

    public void Y(tfg tfgVar, int i2, Function1 function1, o7l o7lVar, d5y d5yVar, boolean z, zyu zyuVar, rk5 rk5Var, int i3, int i4) {
        int i5;
        zyu zyuVarL;
        d5y d5yVar2;
        boolean z2;
        d5y d5yVar3;
        boolean z3;
        hqw hqwVar;
        tfgVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1517035511);
        if ((i3 & 6) == 0) {
            i5 = (wceVar.h(tfgVar) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= wceVar.f(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        int i6 = i5 | 221184;
        if ((1572864 & i3) == 0) {
            if ((i4 & 64) == 0) {
                zyuVarL = zyuVar;
                int i7 = wceVar.h(zyuVarL) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
                i6 |= i7;
            } else {
                zyuVarL = zyuVar;
            }
            i6 |= i7;
        } else {
            zyuVarL = zyuVar;
        }
        if (wceVar.t0(i6 & 1, (599187 & i6) != 599186)) {
            wceVar.y0();
            if ((i3 & 1) == 0 || wceVar.R()) {
                d5y d5yVar4 = d5y.Left;
                if ((i4 & 64) != 0) {
                    zyuVarL = szr.L(wceVar);
                    i6 &= -3670017;
                }
                d5yVar3 = d5yVar4;
                z3 = true;
            } else {
                wceVar.w0();
                if ((i4 & 64) != 0) {
                    i6 &= -3670017;
                }
                d5yVar3 = d5yVar;
                z3 = z;
            }
            wceVar.x();
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.b(0);
                wceVar.R0(objO0);
            }
            hqw hqwVar2 = (hqw) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = androidx.compose.runtime.b.b(0);
                wceVar.R0(objO1);
            }
            hqw hqwVar3 = (hqw) objO1;
            j39 j39Var = (j39) wceVar.n(lm5.h);
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = pqw.b(new ycv((Object) j39Var, (Object) hqwVar3, (byte) 24));
                wceVar.R0(objO2);
            }
            w5x w5xVar = (w5x) objO2;
            mx8 mx8Var = zfx.a;
            long jD = hz8.d.d(wceVar);
            long jD2 = cz8.d.d(wceVar);
            o7l o7lVarN = yg8.n(phw.e(o7lVar, 1.0f), py8.d.d(wceVar), bb20.k);
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = new kht(hqwVar2, (byte) 5);
                wceVar.R0(objO3);
            }
            o7l o7lVarN0 = cn3.n0(o7lVarN, (Function1) objO3);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN0);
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
            int iG = hqwVar2.g();
            l7l l7lVar = l7l.b;
            o7l o7lVarQ = szr.Q(l7lVar, zyuVarL, true, false);
            Object objO4 = wceVar.o0();
            byte b2 = 6;
            if (objO4 == pk5Var) {
                hqwVar = hqwVar3;
                objO4 = new kht(hqwVar, b2);
                wceVar.R0(objO4);
            } else {
                hqwVar = hqwVar3;
            }
            o7l o7lVarN1 = cn3.n0(o7lVarQ, (Function1) objO4);
            int i8 = (i6 & 14) | 805306368 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | ((i6 >> 3) & 7168) | ((i6 << 6) & 29360128);
            a0t a0tVar = r;
            a0tVar.P(tfgVar, i2, function1, d5yVar3, iG, jD2, jD, z3, o7lVarN1, wceVar, i8);
            int iG2 = hqwVar.g();
            fk3 fk3Var = fk3.a;
            if (iG2 <= 0 || !zyuVarL.c()) {
                wceVar.F0(-71785805);
                wceVar.w(false);
            } else {
                wceVar.F0(-72045275);
                a0tVar.G(b5y.Start, phw.g(fk3Var.a(l7lVar, jy9.f), ((fp9) w5xVar.getValue()).b), wceVar, 390);
                wceVar.w(false);
            }
            if (hqwVar.g() <= 0 || !zyuVarL.d()) {
                wceVar.F0(-71448525);
                wceVar.w(false);
            } else {
                wceVar.F0(-71704151);
                a0tVar.G(b5y.End, phw.g(fk3Var.a(l7lVar, jy9.h), ((fp9) w5xVar.getValue()).b), wceVar, 390);
                wceVar.w(false);
            }
            wceVar.w(true);
            d5yVar2 = d5yVar3;
            z2 = z3;
        } else {
            wceVar.w0();
            d5yVar2 = d5yVar;
            z2 = z;
        }
        zyu zyuVar2 = zyuVarL;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kdi(this, tfgVar, i2, function1, o7lVar, d5yVar2, z2, zyuVar2, i3, i4);
        }
    }

    public void Z(Function0 function0, Function0 function1, o7l o7lVar, int i2, String str, rk5 rk5Var, int i3) {
        o7l o7lVar2;
        String str2;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2028154459);
        int i4 = i3 | (wceVar.j(function0) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | 384 | (wceVar.f(i2) ? 2048 : 1024);
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            e8g e8gVar = i2 > 0 ? new e8g(String.valueOf(i2)) : null;
            e0t e0tVar = e0t.j;
            mx8 mx8Var = mx8.a;
            List listJ = iz4.j(new f8g(fx8.r, uq50.d0(wceVar, R.string.layer_menu_content_description), uq50.d0(wceVar, R.string.tile_layer_selector_title_plural), function0, false, e8gVar, 48), new f8g(ix8.B, uq50.d0(wceVar, R.string.feature_prompt_trail_conditions_name), uq50.d0(wceVar, R.string.tile_layer_selector_title_plural), function1, false, null, SyslogConstants.LOG_ALERT));
            l7l l7lVar = l7l.b;
            e0tVar.K(listJ, l7lVar, null, null, true, wceVar, 24624, 12);
            str2 = "";
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            str2 = str;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ob(this, function0, function1, o7lVar2, i2, str2, i3);
        }
    }

    @Override // defpackage.pwl
    public void a(Activity activity, Object obj) {
        activity.getClass();
    }

    @Override // defpackage.b24
    public long b() {
        return -1L;
    }

    @Override // defpackage.b24
    public z14 d() {
        return z14.UNKNOWN;
    }

    @Override // defpackage.b24
    public f6y e() {
        return f6y.b;
    }

    @Override // defpackage.dcd
    public float f(float f2, float f3, long j2) {
        return 0.0f;
    }

    public void g(apy apyVar, kl4 kl4Var, o7l o7lVar, boolean z, x8g x8gVar, e9g e9gVar, vmd vmdVar, Function1 function1, rk5 rk5Var, int i2) {
        int i3;
        o7l o7lVarY;
        float f2;
        long jD;
        boolean z2;
        kl4Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1422197588);
        int i4 = i2 | (wceVar.h(apyVar) ? 4 : 2) | (wceVar.h(o7lVar) ? 256 : 128) | (wceVar.i(z) ? 2048 : 1024) | (wceVar.h(x8gVar) ? 16384 : 8192) | (wceVar.h(e9gVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | 524288 | (wceVar.j(function1) ? 8388608 : 4194304);
        byte b2 = 1;
        if (wceVar.t0(i4 & 1, (4793491 & i4) != 4793490)) {
            wceVar.y0();
            if ((i2 & 1) == 0 || wceVar.R()) {
                i3 = i4 & (-3670017);
                vmdVar = new vmd();
            } else {
                wceVar.w0();
                i3 = i4 & (-3670017);
                vmdVar = vmdVar;
            }
            wceVar.x();
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                wceVar.R0(vmdVar);
                objO0 = vmdVar;
            }
            vmd vmdVar2 = (vmd) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = u.d(wceVar);
            }
            lgl lglVar = (lgl) objO1;
            uhl uhlVarT = jq6.t(lglVar, wceVar, 6);
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO2);
            }
            uhl uhlVar = (uhl) objO2;
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = new amd(lglVar, uhlVar, null, b2);
                wceVar.R0(objO3);
            }
            isg.k(wceVar, lglVar, (Function2) objO3);
            float f3 = 1.0f;
            if (((Boolean) uhlVarT.getValue()).booleanValue()) {
                wceVar.F0(-909899264);
                wceVar.F0(-2140991231);
                mx8 mx8Var = zfx.a;
                long jD2 = fz8.d.d(wceVar);
                owt owtVarB = pwt.b(8.0f);
                o7lVar.getClass();
                o7lVarY = yg8.y(o7lVar, new z7l(f3, owtVarB, jD2));
                wceVar.w(false);
                wceVar.w(false);
            } else {
                wceVar.F0(-909878525);
                wceVar.w(false);
                o7lVarY = o7lVar;
            }
            o7l o7lVarX = o41.x(p45.H(o7lVarY, vmdVar2), lglVar, 1);
            boolean z3 = (i3 & 29360128) == 8388608;
            int i5 = i3;
            int i6 = i5 & 7168;
            boolean z4 = z3 | (i6 == 2048);
            Object objO4 = wceVar.o0();
            if (z4 || objO4 == pk5Var) {
                objO4 = new kk4((byte) 4, function1, z);
                wceVar.R0(objO4);
            }
            o7l o7lVarB = b.b(o7lVarX, lglVar, null, false, null, null, (Function0) objO4, 28);
            boolean z5 = i6 == 2048;
            Object objO5 = wceVar.o0();
            if (z5 || objO5 == pk5Var) {
                objO5 = new le2((Object) kl4Var, z, (byte) 12);
                wceVar.R0(objO5);
            }
            o7l o7lVarI = hzg.i(yhv.c(o7lVarB, false, (Function1) objO5), pwt.b(8.0f));
            if (((Boolean) uhlVar.getValue()).booleanValue()) {
                wceVar.F0(-909899264);
                wceVar.F0(879907772);
                mx8 mx8Var2 = zfx.a;
                o7lVarI = yg8.n(o7lVarI, qy8.d.d(wceVar), bb20.k);
                wceVar.w(false);
                wceVar.w(false);
            } else {
                wceVar.F0(-909878525);
                wceVar.w(false);
            }
            if (z) {
                zfx.b.getClass();
                y29 y29Var = y29.a;
                f2 = 2.0f;
            } else {
                f2 = 1.0f;
            }
            if (z) {
                wceVar.F0(-1161914994);
                mx8 mx8Var3 = zfx.a;
                jD = cz8.d.d(wceVar);
                wceVar.w(false);
            } else {
                wceVar.F0(-1161813655);
                mx8 mx8Var4 = zfx.a;
                jD = gz8.d.d(wceVar);
                wceVar.w(false);
            }
            o7l o7lVarW = e78.w(uq50.m(o7lVarI, f2, jD, pwt.b(8.0f)));
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarW);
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
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(l7lVar, 0.0f, 12.0f, 1);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarH0);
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
            if (x8gVar == null) {
                wceVar.F0(-592187428);
                wceVar.w(false);
                z2 = true;
            } else {
                wceVar.F0(-592187427);
                z2 = true;
                ofj.p.a(x8gVar, e9gVar, null, ut3.J0(l7lVar, 16.0f, 0.0f, 0.0f, 0.0f, 14), null, null, wceVar, ((i5 >> 12) & SyslogConstants.LOG_ALERT) | 3456, 48);
                Unit unit = Unit.a;
                wceVar.w(false);
            }
            vlf.u.I(apyVar, ut3.J0(l7lVar, x8gVar == null ? 16.0f : 8.0f, 0.0f, 16.0f, 0.0f, 10), new uhy(3), l29.d, null, 0, 0, null, null, null, wceVar, i5 & 14, 0, 1008);
            wceVar = wceVar;
            wceVar.w(z2);
            wceVar.w(z2);
        } else {
            wceVar.w0();
        }
        vmd vmdVar3 = vmdVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new njm(this, apyVar, kl4Var, o7lVar, z, x8gVar, e9gVar, vmdVar3, function1, i2);
        }
    }

    @Override // defpackage.nfy
    public String getName() {
        return "LogcatPerfNoFile";
    }

    public void h(final cpy cpyVar, final cpy cpyVar2, final Function0 function0, final ufx ufxVar, final boolean z, final o7l o7lVar, final gw9 gw9Var, final gw9 gw9Var2, final cpy cpyVar3, final Integer num, final int i2, final boolean z2, final boolean z3, final float f2, final float f3, rk5 rk5Var, final int i3, final int i4) {
        int i5;
        ufx ufxVar2;
        int i6;
        boolean z4;
        wce wceVar;
        boolean z5;
        String strC;
        String strC2;
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1035291626);
        if ((i3 & 6) == 0) {
            i5 = (wceVar2.h(cpyVar) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= wceVar2.h(cpyVar2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= wceVar2.j(function0) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            ufxVar2 = ufxVar;
            i5 |= wceVar2.h(ufxVar2) ? 2048 : 1024;
        } else {
            ufxVar2 = ufxVar;
        }
        if ((i3 & 24576) == 0) {
            i5 |= wceVar2.i(z) ? 16384 : 8192;
        }
        int i7 = i3 & 196608;
        int i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        if (i7 == 0) {
            i5 |= wceVar2.h(o7lVar) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= wceVar2.h(gw9Var) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= wceVar2.h(gw9Var2) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= wceVar2.h(cpyVar3) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i5 |= wceVar2.h(num) ? 536870912 : 268435456;
        }
        int i9 = i5;
        if ((i4 & 6) == 0) {
            i6 = i4 | (wceVar2.f(i2) ? 4 : 2);
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= wceVar2.i(true) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= wceVar2.i(z2) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            z4 = z3;
            i6 |= wceVar2.i(z4) ? 2048 : 1024;
        } else {
            z4 = z3;
        }
        if ((i4 & 24576) == 0) {
            i6 |= wceVar2.e(f2) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            if (wceVar2.e(f3)) {
                i8 = 131072;
            }
            i6 |= i8;
        }
        int i10 = i6;
        if (wceVar2.t0(i9 & 1, ((i9 & 306783379) == 306783378 && (74899 & i10) == 74898) ? false : true)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new zhl(Boolean.valueOf(z4));
                wceVar2.R0(objO0);
            }
            zhl zhlVar = (zhl) objO0;
            boolean zI = wceVar2.i(zhlVar.p0()) | wceVar2.i(((Boolean) ((nqw) zhlVar.e).getValue()).booleanValue());
            Object objO1 = wceVar2.o0();
            if (zI || objO1 == pk5Var) {
                objO1 = pqw.b(new yv9(zhlVar, (byte) 0));
                wceVar2.R0(objO1);
            }
            w5x w5xVar = (w5x) objO1;
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = androidx.compose.runtime.b.d(Boolean.valueOf(z4), vlf.t);
                wceVar2.R0(objO2);
            }
            final uhl uhlVar = (uhl) objO2;
            Boolean boolValueOf = Boolean.valueOf(z2);
            boolean zJ = wceVar2.j(zhlVar) | ((i10 & 896) == 256);
            Object objO3 = wceVar2.o0();
            if (zJ || objO3 == pk5Var) {
                objO3 = new jn5(zhlVar, z2, (Continuation) null);
                wceVar2.R0(objO3);
            }
            isg.k(wceVar2, boolValueOf, (Function2) objO3);
            Boolean bool = (Boolean) w5xVar.getValue();
            bool.getClass();
            boolean zH = wceVar2.h(w5xVar);
            Object objO4 = wceVar2.o0();
            if (zH || objO4 == pk5Var) {
                objO4 = new df7(w5xVar, uhlVar, null, (byte) 1);
                wceVar2.R0(objO4);
            }
            isg.k(wceVar2, bool, (Function2) objO4);
            if (cpyVar2 == null) {
                wceVar2.F0(-211055142);
                z5 = false;
                wceVar2.w(false);
                strC = null;
            } else {
                z5 = false;
                wceVar2.F0(1517212423);
                strC = cpyVar2.c(wceVar2, (i9 >> 3) & 14);
                wceVar2.w(false);
            }
            if (cpyVar3 == null) {
                wceVar2.F0(-211000582);
                wceVar2.w(z5);
                strC2 = null;
            } else {
                wceVar2.F0(1517214183);
                strC2 = cpyVar3.c(wceVar2, (i9 >> 24) & 14);
                wceVar2.w(z5);
            }
            final float f4 = (strC2 == null || strC2.length() == 0) ? hw9.d : hw9.c;
            Object objO5 = wceVar2.o0();
            if (objO5 == pk5Var) {
                objO5 = u.d(wceVar2);
            }
            final lgl lglVar = (lgl) objO5;
            final String str = strC;
            wceVar = wceVar2;
            final ufx ufxVar3 = ufxVar2;
            j740.d(zhlVar, o7lVar, bpa.f(uq50.o0(1000, 0, null, 6), 2), bpa.g(uq50.o0(1000, 0, null, 6), 2), null, szr.K(-398208274, wceVar, new y3e() { // from class: zv9
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    rk5 rk5Var2 = (rk5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((od1) obj).getClass();
                    wce wceVar3 = (wce) rk5Var2;
                    if (wceVar3.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                        l7l l7lVar = l7l.b;
                        o7l o7lVarG0 = ut3.G0(l7lVar, f3, f2);
                        zfx.b.getClass();
                        float f5 = y29.I;
                        o7l o7lVarQ = phw.q(o7lVarG0, f5, f5, 0.0f, 0.0f, 12);
                        if (z) {
                            owt owtVar = pwt.a;
                            o7lVarQ.getClass();
                            owtVar.getClass();
                            o7lVarQ = isg.X(o7lVarQ, 8.0f, owtVar, false, 28);
                        }
                        o7l o7lVarT = e78.T(e78.w(b.a(yg8.n(hzg.i(o7lVarQ, pwt.a), ufxVar3.a(wceVar3, 0).a, bb20.k), lglVar, null, true, str, new put(0), function0)), "DynamicButton.Root");
                        ka3 ka3Var = jy9.g;
                        mok mokVarC = rj3.c(ka3Var, false);
                        int iHashCode = Long.hashCode(wceVar3.T);
                        q2q q2qVarP = wceVar3.p();
                        o7l o7lVarF = e78.F(wceVar3, o7lVarT);
                        jk5.j0.getClass();
                        vuh vuhVar = ik5.b;
                        wceVar3.J0();
                        if (wceVar3.S) {
                            wceVar3.o(vuhVar);
                        } else {
                            wceVar3.U0();
                        }
                        h7z.f(wceVar3, mokVarC, ik5.g);
                        h7z.f(wceVar3, q2qVarP, ik5.f);
                        h7z.b(wceVar3, Integer.valueOf(iHashCode), ik5.j);
                        h7z.e(wceVar3, ik5.k);
                        h7z.f(wceVar3, o7lVarF, ik5.d);
                        a0t.g.n(gw9Var, gw9Var2, cpyVar, cpyVar3, i2, f4, num, ((Boolean) uhlVar.getValue()).booleanValue(), fk3.a.a(ut3.F0(l7lVar, y29.C), ka3Var), wceVar3, 805306368);
                        wceVar3.w(true);
                    } else {
                        wceVar3.w0();
                    }
                    return Unit.a;
                }
            }), wceVar, 200064 | ((i9 >> 12) & SyslogConstants.LOG_ALERT), 16);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: aw9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i3 | 1);
                    int iI1 = p45.i0(i4);
                    this.b.h(cpyVar, cpyVar2, function0, ufxVar, z, o7lVar, gw9Var, gw9Var2, cpyVar3, num, i2, z2, z3, f2, f3, (rk5) obj, iI0, iI1);
                    return Unit.a;
                }
            };
        }
    }

    public void i(i2v i2vVar, rk5 rk5Var, int i2) {
        int i3;
        i2vVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(3031882);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(i2vVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            kmd kmdVar = (kmd) wceVar.n(lm5.i);
            l7l l7lVar = l7l.b;
            o7l o7lVarR = phw.r(phw.c(l7lVar, 1.0f), m8g.Medium.mo568getMeasurementD9Ej5fM());
            zfx.b.getClass();
            o7l o7lVarJ0 = ut3.J0(o7lVarR, 0.0f, 0.0f, y29.G, 0.0f, 11);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = u.d(wceVar);
            }
            lgl lglVar = (lgl) objO0;
            String strResolve = l8.SearchBoxClearButtonAction.resolve(wceVar, 6);
            boolean zJ = ((i3 & 14) == 4) | wceVar.j(kmdVar);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                objO1 = new ngr(kmdVar, i2vVar, (byte) 26);
                wceVar.R0(objO1);
            }
            o7l o7lVarB = b.b(o7lVarJ0, lglVar, null, false, strResolve, null, (Function0) objO1, 20);
            x05 x05VarA = v05.a(al6.f, jy9.o, wceVar, 6);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarB);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            ofj ofjVar = ofj.p;
            mx8 mx8Var = mx8.a;
            ofjVar.r(bx8.C, l8.SearchBoxClearButton.resolve(wceVar, 6), null, null, wceVar, 0, 28);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nko(this, i2vVar, i2, (byte) 20);
        }
    }

    @Override // defpackage.sg5
    public Object j(lxc lxcVar) {
        Object objC = lxcVar.c(new ftr(gy2.class, Executor.class));
        objC.getClass();
        return oo3.J((Executor) objC);
    }

    @Override // defpackage.b24
    public CaptureResult l() {
        return null;
    }

    @Override // defpackage.b24
    public w14 m() {
        return w14.UNKNOWN;
    }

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
    public void n(gw9 gw9Var, gw9 gw9Var2, cpy cpyVar, cpy cpyVar2, int i2, float f2, Integer num, boolean z, o7l o7lVar, rk5 rk5Var, int i3) {
        wce wceVar;
        int i4;
        l7l l7lVar;
        boolean z2;
        boolean z3;
        byte b2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1595853950);
        int i5 = i3 | (wceVar2.h(gw9Var) ? 4 : 2) | (wceVar2.h(gw9Var2) ? 32 : 16) | (wceVar2.h(cpyVar) ? 256 : 128) | (wceVar2.h(cpyVar2) ? 2048 : 1024) | (wceVar2.f(i2) ? 16384 : 8192) | (wceVar2.e(f2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.h(num) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.i(z) ? 8388608 : 4194304) | (wceVar2.h(o7lVar) ? 67108864 : 33554432);
        if (wceVar2.t0(i5 & 1, (38347923 & i5) != 38347922)) {
            idu iduVarA = hdu.a(al6.f, jy9.m, wceVar2, 54);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            if (w2l.Y0(gw9Var) && w2l.Y0(gw9Var2)) {
                wceVar2.F0(-275120572);
                wceVar2.w(false);
                i4 = i5;
                b2 = 0;
                z2 = true;
            } else {
                wceVar2.F0(-276168062);
                l7l l7lVar2 = l7l.b;
                i4 = i5;
                o7l o7lVarI = hzg.i(phw.n(l7lVar2, f2), pwt.a);
                mx8 mx8Var = zfx.a;
                o7l o7lVarN = yg8.n(o7lVarI, ry8.d.d(wceVar2), bb20.k);
                mok mokVarC = rj3.c(jy9.g, false);
                int iHashCode2 = Long.hashCode(wceVar2.T);
                q2q q2qVarP2 = wceVar2.p();
                o7l o7lVarF2 = e78.F(wceVar2, o7lVarN);
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, mokVarC, wa1Var);
                h7z.f(wceVar2, q2qVarP2, wa1Var2);
                u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
                h7z.f(wceVar2, o7lVarF2, wa1Var4);
                boolean zY0 = w2l.Y0(gw9Var);
                a0t a0tVar = g;
                if (zY0) {
                    l7lVar = l7lVar2;
                    z2 = true;
                    z3 = false;
                    wceVar2.F0(1626226821);
                    wceVar2.w(false);
                } else {
                    wceVar2.F0(1625916697);
                    l7lVar = l7lVar2;
                    z2 = true;
                    z3 = false;
                    a0tVar.A(gw9Var, f2, e78.T(l7lVar2, "DynamicButton.Image"), num, wceVar2, (i4 & 14) | 24960 | ((i4 >> 12) & SyslogConstants.LOG_ALERT) | ((i4 >> 9) & 7168), 0);
                    wceVar2.w(false);
                }
                if (w2l.Y0(gw9Var2)) {
                    wceVar2.F0(1626562117);
                    wceVar2.w(z3);
                } else {
                    wceVar2.F0(1626315419);
                    a0tVar.A(gw9Var2, f2, e78.T(l7lVar, "DynamicButton.Overlay"), null, wceVar2, ((i4 >> 3) & 14) | 24960 | ((i4 >> 12) & SyslogConstants.LOG_ALERT), 8);
                    wceVar2.w(z3);
                }
                wceVar2.w(z2);
                wceVar2.w(z3);
                b2 = z3;
            }
            j740.f(z, null, bpa.b(null, 13).a(bpa.f(uq50.o0(750, b2, null, 6), 2)), bpa.i(null, 13).a(bpa.g(uq50.o0(750, b2, null, 6), 2)), null, szr.K(2118807750, wceVar2, new bw9(cpyVar2, i2, cpyVar, b2)), wceVar2, 1600518 | ((i4 >> 18) & SyslogConstants.LOG_ALERT), 18);
            wce wceVar3 = wceVar2;
            wceVar3.w(z2);
            wceVar = wceVar3;
        } else {
            wceVar2.w0();
            wceVar = wceVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bu1(this, gw9Var, gw9Var2, cpyVar, cpyVar2, i2, f2, num, z, o7lVar, i3);
        }
    }

    @Override // defpackage.dcd
    public float o() {
        return 0.0f;
    }

    @Override // defpackage.dcd
    public long p(float f2) {
        return 0L;
    }

    @Override // defpackage.uaa
    public boolean q(Object obj, File file, bbo bboVar) throws Throwable {
        try {
            hr3.d((ByteBuffer) obj, file);
            return true;
        } catch (IOException e2) {
            if (!Log.isLoggable("ByteBufferEncoder", 3)) {
                return false;
            }
            Log.d("ByteBufferEncoder", "Failed to write data", e2);
            return false;
        }
    }

    @Override // defpackage.b24
    public y14 r() {
        return y14.UNKNOWN;
    }

    @Override // defpackage.dcd
    public float s(float f2, float f3) {
        return 0.0f;
    }

    @Override // defpackage.dcd
    public float t(long j2, float f2) {
        return 0.0f;
    }

    public void u(i0g i0gVar, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1935960053);
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar.h(i0gVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            o7l o7lVarN = yg8.n(hzg.i(phw.e(o7lVar, 1.0f), pwt.b(i0gVar.a.m648getRadiusD9Ej5fM())), i0gVar.b.a(wceVar, 0).a, bb20.k);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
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
            ka3 ka3Var = jy9.c;
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            i0gVar.c.invoke(wceVar, 0);
            wceVar.w(true);
            mok mokVarC2 = rj3.c(ka3Var, false);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC2, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            o2o.m.invoke(wceVar, 0);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x0a(this, i0gVar, o7lVar, i2, HttpConstants.CR);
        }
    }

    @Override // defpackage.nup
    public Object v(ict ictVar) {
        return ((lw30) ictVar).b;
    }

    @Override // defpackage.b24
    public u14 w() {
        return u14.UNKNOWN;
    }

    @Override // defpackage.saa
    public void x(waa waaVar) {
        StringBuilder sb;
        StringBuilder sb2 = new StringBuilder();
        sb2.append((char) 0);
        while (true) {
            boolean zB = waaVar.b();
            sb = waaVar.c;
            if (!zB) {
                break;
            }
            sb2.append(waaVar.a());
            int i2 = waaVar.d + 1;
            waaVar.d = i2;
            if (u8o.K(i2, 5, waaVar.a) != 5) {
                waaVar.e = 0;
                break;
            }
        }
        int length = sb2.length() - 1;
        int length2 = sb.length() + length + 1;
        waaVar.c(length2);
        boolean z = waaVar.f.b - length2 > 0;
        if (waaVar.b() || z) {
            if (length <= 249) {
                sb2.setCharAt(0, (char) length);
            } else if (length > 1555) {
                k530.f("Message length not in valid ranges: ".concat(String.valueOf(length)));
                return;
            } else {
                sb2.setCharAt(0, (char) ((length / 250) + 249));
                sb2.insert(1, (char) (length % 250));
            }
        }
        int length3 = sb2.length();
        for (int i3 = 0; i3 < length3; i3++) {
            int length4 = (((sb.length() + 1) * 149) % 255) + 1 + sb2.charAt(i3);
            if (length4 > 255) {
                length4 -= 256;
            }
            waaVar.d((char) length4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [ufx] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r15v1, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [ufx] */
    /* JADX WARN: Type inference failed for: r5v12, types: [bbt] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v10, types: [a0t] */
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
    public void y(float f2, o7l o7lVar, ufx ufxVar, ufx ufxVar2, m8g m8gVar, Function1 function1, rk5 rk5Var, int i2) {
        int i3;
        o7l o7lVar2;
        ?? r4;
        ufx ufxVar3;
        int i4;
        ufx ufxVar4;
        ufx ufxVar5;
        ?? r15 = (wce) rk5Var;
        r15.H0(2109704880);
        if ((i2 & 6) == 0) {
            i3 = (r15.e(f2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            o7lVar2 = o7lVar;
            i3 |= r15.h(o7lVar2) ? 32 : 16;
        } else {
            o7lVar2 = o7lVar;
        }
        if ((i2 & 384) == 0) {
            i3 |= 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= r15.f(m8gVar == null ? -1 : m8gVar.ordinal()) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i3 |= r15.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        ?? r10 = 0;
        if (r15.t0(i3 & 1, (74899 & i3) != 74898)) {
            r15.y0();
            if ((i2 & 1) == 0 || r15.R()) {
                mx8 mx8Var = zfx.a;
                l29 l29Var = l29.d;
                i4 = i3 & (-8065);
                ufxVar4 = r29.d;
                ufxVar5 = l29Var;
            } else {
                r15.w0();
                i4 = i3 & (-8065);
                ufxVar5 = ufxVar;
                ufxVar4 = ufxVar2;
            }
            r15.x();
            o7l o7lVarB = u2j.B(e78.w(o7lVar2), new gpt("rating_" + f2), r15, 0);
            idu iduVarA = hdu.a(al6.b, jy9.l, r15, 0);
            int iHashCode = Long.hashCode(r15.T);
            q2q q2qVarP = r15.p();
            o7l o7lVarF = e78.F(r15, o7lVarB);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            r15.J0();
            if (r15.S) {
                r15.o(vuhVar);
            } else {
                r15.U0();
            }
            h7z.f(r15, iduVarA, ik5.g);
            h7z.f(r15, q2qVarP, ik5.f);
            h7z.b(r15, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(r15, ik5.k);
            h7z.f(r15, o7lVarF, ik5.d);
            r15.F0(240155579);
            int i5 = 1;
            ?? r5 = ufxVar5;
            while (i5 < 6) {
                ?? r21 = function1 != null ? 1 : r10;
                Object objO0 = r15.o0();
                pk5 pk5Var = qk5.a;
                Object objD = objO0;
                if (objO0 == pk5Var) {
                    objD = u.d(r15);
                }
                lgl lglVar = (lgl) objD;
                lut lutVarA = kut.a(2, r5.a(r15, r10).a, r10);
                int i6 = ((458752 & i4) == 131072 ? 1 : r10) | (r15.f(i5) ? 1 : 0);
                Object objO1 = r15.o0();
                Object obj = objO1;
                if (i6 != 0 || objO1 == pk5Var) {
                    wth wthVar = new wth(function1, i5, (byte) 2);
                    r15.R0(wthVar);
                    obj = wthVar;
                }
                o7l o7lVarB2 = b.b(l7l.b, lglVar, lutVarA, r21, null, null, (Function0) obj, 24);
                float f3 = 1.0f;
                float f4 = (f2 - i5) + 1.0f;
                if (f4 <= 1.0f) {
                    f3 = f4;
                }
                ?? r6 = r10;
                ?? r11 = r5;
                o.N(r11, ufxVar4, f3, m8gVar, o7lVarB2, r15, 196608 | ((i4 >> 3) & 7168));
                i5++;
                r10 = r6 == true ? 1 : 0;
                r5 = r11;
            }
            r15.w(r10);
            r15.w(true);
            r4 = r5;
            ufxVar3 = ufxVar4;
        } else {
            r15.w0();
            r4 = ufxVar;
            ufxVar3 = ufxVar2;
        }
        f6s f6sVarE = r15.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wlq(this, f2, o7lVar2, (ufx) r4, ufxVar3, m8gVar, function1, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0136  */
    /* JADX WARN: Code duplicated, block: B:103:0x013d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0141  */
    /* JADX WARN: Code duplicated, block: B:107:0x014b  */
    /* JADX WARN: Code duplicated, block: B:108:0x014e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0153  */
    /* JADX WARN: Code duplicated, block: B:113:0x015c  */
    /* JADX WARN: Code duplicated, block: B:114:0x015f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0165  */
    /* JADX WARN: Code duplicated, block: B:118:0x016d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0170  */
    /* JADX WARN: Code duplicated, block: B:122:0x0177  */
    /* JADX WARN: Code duplicated, block: B:125:0x0180  */
    /* JADX WARN: Code duplicated, block: B:126:0x0187  */
    /* JADX WARN: Code duplicated, block: B:128:0x018d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0196  */
    /* JADX WARN: Code duplicated, block: B:133:0x019b  */
    /* JADX WARN: Code duplicated, block: B:136:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:139:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:145:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:149:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:152:0x01d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:153:0x01da  */
    /* JADX WARN: Code duplicated, block: B:154:0x01de  */
    /* JADX WARN: Code duplicated, block: B:157:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:158:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:160:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:161:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:164:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:165:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:167:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:169:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:170:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:172:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:173:0x0201  */
    /* JADX WARN: Code duplicated, block: B:176:0x0206  */
    /* JADX WARN: Code duplicated, block: B:178:0x020a  */
    /* JADX WARN: Code duplicated, block: B:179:0x020f  */
    /* JADX WARN: Code duplicated, block: B:181:0x0213  */
    /* JADX WARN: Code duplicated, block: B:182:0x0218  */
    /* JADX WARN: Code duplicated, block: B:184:0x027d  */
    /* JADX WARN: Code duplicated, block: B:187:0x0299  */
    /* JADX WARN: Code duplicated, block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0077  */
    /* JADX WARN: Code duplicated, block: B:41:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0080  */
    /* JADX WARN: Code duplicated, block: B:45:0x0088  */
    /* JADX WARN: Code duplicated, block: B:46:0x008b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0095  */
    /* JADX WARN: Code duplicated, block: B:51:0x009a  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00be  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:85:0x0100  */
    /* JADX WARN: Code duplicated, block: B:86:0x0103  */
    /* JADX WARN: Code duplicated, block: B:90:0x010f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0116  */
    /* JADX WARN: Code duplicated, block: B:93:0x011a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0124  */
    /* JADX WARN: Code duplicated, block: B:96:0x0127  */
    /* JADX WARN: Code duplicated, block: B:98:0x012c  */
    public void z(final cpy cpyVar, final cpy cpyVar2, final Function0 function0, o7l o7lVar, gw9 gw9Var, gw9 gw9Var2, cpy cpyVar3, Integer num, int i2, boolean z, boolean z2, boolean z3, float f2, float f3, rk5 rk5Var, final int i3, final int i4, final int i5) {
        int i6;
        final o7l o7lVar2;
        int i7;
        final gw9 gw9Var3;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        Integer num2;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        boolean z4;
        wce wceVar;
        final gw9 gw9Var4;
        final cpy cpyVar4;
        final int i32;
        final boolean z5;
        final boolean z6;
        final float f4;
        final float f5;
        final Integer num3;
        final boolean z7;
        f6s f6sVarE;
        o7l o7lVar3;
        gw9 gw9Var5;
        gw9 gw9Var6;
        cpy cpyVar5;
        int i33;
        boolean z8;
        float f6;
        float f7;
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(939774948);
        if ((i3 & 6) == 0) {
            i6 = (wceVar2.h(cpyVar) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 |= wceVar2.h(cpyVar2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i6 |= wceVar2.j(function0) ? 256 : 128;
        }
        int i34 = i5 & 8;
        if (i34 == 0) {
            if ((i3 & 3072) == 0) {
                o7lVar2 = o7lVar;
                i6 |= wceVar2.h(o7lVar2) ? 2048 : 1024;
            }
            i7 = i5 & 16;
            if (i7 != 0) {
                if ((i3 & 24576) == 0) {
                    gw9Var3 = gw9Var;
                    if (wceVar2.h(gw9Var3)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i6 |= i8;
                }
                i9 = i5 & 32;
                if (i9 != 0) {
                    i6 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (wceVar2.h(gw9Var2)) {
                        i10 = 131072;
                    } else {
                        i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i6 |= i10;
                }
                i11 = i5 & 64;
                if (i11 != 0) {
                    i6 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (wceVar2.h(cpyVar3)) {
                        i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i12 = 524288;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 128;
                if (i13 != 0) {
                    i6 |= 12582912;
                    num2 = num;
                } else {
                    num2 = num;
                    if ((i3 & 12582912) == 0) {
                        if (wceVar2.h(num2)) {
                            i14 = 8388608;
                        } else {
                            i14 = 4194304;
                        }
                        i6 |= i14;
                    }
                }
                i15 = i5 & 256;
                if (i15 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (wceVar2.f(i2)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i6 |= i16;
                }
                i17 = i6 | 805306368;
                i18 = i5 & 1024;
                if (i18 != 0) {
                    i19 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (wceVar2.i(z2)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i19 = i4 | i20;
                } else {
                    i19 = i4;
                }
                i21 = i5 & 2048;
                if (i21 != 0) {
                    i19 |= 48;
                } else if ((i4 & 48) != 0) {
                    if (wceVar2.i(z3)) {
                        i22 = 32;
                    } else {
                        i22 = 16;
                    }
                    i19 |= i22;
                }
                i23 = i19;
                i24 = i5 & 4096;
                if (i24 != 0) {
                    i26 = i23 | 384;
                } else {
                    i25 = i23;
                    if ((i4 & 384) != 0) {
                        if (wceVar2.e(f2)) {
                            i27 = 256;
                        } else {
                            i27 = 128;
                        }
                        i25 |= i27;
                    }
                    i26 = i25;
                }
                i28 = i5 & 8192;
                if (i28 != 0) {
                    i30 = i26 | 3072;
                } else {
                    i29 = i26;
                    if ((i4 & 3072) == 0) {
                        i30 = i29 | (wceVar2.e(f3) ? 2048 : 1024);
                    } else {
                        i30 = i29;
                    }
                }
                if ((i4 & 24576) != 0) {
                    i30 |= wceVar2.h(this) ? 16384 : 8192;
                }
                i31 = i30;
                if ((i17 & 306783379) == 306783378 || (i31 & 9363) != 9362) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (wceVar2.t0(i17 & 1, z4)) {
                    if (i34 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i7 != 0) {
                        gw9Var5 = null;
                    } else {
                        gw9Var5 = gw9Var3;
                    }
                    if (i9 != 0) {
                        gw9Var6 = null;
                    } else {
                        gw9Var6 = gw9Var2;
                    }
                    if (i11 != 0) {
                        cpyVar5 = null;
                    } else {
                        cpyVar5 = cpyVar3;
                    }
                    if (i13 != 0) {
                        num2 = null;
                    }
                    if (i15 != 0) {
                        i33 = 3;
                    } else {
                        i33 = i2;
                    }
                    if (i18 != 0) {
                        z8 = true;
                    } else {
                        z8 = z2;
                    }
                    boolean z9 = i21 == 0 ? z3 : false;
                    if (i24 != 0) {
                        f6 = hw9.a;
                    } else {
                        f6 = f2;
                    }
                    if (i28 != 0) {
                        f7 = hw9.b;
                    } else {
                        f7 = f3;
                    }
                    mx8 mx8Var = zfx.a;
                    int i35 = i17 << 6;
                    int i36 = i31 << 6;
                    wceVar = wceVar2;
                    h(cpyVar, cpyVar2, function0, fy8.d, true, o7lVar3, gw9Var5, gw9Var6, cpyVar5, num2, i33, z8, z9, f6, f7, wceVar, (i17 & 14) | 24576 | (i17 & SyslogConstants.LOG_ALERT) | (i17 & 896) | (i35 & 458752) | (i35 & 3670016) | (i35 & 29360128) | (i35 & 234881024) | (i35 & 1879048192), ((i17 >> 24) & 126) | (i36 & 896) | (i36 & 7168) | (57344 & i36) | (i36 & 458752) | (i36 & 3670016));
                    o7lVar2 = o7lVar3;
                    gw9Var3 = gw9Var5;
                    gw9Var4 = gw9Var6;
                    cpyVar4 = cpyVar5;
                    num3 = num2;
                    i32 = i33;
                    z6 = z8;
                    z7 = z9;
                    f4 = f6;
                    f5 = f7;
                    z5 = true;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    gw9Var4 = gw9Var2;
                    cpyVar4 = cpyVar3;
                    i32 = i2;
                    z5 = z;
                    z6 = z2;
                    f4 = f2;
                    f5 = f3;
                    num3 = num2;
                    z7 = z3;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: xv9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i3 | 1);
                            int iI1 = p45.i0(i4);
                            this.b.z(cpyVar, cpyVar2, function0, o7lVar2, gw9Var3, gw9Var4, cpyVar4, num3, i32, z5, z6, z7, f4, f5, (rk5) obj, iI0, iI1, i5);
                            return Unit.a;
                        }
                    };
                }
            }
            i6 |= 24576;
            gw9Var3 = gw9Var;
            i9 = i5 & 32;
            if (i9 != 0) {
                i6 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (wceVar2.h(gw9Var2)) {
                    i10 = 131072;
                } else {
                    i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i6 |= i10;
            }
            i11 = i5 & 64;
            if (i11 != 0) {
                i6 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (wceVar2.h(cpyVar3)) {
                    i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i12 = 524288;
                }
                i6 |= i12;
            }
            i13 = i5 & 128;
            if (i13 != 0) {
                i6 |= 12582912;
                num2 = num;
            } else {
                num2 = num;
                if ((i3 & 12582912) == 0) {
                    if (wceVar2.h(num2)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i6 |= i14;
                }
            }
            i15 = i5 & 256;
            if (i15 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (wceVar2.f(i2)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i6 |= i16;
            }
            i17 = i6 | 805306368;
            i18 = i5 & 1024;
            if (i18 != 0) {
                i19 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (wceVar2.i(z2)) {
                    i20 = 4;
                } else {
                    i20 = 2;
                }
                i19 = i4 | i20;
            } else {
                i19 = i4;
            }
            i21 = i5 & 2048;
            if (i21 != 0) {
                i19 |= 48;
            } else if ((i4 & 48) != 0) {
                if (wceVar2.i(z3)) {
                    i22 = 32;
                } else {
                    i22 = 16;
                }
                i19 |= i22;
            }
            i23 = i19;
            i24 = i5 & 4096;
            if (i24 != 0) {
                i26 = i23 | 384;
            } else {
                i25 = i23;
                if ((i4 & 384) != 0) {
                    if (wceVar2.e(f2)) {
                        i27 = 256;
                    } else {
                        i27 = 128;
                    }
                    i25 |= i27;
                }
                i26 = i25;
            }
            i28 = i5 & 8192;
            if (i28 != 0) {
                i30 = i26 | 3072;
            } else {
                i29 = i26;
                if ((i4 & 3072) == 0) {
                    i30 = i29 | (wceVar2.e(f3) ? 2048 : 1024);
                } else {
                    i30 = i29;
                }
            }
            if ((i4 & 24576) != 0) {
                i30 |= wceVar2.h(this) ? 16384 : 8192;
            }
            i31 = i30;
            if ((i17 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (wceVar2.t0(i17 & 1, z4)) {
                if (i34 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i7 != 0) {
                    gw9Var5 = null;
                } else {
                    gw9Var5 = gw9Var3;
                }
                if (i9 != 0) {
                    gw9Var6 = null;
                } else {
                    gw9Var6 = gw9Var2;
                }
                if (i11 != 0) {
                    cpyVar5 = null;
                } else {
                    cpyVar5 = cpyVar3;
                }
                if (i13 != 0) {
                    num2 = null;
                }
                if (i15 != 0) {
                    i33 = 3;
                } else {
                    i33 = i2;
                }
                if (i18 != 0) {
                    z8 = true;
                } else {
                    z8 = z2;
                }
                if (i21 == 0) {
                }
                if (i24 != 0) {
                    f6 = hw9.a;
                } else {
                    f6 = f2;
                }
                if (i28 != 0) {
                    f7 = hw9.b;
                } else {
                    f7 = f3;
                }
                mx8 mx8Var2 = zfx.a;
                int i37 = i17 << 6;
                int i38 = i31 << 6;
                wceVar = wceVar2;
                h(cpyVar, cpyVar2, function0, fy8.d, true, o7lVar3, gw9Var5, gw9Var6, cpyVar5, num2, i33, z8, z9, f6, f7, wceVar, (i17 & 14) | 24576 | (i17 & SyslogConstants.LOG_ALERT) | (i17 & 896) | (i37 & 458752) | (i37 & 3670016) | (i37 & 29360128) | (i37 & 234881024) | (i37 & 1879048192), ((i17 >> 24) & 126) | (i38 & 896) | (i38 & 7168) | (57344 & i38) | (i38 & 458752) | (i38 & 3670016));
                o7lVar2 = o7lVar3;
                gw9Var3 = gw9Var5;
                gw9Var4 = gw9Var6;
                cpyVar4 = cpyVar5;
                num3 = num2;
                i32 = i33;
                z6 = z8;
                z7 = z9;
                f4 = f6;
                f5 = f7;
                z5 = true;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                gw9Var4 = gw9Var2;
                cpyVar4 = cpyVar3;
                i32 = i2;
                z5 = z;
                z6 = z2;
                f4 = f2;
                f5 = f3;
                num3 = num2;
                z7 = z3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: xv9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i3 | 1);
                        int iI1 = p45.i0(i4);
                        this.b.z(cpyVar, cpyVar2, function0, o7lVar2, gw9Var3, gw9Var4, cpyVar4, num3, i32, z5, z6, z7, f4, f5, (rk5) obj, iI0, iI1, i5);
                        return Unit.a;
                    }
                };
            }
        }
        i6 |= 3072;
        o7lVar2 = o7lVar;
        i7 = i5 & 16;
        if (i7 != 0) {
            if ((i3 & 24576) == 0) {
                gw9Var3 = gw9Var;
                if (wceVar2.h(gw9Var3)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i6 |= i8;
            }
            i9 = i5 & 32;
            if (i9 != 0) {
                i6 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (wceVar2.h(gw9Var2)) {
                    i10 = 131072;
                } else {
                    i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i6 |= i10;
            }
            i11 = i5 & 64;
            if (i11 != 0) {
                i6 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (wceVar2.h(cpyVar3)) {
                    i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i12 = 524288;
                }
                i6 |= i12;
            }
            i13 = i5 & 128;
            if (i13 != 0) {
                i6 |= 12582912;
                num2 = num;
            } else {
                num2 = num;
                if ((i3 & 12582912) == 0) {
                    if (wceVar2.h(num2)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i6 |= i14;
                }
            }
            i15 = i5 & 256;
            if (i15 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (wceVar2.f(i2)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i6 |= i16;
            }
            i17 = i6 | 805306368;
            i18 = i5 & 1024;
            if (i18 != 0) {
                i19 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (wceVar2.i(z2)) {
                    i20 = 4;
                } else {
                    i20 = 2;
                }
                i19 = i4 | i20;
            } else {
                i19 = i4;
            }
            i21 = i5 & 2048;
            if (i21 != 0) {
                i19 |= 48;
            } else if ((i4 & 48) != 0) {
                if (wceVar2.i(z3)) {
                    i22 = 32;
                } else {
                    i22 = 16;
                }
                i19 |= i22;
            }
            i23 = i19;
            i24 = i5 & 4096;
            if (i24 != 0) {
                i26 = i23 | 384;
            } else {
                i25 = i23;
                if ((i4 & 384) != 0) {
                    if (wceVar2.e(f2)) {
                        i27 = 256;
                    } else {
                        i27 = 128;
                    }
                    i25 |= i27;
                }
                i26 = i25;
            }
            i28 = i5 & 8192;
            if (i28 != 0) {
                i30 = i26 | 3072;
            } else {
                i29 = i26;
                if ((i4 & 3072) == 0) {
                    i30 = i29 | (wceVar2.e(f3) ? 2048 : 1024);
                } else {
                    i30 = i29;
                }
            }
            if ((i4 & 24576) != 0) {
                i30 |= wceVar2.h(this) ? 16384 : 8192;
            }
            i31 = i30;
            if ((i17 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (wceVar2.t0(i17 & 1, z4)) {
                if (i34 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i7 != 0) {
                    gw9Var5 = null;
                } else {
                    gw9Var5 = gw9Var3;
                }
                if (i9 != 0) {
                    gw9Var6 = null;
                } else {
                    gw9Var6 = gw9Var2;
                }
                if (i11 != 0) {
                    cpyVar5 = null;
                } else {
                    cpyVar5 = cpyVar3;
                }
                if (i13 != 0) {
                    num2 = null;
                }
                if (i15 != 0) {
                    i33 = 3;
                } else {
                    i33 = i2;
                }
                if (i18 != 0) {
                    z8 = true;
                } else {
                    z8 = z2;
                }
                if (i21 == 0) {
                }
                if (i24 != 0) {
                    f6 = hw9.a;
                } else {
                    f6 = f2;
                }
                if (i28 != 0) {
                    f7 = hw9.b;
                } else {
                    f7 = f3;
                }
                mx8 mx8Var3 = zfx.a;
                int i39 = i17 << 6;
                int i310 = i31 << 6;
                wceVar = wceVar2;
                h(cpyVar, cpyVar2, function0, fy8.d, true, o7lVar3, gw9Var5, gw9Var6, cpyVar5, num2, i33, z8, z9, f6, f7, wceVar, (i17 & 14) | 24576 | (i17 & SyslogConstants.LOG_ALERT) | (i17 & 896) | (i39 & 458752) | (i39 & 3670016) | (i39 & 29360128) | (i39 & 234881024) | (i39 & 1879048192), ((i17 >> 24) & 126) | (i310 & 896) | (i310 & 7168) | (57344 & i310) | (i310 & 458752) | (i310 & 3670016));
                o7lVar2 = o7lVar3;
                gw9Var3 = gw9Var5;
                gw9Var4 = gw9Var6;
                cpyVar4 = cpyVar5;
                num3 = num2;
                i32 = i33;
                z6 = z8;
                z7 = z9;
                f4 = f6;
                f5 = f7;
                z5 = true;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                gw9Var4 = gw9Var2;
                cpyVar4 = cpyVar3;
                i32 = i2;
                z5 = z;
                z6 = z2;
                f4 = f2;
                f5 = f3;
                num3 = num2;
                z7 = z3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: xv9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i3 | 1);
                        int iI1 = p45.i0(i4);
                        this.b.z(cpyVar, cpyVar2, function0, o7lVar2, gw9Var3, gw9Var4, cpyVar4, num3, i32, z5, z6, z7, f4, f5, (rk5) obj, iI0, iI1, i5);
                        return Unit.a;
                    }
                };
            }
        }
        i6 |= 24576;
        gw9Var3 = gw9Var;
        i9 = i5 & 32;
        if (i9 != 0) {
            i6 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (wceVar2.h(gw9Var2)) {
                i10 = 131072;
            } else {
                i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i6 |= i10;
        }
        i11 = i5 & 64;
        if (i11 != 0) {
            i6 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (wceVar2.h(cpyVar3)) {
                i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i12 = 524288;
            }
            i6 |= i12;
        }
        i13 = i5 & 128;
        if (i13 != 0) {
            i6 |= 12582912;
            num2 = num;
        } else {
            num2 = num;
            if ((i3 & 12582912) == 0) {
                if (wceVar2.h(num2)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i6 |= i14;
            }
        }
        i15 = i5 & 256;
        if (i15 != 0) {
            i6 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (wceVar2.f(i2)) {
                i16 = 67108864;
            } else {
                i16 = 33554432;
            }
            i6 |= i16;
        }
        i17 = i6 | 805306368;
        i18 = i5 & 1024;
        if (i18 != 0) {
            i19 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            if (wceVar2.i(z2)) {
                i20 = 4;
            } else {
                i20 = 2;
            }
            i19 = i4 | i20;
        } else {
            i19 = i4;
        }
        i21 = i5 & 2048;
        if (i21 != 0) {
            i19 |= 48;
        } else if ((i4 & 48) != 0) {
            if (wceVar2.i(z3)) {
                i22 = 32;
            } else {
                i22 = 16;
            }
            i19 |= i22;
        }
        i23 = i19;
        i24 = i5 & 4096;
        if (i24 != 0) {
            i26 = i23 | 384;
        } else {
            i25 = i23;
            if ((i4 & 384) != 0) {
                if (wceVar2.e(f2)) {
                    i27 = 256;
                } else {
                    i27 = 128;
                }
                i25 |= i27;
            }
            i26 = i25;
        }
        i28 = i5 & 8192;
        if (i28 != 0) {
            i30 = i26 | 3072;
        } else {
            i29 = i26;
            if ((i4 & 3072) == 0) {
                i30 = i29 | (wceVar2.e(f3) ? 2048 : 1024);
            } else {
                i30 = i29;
            }
        }
        if ((i4 & 24576) != 0) {
            i30 |= wceVar2.h(this) ? 16384 : 8192;
        }
        i31 = i30;
        if ((i17 & 306783379) == 306783378) {
            z4 = true;
        } else {
            z4 = true;
        }
        if (wceVar2.t0(i17 & 1, z4)) {
            if (i34 != 0) {
                o7lVar3 = l7l.b;
            } else {
                o7lVar3 = o7lVar2;
            }
            if (i7 != 0) {
                gw9Var5 = null;
            } else {
                gw9Var5 = gw9Var3;
            }
            if (i9 != 0) {
                gw9Var6 = null;
            } else {
                gw9Var6 = gw9Var2;
            }
            if (i11 != 0) {
                cpyVar5 = null;
            } else {
                cpyVar5 = cpyVar3;
            }
            if (i13 != 0) {
                num2 = null;
            }
            if (i15 != 0) {
                i33 = 3;
            } else {
                i33 = i2;
            }
            if (i18 != 0) {
                z8 = true;
            } else {
                z8 = z2;
            }
            if (i21 == 0) {
            }
            if (i24 != 0) {
                f6 = hw9.a;
            } else {
                f6 = f2;
            }
            if (i28 != 0) {
                f7 = hw9.b;
            } else {
                f7 = f3;
            }
            mx8 mx8Var4 = zfx.a;
            int i311 = i17 << 6;
            int i312 = i31 << 6;
            wceVar = wceVar2;
            h(cpyVar, cpyVar2, function0, fy8.d, true, o7lVar3, gw9Var5, gw9Var6, cpyVar5, num2, i33, z8, z9, f6, f7, wceVar, (i17 & 14) | 24576 | (i17 & SyslogConstants.LOG_ALERT) | (i17 & 896) | (i311 & 458752) | (i311 & 3670016) | (i311 & 29360128) | (i311 & 234881024) | (i311 & 1879048192), ((i17 >> 24) & 126) | (i312 & 896) | (i312 & 7168) | (57344 & i312) | (i312 & 458752) | (i312 & 3670016));
            o7lVar2 = o7lVar3;
            gw9Var3 = gw9Var5;
            gw9Var4 = gw9Var6;
            cpyVar4 = cpyVar5;
            num3 = num2;
            i32 = i33;
            z6 = z8;
            z7 = z9;
            f4 = f6;
            f5 = f7;
            z5 = true;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            gw9Var4 = gw9Var2;
            cpyVar4 = cpyVar3;
            i32 = i2;
            z5 = z;
            z6 = z2;
            f4 = f2;
            f5 = f3;
            num3 = num2;
            z7 = z3;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: xv9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i3 | 1);
                    int iI1 = p45.i0(i4);
                    this.b.z(cpyVar, cpyVar2, function0, o7lVar2, gw9Var3, gw9Var4, cpyVar4, num3, i32, z5, z6, z7, f4, f5, (rk5) obj, iI0, iI1, i5);
                    return Unit.a;
                }
            };
        }
    }
}
