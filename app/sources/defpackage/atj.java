package defpackage;

import com.alltrails.alltrails.R;
import com.mapbox.maps.CameraBoundsOptions;
import com.mapbox.maps.ImageHolder;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.plugin.LocationPuck2D;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class atj extends lwx implements y3e {
    public /* synthetic */ MapView h;
    public final /* synthetic */ oqe i;
    public final /* synthetic */ h5k j;
    public final /* synthetic */ paj k;
    public final /* synthetic */ mek l;
    public final /* synthetic */ Function0 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public atj(oqe oqeVar, h5k h5kVar, paj pajVar, mek mekVar, Function0 function0, Continuation continuation) {
        super(3, continuation);
        this.i = oqeVar;
        this.j = h5kVar;
        this.k = pajVar;
        this.l = mekVar;
        this.m = function0;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        mek mekVar = this.l;
        Function0 function0 = this.m;
        atj atjVar = new atj(this.i, this.j, this.k, mekVar, function0, (Continuation) obj3);
        atjVar.h = (MapView) obj2;
        return atjVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Unit unit;
        MapView mapView = this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        MapboxMap mapboxMapDeprecated = mapView.getMapboxMapDeprecated();
        mapboxMapDeprecated.getClass();
        CameraBoundsOptions cameraBoundsOptionsBuild = new CameraBoundsOptions.Builder().minZoom(Double.valueOf(0.0d)).maxZoom(Double.valueOf(18.0d)).build();
        cameraBoundsOptionsBuild.getClass();
        mapboxMapDeprecated.setBounds(cameraBoundsOptionsBuild);
        MapboxMap mapboxMapDeprecated2 = mapView.getMapboxMapDeprecated();
        oqe oqeVar = this.i;
        oqeVar.getClass();
        mapboxMapDeprecated2.getClass();
        oqeVar.a = mapboxMapDeprecated2;
        d9k plugin = mapView.getPlugin("MAPBOX_LOCATION_COMPONENT_PLUGIN_ID");
        plugin.getClass();
        b9j b9jVar = (b9j) plugin;
        paj pajVar = this.k;
        if (pajVar != null) {
            paj pajVar2 = b9jVar.e;
            if (pajVar2 != null) {
                pajVar2.a(b9jVar);
            }
            b9jVar.e = pajVar;
            if (b9jVar.f) {
                pajVar.b(b9jVar);
            }
        }
        b9jVar.l(this.l.d.b);
        if (!b9jVar.j().k) {
            d9j d9jVarA = b9jVar.j().a();
            d9jVarA.k = true;
            b9jVar.m = d9jVarA.a();
            b9jVar.h();
        }
        LocationPuck2D locationPuck2D = new LocationPuck2D(null, ImageHolder.INSTANCE.from(R.drawable.ic_puck_and_cone), null, 29);
        if (!Intrinsics.f(b9jVar.j().n, locationPuck2D)) {
            d9j d9jVarA2 = b9jVar.j().a();
            d9jVarA2.a = locationPuck2D;
            b9jVar.m = d9jVarA2.a();
            b9jVar.h();
        }
        h5k h5kVar = this.j;
        if (h5kVar != null) {
            cik cikVar = h5kVar instanceof cik ? (cik) h5kVar : null;
            if (cikVar != null) {
                cikVar.b = mapboxMapDeprecated;
                unit = Unit.a;
            } else {
                unit = null;
            }
            if (unit != null) {
                mapboxMapDeprecated.getStyle(new cc5(this.m, (byte) 3));
                return Unit.a;
            }
        }
        k530.f("Map listener must be an instance of MapboxMapListener");
        return null;
    }
}
