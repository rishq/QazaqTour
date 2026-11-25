package defpackage;

import com.mapbox.geojson.Point;
import com.mapbox.maps.MapView;
import java.util.UUID;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zrq extends unh implements Function0 {
    public final /* synthetic */ toj h;
    public final /* synthetic */ Point i;
    public final /* synthetic */ hsq j;
    public final /* synthetic */ to6 k;
    public final /* synthetic */ uhl l;
    public final /* synthetic */ uhl m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zrq(toj tojVar, Point point, hsq hsqVar, to6 to6Var, uhl uhlVar, uhl uhlVar2) {
        super(0);
        this.h = tojVar;
        this.i = point;
        this.j = hsqVar;
        this.k = to6Var;
        this.l = uhlVar;
        this.m = uhlVar2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MapView mapView = this.h.f;
        d9k plugin = mapView.getPlugin("MAPBOX_ANNOTATION_PLUGIN_ID");
        plugin.getClass();
        bsq bsqVarJ = q2j.J((qg1) plugin);
        this.l.setValue(bsqVarJ);
        esq esqVar = new esq();
        Point point = this.i;
        point.getClass();
        esqVar.c = point;
        esqVar.a = ((Boolean) ((nqw) ((yrq) ((nqw) this.j.a).getValue()).i).getValue()).booleanValue();
        String string = UUID.randomUUID().toString();
        string.getClass();
        lrq lrqVarA = esqVar.a(string, bsqVarJ);
        bsqVarJ.g.put(lrqVarA.a, lrqVarA);
        bsqVarJ.p();
        dsq dsqVar = new dsq(mapView.getMapboxMapDeprecated(), bsqVarJ, lrqVarA, this.k);
        this.m.setValue(dsqVar);
        return dsqVar;
    }
}
