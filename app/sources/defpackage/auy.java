package defpackage;

import android.content.res.Resources;
import com.mapbox.maps.Style;
import java.time.ZoneId;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class auy implements gio {
    public final qlo b;
    public final cuy c;
    public final LinkedHashMap d;
    public ZoneId e;

    public auy(qlo qloVar, t7k t7kVar, String str) {
        cuy cuyVar = cuy.SixtyMinutes;
        qloVar.getClass();
        cuyVar.getClass();
        this.b = qloVar;
        this.c = cuyVar;
        this.d = new LinkedHashMap();
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        zoneIdSystemDefault.getClass();
        this.e = zoneIdSystemDefault;
    }

    public static void b(py2 py2Var) {
        py2Var.getClass();
        phm phmVar = new phm(false);
        phmVar.A(0L);
        phmVar.z(0L);
        Unit unit = Unit.a;
        py2Var.g(new skr("raster-opacity-transition", new rfx(phmVar)));
    }

    @Override // defpackage.gzj
    public final void a(Style style) {
        style.getClass();
        style.removeStyleSource("dummy_geojson_source");
        style.removeStyleLayer("dummy_geojson_layer");
        LinkedHashMap linkedHashMap = this.d;
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            puy puyVar = (puy) ((Map.Entry) it.next()).getValue();
            style.removeStyleLayer(puyVar.b.f);
            style.removeStyleSource(puyVar.a.a);
        }
        linkedHashMap.clear();
    }

    public py2 c(String str, boolean z) {
        str.getClass();
        py2 py2Var = new py2("overlay.precipitation.".concat(str), "overlay.precipitation.".concat(str), (byte) 6);
        py2Var.h(z ? 0.55d : 0.0d);
        return py2Var;
    }

    public abstract mdg d(String str);

    @Override // defpackage.gzj
    public final void e(Style style, Resources resources) {
        style.getClass();
        resources.getClass();
        String strN = p45.N(style);
        if (!style.styleSourceExists("dummy_geojson_source")) {
            new vje("dummy_geojson_source").a().b(style);
        }
        if (!style.styleLayerExists("dummy_geojson_layer")) {
            vbh.c(style, new py2("dummy_geojson_layer", "dummy_geojson_source", (byte) 2), strN);
        }
        String strB = g().b();
        if (h() == cuy.SixtyMinutes) {
            strB = c.q(strB, "30", "00", false);
        }
        i(style, strB, true);
    }

    public abstract t7k g();

    @Override // defpackage.gio
    public final qlo getType() {
        return this.b;
    }

    public cuy h() {
        return this.c;
    }

    public final void i(Style style, String str, boolean z) {
        mdg mdgVarD = d(str);
        jq6.m(style, mdgVarD);
        py2 py2VarC = c(str, z);
        b(py2VarC);
        vbh.c(style, py2VarC, p45.N(style));
        this.d.put(str, new puy(mdgVarD, py2VarC));
    }
}
