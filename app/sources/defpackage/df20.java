package defpackage;

import android.content.res.Resources;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.Style;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class df20 implements gzj {
    public final rtj b;
    public wje c;
    public wje d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public df20(rtj rtjVar) {
        rtjVar.getClass();
        this.b = rtjVar;
        String strDataSourceId = rtjVar.dataSourceId(h98.Polyline);
        this.e = strDataSourceId;
        String strLayerId = rtjVar.layerId(cuh.Polyline);
        this.f = strLayerId;
        this.g = d6e.m(strLayerId, ".topLine");
        this.h = d6e.m(strDataSourceId, ".topLine");
    }

    @Override // defpackage.gzj
    public final void a(Style style) {
        y.a("VerifiedSegmentPolylineMapElementController", "disintegrate");
        String str = this.f;
        if (style.removeStyleLayer(str).isValue()) {
            y.e("VerifiedSegmentPolylineMapElementController", "Removed layer " + str);
        }
        String str2 = this.g;
        if (style.removeStyleLayer(str2).isValue()) {
            y.e("VerifiedSegmentPolylineMapElementController", "Removed layer ".concat(str2));
        }
        String str3 = this.e;
        if (style.removeStyleSource(str3).isValue()) {
            y.e("VerifiedSegmentPolylineMapElementController", "Removed source " + str3);
        }
        String str4 = this.h;
        if (style.removeStyleSource(str4).isValue()) {
            y.e("VerifiedSegmentPolylineMapElementController", "Removed source ".concat(str4));
        }
    }

    @Override // defpackage.gzj
    public final void e(Style style, Resources resources) {
        resources.getClass();
        y.a("VerifiedSegmentPolylineMapElementController", "integrate");
        ouq ouqVar = ouq.ROUTE_LINE_IN_NAVIGATOR;
        String str = this.e;
        rsw rswVarG = jq6.G(style, str);
        rsw rswVar = null;
        if (!(rswVarG instanceof wje)) {
            MapboxLogger.logW("StyleSourcePlugin", "Given sourceId = " + str + " is not requested type in getSourceAs.");
            rswVarG = null;
        }
        wje wjeVar = (wje) rswVarG;
        this.c = wjeVar;
        if (wjeVar == null) {
            wje wjeVarQ = cn3.Q(str);
            wjeVarQ.b(style);
            this.c = wjeVarQ;
            y.a("VerifiedSegmentPolylineMapElementController", "Added source ".concat(str));
        }
        String str2 = this.h;
        rsw rswVarG2 = jq6.G(style, str2);
        if (rswVarG2 instanceof wje) {
            rswVar = rswVarG2;
        } else {
            MapboxLogger.logW("StyleSourcePlugin", "Given sourceId = " + str2 + " is not requested type in getSourceAs.");
        }
        wje wjeVar2 = (wje) rswVar;
        this.d = wjeVar2;
        if (wjeVar2 == null) {
            wje wjeVarQ2 = cn3.Q(str2);
            wjeVarQ2.b(style);
            this.d = wjeVarQ2;
            y.a("VerifiedSegmentPolylineMapElementController", "Added source ".concat(str2));
        }
        String str3 = this.f;
        if (vbh.I(style, str3) == null) {
            xbi xbiVar = new xbi(str3, str);
            s9i s9iVar = s9i.d;
            xbiVar.h(s9iVar);
            vbi vbiVar = vbi.c;
            xbiVar.k(vbiVar);
            xbiVar.l(ouqVar.getBaseOpacity());
            xbiVar.m(ouqVar.getBaseWidth());
            xbiVar.j(z7j.v(ouqVar, resources, ouqVar.getBaseColor()));
            String strF = pjf.F(style);
            if (strF == null) {
                strF = bb20.P(style, this.b.anchorLayerId());
            }
            y.a("VerifiedSegmentPolylineMapElementController", "anchorLayerId = ".concat(strF));
            vbh.c(style, xbiVar, strF);
            String str4 = this.g;
            if (vbh.I(style, str4) == null) {
                xbi xbiVar2 = new xbi(str4, str2);
                xbiVar2.h(s9iVar);
                xbiVar2.k(vbiVar);
                xbiVar2.l(ouqVar.getTopOpacity());
                xbiVar2.m(ouqVar.getTopWidth());
                xbiVar2.j(z7j.v(ouqVar, resources, ouqVar.getTopColor()));
                vbh.b(style, xbiVar2, str3);
            }
            y.a("VerifiedSegmentPolylineMapElementController", "Added layer ".concat(str3));
        }
    }

    @Override // defpackage.gzj
    public final void f(Style style, boolean z) {
        cp20 cp20Var = z ? cp20.b : cp20.c;
        qrh qrhVarI = vbh.I(style, this.f);
        xbi xbiVar = qrhVarI instanceof xbi ? (xbi) qrhVarI : null;
        if (xbiVar != null) {
            xbiVar.g(new skr("visibility", cp20Var));
        }
        qrh qrhVarI2 = vbh.I(style, this.g);
        xbi xbiVar2 = qrhVarI2 instanceof xbi ? (xbi) qrhVarI2 : null;
        if (xbiVar2 != null) {
            xbiVar2.g(new skr("visibility", cp20Var));
        }
    }
}
