package defpackage;

import com.mapbox.maps.MapView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cpj extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ hpj i;
    public final /* synthetic */ MapView j;
    public final /* synthetic */ yb2 k;
    public final /* synthetic */ int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cpj(hpj hpjVar, MapView mapView, yb2 yb2Var, int i, byte b) {
        super(2);
        this.h = b;
        this.i = hpjVar;
        this.j = mapView;
        this.k = yb2Var;
        this.l = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        int i = this.l;
        yb2 yb2Var = this.k;
        MapView mapView = this.j;
        hpj hpjVar = this.i;
        rk5 rk5Var = (rk5) obj;
        ((Number) obj2).intValue();
        switch (b) {
            case 0:
                hpjVar.a(mapView, yb2Var, rk5Var, i | 1);
                break;
            default:
                hpjVar.b(mapView, yb2Var, rk5Var, i | 1);
                break;
        }
        return Unit.a;
    }
}
