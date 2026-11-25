package com.qazaqtour.qazaqtour.ui.flyover;

import android.animation.TimeAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.flyover.FlyoverAnimationView;
import com.mapbox.common.Cancelable;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.GeoJSONSourceData;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.MapboxStyleManager;
import com.mapbox.maps.Style;
import defpackage.afr;
import defpackage.bfr;
import defpackage.cc5;
import defpackage.cuu;
import defpackage.d9k;
import defpackage.duu;
import defpackage.ei;
import defpackage.euu;
import defpackage.fjf;
import defpackage.fti;
import defpackage.gjd;
import defpackage.h7z;
import defpackage.he;
import defpackage.hjd;
import defpackage.ijd;
import defpackage.isg;
import defpackage.ixr;
import defpackage.iz4;
import defpackage.j010;
import defpackage.j740;
import defpackage.jjd;
import defpackage.jz4;
import defpackage.k010;
import defpackage.k530;
import defpackage.kjd;
import defpackage.l010;
import defpackage.lcw;
import defpackage.n3l;
import defpackage.njd;
import defpackage.o010;
import defpackage.o9j;
import defpackage.phm;
import defpackage.pjd;
import defpackage.qjd;
import defpackage.qrh;
import defpackage.rfx;
import defpackage.rjd;
import defpackage.s7j;
import defpackage.sjd;
import defpackage.skr;
import defpackage.soj;
import defpackage.vbh;
import defpackage.wje;
import defpackage.y31;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class FlyoverAnimationView extends FrameLayout {
    public static final /* synthetic */ int l = 0;
    public ei b;
    public bfr c;
    public final ArrayList d;
    public boolean e;
    public sjd f;
    public sjd g;
    public CameraOptions h;
    public final ArrayList i;
    public hjd j;
    public pjd k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlyoverAnimationView(Context context) {
        super(context);
        context.getClass();
        this.d = new ArrayList();
        this.i = new ArrayList();
        g();
    }

    public static final void c(FlyoverAnimationView flyoverAnimationView, hjd hjdVar, jjd jjdVar, Style style) {
        lcw lcwVar;
        Double d;
        style.getClass();
        qrh qrhVarI = vbh.I(style, "blue_dot_location_layer_id");
        o9j o9jVar = qrhVarI instanceof o9j ? (o9j) qrhVarI : null;
        if (o9jVar != null) {
            o9jVar.h(1.0d);
        }
        double dDoubleValue = 0.0d;
        if (style.styleLayerExists("start_stop_dot_location_layer_id")) {
            qrh qrhVarI2 = vbh.I(style, "start_stop_dot_location_layer_id");
            o9j o9jVar2 = qrhVarI2 instanceof o9j ? (o9j) qrhVarI2 : null;
            if (o9jVar2 != null) {
                o9jVar2.h(0.0d);
            }
        }
        if (!flyoverAnimationView.e) {
            flyoverAnimationView.setInitialFrame(hjdVar);
        }
        sjd sjdVar = flyoverAnimationView.f;
        if (sjdVar != null && (d = sjdVar.b) != null) {
            dDoubleValue = d.doubleValue();
        }
        MapboxMap mapBoxMap = flyoverAnimationView.getMapBoxMap();
        CameraOptions.Builder builder = new CameraOptions.Builder();
        sjd sjdVar2 = flyoverAnimationView.f;
        builder.center((sjdVar2 == null || (lcwVar = sjdVar2.a) == null) ? null : j740.a0(lcwVar));
        if (!flyoverAnimationView.e) {
            builder.zoom(Double.valueOf(hjdVar.c));
        }
        builder.bearing(Double.valueOf(dDoubleValue));
        sjd sjdVar3 = flyoverAnimationView.f;
        builder.pitch(sjdVar3 != null ? sjdVar3.d : null);
        CameraOptions cameraOptionsBuild = builder.build();
        cameraOptionsBuild.getClass();
        Unit unit = Unit.a;
        isg.B(mapBoxMap, cameraOptionsBuild, new soj(null, 1200L, 1200L, null), new rjd(jjdVar, (byte) 1));
    }

    public static final Unit d(FlyoverAnimationView flyoverAnimationView) {
        hjd hjdVar = flyoverAnimationView.j;
        byte b = 0;
        byte b2 = 1;
        if (hjdVar == null || !hjdVar.h) {
            bfr bfrVar = flyoverAnimationView.c;
            if (bfrVar != null) {
                bfrVar.a();
            }
            flyoverAnimationView.getMapBoxMap().getStyle(new kjd(flyoverAnimationView, b2));
            CameraOptions cameraOptions = flyoverAnimationView.h;
            if (cameraOptions != null) {
                MapboxMap mapBoxMap = flyoverAnimationView.getMapBoxMap();
                Unit unit = Unit.a;
                isg.B(mapBoxMap, cameraOptions, new soj(null, 1200L, null, null), null);
            }
            flyoverAnimationView.e = false;
            pjd pjdVar = flyoverAnimationView.k;
            if (pjdVar != null) {
                pjdVar.w6();
            }
            hjd hjdVar2 = flyoverAnimationView.j;
            if (hjdVar2 != null) {
                hjdVar2.c();
            }
        } else {
            bfr bfrVar2 = flyoverAnimationView.c;
            if (bfrVar2 != null) {
                bfrVar2.a();
            }
            flyoverAnimationView.getMapBoxMap().getStyle(new kjd(flyoverAnimationView, b));
            hjd hjdVar3 = flyoverAnimationView.j;
            if (hjdVar3 != null) {
                hjdVar3.c();
            }
            flyoverAnimationView.i(0L);
        }
        return Unit.a;
    }

    public static final Unit e(hjd hjdVar, FlyoverAnimationView flyoverAnimationView, Style style, wje wjeVar, afr afrVar) {
        LineString lineStringQ;
        double d = afrVar.a;
        hjdVar.getClass();
        List<Point> listCoordinates = hjdVar.a.coordinates();
        listCoordinates.getClass();
        List<Point> list = listCoordinates;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        for (Point point : list) {
            point.getClass();
            arrayList.add(new l010(point.latitude(), point.longitude()));
        }
        gjd gjdVar = (gjd) hjdVar.n.getValue();
        double dB = (gjdVar.b * d) + gjdVar.a;
        n3l n3lVar = new n3l(dB);
        o010 o010Var = o010.METERS;
        o010Var.getClass();
        LineString lineStringB = k010.b(arrayList);
        int i = j010.a[o010Var.ordinal()];
        n3l n3lVar2 = null;
        if (i == 1) {
            dB = n3lVar.b();
        } else if (i != 2) {
            k530.a();
            return null;
        }
        Point pointI = fti.I(lineStringB, dB, o010Var.resolve());
        pointI.getClass();
        Point pointFromLngLat = Point.fromLngLat(pointI.longitude(), pointI.latitude());
        pointFromLngLat.getClass();
        flyoverAnimationView.d.add(pointFromLngLat);
        k(style, pointFromLngLat, false);
        List listM0 = CollectionsKt.M0(flyoverAnimationView.d);
        if (!listM0.isEmpty() && wjeVar != null && (lineStringQ = s7j.Q(listM0)) != null) {
            HandlerThread handlerThread = wje.j;
            wjeVar.g(lineStringQ, "");
        }
        MapboxMap mapBoxMap = flyoverAnimationView.getMapBoxMap();
        sjd sjdVarB = flyoverAnimationView.f;
        if (d != 0.0d || sjdVarB == null) {
            sjdVarB = hjdVar.b(d);
        }
        Point pointA0 = j740.a0(sjdVarB.a);
        CameraOptions.Builder builder = new CameraOptions.Builder();
        builder.center(pointA0);
        if (!flyoverAnimationView.e) {
            builder.zoom(Double.valueOf(hjdVar.c));
            builder.pitch(sjdVarB.d);
        }
        builder.bearing(sjdVarB.b);
        CameraOptions cameraOptionsBuild = builder.build();
        cameraOptionsBuild.getClass();
        mapBoxMap.setCamera(cameraOptionsBuild);
        flyoverAnimationView.g = sjdVarB;
        List list2 = hjdVar.f;
        if (!list2.isEmpty()) {
            gjd gjdVar2 = (gjd) hjdVar.m.getValue();
            n3lVar2 = (n3l) CollectionsKt.W(ixr.d((int) ((gjdVar2.b * d) + gjdVar2.a), 0, list2.size() - 1), list2);
        }
        if (n3lVar2 != null) {
            double d2 = n3lVar2.a;
            gjd gjdVar3 = (gjd) hjdVar.l.getValue();
            double d3 = (gjdVar3.b * d) + gjdVar3.a;
            pjd pjdVar = flyoverAnimationView.k;
            if (pjdVar != null) {
                pjdVar.l1(d3, d2);
            }
        }
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MapboxMap getMapBoxMap() {
        ei eiVar = this.b;
        if (eiVar != null) {
            return ((MapView) eiVar.c).getMapboxMapDeprecated();
        }
        Intrinsics.l("binding");
        throw null;
    }

    public static final Unit j(FlyoverAnimationView flyoverAnimationView, hjd hjdVar, MapboxMap mapboxMap) {
        mapboxMap.getStyle(new cc5(hjdVar, (byte) 2));
        flyoverAnimationView.getMapBoxMap().getStyle(new he(hjdVar, flyoverAnimationView, (byte) 1));
        pjd pjdVar = flyoverAnimationView.k;
        if (pjdVar != null) {
            pjdVar.i3();
        }
        return Unit.a;
    }

    public static o9j k(Style style, Point point, boolean z) {
        qrh qrhVarI = vbh.I(style, "blue_dot_location_layer_id");
        o9j o9jVar = qrhVarI instanceof o9j ? (o9j) qrhVarI : null;
        if (o9jVar == null) {
            return null;
        }
        if (z) {
            phm phmVar = new phm(false);
            phmVar.A(0L);
            phmVar.z(0L);
            Unit unit = Unit.a;
            o9jVar.g(new skr("location-transition", new rfx(phmVar)));
        }
        List listJ = iz4.j(Double.valueOf(point.latitude()), Double.valueOf(point.longitude()), Double.valueOf(0.0d));
        listJ.getClass();
        o9jVar.g(new skr("location", listJ));
        return o9jVar;
    }

    private final void setInitialFrame(hjd hjdVar) {
        CameraOptions cameraOptionsCameraForGeometry = this.h;
        if (cameraOptionsCameraForGeometry == null) {
            MapboxMap mapBoxMap = getMapBoxMap();
            LineString lineString = hjdVar.a;
            EdgeInsets edgeInsets = new EdgeInsets(120.0d, 72.0d, 120.0d, 72.0d);
            Double dValueOf = Double.valueOf(0.0d);
            cameraOptionsCameraForGeometry = mapBoxMap.cameraForGeometry(lineString, edgeInsets, dValueOf, dValueOf);
            this.h = cameraOptionsCameraForGeometry;
        }
        if (cameraOptionsCameraForGeometry != null) {
            getMapBoxMap().setCamera(cameraOptionsCameraForGeometry);
        }
    }

    public final void b() {
        hjd hjdVar = this.j;
        if (hjdVar != null) {
            getMapBoxMap().getStyle(new njd(this, hjdVar, new jjd(this, (byte) 1), (byte) 0));
        }
    }

    public final void f() {
        ArrayList arrayList = this.i;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((fjf) it.next()).a();
        }
        arrayList.clear();
    }

    public final void g() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.flyover_view, (ViewGroup) this, false);
        addView(viewInflate);
        MapView mapView = (MapView) h7z.a(viewInflate, R.id.flyoverMapView);
        if (mapView == null) {
            k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(R.id.flyoverMapView)));
            return;
        }
        this.b = new ei((FrameLayout) viewInflate, mapView, (byte) 2);
        MapboxMap mapBoxMap = getMapBoxMap();
        qjd qjdVar = new qjd(this);
        mapBoxMap.getClass();
        mapBoxMap.gesturesPlugin(new y31(qjdVar, (byte) 9));
    }

    public final void h() {
        getMapBoxMap().getStyle(new kjd(this, (byte) 2));
    }

    public final void i(final long j) {
        TimeAnimator timeAnimator;
        bfr bfrVar = this.c;
        if (bfrVar == null || (timeAnimator = bfrVar.g) == null || bfrVar.i <= 0.0d) {
            hjd hjdVar = this.j;
            if (hjdVar != null) {
                hjdVar.c();
            }
            final hjd hjdVar2 = this.j;
            if (hjdVar2 != null) {
                getMapBoxMap().getStyle(new Style.OnStyleLoaded() { // from class: mjd
                    @Override // com.mapbox.maps.Style.OnStyleLoaded
                    public final void onStyleLoaded(Style style) {
                        int i = FlyoverAnimationView.l;
                        style.getClass();
                        FlyoverAnimationView flyoverAnimationView = this.b;
                        flyoverAnimationView.getClass();
                        qrh qrhVarI = vbh.I(style, "blue_dot_location_layer_id");
                        o9j o9jVar = qrhVarI instanceof o9j ? (o9j) qrhVarI : null;
                        if (o9jVar != null) {
                            o9jVar.h(1.0d);
                        }
                        if (style.styleLayerExists("start_stop_dot_location_layer_id")) {
                            qrh qrhVarI2 = vbh.I(style, "start_stop_dot_location_layer_id");
                            o9j o9jVar2 = qrhVarI2 instanceof o9j ? (o9j) qrhVarI2 : null;
                            if (o9jVar2 != null) {
                                o9jVar2.h(0.0d);
                            }
                        }
                        rsw rswVarG = jq6.G(style, "animation_route_geo_json_source_id");
                        wje wjeVar = rswVarG instanceof wje ? (wje) rswVarG : null;
                        flyoverAnimationView.d.clear();
                        rsw rswVarG2 = jq6.G(style, "animation_route_geo_json_source_id");
                        wje wjeVar2 = rswVarG2 instanceof wje ? (wje) rswVarG2 : null;
                        if (wjeVar2 != null) {
                            HandlerThread handlerThread = wje.j;
                            GeoJSONSourceData geoJSONSourceDataValueOf = GeoJSONSourceData.valueOf("");
                            geoJSONSourceDataValueOf.getClass();
                            v2y v2yVar = wjeVar2.h;
                            MapboxStyleManager mapboxStyleManager = wjeVar2.d;
                            if (mapboxStyleManager != null) {
                                ((Handler) v2yVar.getValue()).removeCallbacksAndMessages(null);
                                ((Handler) v2yVar.getValue()).post(new fr8(mapboxStyleManager, wjeVar2, "", geoJSONSourceDataValueOf, (byte) 2));
                            }
                            wjeVar2.f = "";
                            wjeVar2.g = "";
                            wjeVar2.e = null;
                        }
                        wje wjeVar3 = wjeVar;
                        hjd hjdVar3 = hjdVar2;
                        bfr bfrVar2 = new bfr((long) hjdVar3.k, new jjd(flyoverAnimationView, (byte) 2), new ojd(hjdVar3, (byte) 0), new kk7((Object) hjdVar3, (Object) flyoverAnimationView, (Object) style, (Object) wjeVar3, (byte) 18), j, new jjd(flyoverAnimationView, (byte) 0));
                        flyoverAnimationView.c = bfrVar2;
                        flyoverAnimationView.i.add(bfrVar2);
                        bfrVar2.b();
                    }
                });
                return;
            }
            return;
        }
        if (!this.e) {
            if (bfrVar == null || timeAnimator == null) {
                return;
            }
            timeAnimator.resume();
            return;
        }
        sjd sjdVar = this.g;
        if (sjdVar == null) {
            return;
        }
        CameraOptions.Builder builder = new CameraOptions.Builder();
        builder.center(j740.a0(sjdVar.a));
        builder.bearing(sjdVar.b);
        builder.pitch(sjdVar.d);
        CameraOptions cameraOptionsBuild = builder.build();
        cameraOptionsBuild.getClass();
        soj sojVar = new soj(null, 800L, null, null);
        ei eiVar = this.b;
        if (eiVar != null) {
            isg.B(((MapView) eiVar.c).getMapboxMapDeprecated(), cameraOptionsBuild, sojVar, new rjd(this, (byte) 0));
        } else {
            Intrinsics.l("binding");
            throw null;
        }
    }

    public final void setCallbacks(pjd pjdVar) {
        pjdVar.getClass();
        this.k = pjdVar;
    }

    public final void setUiModel(hjd hjdVar) {
        lcw lcwVar;
        if (Intrinsics.f(this.j, hjdVar)) {
            return;
        }
        this.j = hjdVar;
        if (hjdVar != null) {
            ei eiVar = this.b;
            if (eiVar == null) {
                Intrinsics.l("binding");
                throw null;
            }
            d9k plugin = ((MapView) eiVar.c).getPlugin("MAPBOX_SCALEBAR_PLUGIN_ID");
            plugin.getClass();
            duu duuVar = (duu) plugin;
            byte b = 0;
            if (duuVar.f.b) {
                Cancelable cancelable = duuVar.h;
                if (cancelable != null) {
                    cancelable.cancel();
                }
                euu euuVarA = duuVar.f.a();
                euuVarA.a = false;
                duuVar.f = euuVarA.a();
                cuu cuuVar = duuVar.c;
                if (cuuVar == null) {
                    Intrinsics.l("scaleBar");
                    throw null;
                }
                cuuVar.setEnable(false);
            }
            MapboxMap mapBoxMap = getMapBoxMap();
            ijd ijdVar = new ijd(this, hjdVar, mapBoxMap, b);
            this.f = hjdVar.b(0.0d);
            CameraOptions.Builder builder = new CameraOptions.Builder();
            sjd sjdVar = this.f;
            CameraOptions.Builder builderPitch = builder.pitch(sjdVar != null ? sjdVar.d : null);
            sjd sjdVar2 = this.f;
            CameraOptions.Builder builderCenter = builderPitch.center((sjdVar2 == null || (lcwVar = sjdVar2.a) == null) ? null : j740.a0(lcwVar));
            sjd sjdVar3 = this.f;
            CameraOptions cameraOptionsBuild = builderCenter.bearing(sjdVar3 != null ? sjdVar3.b : null).build();
            cameraOptionsBuild.getClass();
            mapBoxMap.setCamera(cameraOptionsBuild);
            mapBoxMap.loadStyleUri(Style.SATELLITE, new cc5(ijdVar, (byte) 1));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlyoverAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.d = new ArrayList();
        this.i = new ArrayList();
        g();
    }
}
