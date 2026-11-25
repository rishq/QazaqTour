package defpackage;

import android.content.Context;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.MapView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jek extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ MapView i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jek(MapView mapView, byte b) {
        super(1);
        this.h = b;
        this.i = mapView;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        MapView mapView = this.i;
        switch (b) {
            case 0:
                ((gj9) obj).getClass();
                return new ik(mapView, (byte) 17);
            case 1:
                CameraOptions cameraOptions = (CameraOptions) obj;
                cameraOptions.getClass();
                m04 m04VarD = isg.D(mapView);
                Unit unit = Unit.a;
                ((z04) m04VarD).d(cameraOptions, new soj(null, 0L, null, null), null);
                return Unit.a;
            case 2:
                CameraOptions cameraOptions2 = (CameraOptions) obj;
                cameraOptions2.getClass();
                m04 m04VarD2 = isg.D(mapView);
                Unit unit2 = Unit.a;
                ((z04) m04VarD2).d(cameraOptions2, new soj(null, 0L, null, null), null);
                return Unit.a;
            default:
                ((Context) obj).getClass();
                return mapView;
        }
    }
}
