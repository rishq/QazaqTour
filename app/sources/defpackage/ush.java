package defpackage;

import com.mapbox.maps.MapboxMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ush extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ vsh i;
    public final /* synthetic */ MapboxMap j;
    public final /* synthetic */ String k;
    public final /* synthetic */ int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ush(vsh vshVar, MapboxMap mapboxMap, String str, int i, byte b) {
        super(2);
        this.h = b;
        this.i = vshVar;
        this.j = mapboxMap;
        this.k = str;
        this.l = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        int i = this.l;
        String str = this.k;
        MapboxMap mapboxMap = this.j;
        vsh vshVar = this.i;
        rk5 rk5Var = (rk5) obj;
        ((Number) obj2).intValue();
        switch (b) {
            case 0:
                vshVar.f(mapboxMap, str, rk5Var, i | 1);
                break;
            default:
                vshVar.g(mapboxMap, str, rk5Var, i | 1);
                break;
        }
        return Unit.a;
    }
}
