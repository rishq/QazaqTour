package defpackage;

import android.graphics.Bitmap;
import androidx.compose.runtime.b;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mapbox.maps.extension.compose.annotation.IconImage;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hsq {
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
    public final uhl a;
    public final uhl b;
    public final uhl c;
    public final uhl d;
    public final uhl e;
    public final uhl f;
    public final uhl g;
    public final uhl h;
    public final uhl i;
    public final uhl j;
    public final uhl k;
    public final uhl l;
    public final uhl m;
    public final uhl n;
    public final uhl o;
    public final uhl p;
    public final uhl q;
    public final uhl r;
    public final uhl s;
    public final uhl t;
    public final uhl u;
    public final uhl v;
    public final uhl w;
    public final uhl x;
    public final uhl y;
    public final uhl z;

    public hsq() {
        yrq yrqVar = new yrq();
        vlf vlfVar = vlf.t;
        this.a = b.d(yrqVar, vlfVar);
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
    }

    public final void A(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1515655078);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        String str = (String) ((nqw) this.L).getValue();
        JsonObject jsonObject = lrqVar.b;
        if (str != null) {
            jsonObject.addProperty("text-halo-color-use-theme", str);
        } else {
            jsonObject.remove("text-halo-color-use-theme");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 26);
    }

    public final void B(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1878726555);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        Double d = (Double) ((nqw) this.F).getValue();
        JsonObject jsonObject = lrqVar.b;
        if (d != null) {
            jsonObject.addProperty("text-halo-width", d);
        } else {
            jsonObject.remove("text-halo-width");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 27);
    }

    public final void C(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-579023551);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        if (((nqw) this.k).getValue() != null) {
            rbc.f();
            return;
        }
        lrqVar.b.remove("text-justify");
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 28);
    }

    public final void D(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(754127726);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        Double d = (Double) ((nqw) this.l).getValue();
        JsonObject jsonObject = lrqVar.b;
        if (d != null) {
            jsonObject.addProperty("text-letter-spacing", d);
        } else {
            jsonObject.remove("text-letter-spacing");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 29);
    }

    public final void E(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1815305652);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        Double d = (Double) ((nqw) this.m).getValue();
        JsonObject jsonObject = lrqVar.b;
        if (d != null) {
            jsonObject.addProperty("text-line-height", d);
        } else {
            jsonObject.remove("text-line-height");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new gsq(this, dsqVar, i, (byte) 0);
    }

    public final void F(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1052642117);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        Double d = (Double) ((nqw) this.n).getValue();
        JsonObject jsonObject = lrqVar.b;
        if (d != null) {
            jsonObject.addProperty("text-max-width", d);
        } else {
            jsonObject.remove("text-max-width");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new gsq(this, dsqVar, i, (byte) 1);
    }

    public final void G(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1915592265);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        Double d = (Double) ((nqw) this.G).getValue();
        JsonObject jsonObject = lrqVar.b;
        if (d != null) {
            jsonObject.addProperty("text-occlusion-opacity", d);
        } else {
            jsonObject.remove("text-occlusion-opacity");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new gsq(this, dsqVar, i, (byte) 2);
    }

    public final void H(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1196599820);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        List list = (List) ((nqw) this.o).getValue();
        JsonObject jsonObject = lrqVar.b;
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
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new gsq(this, dsqVar, i, (byte) 3);
    }

    public final void I(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1005341244);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        Double d = (Double) ((nqw) this.H).getValue();
        JsonObject jsonObject = lrqVar.b;
        if (d != null) {
            jsonObject.addProperty("text-opacity", d);
        } else {
            jsonObject.remove("text-opacity");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new gsq(this, dsqVar, i, (byte) 4);
    }

    public final void J(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1122777995);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        Double d = (Double) ((nqw) this.p).getValue();
        JsonObject jsonObject = lrqVar.b;
        if (d != null) {
            jsonObject.addProperty("text-radial-offset", d);
        } else {
            jsonObject.remove("text-radial-offset");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new gsq(this, dsqVar, i, (byte) 5);
    }

    public final void K(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1246410452);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        Double d = (Double) ((nqw) this.q).getValue();
        JsonObject jsonObject = lrqVar.b;
        if (d != null) {
            jsonObject.addProperty("text-rotate", d);
        } else {
            jsonObject.remove("text-rotate");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new gsq(this, dsqVar, i, (byte) 6);
    }

    public final void L(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-837895814);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        Double d = (Double) ((nqw) this.r).getValue();
        JsonObject jsonObject = lrqVar.b;
        if (d != null) {
            jsonObject.addProperty("text-size", d);
        } else {
            jsonObject.remove("text-size");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new gsq(this, dsqVar, i, (byte) 7);
    }

    public final void M(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1204251933);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        if (((nqw) this.s).getValue() != null) {
            rbc.f();
            return;
        }
        lrqVar.b.remove("text-transform");
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new gsq(this, dsqVar, i, (byte) 8);
    }

    public final void a(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-148684422);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        r7g r7gVar = (r7g) ((nqw) this.b).getValue();
        JsonObject jsonObject = lrqVar.b;
        if (r7gVar != null) {
            jsonObject.addProperty("icon-anchor", r7gVar.a);
        } else {
            jsonObject.remove("icon-anchor");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 0);
    }

    public final void b(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1719238968);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        vz4 vz4Var = (vz4) ((nqw) this.t).getValue();
        Integer numValueOf = vz4Var != null ? Integer.valueOf(uq50.g0(vz4Var.a)) : null;
        JsonObject jsonObject = lrqVar.b;
        if (numValueOf != null) {
            jsonObject.addProperty("icon-color", cn1.F(numValueOf.intValue()));
        } else {
            jsonObject.remove("icon-color");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 1);
    }

    public final void c(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1059494250);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        String str = (String) ((nqw) this.I).getValue();
        JsonObject jsonObject = lrqVar.b;
        if (str != null) {
            jsonObject.addProperty("icon-color-use-theme", str);
        } else {
            jsonObject.remove("icon-color-use-theme");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 2);
    }

    public final void d(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(372148733);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        Double d = (Double) ((nqw) this.u).getValue();
        JsonObject jsonObject = lrqVar.b;
        if (d != null) {
            jsonObject.addProperty("icon-emissive-strength", d);
        } else {
            jsonObject.remove("icon-emissive-strength");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 3);
    }

    public final void e(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1677323128);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        Double d = (Double) ((nqw) this.v).getValue();
        JsonObject jsonObject = lrqVar.b;
        if (d != null) {
            jsonObject.addProperty("icon-halo-blur", d);
        } else {
            jsonObject.remove("icon-halo-blur");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 4);
    }

    public final void f(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-967289364);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        vz4 vz4Var = (vz4) ((nqw) this.w).getValue();
        Integer numValueOf = vz4Var != null ? Integer.valueOf(uq50.g0(vz4Var.a)) : null;
        JsonObject jsonObject = lrqVar.b;
        if (numValueOf != null) {
            jsonObject.addProperty("icon-halo-color", cn1.F(numValueOf.intValue()));
        } else {
            jsonObject.remove("icon-halo-color");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 5);
    }

    public final void g(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1573981326);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        String str = (String) ((nqw) this.J).getValue();
        JsonObject jsonObject = lrqVar.b;
        if (str != null) {
            jsonObject.addProperty("icon-halo-color-use-theme", str);
        } else {
            jsonObject.remove("icon-halo-color-use-theme");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 6);
    }

    public final void h(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-322132017);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        Double d = (Double) ((nqw) this.x).getValue();
        JsonObject jsonObject = lrqVar.b;
        if (d != null) {
            jsonObject.addProperty("icon-halo-width", d);
        } else {
            jsonObject.remove("icon-halo-width");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 7);
    }

    public final void i(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1979497280);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        IconImage iconImage = (IconImage) ((nqw) this.c).getValue();
        if (iconImage != null) {
            Bitmap bitmap = iconImage.c;
            if (bitmap != null) {
                lrqVar.b(bitmap);
            }
            String str = iconImage.b;
            if (str != null) {
                lrqVar.b.addProperty("icon-image", str);
            }
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 8);
    }

    public final void j(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1810109306);
        bsq bsqVar = dsqVar.f;
        Double d = (Double) ((nqw) this.M).getValue();
        bsqVar.k("icon-image-cross-fade", d != null ? uny.e(d) : jwo.h("symbol", "icon-image-cross-fade"));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 9);
    }

    public final void k(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-153358589);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        Double d = (Double) ((nqw) this.y).getValue();
        JsonObject jsonObject = lrqVar.b;
        if (d != null) {
            jsonObject.addProperty("icon-occlusion-opacity", d);
        } else {
            jsonObject.remove("icon-occlusion-opacity");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 10);
    }

    public final void l(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-861788584);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        List list = (List) ((nqw) this.d).getValue();
        JsonObject jsonObject = lrqVar.b;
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
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 11);
    }

    public final void m(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1619810160);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        Double d = (Double) ((nqw) this.z).getValue();
        JsonObject jsonObject = lrqVar.b;
        if (d != null) {
            jsonObject.addProperty("icon-opacity", d);
        } else {
            jsonObject.remove("icon-opacity");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 12);
    }

    public final void n(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-811977952);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        Double d = (Double) ((nqw) this.e).getValue();
        JsonObject jsonObject = lrqVar.b;
        if (d != null) {
            jsonObject.addProperty("icon-rotate", d);
        } else {
            jsonObject.remove("icon-rotate");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, HttpConstants.CR);
    }

    public final void o(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1050093370);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        Double d = (Double) ((nqw) this.f).getValue();
        JsonObject jsonObject = lrqVar.b;
        if (d != null) {
            jsonObject.addProperty("icon-size", d);
        } else {
            jsonObject.remove("icon-size");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 14);
    }

    public final void p(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-46312055);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        if (((nqw) this.g).getValue() != null) {
            rbc.f();
            return;
        }
        lrqVar.b.remove("icon-text-fit");
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 15);
    }

    public final void q(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1061026450);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        List list = (List) ((nqw) this.h).getValue();
        JsonObject jsonObject = lrqVar.b;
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
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 16);
    }

    public final void r(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(19841695);
        a(dsqVar, wceVar, 8);
        i(dsqVar, wceVar, 8);
        l(dsqVar, wceVar, 8);
        n(dsqVar, wceVar, 8);
        o(dsqVar, wceVar, 8);
        p(dsqVar, wceVar, 8);
        q(dsqVar, wceVar, 8);
        t(dsqVar, wceVar, 8);
        x(dsqVar, wceVar, 8);
        C(dsqVar, wceVar, 8);
        D(dsqVar, wceVar, 8);
        E(dsqVar, wceVar, 8);
        F(dsqVar, wceVar, 8);
        H(dsqVar, wceVar, 8);
        J(dsqVar, wceVar, 8);
        K(dsqVar, wceVar, 8);
        L(dsqVar, wceVar, 8);
        M(dsqVar, wceVar, 8);
        b(dsqVar, wceVar, 8);
        d(dsqVar, wceVar, 8);
        e(dsqVar, wceVar, 8);
        f(dsqVar, wceVar, 8);
        h(dsqVar, wceVar, 8);
        k(dsqVar, wceVar, 8);
        m(dsqVar, wceVar, 8);
        s(dsqVar, wceVar, 8);
        u(dsqVar, wceVar, 8);
        w(dsqVar, wceVar, 8);
        y(dsqVar, wceVar, 8);
        z(dsqVar, wceVar, 8);
        B(dsqVar, wceVar, 8);
        G(dsqVar, wceVar, 8);
        I(dsqVar, wceVar, 8);
        c(dsqVar, wceVar, 8);
        g(dsqVar, wceVar, 8);
        v(dsqVar, wceVar, 8);
        A(dsqVar, wceVar, 8);
        j(dsqVar, wceVar, 8);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 17);
    }

    public final void s(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(233265235);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        Double d = (Double) ((nqw) this.A).getValue();
        JsonObject jsonObject = lrqVar.b;
        if (d != null) {
            jsonObject.addProperty("symbol-z-offset", d);
        } else {
            jsonObject.remove("symbol-z-offset");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 18);
    }

    public final void t(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1909703982);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        why whyVar = (why) ((nqw) this.i).getValue();
        JsonObject jsonObject = lrqVar.b;
        if (whyVar != null) {
            jsonObject.addProperty("text-anchor", whyVar.a);
        } else {
            jsonObject.remove("text-anchor");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 19);
    }

    public final void u(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(563917972);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        vz4 vz4Var = (vz4) ((nqw) this.B).getValue();
        Integer numValueOf = vz4Var != null ? Integer.valueOf(uq50.g0(vz4Var.a)) : null;
        JsonObject jsonObject = lrqVar.b;
        if (numValueOf != null) {
            jsonObject.addProperty("text-color", cn1.F(numValueOf.intValue()));
        } else {
            jsonObject.remove("text-color");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 20);
    }

    public final void v(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1564458186);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        String str = (String) ((nqw) this.K).getValue();
        JsonObject jsonObject = lrqVar.b;
        if (str != null) {
            jsonObject.addProperty("text-color-use-theme", str);
        } else {
            jsonObject.remove("text-color-use-theme");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 21);
    }

    public final void w(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1390084943);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        Double d = (Double) ((nqw) this.C).getValue();
        JsonObject jsonObject = lrqVar.b;
        if (d != null) {
            jsonObject.addProperty("text-emissive-strength", d);
        } else {
            jsonObject.remove("text-emissive-strength");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 22);
    }

    public final void x(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1490875477);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        String str = (String) ((nqw) this.j).getValue();
        JsonObject jsonObject = lrqVar.b;
        if (str != null) {
            jsonObject.addProperty("text-field", str);
        } else {
            jsonObject.remove("text-field");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 23);
    }

    public final void y(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(748976956);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        Double d = (Double) ((nqw) this.D).getValue();
        JsonObject jsonObject = lrqVar.b;
        if (d != null) {
            jsonObject.addProperty("text-halo-blur", d);
        } else {
            jsonObject.remove("text-halo-blur");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 24);
    }

    public final void z(dsq dsqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1233569208);
        bsq bsqVar = dsqVar.f;
        lrq lrqVar = dsqVar.g;
        vz4 vz4Var = (vz4) ((nqw) this.E).getValue();
        Integer numValueOf = vz4Var != null ? Integer.valueOf(uq50.g0(vz4Var.a)) : null;
        JsonObject jsonObject = lrqVar.b;
        if (numValueOf != null) {
            jsonObject.addProperty("text-halo-color", cn1.F(numValueOf.intValue()));
        } else {
            jsonObject.remove("text-halo-color");
        }
        bsqVar.m(lrqVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fsq(this, dsqVar, i, (byte) 25);
    }
}
