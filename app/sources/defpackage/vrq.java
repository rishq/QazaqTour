package defpackage;

import android.graphics.Bitmap;
import androidx.compose.runtime.b;
import ch.qos.logback.core.net.SyslogConstants;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.StyleManager;
import com.mapbox.maps.extension.compose.annotation.IconImage;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vrq {
    public final uhl A;
    public final uhl B;
    public final uhl C;
    public final uhl D;
    public final uhl E;
    public final uhl F;
    public final uhl G;
    public final uhl H;
    public final uhl I;
    public final uhl J;
    public final uhl K;
    public final uhl L;
    public final uhl M;
    public final uhl N;
    public final uhl O;
    public final uhl P;
    public final uhl Q;
    public final uhl R;
    public final uhl S;
    public final uhl T;
    public final uhl U;
    public final uhl V;
    public final uhl W;
    public final uhl X;
    public final uhl Y;
    public final uhl Z;
    public final uhl a;
    public final uhl a0;
    public final uhl b;
    public final uhl b0;
    public final uhl c;
    public final uhl c0;
    public final uhl d;
    public final uhl d0;
    public final uhl e;
    public final uhl e0;
    public final uhl f;
    public final uhl f0;
    public final uhl g;
    public final uhl g0;
    public final uhl h;
    public final uhl h0;
    public final uhl i;
    public final uhl i0;
    public final uhl j;
    public final uhl j0;
    public final uhl k;
    public final uhl k0;
    public final uhl l;
    public final uhl l0;
    public final uhl m;
    public final uhl m0;
    public final uhl n;
    public final uhl n0;
    public final uhl o;
    public final uhl o0;
    public final uhl p;
    public final uhl p0;
    public final uhl q;
    public final uhl q0;
    public final uhl r;
    public final uhl r0;
    public final uhl s;
    public final uhl s0;
    public final uhl t;
    public final uhl t0;
    public final uhl u;
    public final uhl u0;
    public final uhl v;
    public final uhl v0;
    public final uhl w;
    public final uhl w0;
    public final uhl x;
    public final uhl x0;
    public final uhl y;
    public final uhl y0;
    public final uhl z;

    public vrq() {
        rrq rrqVar = new rrq();
        vlf vlfVar = vlf.t;
        this.a = b.d(rrqVar, vlfVar);
        this.b = b.d(null, vlfVar);
        this.c = b.d(null, vlfVar);
        this.d = b.d(null, vlfVar);
        this.e = b.d(null, vlfVar);
        this.f = b.d(null, vlfVar);
        this.g = b.d(null, vlfVar);
        this.h = b.d(null, vlfVar);
        this.i = b.d(null, vlfVar);
        this.j = b.d(null, vlfVar);
        this.k = b.d(null, vlfVar);
        this.l = b.d(null, vlfVar);
        this.m = b.d(null, vlfVar);
        this.n = b.d(null, vlfVar);
        this.o = b.d(null, vlfVar);
        this.p = b.d(null, vlfVar);
        this.q = b.d(null, vlfVar);
        this.r = b.d(null, vlfVar);
        this.s = b.d(null, vlfVar);
        this.t = b.d(null, vlfVar);
        this.u = b.d(null, vlfVar);
        this.v = b.d(null, vlfVar);
        this.w = b.d(null, vlfVar);
        this.x = b.d(null, vlfVar);
        this.y = b.d(null, vlfVar);
        this.z = b.d(null, vlfVar);
        this.A = b.d(null, vlfVar);
        this.B = b.d(null, vlfVar);
        this.C = b.d(null, vlfVar);
        this.D = b.d(null, vlfVar);
        this.E = b.d(null, vlfVar);
        this.F = b.d(null, vlfVar);
        this.G = b.d(null, vlfVar);
        this.H = b.d(null, vlfVar);
        this.I = b.d(null, vlfVar);
        this.J = b.d(null, vlfVar);
        this.K = b.d(null, vlfVar);
        this.L = b.d(null, vlfVar);
        this.M = b.d(null, vlfVar);
        this.N = b.d(null, vlfVar);
        this.O = b.d(null, vlfVar);
        this.P = b.d(null, vlfVar);
        this.Q = b.d(null, vlfVar);
        this.R = b.d(null, vlfVar);
        this.S = b.d(null, vlfVar);
        this.T = b.d(null, vlfVar);
        this.U = b.d(null, vlfVar);
        this.V = b.d(null, vlfVar);
        this.W = b.d(null, vlfVar);
        this.X = b.d(null, vlfVar);
        this.Y = b.d(null, vlfVar);
        this.Z = b.d(null, vlfVar);
        this.a0 = b.d(null, vlfVar);
        this.b0 = b.d(null, vlfVar);
        this.c0 = b.d(null, vlfVar);
        this.d0 = b.d(null, vlfVar);
        this.e0 = b.d(null, vlfVar);
        this.f0 = b.d(null, vlfVar);
        this.g0 = b.d(null, vlfVar);
        this.h0 = b.d(null, vlfVar);
        this.i0 = b.d(null, vlfVar);
        this.j0 = b.d(null, vlfVar);
        this.k0 = b.d(null, vlfVar);
        this.l0 = b.d(null, vlfVar);
        this.m0 = b.d(null, vlfVar);
        this.n0 = b.d(null, vlfVar);
        this.o0 = b.d(null, vlfVar);
        this.p0 = b.d(null, vlfVar);
        this.q0 = b.d(null, vlfVar);
        this.r0 = b.d(null, vlfVar);
        this.s0 = b.d(null, vlfVar);
        this.t0 = b.d(null, vlfVar);
        this.u0 = b.d(null, vlfVar);
        this.v0 = b.d(null, vlfVar);
        this.w0 = b.d(null, vlfVar);
        this.x0 = b.d(null, vlfVar);
        this.y0 = b.d(null, vlfVar);
    }

    public final void A(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1769174640);
        List list = (List) ((nqw) this.n).getValue();
        bsqVar.k("icon-size-scale-range", list != null ? uny.e(list) : jwo.h("symbol", "icon-size-scale-range"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new srq(this, bsqVar, i, (byte) 26);
    }

    public final void B(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1687479488);
        if (((nqw) this.o).getValue() != null) {
            rbc.f();
            return;
        }
        bsqVar.i.remove("icon-text-fit");
        bsqVar.n(bsqVar.g());
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new srq(this, bsqVar, i, (byte) 27);
    }

    public final void C(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2099948759);
        List list = (List) ((nqw) this.p).getValue();
        JsonObject jsonObject = bsqVar.i;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            jsonObject.remove("icon-text-fit-padding");
        } else {
            JsonArray jsonArray = new JsonArray(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jsonArray.add(Double.valueOf(((Number) it.next()).doubleValue()));
            }
            jsonObject.add("icon-text-fit-padding", jsonArray);
            bsqVar.e("icon-text-fit-padding");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new srq(this, bsqVar, i, (byte) 28);
    }

    public final void D(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-798952234);
        List list = (List) ((nqw) this.g0).getValue();
        bsqVar.k("icon-translate", list != null ? uny.e(list) : jwo.h("symbol", "icon-translate"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new srq(this, bsqVar, i, (byte) 29);
    }

    public final void E(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1529871905);
        if (((nqw) this.h0).getValue() != null) {
            rbc.f();
            return;
        }
        Value value = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "icon-translate-anchor").getValue();
        value.getClass();
        bsqVar.k("icon-translate-anchor", value);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new trq(this, bsqVar, i, (byte) 0);
    }

    public final void F(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-148612652);
        Double d = (Double) ((nqw) this.t0).getValue();
        bsqVar.k("maxzoom", d != null ? uny.e(d) : jwo.h("symbol", "maxzoom"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new trq(this, bsqVar, i, (byte) 1);
    }

    public final void G(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(612157350);
        Double d = (Double) ((nqw) this.u0).getValue();
        bsqVar.k("minzoom", d != null ? uny.e(d) : jwo.h("symbol", "minzoom"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new trq(this, bsqVar, i, (byte) 2);
    }

    public final void H(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-844412132);
        if (((nqw) this.i0).getValue() != null) {
            rbc.f();
            return;
        }
        Value value = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "occlusion-opacity-mode").getValue();
        value.getClass();
        bsqVar.k("occlusion-opacity-mode", value);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new trq(this, bsqVar, i, (byte) 3);
    }

    public final void I(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(520233450);
        int i2 = (i & SyslogConstants.LOG_ALERT) | 8;
        a(bsqVar, wceVar, i2);
        b(bsqVar, wceVar, i2);
        n(bsqVar, wceVar, i2);
        o(bsqVar, wceVar, i2);
        q(bsqVar, wceVar, i2);
        s(bsqVar, wceVar, i2);
        u(bsqVar, wceVar, i2);
        v(bsqVar, wceVar, i2);
        w(bsqVar, wceVar, i2);
        x(bsqVar, wceVar, i2);
        y(bsqVar, wceVar, i2);
        z(bsqVar, wceVar, i2);
        A(bsqVar, wceVar, i2);
        B(bsqVar, wceVar, i2);
        C(bsqVar, wceVar, i2);
        J(bsqVar, wceVar, i2);
        K(bsqVar, wceVar, i2);
        L(bsqVar, wceVar, i2);
        M(bsqVar, wceVar, i2);
        N(bsqVar, wceVar, i2);
        O(bsqVar, wceVar, i2);
        Q(bsqVar, wceVar, i2);
        R(bsqVar, wceVar, i2);
        S(bsqVar, wceVar, i2);
        W(bsqVar, wceVar, i2);
        X(bsqVar, wceVar, i2);
        c0(bsqVar, wceVar, i2);
        d0(bsqVar, wceVar, i2);
        e0(bsqVar, wceVar, i2);
        f0(bsqVar, wceVar, i2);
        g0(bsqVar, wceVar, i2);
        h0(bsqVar, wceVar, i2);
        i0(bsqVar, wceVar, i2);
        k0(bsqVar, wceVar, i2);
        m0(bsqVar, wceVar, i2);
        n0(bsqVar, wceVar, i2);
        o0(bsqVar, wceVar, i2);
        p0(bsqVar, wceVar, i2);
        q0(bsqVar, wceVar, i2);
        r0(bsqVar, wceVar, i2);
        s0(bsqVar, wceVar, i2);
        t0(bsqVar, wceVar, i2);
        u0(bsqVar, wceVar, i2);
        x0(bsqVar, wceVar, i2);
        y0(bsqVar, wceVar, i2);
        c(bsqVar, wceVar, i2);
        d(bsqVar, wceVar, i2);
        e(bsqVar, wceVar, i2);
        f(bsqVar, wceVar, i2);
        g(bsqVar, wceVar, i2);
        i(bsqVar, wceVar, i2);
        j(bsqVar, wceVar, i2);
        k(bsqVar, wceVar, i2);
        m(bsqVar, wceVar, i2);
        p(bsqVar, wceVar, i2);
        r(bsqVar, wceVar, i2);
        t(bsqVar, wceVar, i2);
        D(bsqVar, wceVar, i2);
        E(bsqVar, wceVar, i2);
        H(bsqVar, wceVar, i2);
        P(bsqVar, wceVar, i2);
        T(bsqVar, wceVar, i2);
        V(bsqVar, wceVar, i2);
        Y(bsqVar, wceVar, i2);
        Z(bsqVar, wceVar, i2);
        b0(bsqVar, wceVar, i2);
        j0(bsqVar, wceVar, i2);
        l0(bsqVar, wceVar, i2);
        v0(bsqVar, wceVar, i2);
        w0(bsqVar, wceVar, i2);
        F(bsqVar, wceVar, i2);
        G(bsqVar, wceVar, i2);
        h(bsqVar, wceVar, i2);
        l(bsqVar, wceVar, i2);
        U(bsqVar, wceVar, i2);
        a0(bsqVar, wceVar, i2);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new trq(this, bsqVar, i, (byte) 4);
    }

    public final void J(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2031768188);
        Boolean bool = (Boolean) ((nqw) this.q).getValue();
        bsqVar.k("symbol-avoid-edges", bool != null ? uny.e(bool) : jwo.h("symbol", "symbol-avoid-edges"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new trq(this, bsqVar, i, (byte) 5);
    }

    public final void K(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(156450199);
        if (((nqw) this.r).getValue() != null) {
            rbc.f();
            return;
        }
        Value value = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "symbol-elevation-reference").getValue();
        value.getClass();
        bsqVar.k("symbol-elevation-reference", value);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new trq(this, bsqVar, i, (byte) 6);
    }

    public final void L(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1472916802);
        dyx dyxVar = (dyx) ((nqw) this.s).getValue();
        bsqVar.k("symbol-placement", dyxVar != null ? uny.e(dyxVar) : jwo.h("symbol", "symbol-placement"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new trq(this, bsqVar, i, (byte) 7);
    }

    public final void M(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(374865154);
        Double d = (Double) ((nqw) this.t).getValue();
        JsonObject jsonObject = bsqVar.i;
        if (d != null) {
            jsonObject.addProperty("symbol-sort-key", d);
            bsqVar.e("symbol-sort-key");
        } else {
            jsonObject.remove("symbol-sort-key");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new trq(this, bsqVar, i, (byte) 8);
    }

    public final void N(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1374687520);
        Double d = (Double) ((nqw) this.u).getValue();
        bsqVar.k("symbol-spacing", d != null ? uny.e(d) : jwo.h("symbol", "symbol-spacing"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new trq(this, bsqVar, i, (byte) 9);
    }

    public final void O(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(370901605);
        Boolean bool = (Boolean) ((nqw) this.v).getValue();
        bsqVar.k("symbol-z-elevate", bool != null ? uny.e(bool) : jwo.h("symbol", "symbol-z-elevate"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new trq(this, bsqVar, i, (byte) 10);
    }

    public final void P(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1670738102);
        Double d = (Double) ((nqw) this.j0).getValue();
        JsonObject jsonObject = bsqVar.i;
        if (d != null) {
            jsonObject.addProperty("symbol-z-offset", d);
            bsqVar.e("symbol-z-offset");
        } else {
            jsonObject.remove("symbol-z-offset");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new trq(this, bsqVar, i, (byte) 11);
    }

    public final void Q(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1135294383);
        if (((nqw) this.w).getValue() != null) {
            rbc.f();
            return;
        }
        Value value = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "symbol-z-order").getValue();
        value.getClass();
        bsqVar.k("symbol-z-order", value);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new trq(this, bsqVar, i, (byte) 12);
    }

    public final void R(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-795478830);
        Boolean bool = (Boolean) ((nqw) this.x).getValue();
        bsqVar.k("text-allow-overlap", bool != null ? uny.e(bool) : jwo.h("symbol", "text-allow-overlap"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new trq(this, bsqVar, i, HttpConstants.CR);
    }

    public final void S(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1997275205);
        why whyVar = (why) ((nqw) this.y).getValue();
        JsonObject jsonObject = bsqVar.i;
        if (whyVar != null) {
            jsonObject.addProperty("text-anchor", whyVar.a);
            bsqVar.e("text-anchor");
        } else {
            jsonObject.remove("text-anchor");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new trq(this, bsqVar, i, (byte) 14);
    }

    public final void T(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-876231147);
        vz4 vz4Var = (vz4) ((nqw) this.k0).getValue();
        String strF = vz4Var != null ? cn1.F(uq50.g0(vz4Var.a)) : null;
        JsonObject jsonObject = bsqVar.i;
        if (strF != null) {
            jsonObject.addProperty("text-color", strF);
            bsqVar.e("text-color");
        } else {
            jsonObject.remove("text-color");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new trq(this, bsqVar, i, (byte) 15);
    }

    public final void U(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1873972915);
        String str = (String) ((nqw) this.x0).getValue();
        JsonObject jsonObject = bsqVar.i;
        if (str != null) {
            jsonObject.addProperty("text-color-use-theme", str);
            bsqVar.e("text-color-use-theme");
        } else {
            jsonObject.remove("text-color-use-theme");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new trq(this, bsqVar, i, (byte) 16);
    }

    public final void V(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(873616664);
        Double d = (Double) ((nqw) this.l0).getValue();
        JsonObject jsonObject = bsqVar.i;
        if (d != null) {
            jsonObject.addProperty("text-emissive-strength", d);
            bsqVar.e("text-emissive-strength");
        } else {
            jsonObject.remove("text-emissive-strength");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new trq(this, bsqVar, i, (byte) 17);
    }

    public final void W(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1703809954);
        String str = (String) ((nqw) this.z).getValue();
        JsonObject jsonObject = bsqVar.i;
        if (str != null) {
            jsonObject.addProperty("text-field", str);
            bsqVar.e("text-field");
        } else {
            jsonObject.remove("text-field");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new trq(this, bsqVar, i, (byte) 18);
    }

    public final void X(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1583017569);
        List list = (List) ((nqw) this.A).getValue();
        bsqVar.k("text-font", list != null ? uny.e(list) : jwo.h("symbol", "text-font"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new trq(this, bsqVar, i, (byte) 19);
    }

    public final void Y(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-409202579);
        Double d = (Double) ((nqw) this.m0).getValue();
        JsonObject jsonObject = bsqVar.i;
        if (d != null) {
            jsonObject.addProperty("text-halo-blur", d);
            bsqVar.e("text-halo-blur");
        } else {
            jsonObject.remove("text-halo-blur");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new trq(this, bsqVar, i, (byte) 20);
    }

    public final void Z(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-844124303);
        vz4 vz4Var = (vz4) ((nqw) this.n0).getValue();
        String strF = vz4Var != null ? cn1.F(uq50.g0(vz4Var.a)) : null;
        JsonObject jsonObject = bsqVar.i;
        if (strF != null) {
            jsonObject.addProperty("text-halo-color", strF);
            bsqVar.e("text-halo-color");
        } else {
            jsonObject.remove("text-halo-color");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new trq(this, bsqVar, i, (byte) 21);
    }

    public final void a(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2059967750);
        Boolean bool = (Boolean) ((nqw) this.b).getValue();
        bsqVar.k("icon-allow-overlap", bool != null ? uny.e(bool) : jwo.h("symbol", "icon-allow-overlap"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new srq(this, bsqVar, i, (byte) 0);
    }

    public final void a0(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(171662351);
        String str = (String) ((nqw) this.y0).getValue();
        JsonObject jsonObject = bsqVar.i;
        if (str != null) {
            jsonObject.addProperty("text-halo-color-use-theme", str);
            bsqVar.e("text-halo-color-use-theme");
        } else {
            jsonObject.remove("text-halo-color-use-theme");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new trq(this, bsqVar, i, (byte) 22);
    }

    public final void b(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-679092497);
        r7g r7gVar = (r7g) ((nqw) this.c).getValue();
        JsonObject jsonObject = bsqVar.i;
        if (r7gVar != null) {
            jsonObject.addProperty("icon-anchor", r7gVar.a);
            bsqVar.e("icon-anchor");
        } else {
            jsonObject.remove("icon-anchor");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new srq(this, bsqVar, i, (byte) 1);
    }

    public final void b0(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(942720622);
        Double d = (Double) ((nqw) this.o0).getValue();
        JsonObject jsonObject = bsqVar.i;
        if (d != null) {
            jsonObject.addProperty("text-halo-width", d);
            bsqVar.e("text-halo-width");
        } else {
            jsonObject.remove("text-halo-width");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new trq(this, bsqVar, i, (byte) 23);
    }

    public final void c(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(413216865);
        vz4 vz4Var = (vz4) ((nqw) this.U).getValue();
        String strF = vz4Var != null ? cn1.F(uq50.g0(vz4Var.a)) : null;
        JsonObject jsonObject = bsqVar.i;
        if (strF != null) {
            jsonObject.addProperty("icon-color", strF);
            bsqVar.e("icon-color");
        } else {
            jsonObject.remove("icon-color");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new srq(this, bsqVar, i, (byte) 2);
    }

    public final void c0(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1132032325);
        Boolean bool = (Boolean) ((nqw) this.B).getValue();
        bsqVar.k("text-ignore-placement", bool != null ? uny.e(bool) : jwo.h("symbol", "text-ignore-placement"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new trq(this, bsqVar, i, (byte) 24);
    }

    public final void d(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(240454996);
        Double d = (Double) ((nqw) this.V).getValue();
        bsqVar.k("icon-color-brightness-max", d != null ? uny.e(d) : jwo.h("symbol", "icon-color-brightness-max"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new srq(this, bsqVar, i, (byte) 3);
    }

    public final void d0(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-911348088);
        if (((nqw) this.C).getValue() != null) {
            rbc.f();
            return;
        }
        bsqVar.i.remove("text-justify");
        bsqVar.n(bsqVar.g());
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new trq(this, bsqVar, i, (byte) 25);
    }

    public final void e(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(513881126);
        Double d = (Double) ((nqw) this.W).getValue();
        bsqVar.k("icon-color-brightness-min", d != null ? uny.e(d) : jwo.h("symbol", "icon-color-brightness-min"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new srq(this, bsqVar, i, (byte) 4);
    }

    public final void e0(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1867006844);
        Boolean bool = (Boolean) ((nqw) this.D).getValue();
        bsqVar.k("text-keep-upright", bool != null ? uny.e(bool) : jwo.h("symbol", "text-keep-upright"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new trq(this, bsqVar, i, (byte) 26);
    }

    public final void f(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(571623039);
        Double d = (Double) ((nqw) this.X).getValue();
        bsqVar.k("icon-color-contrast", d != null ? uny.e(d) : jwo.h("symbol", "icon-color-contrast"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new srq(this, bsqVar, i, (byte) 5);
    }

    public final void f0(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(588634491);
        Double d = (Double) ((nqw) this.E).getValue();
        JsonObject jsonObject = bsqVar.i;
        if (d != null) {
            jsonObject.addProperty("text-letter-spacing", d);
            bsqVar.e("text-letter-spacing");
        } else {
            jsonObject.remove("text-letter-spacing");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new trq(this, bsqVar, i, (byte) 27);
    }

    public final void g(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1559275409);
        Double d = (Double) ((nqw) this.Y).getValue();
        bsqVar.k("icon-color-saturation", d != null ? uny.e(d) : jwo.h("symbol", "icon-color-saturation"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new srq(this, bsqVar, i, (byte) 6);
    }

    public final void g0(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1966935819);
        Double d = (Double) ((nqw) this.F).getValue();
        JsonObject jsonObject = bsqVar.i;
        if (d != null) {
            jsonObject.addProperty("text-line-height", d);
            bsqVar.e("text-line-height");
        } else {
            jsonObject.remove("text-line-height");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new trq(this, bsqVar, i, (byte) 28);
    }

    public final void h(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(198503679);
        String str = (String) ((nqw) this.v0).getValue();
        JsonObject jsonObject = bsqVar.i;
        if (str != null) {
            jsonObject.addProperty("icon-color-use-theme", str);
            bsqVar.e("icon-color-use-theme");
        } else {
            jsonObject.remove("icon-color-use-theme");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new srq(this, bsqVar, i, (byte) 7);
    }

    public final void h0(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-497198367);
        Double d = (Double) ((nqw) this.G).getValue();
        bsqVar.k("text-max-angle", d != null ? uny.e(d) : jwo.h("symbol", "text-max-angle"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new trq(this, bsqVar, i, (byte) 29);
    }

    public final void i(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1215446196);
        Double d = (Double) ((nqw) this.Z).getValue();
        JsonObject jsonObject = bsqVar.i;
        if (d != null) {
            jsonObject.addProperty("icon-emissive-strength", d);
            bsqVar.e("icon-emissive-strength");
        } else {
            jsonObject.remove("icon-emissive-strength");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new srq(this, bsqVar, i, (byte) 8);
    }

    public final void i0(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1534213454);
        Double d = (Double) ((nqw) this.H).getValue();
        JsonObject jsonObject = bsqVar.i;
        if (d != null) {
            jsonObject.addProperty("text-max-width", d);
            bsqVar.e("text-max-width");
        } else {
            jsonObject.remove("text-max-width");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new urq(this, bsqVar, i, (byte) 0);
    }

    public final void j(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-650972511);
        Double d = (Double) ((nqw) this.a0).getValue();
        JsonObject jsonObject = bsqVar.i;
        if (d != null) {
            jsonObject.addProperty("icon-halo-blur", d);
            bsqVar.e("icon-halo-blur");
        } else {
            jsonObject.remove("icon-halo-blur");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new srq(this, bsqVar, i, (byte) 9);
    }

    public final void j0(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1615055314);
        Double d = (Double) ((nqw) this.p0).getValue();
        JsonObject jsonObject = bsqVar.i;
        if (d != null) {
            jsonObject.addProperty("text-occlusion-opacity", d);
            bsqVar.e("text-occlusion-opacity");
        } else {
            jsonObject.remove("text-occlusion-opacity");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new urq(this, bsqVar, i, (byte) 1);
    }

    public final void k(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(250942397);
        vz4 vz4Var = (vz4) ((nqw) this.b0).getValue();
        String strF = vz4Var != null ? cn1.F(uq50.g0(vz4Var.a)) : null;
        JsonObject jsonObject = bsqVar.i;
        if (strF != null) {
            jsonObject.addProperty("icon-halo-color", strF);
            bsqVar.e("icon-halo-color");
        } else {
            jsonObject.remove("icon-halo-color");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new srq(this, bsqVar, i, (byte) 10);
    }

    public final void k0(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1981576093);
        List list = (List) ((nqw) this.I).getValue();
        JsonObject jsonObject = bsqVar.i;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            jsonObject.remove("text-offset");
        } else {
            JsonArray jsonArray = new JsonArray(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jsonArray.add(Double.valueOf(((Number) it.next()).doubleValue()));
            }
            jsonObject.add("text-offset", jsonArray);
            bsqVar.e("text-offset");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new urq(this, bsqVar, i, (byte) 2);
    }

    public final void l(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-164776869);
        String str = (String) ((nqw) this.w0).getValue();
        JsonObject jsonObject = bsqVar.i;
        if (str != null) {
            jsonObject.addProperty("icon-halo-color-use-theme", str);
            bsqVar.e("icon-halo-color-use-theme");
        } else {
            jsonObject.remove("icon-halo-color-use-theme");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new srq(this, bsqVar, i, (byte) 11);
    }

    public final void l0(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2042405229);
        Double d = (Double) ((nqw) this.q0).getValue();
        JsonObject jsonObject = bsqVar.i;
        if (d != null) {
            jsonObject.addProperty("text-opacity", d);
            bsqVar.e("text-opacity");
        } else {
            jsonObject.remove("text-opacity");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new urq(this, bsqVar, i, (byte) 3);
    }

    public final void m(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2037787322);
        Double d = (Double) ((nqw) this.c0).getValue();
        JsonObject jsonObject = bsqVar.i;
        if (d != null) {
            jsonObject.addProperty("icon-halo-width", d);
            bsqVar.e("icon-halo-width");
        } else {
            jsonObject.remove("icon-halo-width");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new srq(this, bsqVar, i, (byte) 12);
    }

    public final void m0(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1772942960);
        Boolean bool = (Boolean) ((nqw) this.J).getValue();
        bsqVar.k("text-optional", bool != null ? uny.e(bool) : jwo.h("symbol", "text-optional"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new urq(this, bsqVar, i, (byte) 4);
    }

    public final void n(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1618832529);
        Boolean bool = (Boolean) ((nqw) this.d).getValue();
        bsqVar.k("icon-ignore-placement", bool != null ? uny.e(bool) : jwo.h("symbol", "icon-ignore-placement"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new srq(this, bsqVar, i, HttpConstants.CR);
    }

    public final void n0(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(38481959);
        Double d = (Double) ((nqw) this.K).getValue();
        bsqVar.k("text-padding", d != null ? uny.e(d) : jwo.h("symbol", "text-padding"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new urq(this, bsqVar, i, (byte) 5);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Instruction removed from duplicated block: B:19:0x004f, please report this as an issue */
    public final void o(bsq bsqVar, rk5 rk5Var, int i) {
        JsonObject jsonObject = bsqVar.i;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1286069609);
        IconImage iconImage = (IconImage) ((nqw) this.e).getValue();
        if (iconImage != null) {
            Bitmap bitmap = iconImage.c;
            if (bitmap != null && !bitmap.equals(bitmap)) {
                JsonElement jsonElement = jsonObject.get("icon-image");
                if ((jsonElement != null ? jsonElement.getAsString().toString() : null) == null) {
                    String str = "icon_default_name_" + bitmap.hashCode();
                    jsonObject.addProperty("icon-image", str);
                    bsqVar.e("icon-image");
                    bsqVar.n(bsqVar.g());
                    MapboxMap mapboxMap = (MapboxMap) bsqVar.a.i;
                    jbg jbgVarQ = psg.Q(bitmap, str);
                    mapboxMap.getClass();
                    jbgVarQ.a(mapboxMap);
                } else {
                    JsonElement jsonElement2 = jsonObject.get("icon-image");
                    String string = jsonElement2 != null ? jsonElement2.getAsString().toString() : null;
                    string.getClass();
                    if (c.t(string, "icon_default_name_", false)) {
                        String str2 = "icon_default_name_" + bitmap.hashCode();
                        jsonObject.addProperty("icon-image", str2);
                        bsqVar.e("icon-image");
                        bsqVar.n(bsqVar.g());
                        MapboxMap mapboxMap2 = (MapboxMap) bsqVar.a.i;
                        jbg jbgVarQ2 = psg.Q(bitmap, str2);
                        mapboxMap2.getClass();
                        jbgVarQ2.a(mapboxMap2);
                    }
                }
            }
            String str3 = iconImage.b;
            if (str3 != null) {
                jsonObject.addProperty("icon-image", str3);
                bsqVar.e("icon-image");
                bsqVar.n(bsqVar.g());
            }
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new srq(this, bsqVar, i, (byte) 14);
    }

    public final void o0(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1700651949);
        if (((nqw) this.L).getValue() != null) {
            rbc.f();
            return;
        }
        Value value = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "text-pitch-alignment").getValue();
        value.getClass();
        bsqVar.k("text-pitch-alignment", value);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new urq(this, bsqVar, i, (byte) 6);
    }

    public final void p(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-912226461);
        Double d = (Double) ((nqw) this.d0).getValue();
        bsqVar.k("icon-image-cross-fade", d != null ? uny.e(d) : jwo.h("symbol", "icon-image-cross-fade"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new srq(this, bsqVar, i, (byte) 15);
    }

    public final void p0(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2023913346);
        Double d = (Double) ((nqw) this.M).getValue();
        JsonObject jsonObject = bsqVar.i;
        if (d != null) {
            jsonObject.addProperty("text-radial-offset", d);
            bsqVar.e("text-radial-offset");
        } else {
            jsonObject.remove("text-radial-offset");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new urq(this, bsqVar, i, (byte) 7);
    }

    public final void q(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1959118024);
        Boolean bool = (Boolean) ((nqw) this.f).getValue();
        bsqVar.k("icon-keep-upright", bool != null ? uny.e(bool) : jwo.h("symbol", "icon-keep-upright"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new srq(this, bsqVar, i, (byte) 16);
    }

    public final void q0(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-522359851);
        Double d = (Double) ((nqw) this.N).getValue();
        JsonObject jsonObject = bsqVar.i;
        if (d != null) {
            jsonObject.addProperty("text-rotate", d);
            bsqVar.e("text-rotate");
        } else {
            jsonObject.remove("text-rotate");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new urq(this, bsqVar, i, (byte) 8);
    }

    public final void r(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-474007546);
        Double d = (Double) ((nqw) this.e0).getValue();
        JsonObject jsonObject = bsqVar.i;
        if (d != null) {
            jsonObject.addProperty("icon-occlusion-opacity", d);
            bsqVar.e("icon-occlusion-opacity");
        } else {
            jsonObject.remove("icon-occlusion-opacity");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new srq(this, bsqVar, i, (byte) 17);
    }

    public final void r0(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2005026381);
        if (((nqw) this.O).getValue() != null) {
            rbc.f();
            return;
        }
        Value value = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "text-rotation-alignment").getValue();
        value.getClass();
        bsqVar.k("text-rotation-alignment", value);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new urq(this, bsqVar, i, (byte) 9);
    }

    public final void s(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-995208495);
        List list = (List) ((nqw) this.g).getValue();
        JsonObject jsonObject = bsqVar.i;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            jsonObject.remove("icon-offset");
        } else {
            JsonArray jsonArray = new JsonArray(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jsonArray.add(Double.valueOf(((Number) it.next()).doubleValue()));
            }
            jsonObject.add("icon-offset", jsonArray);
            bsqVar.e("icon-offset");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new srq(this, bsqVar, i, (byte) 18);
    }

    public final void s0(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-855808273);
        Double d = (Double) ((nqw) this.P).getValue();
        JsonObject jsonObject = bsqVar.i;
        if (d != null) {
            jsonObject.addProperty("text-size", d);
            bsqVar.e("text-size");
        } else {
            jsonObject.remove("text-size");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new urq(this, bsqVar, i, (byte) 10);
    }

    public final void t(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-43603783);
        Double d = (Double) ((nqw) this.f0).getValue();
        JsonObject jsonObject = bsqVar.i;
        if (d != null) {
            jsonObject.addProperty("icon-opacity", d);
            bsqVar.e("icon-opacity");
        } else {
            jsonObject.remove("icon-opacity");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new srq(this, bsqVar, i, (byte) 19);
    }

    public final void t0(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1369235876);
        List list = (List) ((nqw) this.Q).getValue();
        bsqVar.k("text-size-scale-range", list != null ? uny.e(list) : jwo.h("symbol", "text-size-scale-range"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new urq(this, bsqVar, i, (byte) 11);
    }

    public final void u(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1531173028);
        Boolean bool = (Boolean) ((nqw) this.h).getValue();
        bsqVar.k("icon-optional", bool != null ? uny.e(bool) : jwo.h("symbol", "icon-optional"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new srq(this, bsqVar, i, (byte) 20);
    }

    public final void u0(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1032391636);
        if (((nqw) this.R).getValue() != null) {
            rbc.f();
            return;
        }
        bsqVar.i.remove("text-transform");
        bsqVar.n(bsqVar.g());
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new urq(this, bsqVar, i, (byte) 12);
    }

    public final void v(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2047527053);
        Double d = (Double) ((nqw) this.i).getValue();
        bsqVar.k("icon-padding", d != null ? uny.e(d) : jwo.h("symbol", "icon-padding"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new srq(this, bsqVar, i, (byte) 21);
    }

    public final void v0(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1894018934);
        List list = (List) ((nqw) this.r0).getValue();
        bsqVar.k("text-translate", list != null ? uny.e(list) : jwo.h("symbol", "text-translate"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new urq(this, bsqVar, i, HttpConstants.CR);
    }

    public final void w(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1300713185);
        if (((nqw) this.j).getValue() != null) {
            rbc.f();
            return;
        }
        Value value = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "icon-pitch-alignment").getValue();
        value.getClass();
        bsqVar.k("icon-pitch-alignment", value);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new srq(this, bsqVar, i, (byte) 22);
    }

    public final void w0(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1043071701);
        if (((nqw) this.s0).getValue() != null) {
            rbc.f();
            return;
        }
        Value value = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "text-translate-anchor").getValue();
        value.getClass();
        bsqVar.k("text-translate-anchor", value);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new urq(this, bsqVar, i, (byte) 14);
    }

    public final void x(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(795822857);
        Double d = (Double) ((nqw) this.k).getValue();
        JsonObject jsonObject = bsqVar.i;
        if (d != null) {
            jsonObject.addProperty("icon-rotate", d);
            bsqVar.e("icon-rotate");
        } else {
            jsonObject.remove("icon-rotate");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new srq(this, bsqVar, i, (byte) 23);
    }

    public final void x0(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1040696929);
        List list = (List) ((nqw) this.S).getValue();
        bsqVar.k("text-variable-anchor", list != null ? uny.e(list) : jwo.h("symbol", "text-variable-anchor"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new urq(this, bsqVar, i, (byte) 15);
    }

    public final void y(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1953501695);
        if (((nqw) this.l).getValue() != null) {
            rbc.f();
            return;
        }
        Value value = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "icon-rotation-alignment").getValue();
        value.getClass();
        bsqVar.k("icon-rotation-alignment", value);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new srq(this, bsqVar, i, (byte) 24);
    }

    public final void y0(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1263076007);
        List list = (List) ((nqw) this.T).getValue();
        bsqVar.k("text-writing-mode", list != null ? uny.e(list) : jwo.h("symbol", "text-writing-mode"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new urq(this, bsqVar, i, (byte) 16);
    }

    public final void z(bsq bsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2061139165);
        Double d = (Double) ((nqw) this.m).getValue();
        JsonObject jsonObject = bsqVar.i;
        if (d != null) {
            jsonObject.addProperty("icon-size", d);
            bsqVar.e("icon-size");
        } else {
            jsonObject.remove("icon-size");
        }
        f6s f6sVarF = jwo.f(bsqVar, wceVar);
        if (f6sVarF == null) {
            return;
        }
        f6sVarF.d = new srq(this, bsqVar, i, (byte) 25);
    }
}
