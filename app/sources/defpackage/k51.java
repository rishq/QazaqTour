package defpackage;

import android.util.Log;
import android.view.ViewGroup;
import androidx.fragment.app.f;
import androidx.fragment.app.y;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k51 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k51(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        super(0);
        this.h = b;
        this.i = obj;
        this.j = obj2;
        this.k = obj3;
        this.l = obj4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        Object obj = this.l;
        Object obj2 = this.k;
        Object obj3 = this.j;
        Object obj4 = this.i;
        switch (b) {
            case 0:
                ((fe9) obj4).e((Function0) obj3, (vd9) obj2, (huh) obj);
                return Unit.a;
            case 1:
                ViewGroup viewGroup = (ViewGroup) obj3;
                f fVar = (f) obj4;
                if (y.P(2)) {
                    Log.v("FragmentManager", "Attempting to create TransitionSeekController");
                }
                Object objI = fVar.f.i(viewGroup, obj2);
                fVar.q = objI;
                if (objI == null) {
                    if (y.P(2)) {
                        Log.v("FragmentManager", "TransitionSeekController was not created.");
                    }
                    fVar.r = true;
                } else {
                    ((els) obj).b = new yq8(fVar, obj2, viewGroup);
                    if (y.P(2)) {
                        Log.v("FragmentManager", "Started executing operations from " + fVar.d + " to " + fVar.e);
                    }
                }
                return Unit.a;
            case 2:
                MapView mapView = ((toj) obj4).f;
                MapboxMap mapboxMapDeprecated = mapView.getMapboxMapDeprecated();
                d9k plugin = mapView.getPlugin("MAPBOX_ANNOTATION_PLUGIN_ID");
                plugin.getClass();
                bsq bsqVarJ = q2j.J((qg1) plugin);
                ((uhl) obj2).setValue(bsqVarJ);
                csq csqVar = new csq(mapboxMapDeprecated, bsqVarJ, (to6) obj3);
                ((uhl) obj).setValue(csqVar);
                return csqVar;
            default:
                return new nex((String) obj4, (String) obj3, ((toj) obj2).f.getMapboxMapDeprecated(), (to6) obj);
        }
    }
}
