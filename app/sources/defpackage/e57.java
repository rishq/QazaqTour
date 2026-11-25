package defpackage;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.MapboxStyleManager;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class e57 extends qrh {
    public final String e;
    public final hw5 f;

    public e57(String str, hw5 hw5Var) {
        str.getClass();
        this.e = str;
        this.f = hw5Var;
    }

    @Override // defpackage.qrh
    public final Expected a(MapboxStyleManager mapboxStyleManager, Value value, LayerPosition layerPosition) {
        mapboxStyleManager.getClass();
        hw5 hw5Var = this.f;
        String str = this.e;
        Expected<String, None> expectedAddStyleCustomLayer = mapboxStyleManager.addStyleCustomLayer(str, hw5Var, layerPosition);
        mapboxStyleManager.setStyleLayerProperties(str, value);
        return expectedAddStyleCustomLayer;
    }

    @Override // defpackage.qrh
    public final Expected b(MapboxStyleManager mapboxStyleManager, LayerPosition layerPosition) {
        hw5 hw5Var = this.f;
        String str = this.e;
        Expected<String, None> expectedAddPersistentStyleCustomLayer = mapboxStyleManager.addPersistentStyleCustomLayer(str, hw5Var, layerPosition);
        mapboxStyleManager.setStyleLayerProperties(str, d());
        return expectedAddPersistentStyleCustomLayer;
    }

    @Override // defpackage.qrh
    public final String e() {
        return this.e;
    }

    @Override // defpackage.qrh
    public final String f() {
        return "custom";
    }
}
