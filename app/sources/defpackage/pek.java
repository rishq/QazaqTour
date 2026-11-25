package defpackage;

import com.mapbox.maps.MapView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pek extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ rek i;
    public final /* synthetic */ MapView j;
    public final /* synthetic */ int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pek(rek rekVar, MapView mapView, int i, byte b) {
        super(2);
        this.h = b;
        this.i = rekVar;
        this.j = mapView;
        this.k = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        int i = this.k;
        MapView mapView = this.j;
        rek rekVar = this.i;
        rk5 rk5Var = (rk5) obj;
        ((Number) obj2).intValue();
        switch (b) {
            case 0:
                rekVar.a(mapView, rk5Var, i | 1);
                break;
            case 1:
                rekVar.b(mapView, rk5Var, i | 1);
                break;
            case 2:
                rekVar.c(mapView, rk5Var, i | 1);
                break;
            default:
                rekVar.d(mapView, rk5Var, i | 1);
                break;
        }
        return Unit.a;
    }
}
