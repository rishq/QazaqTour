package defpackage;

import com.mapbox.maps.MapView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class oek extends unh implements Function1 {
    public final /* synthetic */ byte h = 1;
    public final /* synthetic */ MapView i;
    public final /* synthetic */ rek j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oek(rek rekVar, MapView mapView) {
        super(1);
        this.j = rekVar;
        this.i = mapView;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        MapView mapView = this.i;
        rek rekVar = this.j;
        switch (b) {
            case 0:
                ((gj9) obj).getClass();
                rekVar.getClass();
                return new wx2(mapView, rekVar, (byte) 11);
            default:
                ((gj9) obj).getClass();
                qek qekVar = new qek(rekVar);
                uny.d(mapView).c.add(qekVar);
                return new as(mapView, qekVar, rekVar, (byte) 10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oek(MapView mapView, rek rekVar) {
        super(1);
        this.i = mapView;
        this.j = rekVar;
    }
}
