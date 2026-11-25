package defpackage;

import android.content.res.Resources;
import com.qazaqtour.qazaqtour.R;
import com.mapbox.maps.Style;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n9j extends pkk implements wtj {
    public final ycd e;
    public final Resources f;
    public final w7i g;
    public final String h;
    public final String i;
    public y1x j;

    /* JADX WARN: Illegal instructions before constructor call */
    public n9j(ycd ycdVar, Resources resources, xak xakVar, w7i w7iVar) {
        ycdVar.getClass();
        resources.getClass();
        xakVar.getClass();
        h98 h98Var = h98.LocationHighlight;
        super(h98Var.getDatasourceSuffix());
        this.e = ycdVar;
        this.f = resources;
        this.g = w7iVar;
        this.h = h98Var.getDatasourceSuffix();
        this.i = jsh.Location.getId();
    }

    @Override // defpackage.gzj
    public final void a(Style style) {
        style.removeStyleLayer(this.i);
        y1x y1xVar = this.j;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
    }

    @Override // defpackage.wtj
    public final void b(Style style) {
        e(style, this.f);
    }

    @Override // defpackage.gzj
    public final void e(Style style, Resources resources) {
        resources.getClass();
        cn3.m(style, "location highlight image", R.drawable.icon_map_track_location, resources);
        String str = this.h;
        pkk.g(this, style, str);
        pkk.i(style, str, this.i, "overlay_map_divider", new r3j((byte) 1));
        this.j = ln1.f0(this.g, null, null, new h2f(this, null, (byte) 28), 3);
    }
}
