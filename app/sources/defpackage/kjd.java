package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.HandlerThread;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.flyover.FlyoverAnimationView;
import com.mapbox.geojson.Point;
import com.mapbox.maps.GeoJSONSourceData;
import com.mapbox.maps.MapboxStyleManager;
import com.mapbox.maps.Style;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kjd implements Style.OnStyleLoaded {
    public final /* synthetic */ byte b;
    public final /* synthetic */ FlyoverAnimationView c;

    public /* synthetic */ kjd(FlyoverAnimationView flyoverAnimationView, byte b) {
        this.b = b;
        this.c = flyoverAnimationView;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00bf  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mapbox.maps.Style.OnStyleLoaded
    public final void onStyleLoaded(final Style style) {
        Bitmap bitmap;
        byte b = this.b;
        FlyoverAnimationView flyoverAnimationView = this.c;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                int i = FlyoverAnimationView.l;
                style.getClass();
                sjd sjdVar = flyoverAnimationView.f;
                if (sjdVar != null) {
                    FlyoverAnimationView.k(style, j740.a0(sjdVar.a), true);
                }
                for (leo leoVar : leo.values()) {
                    int i2 = FlyoverAnimationView.l;
                    qrh qrhVarI = vbh.I(style, "animation_route_layer_id_" + leoVar);
                    xbi xbiVar = qrhVarI instanceof xbi ? (xbi) qrhVarI : null;
                    if (xbiVar != null) {
                        xbiVar.l(0.0d);
                    }
                    Unit unit = Unit.a;
                }
                rsw rswVarG = jq6.G(style, "animation_route_geo_json_source_id");
                wje wjeVar = rswVarG instanceof wje ? (wje) rswVarG : null;
                if (wjeVar != null) {
                    HandlerThread handlerThread = wje.j;
                    GeoJSONSourceData geoJSONSourceDataValueOf = GeoJSONSourceData.valueOf("");
                    geoJSONSourceDataValueOf.getClass();
                    v2y v2yVar = wjeVar.h;
                    MapboxStyleManager mapboxStyleManager = wjeVar.d;
                    if (mapboxStyleManager != null) {
                        ((Handler) v2yVar.getValue()).removeCallbacksAndMessages(null);
                        ((Handler) v2yVar.getValue()).post(new fr8(mapboxStyleManager, wjeVar, "", geoJSONSourceDataValueOf, (byte) 2));
                    }
                    wjeVar.f = r21;
                    wjeVar.g = "";
                    wjeVar.e = null;
                }
                leo[] leoVarArrValues = leo.values();
                int length = leoVarArrValues.length;
                while (b2 < length) {
                    String str = "animation_route_layer_id_" + leoVarArrValues[b2];
                    int i3 = FlyoverAnimationView.l;
                    qrh qrhVarI2 = vbh.I(style, str);
                    xbi xbiVar2 = qrhVarI2 instanceof xbi ? (xbi) qrhVarI2 : null;
                    if (xbiVar2 != null) {
                        xbiVar2.l(1.0d);
                    }
                    Unit unit2 = Unit.a;
                    b2++;
                }
                break;
            case 1:
                int i4 = FlyoverAnimationView.l;
                style.getClass();
                FlyoverAnimationView flyoverAnimationView2 = this.c;
                l9c l9cVar = new l9c(new ijb(0, flyoverAnimationView2, FlyoverAnimationView.class, "onActivityLineFadeoutComplete", "onActivityLineFadeoutComplete()V", 0, (byte) 26), new Function1() { // from class: ljd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        byte b4 = b2;
                        Style style2 = style;
                        double dDoubleValue = ((Double) obj).doubleValue();
                        int i5 = FlyoverAnimationView.l;
                        switch (b4) {
                            case 0:
                                double d = 1.0d - dDoubleValue;
                                qrh qrhVarI3 = vbh.I(style2, "blue_dot_location_layer_id");
                                o9j o9jVar = qrhVarI3 instanceof o9j ? (o9j) qrhVarI3 : null;
                                if (o9jVar != null) {
                                    o9jVar.h(d);
                                }
                                for (leo leoVar2 : leo.values()) {
                                    int i6 = FlyoverAnimationView.l;
                                    qrh qrhVarI4 = vbh.I(style2, "animation_route_layer_id_" + leoVar2);
                                    xbi xbiVar3 = qrhVarI4 instanceof xbi ? (xbi) qrhVarI4 : null;
                                    if (xbiVar3 != null) {
                                        xbiVar3.l(d);
                                    }
                                    Unit unit3 = Unit.a;
                                }
                                break;
                            default:
                                qrh qrhVarI5 = vbh.I(style2, "start_stop_dot_location_layer_id");
                                o9j o9jVar2 = qrhVarI5 instanceof o9j ? (o9j) qrhVarI5 : null;
                                if (o9jVar2 != null) {
                                    o9jVar2.h(dDoubleValue);
                                }
                                break;
                        }
                        return Unit.a;
                    }
                });
                flyoverAnimationView2.i.add(l9cVar);
                l9cVar.b();
                break;
            default:
                int i5 = FlyoverAnimationView.l;
                style.getClass();
                rsw rswVarG2 = jq6.G(style, "animation_route_geo_json_source_id");
                wje wjeVar2 = rswVarG2 instanceof wje ? (wje) rswVarG2 : null;
                if (wjeVar2 != null) {
                    HandlerThread handlerThread2 = wje.j;
                    GeoJSONSourceData geoJSONSourceDataValueOf2 = GeoJSONSourceData.valueOf("");
                    geoJSONSourceDataValueOf2.getClass();
                    v2y v2yVar2 = wjeVar2.h;
                    MapboxStyleManager mapboxStyleManager2 = wjeVar2.d;
                    if (mapboxStyleManager2 != null) {
                        ((Handler) v2yVar2.getValue()).removeCallbacksAndMessages(null);
                        ((Handler) v2yVar2.getValue()).post(new fr8(mapboxStyleManager2, wjeVar2, "", geoJSONSourceDataValueOf2, (byte) 2));
                    }
                    wjeVar2.f = r16;
                    wjeVar2.g = "";
                    wjeVar2.e = null;
                }
                if (!style.styleLayerExists("start_stop_dot_location_layer_id")) {
                    Point point = (Point) CollectionsKt.d0(flyoverAnimationView.d);
                    Context context = flyoverAnimationView.getContext();
                    context.getClass();
                    Drawable drawableQ = cn1.Q(context, R.drawable.icon_map_track_start_end);
                    if (drawableQ == null) {
                        bitmap = null;
                    } else if (drawableQ instanceof BitmapDrawable) {
                        bitmap = ((BitmapDrawable) drawableQ).getBitmap();
                    } else {
                        Drawable.ConstantState constantState = drawableQ.getConstantState();
                        if (constantState != null) {
                            Drawable drawableMutate = constantState.newDrawable().mutate();
                            drawableMutate.getClass();
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawableMutate.getIntrinsicWidth(), drawableMutate.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                            bitmapCreateBitmap.getClass();
                            Canvas canvas = new Canvas(bitmapCreateBitmap);
                            drawableMutate.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                            drawableMutate.draw(canvas);
                            bitmap = bitmapCreateBitmap;
                        } else {
                            bitmap = null;
                        }
                    }
                    if (bitmap != null) {
                        style.addImage("start_stop_location_dot_icon", bitmap);
                    }
                    o9j o9jVar = new o9j("start_stop_dot_location_layer_id");
                    List listJ = iz4.j(Double.valueOf(point.latitude()), Double.valueOf(point.longitude()), Double.valueOf(0.0d));
                    listJ.getClass();
                    o9jVar.g(new skr("location", listJ));
                    o9jVar.i("start_stop_location_dot_icon");
                    o9jVar.h(0.0d);
                    Unit unit3 = Unit.a;
                    o9jVar.c(style, null);
                }
                l9c l9cVar2 = new l9c(new bwc((byte) 6), new Function1() { // from class: ljd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        byte b4 = b3;
                        Style style2 = style;
                        double dDoubleValue = ((Double) obj).doubleValue();
                        int i6 = FlyoverAnimationView.l;
                        switch (b4) {
                            case 0:
                                double d = 1.0d - dDoubleValue;
                                qrh qrhVarI3 = vbh.I(style2, "blue_dot_location_layer_id");
                                o9j o9jVar2 = qrhVarI3 instanceof o9j ? (o9j) qrhVarI3 : null;
                                if (o9jVar2 != null) {
                                    o9jVar2.h(d);
                                }
                                for (leo leoVar2 : leo.values()) {
                                    int i7 = FlyoverAnimationView.l;
                                    qrh qrhVarI4 = vbh.I(style2, "animation_route_layer_id_" + leoVar2);
                                    xbi xbiVar3 = qrhVarI4 instanceof xbi ? (xbi) qrhVarI4 : null;
                                    if (xbiVar3 != null) {
                                        xbiVar3.l(d);
                                    }
                                    Unit unit4 = Unit.a;
                                }
                                break;
                            default:
                                qrh qrhVarI5 = vbh.I(style2, "start_stop_dot_location_layer_id");
                                o9j o9jVar3 = qrhVarI5 instanceof o9j ? (o9j) qrhVarI5 : null;
                                if (o9jVar3 != null) {
                                    o9jVar3.h(dDoubleValue);
                                }
                                break;
                        }
                        return Unit.a;
                    }
                });
                flyoverAnimationView.i.add(l9cVar2);
                l9cVar2.b();
                for (leo leoVar2 : leo.values()) {
                    qrh qrhVarI3 = vbh.I(style, "animation_route_layer_id_" + leoVar2);
                    xbi xbiVar3 = qrhVarI3 instanceof xbi ? (xbi) qrhVarI3 : null;
                    if (xbiVar3 != null) {
                        xbiVar3.l(1.0d);
                    }
                    Unit unit4 = Unit.a;
                }
                sjd sjdVar2 = flyoverAnimationView.f;
                if (sjdVar2 != null) {
                    FlyoverAnimationView.k(style, j740.a0(sjdVar2.a), true);
                }
                break;
        }
    }
}
