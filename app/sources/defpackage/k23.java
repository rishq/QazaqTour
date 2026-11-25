package defpackage;

import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapboxStyleManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class k23 extends unh implements Function1 {
    public final /* synthetic */ byte h = 1;
    public final /* synthetic */ l23 i;
    public final /* synthetic */ t5k j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k23(t5k t5kVar, l23 l23Var) {
        super(1);
        this.j = t5kVar;
        this.i = l23Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        t5k t5kVar = this.j;
        l23 l23Var = this.i;
        switch (b) {
            case 0:
                MapboxStyleManager mapboxStyleManager = (MapboxStyleManager) obj;
                mapboxStyleManager.getClass();
                if (t5kVar instanceof ofx) {
                    for (String str : l23Var.c()) {
                        mapboxStyleManager.setStyleLayerProperty(str, "slot", new Value(((ofx) t5kVar).b)).onError(new j23(str, (byte) 0));
                    }
                }
                eg4.S(l23Var, mapboxStyleManager, t5kVar);
                l23Var.e = true;
                break;
            default:
                MapboxStyleManager mapboxStyleManager2 = (MapboxStyleManager) obj;
                mapboxStyleManager2.getClass();
                eg4.S(l23Var, mapboxStyleManager2, t5kVar);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k23(l23 l23Var, t5k t5kVar) {
        super(1);
        this.i = l23Var;
        this.j = t5kVar;
    }
}
