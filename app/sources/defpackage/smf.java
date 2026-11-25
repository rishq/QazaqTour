package defpackage;

import android.content.res.Resources;
import com.mapbox.maps.Style;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class smf implements gio {
    public final String b;
    public final ofy c;
    public cmf d;
    public final qlo e;

    public smf(String str, ofy ofyVar, cmf cmfVar) {
        ofyVar.getClass();
        cmfVar.getClass();
        this.b = str;
        this.c = ofyVar;
        this.d = cmfVar;
        this.e = qlo.HeatmapOverlay;
    }

    @Override // defpackage.gzj
    public final void a(Style style) {
        style.getClass();
        style.removeStyleLayer(ksh.Heatmaps.getId());
        style.removeStyleSource("overlay.heatmaps");
    }

    public final void b() {
        tmf tmfVar = tmf.ExploreHeatmapUserDwellDuration;
        ofy ofyVar = this.c;
        ofyVar.c(tmfVar);
        ofyVar.c(tmf.NavigatorHeatmapUserDwellDuration);
    }

    @Override // defpackage.gzj
    public final void e(Style style, Resources resources) throws Exception {
        Double dValueOf = Double.valueOf(0.0d);
        style.getClass();
        resources.getClass();
        ksh kshVar = ksh.Heatmaps;
        if (style.styleLayerExists(kshVar.getId())) {
            k530.f("Heatmap overlay layer already present");
            return;
        }
        zac zacVar = new zac(u.p(rr4.w("https://", this.b, ".invalid.local/wmts/static/heatmaps/", this.d.b.getTileSlug(), "/"), this.d.a.getTileSlug(), "/{z}/{x}/{y}.png"), (byte) 12);
        oxr oxrVar = new oxr("overlay.heatmaps");
        zacVar.invoke(oxrVar);
        mdg mdgVarA = oxrVar.a();
        y7a y7aVar = new y7a(bb20.v(style) ? zmf.b : zmf.a, (byte) 3);
        a5c a5cVar = new a5c();
        y7aVar.invoke(a5cVar);
        b5c b5cVarC = a5cVar.c();
        py2 py2Var = new py2(kshVar.getId(), "overlay.heatmaps", (byte) 6);
        py2Var.h(1.0d);
        py2Var.g(new skr("minzoom", dValueOf));
        py2Var.g(new skr("maxzoom", Double.valueOf(22.0d)));
        py2Var.g(new skr("raster-color", b5cVarC));
        List listJ = iz4.j(dValueOf, Double.valueOf(0.95d));
        listJ.getClass();
        py2Var.g(new skr("raster-color-range", listJ));
        mdgVarA.b(style);
        if (bb20.v(style)) {
            vbh.b(style, py2Var, qsh.Default.getId());
        } else {
            vbh.c(style, py2Var, p45.N(style));
        }
    }

    @Override // defpackage.gio
    public final qlo getType() {
        return this.e;
    }
}
