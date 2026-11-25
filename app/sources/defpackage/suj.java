package defpackage;

import com.qazaqtour.qazaqtour.ui.map.util.MapDisplayFragment;
import com.mapbox.maps.MapboxMap;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class suj implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ MapDisplayFragment c;

    public /* synthetic */ suj(MapDisplayFragment mapDisplayFragment, byte b) {
        this.b = b;
        this.c = mapDisplayFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        MapDisplayFragment mapDisplayFragment = this.c;
        switch (b) {
            case 0:
                return MapDisplayFragment.observeCameraChanges$lambda$1(mapDisplayFragment, (Pair) obj);
            default:
                return MapDisplayFragment.mapboxMap_delegate$lambda$0(mapDisplayFragment, (MapboxMap) obj);
        }
    }
}
