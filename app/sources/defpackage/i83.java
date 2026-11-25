package defpackage;

import com.mapbox.maps.MapboxMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class i83 extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ k83 i;
    public final /* synthetic */ MapboxMap j;
    public final /* synthetic */ int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i83(k83 k83Var, MapboxMap mapboxMap, int i, byte b) {
        super(2);
        this.h = b;
        this.i = k83Var;
        this.j = mapboxMap;
        this.k = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        int i = this.k;
        MapboxMap mapboxMap = this.j;
        k83 k83Var = this.i;
        rk5 rk5Var = (rk5) obj;
        ((Number) obj2).intValue();
        switch (b) {
            case 0:
                k83Var.a(mapboxMap, rk5Var, i | 1);
                break;
            default:
                k83Var.b(mapboxMap, rk5Var, i | 1);
                break;
        }
        return Unit.a;
    }
}
