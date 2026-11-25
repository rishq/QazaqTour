package defpackage;

import com.mapbox.common.Cancelable;
import com.mapbox.maps.MapboxMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class o04 implements Cancelable {
    public final /* synthetic */ byte a;

    public /* synthetic */ o04(lng lngVar) {
        this.a = (byte) 4;
    }

    @Override // com.mapbox.common.Cancelable
    public final void cancel() {
        switch (this.a) {
            case 1:
                MapboxMap.getFeatureState$lambda$31();
                break;
            case 2:
                MapboxMap.setFeatureState$lambda$25();
                break;
            case 3:
                MapboxMap.removeFeatureState$lambda$37();
                break;
        }
    }

    public /* synthetic */ o04(byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }
}
