package defpackage;

import com.mapbox.bindgen.Expected;
import com.mapbox.maps.CustomGeometrySourceOptions;
import com.mapbox.maps.CustomRasterSourceOptions;
import com.mapbox.maps.MapboxStyleManager;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class a57 extends rsw {
    public final /* synthetic */ byte e = 0;
    public final Serializable f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a57(String str, CustomGeometrySourceOptions customGeometrySourceOptions) {
        super(str);
        str.getClass();
        customGeometrySourceOptions.getClass();
        this.f = customGeometrySourceOptions;
    }

    @Override // defpackage.rsw
    public final Expected a(MapboxStyleManager mapboxStyleManager) {
        byte b = this.e;
        Serializable serializable = this.f;
        String str = this.a;
        mapboxStyleManager.getClass();
        switch (b) {
            case 0:
                return mapboxStyleManager.addStyleCustomGeometrySource(str, (CustomGeometrySourceOptions) serializable);
            default:
                return mapboxStyleManager.addStyleCustomRasterSource(str, (CustomRasterSourceOptions) serializable);
        }
    }

    @Override // defpackage.rsw
    public final String e() {
        switch (this.e) {
            case 0:
                return "custom-geometry";
            default:
                return "custom-raster";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a57(String str, CustomRasterSourceOptions customRasterSourceOptions) {
        super(str);
        str.getClass();
        customRasterSourceOptions.getClass();
        this.f = customRasterSourceOptions;
    }
}
