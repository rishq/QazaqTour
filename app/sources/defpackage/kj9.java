package defpackage;

import com.mapbox.maps.MapView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kj9 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Function2 i;
    public final /* synthetic */ MapView j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kj9(Function2 function2, MapView mapView, byte b) {
        super(1);
        this.h = b;
        this.i = function2;
        this.j = mapView;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        MapView mapView = this.j;
        Function2 function2 = this.i;
        switch (b) {
            case 0:
                gj9 gj9Var = (gj9) obj;
                gj9Var.getClass();
                return (fj9) function2.invoke(gj9Var, mapView);
            case 1:
                gj9 gj9Var2 = (gj9) obj;
                gj9Var2.getClass();
                return (fj9) function2.invoke(gj9Var2, mapView);
            default:
                gj9 gj9Var3 = (gj9) obj;
                gj9Var3.getClass();
                return (fj9) function2.invoke(gj9Var3, mapView);
        }
    }
}
