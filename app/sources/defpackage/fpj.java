package defpackage;

import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fpj extends unh implements Function1 {
    public final /* synthetic */ byte h = 1;
    public final /* synthetic */ yb2 i;
    public final /* synthetic */ MapView j;
    public final /* synthetic */ hpj k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fpj(yb2 yb2Var, hpj hpjVar, MapView mapView) {
        super(1);
        this.i = yb2Var;
        this.k = hpjVar;
        this.j = mapView;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        yb2 yb2Var = this.i;
        switch (b) {
            case 0:
                ((gj9) obj).getClass();
                els elsVar = new els();
                if (yb2Var != null) {
                    hpj hpjVar = this.k;
                    MapView mapView = this.j;
                    hpjVar.d(mapView, yb2Var);
                    elsVar.b = mapView.getMapboxMapDeprecated().subscribeStyleDataLoaded(new dpj(yb2Var, hpjVar, mapView));
                }
                return new epj(elsVar, (byte) 0);
            default:
                ((gj9) obj).getClass();
                els elsVar2 = new els();
                els elsVar3 = new els();
                HashMap map = new HashMap();
                if (yb2Var != null) {
                    MapView mapView2 = this.j;
                    MapboxMap mapboxMapDeprecated = mapView2.getMapboxMapDeprecated();
                    yb2 yb2Var2 = this.i;
                    hpj hpjVar2 = this.k;
                    elsVar2.b = mapboxMapDeprecated.subscribeSourceAdded(new u82((Object) map, (Object) mapboxMapDeprecated, (Object) yb2Var2, (Object) hpjVar2, (Object) mapView2, (byte) 3));
                    elsVar3.b = mapboxMapDeprecated.subscribeSourceRemoved(new dpj(hpjVar2, mapView2, yb2Var2));
                }
                return new as(elsVar2, elsVar3, map, (byte) 8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fpj(yb2 yb2Var, MapView mapView, hpj hpjVar) {
        super(1);
        this.i = yb2Var;
        this.j = mapView;
        this.k = hpjVar;
    }
}
