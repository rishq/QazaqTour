package com.mapbox.maps.coroutine;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.bindgen.Value;
import com.mapbox.common.Cancelable;
import com.mapbox.geojson.Feature;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.FeatureExtensionValue;
import com.mapbox.maps.FeatureStateOperationCallback;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.QueryFeatureExtensionCallback;
import com.mapbox.maps.QueryFeatureStateCallback;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.UtilsKt$suspendMapboxCancellableCoroutine$2$1;
import defpackage.a930;
import defpackage.acr;
import defpackage.bgu;
import defpackage.boj;
import defpackage.d74;
import defpackage.ect;
import defpackage.gct;
import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.nw3;
import defpackage.oex;
import defpackage.ozg;
import defpackage.p45;
import defpackage.pf8;
import defpackage.pi9;
import defpackage.v39;
import defpackage.v4e;
import defpackage.vo6;
import defpackage.ycd;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\n\u001aC\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00120\u0011*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a3\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00120\u0011*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a3\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00120\u0011*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0016\u001a?\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001b0\u0011*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\b2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001a\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001aK\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001f0\u0011*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\b2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001a\u001a\u00020\b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\bH\u0086@ø\u0001\u0000¢\u0006\u0004\b \u0010!\u001a7\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001f0\u0011*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\b2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001aG\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001f0\u0011*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\b2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u001bH\u0086@ø\u0001\u0000¢\u0006\u0004\b%\u0010&\u001a!\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(*\u00020\u00002\u0006\u0010'\u001a\u00020\bH\u0007¢\u0006\u0004\b*\u0010+\u001aQ\u00106\u001a\u00020/*\u00020\u00002\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,2\u0006\u00100\u001a\u00020/2\n\b\u0002\u00102\u001a\u0004\u0018\u0001012\n\b\u0002\u00104\u001a\u0004\u0018\u0001032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u000105H\u0087@ø\u0001\u0000¢\u0006\u0004\b6\u00107\"\u001b\u0010;\u001a\b\u0012\u0004\u0012\u0002080(*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b9\u0010:\"\u001b\u0010>\u001a\b\u0012\u0004\u0012\u00020<0(*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b=\u0010:\"\u001b\u0010A\u001a\b\u0012\u0004\u0012\u00020?0(*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b@\u0010:\"\u001b\u0010D\u001a\b\u0012\u0004\u0012\u00020B0(*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bC\u0010:\"\u001b\u0010G\u001a\b\u0012\u0004\u0012\u00020E0(*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bF\u0010:\"$\u0010L\u001a\b\u0012\u0004\u0012\u00020H0(*\u00020\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\bJ\u0010K\u001a\u0004\bI\u0010:\"\u001b\u0010O\u001a\b\u0012\u0004\u0012\u00020M0(*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bN\u0010:\"\u001b\u0010R\u001a\b\u0012\u0004\u0012\u00020P0(*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bQ\u0010:\"\u001b\u0010U\u001a\b\u0012\u0004\u0012\u00020S0(*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bT\u0010:\"\u001b\u0010X\u001a\b\u0012\u0004\u0012\u00020V0(*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bW\u0010:\"\u001b\u0010[\u001a\b\u0012\u0004\u0012\u00020Y0(*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bZ\u0010:\"\u001b\u0010^\u001a\b\u0012\u0004\u0012\u00020\\0(*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b]\u0010:\"\u001b\u0010a\u001a\b\u0012\u0004\u0012\u00020_0(*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b`\u0010:\"\u001b\u0010d\u001a\b\u0012\u0004\u0012\u00020b0(*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bc\u0010:\"\u001b\u0010g\u001a\b\u0012\u0004\u0012\u00020e0(*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bf\u0010:\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006h"}, d2 = {"Lcom/mapbox/maps/MapboxMap;", "Lcom/mapbox/maps/Style;", "awaitStyle", "(Lcom/mapbox/maps/MapboxMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Loex;", "styleExtension", "awaitLoadStyle", "(Lcom/mapbox/maps/MapboxMap;Loex;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "style", "(Lcom/mapbox/maps/MapboxMap;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sourceIdentifier", "Lcom/mapbox/geojson/Feature;", "cluster", "", MapboxMap.QFE_LIMIT, MapboxMap.QFE_OFFSET, "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/maps/FeatureExtensionValue;", "getGeoJsonClusterLeaves", "(Lcom/mapbox/maps/MapboxMap;Ljava/lang/String;Lcom/mapbox/geojson/Feature;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGeoJsonClusterChildren", "(Lcom/mapbox/maps/MapboxMap;Ljava/lang/String;Lcom/mapbox/geojson/Feature;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGeoJsonClusterExpansionZoom", "sourceId", "sourceLayerId", "featureId", "Lcom/mapbox/bindgen/Value;", "getFeatureState", "(Lcom/mapbox/maps/MapboxMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stateKey", "Lcom/mapbox/bindgen/None;", "removeFeatureState", "(Lcom/mapbox/maps/MapboxMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetFeatureStates", "(Lcom/mapbox/maps/MapboxMap;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "state", "setFeatureState", "(Lcom/mapbox/maps/MapboxMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mapbox/bindgen/Value;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eventName", "Lycd;", "Lcom/mapbox/maps/GenericEvent;", "genericEvents", "(Lcom/mapbox/maps/MapboxMap;Ljava/lang/String;)Lycd;", "", "Lcom/mapbox/geojson/Point;", "coordinates", "Lcom/mapbox/maps/CameraOptions;", "camera", "Lcom/mapbox/maps/EdgeInsets;", "coordinatesPadding", "", "maxZoom", "Lcom/mapbox/maps/ScreenCoordinate;", "cameraForCoordinates", "(Lcom/mapbox/maps/MapboxMap;Ljava/util/List;Lcom/mapbox/maps/CameraOptions;Lcom/mapbox/maps/EdgeInsets;Ljava/lang/Double;Lcom/mapbox/maps/ScreenCoordinate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mapbox/maps/MapLoaded;", "getMapLoadedEvents", "(Lcom/mapbox/maps/MapboxMap;)Lycd;", "mapLoadedEvents", "Lcom/mapbox/maps/MapLoadingError;", "getMapLoadingErrorEvents", "mapLoadingErrorEvents", "Lcom/mapbox/maps/StyleLoaded;", "getStyleLoadedEvents", "styleLoadedEvents", "Lcom/mapbox/maps/StyleDataLoaded;", "getStyleDataLoadedEvents", "styleDataLoadedEvents", "Lcom/mapbox/maps/CameraChanged;", "getCameraChangedEvents", "cameraChangedEvents", "Lcom/mapbox/maps/CameraChangedCoalesced;", "getCameraChangedCoalescedEvents", "getCameraChangedCoalescedEvents$annotations", "(Lcom/mapbox/maps/MapboxMap;)V", "cameraChangedCoalescedEvents", "Lcom/mapbox/maps/MapIdle;", "getMapIdleEvents", "mapIdleEvents", "Lcom/mapbox/maps/SourceAdded;", "getSourceAddedEvents", "sourceAddedEvents", "Lcom/mapbox/maps/SourceRemoved;", "getSourceRemovedEvents", "sourceRemovedEvents", "Lcom/mapbox/maps/SourceDataLoaded;", "getSourceDataLoadedEvents", "sourceDataLoadedEvents", "Lcom/mapbox/maps/StyleImageMissing;", "getStyleImageMissingEvents", "styleImageMissingEvents", "Lcom/mapbox/maps/StyleImageRemoveUnused;", "getStyleImageRemoveUnusedEvents", "styleImageRemoveUnusedEvents", "Lcom/mapbox/maps/RenderFrameStarted;", "getRenderFrameStartedEvents", "renderFrameStartedEvents", "Lcom/mapbox/maps/RenderFrameFinished;", "getRenderFrameFinishedEvents", "renderFrameFinishedEvents", "Lcom/mapbox/maps/ResourceRequest;", "getResourceRequestEvents", "resourceRequestEvents", "maps-sdk_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class MapboxMapExtKt {
    public static final Object awaitLoadStyle(MapboxMap mapboxMap, oex oexVar, Continuation continuation) throws Throwable {
        bgu bguVar = new bgu(ozg.b(continuation));
        mapboxMap.loadStyle(oexVar, new MapboxMapExtKt$awaitLoadStyle$2$1(bguVar));
        Object objA = bguVar.a();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objA;
    }

    public static final Object awaitStyle(MapboxMap mapboxMap, Continuation continuation) throws Throwable {
        bgu bguVar = new bgu(ozg.b(continuation));
        mapboxMap.getStyle(new MapboxMapExtKt$awaitStyle$2$1(bguVar));
        Object objA = bguVar.a();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objA;
    }

    @v39
    public static final Object cameraForCoordinates(MapboxMap mapboxMap, List list, CameraOptions cameraOptions, EdgeInsets edgeInsets, Double d, ScreenCoordinate screenCoordinate, Continuation continuation) throws Throwable {
        bgu bguVar = new bgu(ozg.b(continuation));
        mapboxMap.cameraForCoordinates(list, cameraOptions, edgeInsets, d, screenCoordinate, new MapboxMapExtKt$cameraForCoordinates$2$1(bguVar));
        Object objA = bguVar.a();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objA;
    }

    public static /* synthetic */ Object cameraForCoordinates$default(MapboxMap mapboxMap, List list, CameraOptions cameraOptions, EdgeInsets edgeInsets, Double d, ScreenCoordinate screenCoordinate, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            edgeInsets = null;
        }
        if ((i & 8) != 0) {
            d = null;
        }
        if ((i & 16) != 0) {
            screenCoordinate = null;
        }
        return cameraForCoordinates(mapboxMap, list, cameraOptions, edgeInsets, d, screenCoordinate, continuation);
    }

    public static final ycd genericEvents(MapboxMap mapboxMap, String str) {
        mapboxMap.getClass();
        str.getClass();
        nw3 nw3VarP = a930.p(new AnonymousClass1(mapboxMap, str, null));
        pi9 pi9Var = pi9.a;
        return p45.r(p45.G(nw3VarP, boj.a.e), -1);
    }

    public static final ycd getCameraChangedCoalescedEvents(MapboxMap mapboxMap) {
        mapboxMap.getClass();
        nw3 nw3VarP = a930.p(new MapboxMapExtKt$cameraChangedCoalescedEvents$1(mapboxMap, null));
        pi9 pi9Var = pi9.a;
        return p45.r(p45.G(nw3VarP, boj.a.e), -1);
    }

    public static final ycd getCameraChangedEvents(MapboxMap mapboxMap) {
        mapboxMap.getClass();
        nw3 nw3VarP = a930.p(new MapboxMapExtKt$cameraChangedEvents$1(mapboxMap, null));
        pi9 pi9Var = pi9.a;
        return p45.r(p45.G(nw3VarP, boj.a.e), -1);
    }

    public static final Object getFeatureState(MapboxMap mapboxMap, String str, String str2, String str3, Continuation continuation) {
        final d74 d74Var = new d74(1, ozg.b(continuation));
        d74Var.q();
        d74Var.i(new UtilsKt$suspendMapboxCancellableCoroutine$2$1(mapboxMap.getFeatureState(str, str2, str3, new QueryFeatureStateCallback() { // from class: com.mapbox.maps.coroutine.MapboxMapExtKt$getFeatureState$2$1
            @Override // com.mapbox.maps.QueryFeatureStateCallback
            public final void run(Expected<String, Value> expected) {
                expected.getClass();
                Continuation<Expected<String, Value>> continuation2 = d74Var;
                ect ectVar = gct.c;
                continuation2.resumeWith(expected);
            }
        })));
        Object objO = d74Var.o();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objO;
    }

    public static /* synthetic */ Object getFeatureState$default(MapboxMap mapboxMap, String str, String str2, String str3, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return getFeatureState(mapboxMap, str, str2, str3, continuation);
    }

    public static final Object getGeoJsonClusterChildren(MapboxMap mapboxMap, String str, Feature feature, Continuation continuation) {
        final d74 d74Var = new d74(1, ozg.b(continuation));
        d74Var.q();
        d74Var.i(new UtilsKt$suspendMapboxCancellableCoroutine$2$1(mapboxMap.getGeoJsonClusterChildren(str, feature, new QueryFeatureExtensionCallback() { // from class: com.mapbox.maps.coroutine.MapboxMapExtKt$getGeoJsonClusterChildren$2$1
            @Override // com.mapbox.maps.QueryFeatureExtensionCallback
            public final void run(Expected<String, FeatureExtensionValue> expected) {
                expected.getClass();
                Continuation<Expected<String, FeatureExtensionValue>> continuation2 = d74Var;
                ect ectVar = gct.c;
                continuation2.resumeWith(expected);
            }
        })));
        Object objO = d74Var.o();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objO;
    }

    public static final Object getGeoJsonClusterExpansionZoom(MapboxMap mapboxMap, String str, Feature feature, Continuation continuation) {
        final d74 d74Var = new d74(1, ozg.b(continuation));
        d74Var.q();
        d74Var.i(new UtilsKt$suspendMapboxCancellableCoroutine$2$1(mapboxMap.getGeoJsonClusterExpansionZoom(str, feature, new QueryFeatureExtensionCallback() { // from class: com.mapbox.maps.coroutine.MapboxMapExtKt$getGeoJsonClusterExpansionZoom$2$1
            @Override // com.mapbox.maps.QueryFeatureExtensionCallback
            public final void run(Expected<String, FeatureExtensionValue> expected) {
                expected.getClass();
                Continuation<Expected<String, FeatureExtensionValue>> continuation2 = d74Var;
                ect ectVar = gct.c;
                continuation2.resumeWith(expected);
            }
        })));
        Object objO = d74Var.o();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objO;
    }

    public static final Object getGeoJsonClusterLeaves(MapboxMap mapboxMap, String str, Feature feature, long j, long j2, Continuation continuation) {
        final d74 d74Var = new d74(1, ozg.b(continuation));
        d74Var.q();
        d74Var.i(new UtilsKt$suspendMapboxCancellableCoroutine$2$1(mapboxMap.getGeoJsonClusterLeaves(str, feature, j, j2, new QueryFeatureExtensionCallback() { // from class: com.mapbox.maps.coroutine.MapboxMapExtKt$getGeoJsonClusterLeaves$2$1
            @Override // com.mapbox.maps.QueryFeatureExtensionCallback
            public final void run(Expected<String, FeatureExtensionValue> expected) {
                expected.getClass();
                Continuation<Expected<String, FeatureExtensionValue>> continuation2 = d74Var;
                ect ectVar = gct.c;
                continuation2.resumeWith(expected);
            }
        })));
        Object objO = d74Var.o();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objO;
    }

    public static final ycd getMapIdleEvents(MapboxMap mapboxMap) {
        mapboxMap.getClass();
        nw3 nw3VarP = a930.p(new MapboxMapExtKt$mapIdleEvents$1(mapboxMap, null));
        pi9 pi9Var = pi9.a;
        return p45.r(p45.G(nw3VarP, boj.a.e), -1);
    }

    public static final ycd getMapLoadedEvents(MapboxMap mapboxMap) {
        mapboxMap.getClass();
        nw3 nw3VarP = a930.p(new MapboxMapExtKt$mapLoadedEvents$1(mapboxMap, null));
        pi9 pi9Var = pi9.a;
        return p45.r(p45.G(nw3VarP, boj.a.e), -1);
    }

    public static final ycd getMapLoadingErrorEvents(MapboxMap mapboxMap) {
        mapboxMap.getClass();
        nw3 nw3VarP = a930.p(new MapboxMapExtKt$mapLoadingErrorEvents$1(mapboxMap, null));
        pi9 pi9Var = pi9.a;
        return p45.r(p45.G(nw3VarP, boj.a.e), -1);
    }

    public static final ycd getRenderFrameFinishedEvents(MapboxMap mapboxMap) {
        mapboxMap.getClass();
        nw3 nw3VarP = a930.p(new MapboxMapExtKt$renderFrameFinishedEvents$1(mapboxMap, null));
        pi9 pi9Var = pi9.a;
        return p45.r(p45.G(nw3VarP, boj.a.e), -1);
    }

    public static final ycd getRenderFrameStartedEvents(MapboxMap mapboxMap) {
        mapboxMap.getClass();
        nw3 nw3VarP = a930.p(new MapboxMapExtKt$renderFrameStartedEvents$1(mapboxMap, null));
        pi9 pi9Var = pi9.a;
        return p45.r(p45.G(nw3VarP, boj.a.e), -1);
    }

    public static final ycd getResourceRequestEvents(MapboxMap mapboxMap) {
        mapboxMap.getClass();
        nw3 nw3VarP = a930.p(new MapboxMapExtKt$resourceRequestEvents$1(mapboxMap, null));
        pi9 pi9Var = pi9.a;
        return p45.r(p45.G(nw3VarP, boj.a.e), -1);
    }

    public static final ycd getSourceAddedEvents(MapboxMap mapboxMap) {
        mapboxMap.getClass();
        nw3 nw3VarP = a930.p(new MapboxMapExtKt$sourceAddedEvents$1(mapboxMap, null));
        pi9 pi9Var = pi9.a;
        return p45.r(p45.G(nw3VarP, boj.a.e), -1);
    }

    public static final ycd getSourceDataLoadedEvents(MapboxMap mapboxMap) {
        mapboxMap.getClass();
        nw3 nw3VarP = a930.p(new MapboxMapExtKt$sourceDataLoadedEvents$1(mapboxMap, null));
        pi9 pi9Var = pi9.a;
        return p45.r(p45.G(nw3VarP, boj.a.e), -1);
    }

    public static final ycd getSourceRemovedEvents(MapboxMap mapboxMap) {
        mapboxMap.getClass();
        nw3 nw3VarP = a930.p(new MapboxMapExtKt$sourceRemovedEvents$1(mapboxMap, null));
        pi9 pi9Var = pi9.a;
        return p45.r(p45.G(nw3VarP, boj.a.e), -1);
    }

    public static final ycd getStyleDataLoadedEvents(MapboxMap mapboxMap) {
        mapboxMap.getClass();
        nw3 nw3VarP = a930.p(new MapboxMapExtKt$styleDataLoadedEvents$1(mapboxMap, null));
        pi9 pi9Var = pi9.a;
        return p45.r(p45.G(nw3VarP, boj.a.e), -1);
    }

    public static final ycd getStyleImageMissingEvents(MapboxMap mapboxMap) {
        mapboxMap.getClass();
        nw3 nw3VarP = a930.p(new MapboxMapExtKt$styleImageMissingEvents$1(mapboxMap, null));
        pi9 pi9Var = pi9.a;
        return p45.r(p45.G(nw3VarP, boj.a.e), -1);
    }

    public static final ycd getStyleImageRemoveUnusedEvents(MapboxMap mapboxMap) {
        mapboxMap.getClass();
        nw3 nw3VarP = a930.p(new MapboxMapExtKt$styleImageRemoveUnusedEvents$1(mapboxMap, null));
        pi9 pi9Var = pi9.a;
        return p45.r(p45.G(nw3VarP, boj.a.e), -1);
    }

    public static final ycd getStyleLoadedEvents(MapboxMap mapboxMap) {
        mapboxMap.getClass();
        nw3 nw3VarP = a930.p(new MapboxMapExtKt$styleLoadedEvents$1(mapboxMap, null));
        pi9 pi9Var = pi9.a;
        return p45.r(p45.G(nw3VarP, boj.a.e), -1);
    }

    public static final Object removeFeatureState(MapboxMap mapboxMap, String str, String str2, String str3, String str4, Continuation continuation) {
        final d74 d74Var = new d74(1, ozg.b(continuation));
        d74Var.q();
        d74Var.i(new UtilsKt$suspendMapboxCancellableCoroutine$2$1(mapboxMap.removeFeatureState(str, str2, str3, str4, new FeatureStateOperationCallback() { // from class: com.mapbox.maps.coroutine.MapboxMapExtKt$removeFeatureState$2$1
            @Override // com.mapbox.maps.FeatureStateOperationCallback
            public final void run(Expected<String, None> expected) {
                expected.getClass();
                Continuation<Expected<String, None>> continuation2 = d74Var;
                ect ectVar = gct.c;
                continuation2.resumeWith(expected);
            }
        })));
        Object objO = d74Var.o();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objO;
    }

    public static /* synthetic */ Object removeFeatureState$default(MapboxMap mapboxMap, String str, String str2, String str3, String str4, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        return removeFeatureState(mapboxMap, str, str2, str3, str4, continuation);
    }

    public static final Object resetFeatureStates(MapboxMap mapboxMap, String str, String str2, Continuation continuation) {
        final d74 d74Var = new d74(1, ozg.b(continuation));
        d74Var.q();
        d74Var.i(new UtilsKt$suspendMapboxCancellableCoroutine$2$1(mapboxMap.resetFeatureStates(str, str2, new FeatureStateOperationCallback() { // from class: com.mapbox.maps.coroutine.MapboxMapExtKt$resetFeatureStates$2$1
            @Override // com.mapbox.maps.FeatureStateOperationCallback
            public final void run(Expected<String, None> expected) {
                expected.getClass();
                Continuation<Expected<String, None>> continuation2 = d74Var;
                ect ectVar = gct.c;
                continuation2.resumeWith(expected);
            }
        })));
        Object objO = d74Var.o();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objO;
    }

    public static /* synthetic */ Object resetFeatureStates$default(MapboxMap mapboxMap, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return resetFeatureStates(mapboxMap, str, str2, continuation);
    }

    public static final Object setFeatureState(MapboxMap mapboxMap, String str, String str2, String str3, Value value, Continuation continuation) {
        final d74 d74Var = new d74(1, ozg.b(continuation));
        d74Var.q();
        d74Var.i(new UtilsKt$suspendMapboxCancellableCoroutine$2$1(mapboxMap.setFeatureState(str, str2, str3, value, new FeatureStateOperationCallback() { // from class: com.mapbox.maps.coroutine.MapboxMapExtKt$setFeatureState$2$1
            @Override // com.mapbox.maps.FeatureStateOperationCallback
            public final void run(Expected<String, None> expected) {
                expected.getClass();
                Continuation<Expected<String, None>> continuation2 = d74Var;
                ect ectVar = gct.c;
                continuation2.resumeWith(expected);
            }
        })));
        Object objO = d74Var.o();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objO;
    }

    public static /* synthetic */ Object setFeatureState$default(MapboxMap mapboxMap, String str, String str2, String str3, Value value, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return setFeatureState(mapboxMap, str, str2, str3, value, continuation);
    }

    /* JADX INFO: renamed from: com.mapbox.maps.coroutine.MapboxMapExtKt$genericEvents$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lacr;", "Lcom/mapbox/maps/GenericEvent;", "", "<anonymous>", "(Lacr;)V"}, k = 3, mv = {1, 7, 1})
    @pf8(c = "com.mapbox.maps.coroutine.MapboxMapExtKt$genericEvents$1", f = "MapboxMapExt.kt", l = {424}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends lwx implements Function2<acr, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $eventName;
        final /* synthetic */ MapboxMap $this_genericEvents;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MapboxMap mapboxMap, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_genericEvents = mapboxMap;
            this.$eventName = str;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_genericEvents, this.$eventName, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(acr acrVar, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(acrVar, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                acr acrVar = (acr) this.L$0;
                C00431 c00431 = new C00431(this.$this_genericEvents.getNativeObserver().subscribeGenericEvent(this.$eventName, new a(acrVar), new MapboxMapExtKt$genericEvents$1$cancelable$2(acrVar.getChannel())));
                this.label = 1;
                if (hzg.f(acrVar, c00431, this) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            return Unit.a;
        }

        /* JADX INFO: renamed from: com.mapbox.maps.coroutine.MapboxMapExtKt$genericEvents$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class C00431 extends v4e implements Function0<Unit> {
            public C00431(Object obj) {
                super(0, obj, Cancelable.class, "cancel", "cancel()V", 0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m353invoke() {
                ((Cancelable) this.receiver).cancel();
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m353invoke();
                return Unit.a;
            }
        }
    }

    public static final Object awaitLoadStyle(MapboxMap mapboxMap, String str, Continuation continuation) throws Throwable {
        bgu bguVar = new bgu(ozg.b(continuation));
        mapboxMap.loadStyle(str, new MapboxMapExtKt$awaitLoadStyle$4$1(bguVar));
        Object objA = bguVar.a();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objA;
    }

    public static /* synthetic */ void getCameraChangedCoalescedEvents$annotations(MapboxMap mapboxMap) {
    }
}
