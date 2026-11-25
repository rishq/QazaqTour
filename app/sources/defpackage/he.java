package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.flyover.FlyoverAnimationView;
import com.mapbox.maps.Style;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class he implements Style.OnStyleLoaded {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ he(njp njpVar, uex uexVar) {
        this.b = (byte) 2;
        this.d = njpVar;
        this.c = uexVar;
    }

    @Override // com.mapbox.maps.Style.OnStyleLoaded
    public final void onStyleLoaded(Style style) {
        byte b = this.b;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                uex uexVar = (uex) obj;
                uex uexVar2 = (uex) obj2;
                style.removeStyleImage(uexVar.a);
                style.removeStyleImage(uexVar2.a);
                style.addImage(uexVar.a, uexVar.b);
                style.addImage(uexVar2.a, uexVar2.b);
                break;
            case 1:
                FlyoverAnimationView flyoverAnimationView = (FlyoverAnimationView) obj2;
                int i = FlyoverAnimationView.l;
                style.getClass();
                int size = ((hjd) obj).b.size();
                ArrayList arrayList = new ArrayList(size);
                int i2 = 0;
                while (true) {
                    vbi vbiVar = vbi.b;
                    s9i s9iVar = s9i.c;
                    if (i2 >= size) {
                        n05 n05Var = new n05(R.color.color_map_activity);
                        Context context = flyoverAnimationView.getContext();
                        context.getClass();
                        int iA = n05Var.a(context);
                        n05 n05Var2 = new n05(R.color.color_map_activity_outline);
                        Context context2 = flyoverAnimationView.getContext();
                        context2.getClass();
                        int iA2 = n05Var2.a(context2);
                        xbi xbiVar = new xbi(c8j.P("animation_route_layer_id", leo.Outline), "animation_route_geo_json_source_id");
                        xbiVar.i(iA2);
                        xbiVar.m(10.0d);
                        xbiVar.h(s9iVar);
                        xbiVar.k(vbiVar);
                        Unit unit = Unit.a;
                        xbiVar.c(style, null);
                        xbi xbiVar2 = new xbi(c8j.P("animation_route_layer_id", leo.MainLine), "animation_route_geo_json_source_id");
                        xbiVar2.i(iA);
                        xbiVar2.m(5.0d);
                        xbiVar2.h(s9iVar);
                        xbiVar2.k(vbiVar);
                        xbiVar2.c(style, null);
                        Context context3 = flyoverAnimationView.getContext();
                        context3.getClass();
                        Bitmap bitmapW = k4q.w(2131232459, context3);
                        if (bitmapW != null) {
                            style.addImage("mapbox-location-icon", bitmapW);
                        }
                        Context context4 = flyoverAnimationView.getContext();
                        context4.getClass();
                        Bitmap bitmapW2 = k4q.w(R.drawable.mapbox_mylocation_bg_shape, context4);
                        if (bitmapW2 != null) {
                            style.addImage("mapbox-location-stroke-icon", bitmapW2);
                        }
                        o9j o9jVar = new o9j("blue_dot_location_layer_id");
                        o9jVar.i("mapbox-location-icon");
                        o9jVar.g(new skr("bearing-image", "mapbox-location-stroke-icon"));
                        o9jVar.c(style, null);
                        sjd sjdVar = flyoverAnimationView.f;
                        if (sjdVar != null) {
                            FlyoverAnimationView.k(style, j740.a0(sjdVar.a), true);
                        }
                    } else {
                        n05 n05Var3 = new n05(R.color.color_map_route);
                        Context context5 = flyoverAnimationView.getContext();
                        context5.getClass();
                        int iA3 = n05Var3.a(context5);
                        n05 n05Var4 = new n05(R.color.color_map_route_outline);
                        Context context6 = flyoverAnimationView.getContext();
                        context6.getClass();
                        int iA4 = n05Var4.a(context6);
                        int i3 = FlyoverAnimationView.l;
                        String strF = fbu.f(i2, "full_route_layer_id_");
                        String strF2 = fbu.f(i2, "full_route_geo_json_source_id_");
                        xbi xbiVar3 = new xbi(c8j.P(strF, leo.Outline), strF2);
                        xbiVar3.i(iA4);
                        xbiVar3.m(10.0d);
                        xbiVar3.h(s9iVar);
                        xbiVar3.k(vbiVar);
                        Unit unit2 = Unit.a;
                        xbiVar3.c(style, null);
                        xbi xbiVar4 = new xbi(c8j.P(strF, leo.MainLine), strF2);
                        xbiVar4.i(iA3);
                        xbiVar4.m(5.0d);
                        xbiVar4.h(s9iVar);
                        xbiVar4.k(vbiVar);
                        xbiVar4.c(style, null);
                        arrayList.add(Unit.a);
                        i2++;
                    }
                    break;
                }
                break;
            default:
                style.addImage(((njp) obj2).a(), ((uex) obj).b);
                break;
        }
    }

    public /* synthetic */ he(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
