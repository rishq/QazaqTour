package com.mapbox.maps;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.EventsServerOptions;
import com.mapbox.common.EventsService;
import com.mapbox.common.SdkInformation;
import com.mapbox.common.TelemetryService;
import com.mapbox.common.module.provider.MapboxModuleProvider;
import com.mapbox.common.module.provider.ModuleProviderArgument;
import com.mapbox.maps.geofencing.MapGeofencingConsent;
import com.mapbox.maps.module.MapTelemetry;
import defpackage.al6;
import defpackage.boj;
import defpackage.hzg;
import defpackage.i1f;
import defpackage.i9k;
import defpackage.iik;
import defpackage.k530;
import defpackage.ktg;
import defpackage.ln1;
import defpackage.lwx;
import defpackage.oo6;
import defpackage.pf8;
import defpackage.pi9;
import defpackage.to6;
import defpackage.unh;
import defpackage.vo6;
import defpackage.xs2;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010!\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b!\u0010\"J-\u0010*\u001a\u00020)2\u0006\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020\r2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020'¢\u0006\u0004\b.\u0010/J\r\u00101\u001a\u000200¢\u0006\u0004\b1\u0010\u0003R\u0016\u00102\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106¨\u00067"}, d2 = {"Lcom/mapbox/maps/MapProvider;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Liik;", LinkHeader.Parameters.Type, "", "Lcom/mapbox/common/module/provider/ModuleProviderArgument;", "paramsProvider", "(Landroid/content/Context;Liik;)[Lcom/mapbox/common/module/provider/ModuleProviderArgument;", "Lcom/mapbox/maps/MapView;", "Lcom/mapbox/maps/MapController;", "getController", "(Lcom/mapbox/maps/MapView;)Lcom/mapbox/maps/MapController;", "Lcom/mapbox/maps/MapInitOptions;", "mapInitOptions", "Lcom/mapbox/maps/MapClient;", "mapClient", "Lcom/mapbox/maps/NativeMapImpl;", "getNativeMapWrapper", "(Lcom/mapbox/maps/MapInitOptions;Lcom/mapbox/maps/MapClient;)Lcom/mapbox/maps/NativeMapImpl;", "mapView", "Lcom/mapbox/maps/Map;", "getNativeMapCore", "(Lcom/mapbox/maps/MapView;)Lcom/mapbox/maps/Map;", "nativeMap", "Lcom/mapbox/maps/NativeObserver;", "nativeObserver", "", "pixelRatio", "Lcom/mapbox/maps/MapboxMap;", "getMapboxMap", "(Lcom/mapbox/maps/NativeMapImpl;Lcom/mapbox/maps/NativeObserver;F)Lcom/mapbox/maps/MapboxMap;", "mapboxMap", "mapController", "Lcom/mapbox/maps/module/MapTelemetry;", "telemetry", "Lcom/mapbox/maps/geofencing/MapGeofencingConsent;", "mapGeofencingConsent", "Li9k;", "getMapPluginRegistry", "(Lcom/mapbox/maps/MapboxMap;Lcom/mapbox/maps/MapController;Lcom/mapbox/maps/module/MapTelemetry;Lcom/mapbox/maps/geofencing/MapGeofencingConsent;)Li9k;", "getMapTelemetryInstance", "(Landroid/content/Context;)Lcom/mapbox/maps/module/MapTelemetry;", "getMapGeofencingConsent", "()Lcom/mapbox/maps/geofencing/MapGeofencingConsent;", "", "flushPendingEvents", "mapTelemetry", "Lcom/mapbox/maps/module/MapTelemetry;", "Lto6;", "mainScope", "Lto6;", "maps-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MapProvider {
    public static final MapProvider INSTANCE = new MapProvider();
    private static final to6 mainScope;
    private static MapTelemetry mapTelemetry;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[iik.values().length];
            try {
                iArr[iik.MapTelemetry.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mapbox.maps.MapProvider$getMapTelemetryInstance$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Liik;", "it", "", "Lcom/mapbox/common/module/provider/ModuleProviderArgument;", "invoke", "(Liik;)[Lcom/mapbox/common/module/provider/ModuleProviderArgument;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class AnonymousClass2 extends unh implements Function1<iik, ModuleProviderArgument[]> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Context context) {
            super(1);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function1
        public final ModuleProviderArgument[] invoke(iik iikVar) {
            iikVar.getClass();
            return MapProvider.INSTANCE.paramsProvider(this.$context, iik.MapTelemetry);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.maps.MapProvider$getMapTelemetryInstance$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {1, 7, 1})
    @pf8(c = "com.mapbox.maps.MapProvider$getMapTelemetryInstance$3", f = "MapProvider.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            MapTelemetry mapTelemetry = MapProvider.mapTelemetry;
            if (mapTelemetry != null) {
                mapTelemetry.onAppUserTurnstileEvent();
                return Unit.a;
            }
            Intrinsics.l("mapTelemetry");
            throw null;
        }
    }

    static {
        CoroutineContext coroutineContextPlus = new oo6(MapController.TAG).plus(ln1.f());
        pi9 pi9Var = pi9.a;
        mainScope = al6.J(coroutineContextPlus.plus(boj.a));
    }

    private MapProvider() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void flushPendingEvents$lambda$1(Expected expected) {
        expected.getClass();
        String str = (String) expected.getError();
        if (str != null) {
            MapboxLogger.logW(MapController.TAG, "EventsService flush error: ".concat(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void flushPendingEvents$lambda$3(Expected expected) {
        expected.getClass();
        String str = (String) expected.getError();
        if (str != null) {
            MapboxLogger.logW(MapController.TAG, "TelemetryService flush error: ".concat(str));
        }
    }

    private final MapController getController(MapView mapView) {
        return mapView.getMapController$maps_sdk_release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ModuleProviderArgument[] paramsProvider(Context context, iik type) {
        if (WhenMappings.$EnumSwitchMapping$0[type.ordinal()] == 1) {
            return new ModuleProviderArgument[]{new ModuleProviderArgument(Context.class, context.getApplicationContext())};
        }
        i1f.h(type.name(), " module is not supported by the Maps SDK");
        return null;
    }

    public final void flushPendingEvents() {
        EventsService.getOrCreate(new EventsServerOptions(new SdkInformation(com.mapbox.maps.base.BuildConfig.MAPBOX_SDK_IDENTIFIER, com.mapbox.maps.base.BuildConfig.MAPBOX_SDK_VERSION, null), null)).flush(new ktg((byte) 27));
        TelemetryService.getOrCreate().flush(new ktg((byte) 28));
    }

    public final MapGeofencingConsent getMapGeofencingConsent() {
        return new MapGeofencingConsentImpl();
    }

    public final i9k getMapPluginRegistry(MapboxMap mapboxMap, MapController mapController, MapTelemetry telemetry, MapGeofencingConsent mapGeofencingConsent) {
        mapboxMap.getClass();
        mapController.getClass();
        telemetry.getClass();
        mapGeofencingConsent.getClass();
        return new i9k(new xs2(mapboxMap, mapController, telemetry, mapGeofencingConsent));
    }

    public final MapTelemetry getMapTelemetryInstance(Context context) {
        context.getClass();
        if (mapTelemetry == null) {
            mapTelemetry = (MapTelemetry) MapboxModuleProvider.INSTANCE.createModule(iik.MapTelemetry, new AnonymousClass2(context));
        }
        ln1.f0(mainScope, null, null, new AnonymousClass3(null), 3);
        MapTelemetry mapTelemetry2 = mapTelemetry;
        if (mapTelemetry2 != null) {
            return mapTelemetry2;
        }
        Intrinsics.l("mapTelemetry");
        throw null;
    }

    public final MapboxMap getMapboxMap(NativeMapImpl nativeMap, NativeObserver nativeObserver, float pixelRatio) {
        nativeMap.getClass();
        nativeObserver.getClass();
        return MapboxMap.INSTANCE.invoke$maps_sdk_release(nativeMap, nativeObserver, pixelRatio);
    }

    public final Map getNativeMapCore(MapView mapView) {
        mapView.getClass();
        return getController(mapView).getNativeMap().getMap();
    }

    public final NativeMapImpl getNativeMapWrapper(MapInitOptions mapInitOptions, MapClient mapClient) {
        mapInitOptions.getClass();
        mapClient.getClass();
        return new NativeMapImpl(new Map(mapClient, mapInitOptions.getMapOptions()));
    }
}
