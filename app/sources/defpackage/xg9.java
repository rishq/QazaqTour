package defpackage;

import android.content.res.Resources;
import com.qazaqtour.qazaqtour.R;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.Style;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xg9 extends pkk {
    public final rtj e;
    public final String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xg9(rtj rtjVar) {
        super(rtjVar.dataSourceId(h98.Chevrons));
        rtjVar.getClass();
        this.e = rtjVar;
        this.f = "";
    }

    @Override // defpackage.gzj
    public final void a(Style style) {
        String strLayerId = this.e.layerId(cuh.DirectionMarkers);
        if (style.removeStyleLayer(strLayerId).isValue()) {
            y.e("DirectionMarkerDataFactory", "Removed layer " + strLayerId);
        }
    }

    @Override // defpackage.gzj
    public final void e(Style style, Resources resources) {
        resources.getClass();
        h98 h98Var = h98.Polyline;
        rtj rtjVar = this.e;
        String strK = k(rtjVar.dataSourceId(h98Var));
        String strK2 = k(rtjVar.layerId(cuh.DirectionMarkers));
        rsw rswVarG = jq6.G(style, strK);
        if (!(rswVarG instanceof wje)) {
            MapboxLogger.logW("StyleSourcePlugin", "Given sourceId = " + strK + " is not requested type in getSourceAs.");
            rswVarG = null;
        }
        y.a("DirectionMarkerDataFactory", "the chevron source is: " + rswVarG);
        cn3.m(style, wg9.DIRECTION_CHEVRON.fullId(rtjVar), R.drawable.map_directional_chevron, resources);
        String strK3 = k(rtjVar.layerId(cuh.Polyline));
        String strM = d6e.m(strK3, ".topLine");
        String str = vbh.I(style, strM) != null ? strM : strK3;
        vz vzVar = new vz(this, (byte) 5);
        strK2.getClass();
        str.getClass();
        pkk.h(style, strK, strK2, str, true, vzVar);
    }

    @Override // defpackage.gzj
    public final void f(Style style, boolean z) {
        String strK = k(this.e.layerId(cuh.DirectionMarkers));
        cp20 cp20Var = z ? cp20.b : cp20.c;
        qrh qrhVarI = vbh.I(style, strK);
        ayx ayxVar = qrhVarI instanceof ayx ? (ayx) qrhVarI : null;
        if (ayxVar != null) {
            ayxVar.g(new skr("visibility", cp20Var));
        }
    }

    public final String k(String str) {
        String str2 = this.f;
        return str2.length() == 0 ? str : d6e.o(str, ".", str2);
    }
}
