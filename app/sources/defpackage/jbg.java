package defpackage;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.maps.Image;
import com.mapbox.maps.MapboxStyleException;
import com.mapbox.maps.MapboxStyleManager;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jbg {
    public final skd a;

    public jbg(skd skdVar) {
        this.a = skdVar;
    }

    public final void a(MapboxStyleManager mapboxStyleManager) {
        mapboxStyleManager.getClass();
        skd skdVar = this.a;
        Expected<String, None> expectedAddStyleImage = mapboxStyleManager.addStyleImage((String) skdVar.b, mapboxStyleManager.getPixelRatio(), (Image) skdVar.c, false, (y9a) skdVar.d, (y9a) skdVar.e, null);
        if (expectedAddStyleImage == null) {
            throw new MapboxStyleException("Plugin is not added to Style yet.");
        }
        String error = expectedAddStyleImage.getError();
        if (error != null) {
            throw new MapboxStyleException(error);
        }
    }
}
