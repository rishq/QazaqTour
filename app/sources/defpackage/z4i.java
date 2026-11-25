package defpackage;

import android.content.res.Resources;
import android.graphics.Color;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.apiclient.IQazaqTourService;
import com.qazaqtour.model.rpc.response.MapCollectionResponse;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.Style;
import com.mapbox.maps.StyleObjectInfo;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z4i extends zb00 {
    public final vge b;
    public final long c;
    public final qlo d;
    public final int e;
    public final al5 f;

    public z4i(vge vgeVar, Resources resources, long j) {
        resources.getClass();
        this.b = vgeVar;
        this.c = j;
        this.d = qlo.LegacyHeatmapOverlay;
        int color = resources.getColor(R.color.color_blue_700, null);
        this.e = Color.argb(26, Color.red(color), Color.green(color), Color.blue(color));
        this.f = new al5();
    }

    @Override // defpackage.gzj
    public final void a(Style style) {
        style.getClass();
        this.f.d();
        if (style.removeStyleLayer("overlay.heatmap").isValue()) {
            y.e("HeatmapOverlayMapController", "Removed layer overlay.heatmap");
        }
        if (style.removeStyleSource("overlay.heatmap").isValue()) {
            y.e("HeatmapOverlayMapController", "Removed source overlay.heatmap");
        }
    }

    @Override // defpackage.gzj
    public final void e(Style style, Resources resources) {
        String id;
        style.getClass();
        resources.getClass();
        rsw rswVarG = jq6.G(style, "overlay.heatmap");
        Object obj = null;
        if (!(rswVarG instanceof wje)) {
            MapboxLogger.logW("StyleSourcePlugin", "Given sourceId = overlay.heatmap is not requested type in getSourceAs.");
            rswVarG = null;
        }
        wje wjeVarQ = (wje) rswVarG;
        if (wjeVarQ == null) {
            wjeVarQ = cn3.Q("overlay.heatmap");
            wjeVarQ.b(style);
        }
        if (vbh.I(style, "overlay.heatmap") == null) {
            xbi xbiVar = new xbi("overlay.heatmap", "overlay.heatmap");
            xbiVar.m(5.0d);
            xbiVar.i(this.e);
            xbiVar.h(s9i.c);
            xbiVar.k(vbi.b);
            for (Object obj2 : style.getStyleLayers()) {
                String id2 = ((StyleObjectInfo) obj2).getId();
                id2.getClass();
                if (c.t(id2, rtj.StaticContent.layerId(cuh.Polyline), false)) {
                    obj = obj2;
                    break;
                }
            }
            StyleObjectInfo styleObjectInfo = (StyleObjectInfo) obj;
            if (styleObjectInfo == null || (id = styleObjectInfo.getId()) == null) {
                id = "recorder_map_divider";
            }
            vbh.c(style, xbiVar, id);
        }
        long j = this.c;
        if (j > 0) {
            vge vgeVar = this.b;
            qgn<MapCollectionResponse> trailOverlayTracks = ((IQazaqTourService) vgeVar.c).getTrailOverlayTracks(j);
            mqe mqeVar = new mqe(new ojd(vgeVar, HttpConstants.CR), (byte) 11);
            trailOverlayTracks.getClass();
            vnh vnhVarD0 = ln1.D0(new qin(trailOverlayTracks, mqeVar, (byte) 1).E((q0b) vgeVar.e).w(tvu.e), "HeatmapOverlayMapController", d6e.i(j, "Error creating heatmap overlay for remote trail id: "), null, new gzh(wjeVarQ, (byte) 5), 4);
            al5 al5Var = this.f;
            al5Var.getClass();
            al5Var.a(vnhVarD0);
        }
    }

    @Override // defpackage.gio
    public final qlo getType() {
        return this.d;
    }
}
