package com.mapbox.maps;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.mapbox.common.Cancelable;
import com.mapbox.common.MapboxOptions;
import com.mapbox.maps.plugin.InvalidViewPluginHostException;
import com.mapbox.maps.renderer.MapboxRenderer;
import com.mapbox.maps.renderer.OnFpsChangedListener;
import com.mapbox.maps.renderer.RenderThreadStatsRecorder;
import com.mapbox.maps.renderer.RendererSetupErrorListener;
import com.mapbox.maps.renderer.widget.Widget;
import com.mapbox.maps.util.CoreGesturesHandler;
import defpackage.ahk;
import defpackage.al20;
import defpackage.al6;
import defpackage.api;
import defpackage.b9j;
import defpackage.bck;
import defpackage.bhk;
import defpackage.boj;
import defpackage.c76;
import defpackage.cb60;
import defpackage.d9k;
import defpackage.dbk;
import defpackage.dr5;
import defpackage.duu;
import defpackage.f9k;
import defpackage.fbu;
import defpackage.fle;
import defpackage.fo20;
import defpackage.g9k;
import defpackage.gij;
import defpackage.grj;
import defpackage.h33;
import defpackage.h7k;
import defpackage.hc2;
import defpackage.i9k;
import defpackage.k530;
import defpackage.kd5;
import defpackage.ljq;
import defpackage.ln1;
import defpackage.m04;
import defpackage.mj6;
import defpackage.mjq;
import defpackage.mm20;
import defpackage.n8i;
import defpackage.ojq;
import defpackage.oo6;
import defpackage.pi9;
import defpackage.qg1;
import defpackage.sao;
import defpackage.stj;
import defpackage.tke;
import defpackage.to6;
import defpackage.ttj;
import defpackage.ui6;
import defpackage.unh;
import defpackage.utj;
import defpackage.vtj;
import defpackage.yrx;
import defpackage.z04;
import defpackage.zgk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 \u0087\u00012\u00020\u00012\u00020\u0002:\u0004\u0087\u0001\u0088\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bBK\b\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0007\u0010\u0015J\r\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u000f\u0010 \u001a\u00020\u001bH\u0016¢\u0006\u0004\b \u0010\u001dJ\u000f\u0010!\u001a\u00020\u001bH\u0016¢\u0006\u0004\b!\u0010\u001dJ\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b'\u0010&J\u001f\u0010+\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020-2\u0006\u0010.\u001a\u00020$H\u0016¢\u0006\u0004\b/\u00100J\u0011\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00102\u001a\u00020\u001b2\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b2\u00106J\u0017\u00108\u001a\u00020\u001b2\u0006\u00107\u001a\u00020(H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\u001b2\u0006\u00105\u001a\u00020:H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010?\u001a\u00020\u001b2\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\u001b2\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020$2\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010I\u001a\u00020\u001b2\u0006\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bI\u0010JJ\u0017\u0010K\u001a\u00020\u001b2\u0006\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bK\u0010JJ\u0017\u0010N\u001a\u00020\u001b2\u0006\u0010L\u001a\u00020(H\u0000¢\u0006\u0004\bM\u00109J#\u0010S\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010P*\u00020O2\u0006\u0010R\u001a\u00020QH\u0016¢\u0006\u0004\bS\u0010TJ\u001f\u0010Y\u001a\u00020\u001b2\b\u0010V\u001a\u0004\u0018\u00010U2\u0006\u0010X\u001a\u00020W¢\u0006\u0004\bY\u0010ZJ\u0015\u0010[\u001a\u00020\u001b2\u0006\u0010R\u001a\u00020Q¢\u0006\u0004\b[\u0010\\J!\u0010^\u001a\u00020\u001b2\u0006\u0010]\u001a\u00020\u00052\n\b\u0002\u0010V\u001a\u0004\u0018\u00010U¢\u0006\u0004\b^\u0010_J\u0017\u0010b\u001a\u00020\u001b2\u0006\u0010V\u001a\u00020UH\u0000¢\u0006\u0004\b`\u0010aR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010c\u001a\u0004\bd\u0010eR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010gR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010hR\u0014\u0010i\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010kR\u0014\u0010l\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u001a\u0010o\u001a\u00020n8\u0002X\u0082\u0004¢\u0006\f\n\u0004\bo\u0010p\u0012\u0004\bq\u0010\u001dR\u001a\u0010t\u001a\b\u0012\u0004\u0012\u00020s0r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u001a\u0010w\u001a\u00020v8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010zR+\u0010|\u001a\u00020{8\u0000@\u0000X\u0081\u000e¢\u0006\u001b\n\u0004\b|\u0010}\u0012\u0005\b\u0082\u0001\u0010\u001d\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001c\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\f\u0010\u0086\u0001R\u0014\u0010\u0010\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0019¨\u0006\u0089\u0001"}, d2 = {"Lcom/mapbox/maps/MapController;", "Lf9k;", "Lcom/mapbox/maps/MapControllable;", "Lcom/mapbox/maps/renderer/MapboxRenderer;", "renderer", "Lcom/mapbox/maps/MapInitOptions;", "mapInitOptions", "<init>", "(Lcom/mapbox/maps/renderer/MapboxRenderer;Lcom/mapbox/maps/MapInitOptions;)V", "Lcom/mapbox/maps/NativeObserver;", "nativeObserver", "Lcom/mapbox/maps/ContextMode;", "contextMode", "Lcom/mapbox/maps/NativeMapImpl;", "nativeMap", "Lcom/mapbox/maps/MapboxMap;", "mapboxMap", "Li9k;", "pluginRegistry", "Lcom/mapbox/maps/StyleDataLoadedCallback;", "onStyleLoadingFinishedListener", "(Lcom/mapbox/maps/renderer/MapboxRenderer;Lcom/mapbox/maps/NativeObserver;Lcom/mapbox/maps/MapInitOptions;Lcom/mapbox/maps/ContextMode;Lcom/mapbox/maps/NativeMapImpl;Lcom/mapbox/maps/MapboxMap;Li9k;Lcom/mapbox/maps/StyleDataLoadedCallback;)V", "getNativeMap", "()Lcom/mapbox/maps/NativeMapImpl;", "getMapboxMapDeprecated", "()Lcom/mapbox/maps/MapboxMap;", "getMapboxMap", "", "onStart", "()V", "onStop", "onResume", "onDestroy", "onLowMemory", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "onGenericMotionEvent", "", "w", "h", "onSizeChanged", "(II)V", "Ljava/lang/Runnable;", "needRender", "queueEvent", "(Ljava/lang/Runnable;Z)V", "Landroid/graphics/Bitmap;", "snapshot", "()Landroid/graphics/Bitmap;", "Lcom/mapbox/maps/MapView$OnSnapshotReady;", "listener", "(Lcom/mapbox/maps/MapView$OnSnapshotReady;)V", "fps", "setMaximumFps", "(I)V", "Lcom/mapbox/maps/renderer/OnFpsChangedListener;", "setOnFpsChangedListener", "(Lcom/mapbox/maps/renderer/OnFpsChangedListener;)V", "Lcom/mapbox/maps/renderer/RenderThreadStatsRecorder;", "renderThreadStatsRecorder", "setRenderThreadStatsRecorder", "(Lcom/mapbox/maps/renderer/RenderThreadStatsRecorder;)V", "Lcom/mapbox/maps/renderer/widget/Widget;", "widget", "addWidget", "(Lcom/mapbox/maps/renderer/widget/Widget;)V", "removeWidget", "(Lcom/mapbox/maps/renderer/widget/Widget;)Z", "Lcom/mapbox/maps/renderer/RendererSetupErrorListener;", "rendererSetupErrorListener", "addRendererSetupErrorListener", "(Lcom/mapbox/maps/renderer/RendererSetupErrorListener;)V", "removeRendererSetupErrorListener", "refreshRate", "setScreenRefreshRate$maps_sdk_release", "setScreenRefreshRate", "Ld9k;", "T", "", "id", "getPlugin", "(Ljava/lang/String;)Ld9k;", "Lcom/mapbox/maps/MapView;", "mapView", "Lojq;", "plugin", "createPlugin", "(Lcom/mapbox/maps/MapView;Lojq;)V", "removePlugin", "(Ljava/lang/String;)V", "options", "initializePlugins", "(Lcom/mapbox/maps/MapInitOptions;Lcom/mapbox/maps/MapView;)V", "onAttachedToWindow$maps_sdk_release", "(Lcom/mapbox/maps/MapView;)V", "onAttachedToWindow", "Lcom/mapbox/maps/renderer/MapboxRenderer;", "getRenderer$maps_sdk_release", "()Lcom/mapbox/maps/renderer/MapboxRenderer;", "Lcom/mapbox/maps/NativeObserver;", "Lcom/mapbox/maps/MapInitOptions;", "Lcom/mapbox/maps/NativeMapImpl;", "_mapboxMap", "Lcom/mapbox/maps/MapboxMap;", "Li9k;", "styleDataLoadedCallback", "Lcom/mapbox/maps/StyleDataLoadedCallback;", "Lcom/mapbox/maps/CameraChangedCoalescedCallback;", "cameraChangedCoalescedCallback", "Lcom/mapbox/maps/CameraChangedCoalescedCallback;", "getCameraChangedCoalescedCallback$annotations", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/mapbox/common/Cancelable;", "cancelableSubscriberSet", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lto6;", "lifecycleScope", "Lto6;", "getLifecycleScope$maps_sdk_release", "()Lto6;", "Lcom/mapbox/maps/MapController$LifecycleState;", "lifecycleState", "Lcom/mapbox/maps/MapController$LifecycleState;", "getLifecycleState$maps_sdk_release", "()Lcom/mapbox/maps/MapController$LifecycleState;", "setLifecycleState$maps_sdk_release", "(Lcom/mapbox/maps/MapController$LifecycleState;)V", "getLifecycleState$maps_sdk_release$annotations", "Lcom/mapbox/maps/Style;", "style", "Lcom/mapbox/maps/Style;", "Lcom/mapbox/maps/ContextMode;", "Companion", "LifecycleState", "maps-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MapController implements f9k, MapControllable {
    private static final String PLUGIN_MISSING_TEMPLATE = "Add %s plugin dependency to the classpath take automatically load the plugin implementation.";
    public static final String TAG = "MapController";
    private static final String VIEW_HIERARCHY_MISSING_TEMPLATE = "%s plugin requires a View hierarchy to be injected, plugin is ignored.";
    private final MapboxMap _mapboxMap;
    private final CameraChangedCoalescedCallback cameraChangedCoalescedCallback;
    private final CopyOnWriteArraySet<Cancelable> cancelableSubscriberSet;
    private ContextMode contextMode;
    private final to6 lifecycleScope;
    private LifecycleState lifecycleState;
    private final MapInitOptions mapInitOptions;
    private final NativeMapImpl nativeMap;
    private final NativeObserver nativeObserver;
    private final i9k pluginRegistry;
    private final MapboxRenderer renderer;
    private Style style;
    private final StyleDataLoadedCallback styleDataLoadedCallback;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0081\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/mapbox/maps/MapController$LifecycleState;", "", "(Ljava/lang/String;I)V", "STATE_STOPPED", "STATE_STARTED", "STATE_DESTROYED", "maps-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum LifecycleState {
        STATE_STOPPED,
        STATE_STARTED,
        STATE_DESTROYED
    }

    public MapController(MapboxRenderer mapboxRenderer, MapInitOptions mapInitOptions) {
        mapboxRenderer.getClass();
        mapInitOptions.getClass();
        this.cancelableSubscriberSet = new CopyOnWriteArraySet<>();
        yrx yrxVarF = ln1.f();
        pi9 pi9Var = pi9.a;
        mj6 mj6VarJ = al6.J(f.d(yrxVarF, boj.a.e));
        this.lifecycleScope = new mj6(mj6VarJ.b.plus(new oo6("MapControllerLifecycleScope")));
        this.lifecycleState = LifecycleState.STATE_STOPPED;
        if (StringsKt.T(MapboxOptions.getAccessToken())) {
            throw new MapboxConfigurationException();
        }
        this.renderer = mapboxRenderer;
        this.mapInitOptions = mapInitOptions;
        this.contextMode = mapInitOptions.getMapOptions().getContextMode();
        MapProvider mapProvider = MapProvider.INSTANCE;
        NativeMapImpl nativeMapWrapper = mapProvider.getNativeMapWrapper(mapInitOptions, mapboxRenderer);
        this.nativeMap = nativeMapWrapper;
        NativeObserver nativeObserver = new NativeObserver(nativeMapWrapper);
        this.nativeObserver = nativeObserver;
        this._mapboxMap = mapProvider.getMapboxMap(nativeMapWrapper, nativeObserver, mapInitOptions.getMapOptions().getPixelRatio());
        getMapboxMapDeprecated().setRenderHandler$maps_sdk_release(mapboxRenderer.getRenderThread$maps_sdk_release().getRenderHandlerThread().getHandler());
        this.pluginRegistry = mapProvider.getMapPluginRegistry(getMapboxMapDeprecated(), this, mapProvider.getMapTelemetryInstance(mapInitOptions.getContext()), mapProvider.getMapGeofencingConsent());
        this.cameraChangedCoalescedCallback = new ttj(this);
        this.styleDataLoadedCallback = new ttj(this);
        mapboxRenderer.setMap(nativeMapWrapper);
        CameraOptions cameraOptions = mapInitOptions.getCameraOptions();
        if (cameraOptions != null) {
            getMapboxMapDeprecated().setCamera(cameraOptions);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(MapController mapController, CameraChangedCoalesced cameraChangedCoalesced) {
        mapController.getClass();
        cameraChangedCoalesced.getClass();
        i9k i9kVar = mapController.pluginRegistry;
        CameraState cameraState = cameraChangedCoalesced.getCameraState();
        cameraState.getClass();
        i9kVar.a(cameraState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$2(MapController mapController, StyleDataLoaded styleDataLoaded) {
        mapController.getClass();
        styleDataLoaded.getClass();
        if (styleDataLoaded.getType() == StyleDataLoadedType.STYLE) {
            mapController.getMapboxMapDeprecated().getStyle(new stj(mapController, (byte) 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$2$lambda$1(MapController mapController, Style style) {
        mapController.getClass();
        style.getClass();
        mapController.style = style;
        i9k i9kVar = mapController.pluginRegistry;
        i9kVar.getClass();
        Iterator it = i9kVar.g.iterator();
        while (it.hasNext()) {
            ((bck) it.next()).a(style);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$4(i9k i9kVar, CameraChangedCoalesced cameraChangedCoalesced) {
        i9kVar.getClass();
        cameraChangedCoalesced.getClass();
        CameraState cameraState = cameraChangedCoalesced.getCameraState();
        cameraState.getClass();
        i9kVar.a(cameraState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addRendererSetupErrorListener$lambda$10(MapController mapController, RendererSetupErrorListener rendererSetupErrorListener) {
        mapController.getClass();
        rendererSetupErrorListener.getClass();
        mapController.renderer.getRenderThread$maps_sdk_release().getEglCore().addRendererStateListener$maps_sdk_release(rendererSetupErrorListener);
    }

    public static /* synthetic */ void initializePlugins$default(MapController mapController, MapInitOptions mapInitOptions, MapView mapView, int i, Object obj) {
        if ((i & 2) != 0) {
            mapView = null;
        }
        mapController.initializePlugins(mapInitOptions, mapView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSizeChanged$lambda$9(MapController mapController, int i, int i2) {
        mapController.getClass();
        mapController.renderer.onSurfaceChanged(i, i2);
        mapController.nativeMap.setSizeSet$maps_sdk_release(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void removeRendererSetupErrorListener$lambda$11(MapController mapController, RendererSetupErrorListener rendererSetupErrorListener) {
        mapController.getClass();
        rendererSetupErrorListener.getClass();
        mapController.renderer.getRenderThread$maps_sdk_release().getEglCore().removeRendererStateListener$maps_sdk_release(rendererSetupErrorListener);
    }

    @Override // com.mapbox.maps.MapControllable
    public void addRendererSetupErrorListener(RendererSetupErrorListener rendererSetupErrorListener) {
        rendererSetupErrorListener.getClass();
        this.renderer.getRenderThread$maps_sdk_release().getRenderHandlerThread().post(new utj(this, rendererSetupErrorListener, (byte) 0));
    }

    @Override // com.mapbox.maps.MapControllable
    public void addWidget(Widget widget) {
        widget.getClass();
        if (this.contextMode != ContextMode.SHARED) {
            k530.m("Map view or map surface must be init with MapInitOptions.mapOptions.contextMode = ContextMode.SHARED when using widgets!");
            return;
        }
        widget.setTriggerRepaintAction$maps_sdk_release(new AnonymousClass1());
        this.renderer.getRenderThread$maps_sdk_release().addWidget(widget);
        this.renderer.scheduleRepaint();
    }

    public final void createPlugin(MapView mapView, ojq plugin) throws InvalidViewPluginHostException {
        plugin.getClass();
        i9k i9kVar = this.pluginRegistry;
        MapInitOptions mapInitOptions = this.mapInitOptions;
        LinkedHashMap linkedHashMap = i9kVar.d;
        mapInitOptions.getClass();
        d9k d9kVar = plugin.b;
        String str = plugin.a;
        if (d9kVar == null) {
            throw new MapboxConfigurationException(fbu.d('!', "MapPlugin instance is missing for ", str));
        }
        if (linkedHashMap.containsKey(str)) {
            d9k d9kVar2 = (d9k) linkedHashMap.get(str);
            if (d9kVar2 != null) {
                d9kVar2.initialize();
                return;
            }
            return;
        }
        boolean z = d9kVar instanceof mm20;
        if (z && mapView == null) {
            throw new InvalidViewPluginHostException("Cause: " + d9kVar.getClass());
        }
        linkedHashMap.put(str, d9kVar);
        d9kVar.g(i9kVar.a);
        if (z) {
            mm20 mm20Var = (mm20) d9kVar;
            mapView.getClass();
            View viewI = mm20Var.i(mapView, mapInitOptions.getAttrs(), mapInitOptions.getMapOptions().getPixelRatio());
            mapView.addView(viewI);
            mm20Var.b(viewI);
        }
        if (d9kVar instanceof ui6) {
            ((ui6) d9kVar).d(mapInitOptions.getContext(), mapInitOptions.getAttrs(), mapInitOptions.getMapOptions().getPixelRatio());
        }
        if (d9kVar instanceof dbk) {
            i9kVar.h.add(d9kVar);
            Pair pair = i9kVar.c;
            if (pair != null) {
                ((dbk) d9kVar).onSizeChanged(((Number) pair.b).intValue(), ((Number) pair.c).intValue());
            }
        }
        if (d9kVar instanceof grj) {
            i9kVar.e.add(d9kVar);
        }
        if (d9kVar instanceof tke) {
            i9kVar.f.add(d9kVar);
        }
        if (d9kVar instanceof bck) {
            i9kVar.g.add(d9kVar);
        }
        if (d9kVar instanceof bhk) {
            i9kVar.i = (bhk) d9kVar;
        }
        d9kVar.initialize();
        if (i9kVar.b == g9k.STARTED && (d9kVar instanceof n8i)) {
            ((n8i) d9kVar).onStart();
        }
    }

    /* JADX INFO: renamed from: getLifecycleScope$maps_sdk_release, reason: from getter */
    public final to6 getLifecycleScope() {
        return this.lifecycleScope;
    }

    /* JADX INFO: renamed from: getLifecycleState$maps_sdk_release, reason: from getter */
    public final LifecycleState getLifecycleState() {
        return this.lifecycleState;
    }

    @Override // com.mapbox.maps.MapControllable
    /* JADX INFO: renamed from: getMapboxMap, reason: from getter and merged with bridge method [inline-methods] */
    public MapboxMap getMapboxMapDeprecated() {
        return this._mapboxMap;
    }

    public final NativeMapImpl getNativeMap() {
        return this.nativeMap;
    }

    @Override // defpackage.f9k
    public <T extends d9k> T getPlugin(String id) {
        id.getClass();
        i9k i9kVar = this.pluginRegistry;
        i9kVar.getClass();
        return (T) i9kVar.d.get(id);
    }

    /* JADX INFO: renamed from: getRenderer$maps_sdk_release, reason: from getter */
    public final MapboxRenderer getRenderer() {
        return this.renderer;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x000d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0101 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x011c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x012b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x012f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x000d A[SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void initializePlugins(MapInitOptions options, MapView mapView) {
        d9k bhkVar;
        options.getClass();
        for (ojq ojqVar : options.getPlugins()) {
            try {
                String str = ojqVar.a;
                switch (str.hashCode()) {
                    case -2043316830:
                        if (str.equals("MAPBOX_LIFECYCLE_PLUGIN_ID")) {
                            bhkVar = new bhk();
                        } else {
                            bhkVar = ojqVar.b;
                            if (bhkVar == null) {
                                throw new MapboxConfigurationException("Custom non Mapbox plugins must have non-null `instance` parameter!");
                            }
                        }
                        createPlugin(mapView, new ljq(ojqVar.a, bhkVar));
                        if (ojqVar instanceof mjq) {
                            if (bhkVar instanceof m04) {
                                getMapboxMapDeprecated().setCameraAnimationsPlugin$maps_sdk_release((m04) bhkVar);
                            } else if (bhkVar instanceof tke) {
                                getMapboxMapDeprecated().setGesturesPlugin$maps_sdk_release((tke) bhkVar);
                            }
                        }
                        break;
                    case -1778826934:
                        if (str.equals("MAPBOX_COMPASS_PLUGIN_ID")) {
                            bhkVar = new kd5();
                        } else {
                            bhkVar = ojqVar.b;
                            if (bhkVar == null) {
                                throw new MapboxConfigurationException("Custom non Mapbox plugins must have non-null `instance` parameter!");
                            }
                        }
                        createPlugin(mapView, new ljq(ojqVar.a, bhkVar));
                        if (ojqVar instanceof mjq) {
                            if (bhkVar instanceof m04) {
                                getMapboxMapDeprecated().setCameraAnimationsPlugin$maps_sdk_release((m04) bhkVar);
                            } else if (bhkVar instanceof tke) {
                                getMapboxMapDeprecated().setGesturesPlugin$maps_sdk_release((tke) bhkVar);
                            }
                        }
                        break;
                    case -1553017881:
                        if (str.equals("MAPBOX_ANNOTATION_PLUGIN_ID")) {
                            bhkVar = new qg1();
                        } else {
                            bhkVar = ojqVar.b;
                            if (bhkVar == null) {
                                throw new MapboxConfigurationException("Custom non Mapbox plugins must have non-null `instance` parameter!");
                            }
                        }
                        createPlugin(mapView, new ljq(ojqVar.a, bhkVar));
                        if (ojqVar instanceof mjq) {
                            if (bhkVar instanceof m04) {
                                getMapboxMapDeprecated().setCameraAnimationsPlugin$maps_sdk_release((m04) bhkVar);
                            } else if (bhkVar instanceof tke) {
                                getMapboxMapDeprecated().setGesturesPlugin$maps_sdk_release((tke) bhkVar);
                            }
                        }
                        break;
                    case -351591069:
                        if (str.equals("MAPBOX_INDOOR_SELECTOR_PLUGIN_ID")) {
                            bhkVar = sao.F();
                        } else {
                            bhkVar = ojqVar.b;
                            if (bhkVar == null) {
                                throw new MapboxConfigurationException("Custom non Mapbox plugins must have non-null `instance` parameter!");
                            }
                        }
                        createPlugin(mapView, new ljq(ojqVar.a, bhkVar));
                        if (ojqVar instanceof mjq) {
                            if (bhkVar instanceof m04) {
                                getMapboxMapDeprecated().setCameraAnimationsPlugin$maps_sdk_release((m04) bhkVar);
                            } else if (bhkVar instanceof tke) {
                                getMapboxMapDeprecated().setGesturesPlugin$maps_sdk_release((tke) bhkVar);
                            }
                        }
                        break;
                    case -245209278:
                        if (str.equals("MAPBOX_GESTURES_PLUGIN_ID")) {
                            Context context = options.getContext();
                            AttributeSet attrs = options.getAttrs();
                            float pixelRatio = options.getMapOptions().getPixelRatio();
                            context.getClass();
                            bhkVar = attrs != null ? new fle(context, attrs, pixelRatio) : new fle(context, pixelRatio);
                        } else {
                            bhkVar = ojqVar.b;
                            if (bhkVar == null) {
                                throw new MapboxConfigurationException("Custom non Mapbox plugins must have non-null `instance` parameter!");
                            }
                        }
                        createPlugin(mapView, new ljq(ojqVar.a, bhkVar));
                        if (ojqVar instanceof mjq) {
                            if (bhkVar instanceof m04) {
                                getMapboxMapDeprecated().setCameraAnimationsPlugin$maps_sdk_release((m04) bhkVar);
                            } else if (bhkVar instanceof tke) {
                                getMapboxMapDeprecated().setGesturesPlugin$maps_sdk_release((tke) bhkVar);
                            }
                        }
                        break;
                    case -229667997:
                        if (str.equals("MAPBOX_LOGO_PLUGIN_ID")) {
                            bhkVar = new gij();
                        } else {
                            bhkVar = ojqVar.b;
                            if (bhkVar == null) {
                                throw new MapboxConfigurationException("Custom non Mapbox plugins must have non-null `instance` parameter!");
                            }
                        }
                        createPlugin(mapView, new ljq(ojqVar.a, bhkVar));
                        if (ojqVar instanceof mjq) {
                            if (bhkVar instanceof m04) {
                                getMapboxMapDeprecated().setCameraAnimationsPlugin$maps_sdk_release((m04) bhkVar);
                            } else if (bhkVar instanceof tke) {
                                getMapboxMapDeprecated().setGesturesPlugin$maps_sdk_release((tke) bhkVar);
                            }
                        }
                        break;
                    case 571477697:
                        if (str.equals("MAPBOX_SCALEBAR_PLUGIN_ID")) {
                            bhkVar = new duu();
                        } else {
                            bhkVar = ojqVar.b;
                            if (bhkVar == null) {
                                throw new MapboxConfigurationException("Custom non Mapbox plugins must have non-null `instance` parameter!");
                            }
                        }
                        createPlugin(mapView, new ljq(ojqVar.a, bhkVar));
                        if (ojqVar instanceof mjq) {
                            if (bhkVar instanceof m04) {
                                getMapboxMapDeprecated().setCameraAnimationsPlugin$maps_sdk_release((m04) bhkVar);
                            } else if (bhkVar instanceof tke) {
                                getMapboxMapDeprecated().setGesturesPlugin$maps_sdk_release((tke) bhkVar);
                            }
                        }
                        break;
                    case 876236958:
                        if (str.equals("MAPBOX_VIEWPORT_PLUGIN_ID")) {
                            bhkVar = new fo20();
                        } else {
                            bhkVar = ojqVar.b;
                            if (bhkVar == null) {
                                throw new MapboxConfigurationException("Custom non Mapbox plugins must have non-null `instance` parameter!");
                            }
                        }
                        createPlugin(mapView, new ljq(ojqVar.a, bhkVar));
                        if (ojqVar instanceof mjq) {
                            if (bhkVar instanceof m04) {
                                getMapboxMapDeprecated().setCameraAnimationsPlugin$maps_sdk_release((m04) bhkVar);
                            } else if (bhkVar instanceof tke) {
                                getMapboxMapDeprecated().setGesturesPlugin$maps_sdk_release((tke) bhkVar);
                            }
                        }
                        break;
                    case 962011255:
                        if (str.equals("MAPBOX_ATTRIBUTION_PLUGIN_ID")) {
                            bhkVar = new hc2();
                        } else {
                            bhkVar = ojqVar.b;
                            if (bhkVar == null) {
                                throw new MapboxConfigurationException("Custom non Mapbox plugins must have non-null `instance` parameter!");
                            }
                        }
                        createPlugin(mapView, new ljq(ojqVar.a, bhkVar));
                        if (ojqVar instanceof mjq) {
                            if (bhkVar instanceof m04) {
                                getMapboxMapDeprecated().setCameraAnimationsPlugin$maps_sdk_release((m04) bhkVar);
                            } else if (bhkVar instanceof tke) {
                                getMapboxMapDeprecated().setGesturesPlugin$maps_sdk_release((tke) bhkVar);
                            }
                        }
                        break;
                    case 1272100549:
                        if (str.equals("MAPBOX_MAP_OVERLAY_PLUGIN_ID")) {
                            bhkVar = new h7k();
                        } else {
                            bhkVar = ojqVar.b;
                            if (bhkVar == null) {
                                throw new MapboxConfigurationException("Custom non Mapbox plugins must have non-null `instance` parameter!");
                            }
                        }
                        createPlugin(mapView, new ljq(ojqVar.a, bhkVar));
                        if (ojqVar instanceof mjq) {
                            if (bhkVar instanceof m04) {
                                getMapboxMapDeprecated().setCameraAnimationsPlugin$maps_sdk_release((m04) bhkVar);
                            } else if (bhkVar instanceof tke) {
                                getMapboxMapDeprecated().setGesturesPlugin$maps_sdk_release((tke) bhkVar);
                            }
                        }
                        break;
                    case 1380638813:
                        if (str.equals("MAPBOX_CAMERA_PLUGIN_ID")) {
                            bhkVar = new z04();
                        } else {
                            bhkVar = ojqVar.b;
                            if (bhkVar == null) {
                                throw new MapboxConfigurationException("Custom non Mapbox plugins must have non-null `instance` parameter!");
                            }
                        }
                        createPlugin(mapView, new ljq(ojqVar.a, bhkVar));
                        if (ojqVar instanceof mjq) {
                            if (bhkVar instanceof m04) {
                                getMapboxMapDeprecated().setCameraAnimationsPlugin$maps_sdk_release((m04) bhkVar);
                            } else if (bhkVar instanceof tke) {
                                getMapboxMapDeprecated().setGesturesPlugin$maps_sdk_release((tke) bhkVar);
                            }
                        }
                        break;
                    case 1896827019:
                        if (str.equals("MAPBOX_LOCATION_COMPONENT_PLUGIN_ID")) {
                            bhkVar = new b9j();
                        } else {
                            bhkVar = ojqVar.b;
                            if (bhkVar == null) {
                                throw new MapboxConfigurationException("Custom non Mapbox plugins must have non-null `instance` parameter!");
                            }
                        }
                        createPlugin(mapView, new ljq(ojqVar.a, bhkVar));
                        if (ojqVar instanceof mjq) {
                            if (bhkVar instanceof m04) {
                                getMapboxMapDeprecated().setCameraAnimationsPlugin$maps_sdk_release((m04) bhkVar);
                            } else if (bhkVar instanceof tke) {
                                getMapboxMapDeprecated().setGesturesPlugin$maps_sdk_release((tke) bhkVar);
                            }
                        }
                        break;
                    default:
                        bhkVar = ojqVar.b;
                        if (bhkVar == null) {
                            throw new MapboxConfigurationException("Custom non Mapbox plugins must have non-null `instance` parameter!");
                        }
                        createPlugin(mapView, new ljq(ojqVar.a, bhkVar));
                        if (ojqVar instanceof mjq) {
                            if (bhkVar instanceof m04) {
                                getMapboxMapDeprecated().setCameraAnimationsPlugin$maps_sdk_release((m04) bhkVar);
                            } else if (bhkVar instanceof tke) {
                                getMapboxMapDeprecated().setGesturesPlugin$maps_sdk_release((tke) bhkVar);
                            }
                        }
                        break;
                }
            } catch (InvalidViewPluginHostException unused) {
                MapboxLogger.logI(TAG, String.format(VIEW_HIERARCHY_MISSING_TEMPLATE, Arrays.copyOf(new Object[]{ojqVar}, 1)));
            } catch (NoClassDefFoundError unused2) {
                MapboxLogger.logI(TAG, String.format(PLUGIN_MISSING_TEMPLATE, Arrays.copyOf(new Object[]{ojqVar.a}, 1)));
            }
        }
    }

    public final void onAttachedToWindow$maps_sdk_release(MapView mapView) {
        mapView.getClass();
        i9k i9kVar = this.pluginRegistry;
        i9kVar.getClass();
        if (i9kVar.i != null) {
            al20 al20Var = new al20(mapView);
            MapboxLogger.logD("MapboxLifecyclePlugin", "registerLifecycleObserver is called");
            ahk ahkVar = new ahk(mapView);
            mapView.getContext().registerComponentCallbacks(ahkVar);
            al20Var.c.a(new zgk(mapView, al20Var, mapView, ahkVar));
        }
    }

    @Override // com.mapbox.maps.MapboxLifecycleObserver
    public void onDestroy() {
        LifecycleState lifecycleState = this.lifecycleState;
        LifecycleState lifecycleState2 = LifecycleState.STATE_DESTROYED;
        if (lifecycleState == lifecycleState2) {
            return;
        }
        this.lifecycleState = lifecycleState2;
        al6.Z(this.lifecycleScope, null);
        Iterator it = this.pluginRegistry.d.entrySet().iterator();
        while (it.hasNext()) {
            ((d9k) ((java.util.Map.Entry) it.next()).getValue()).c();
        }
        this.nativeObserver.onDestroy();
        this.renderer.onDestroy();
        getMapboxMapDeprecated().onDestroy$maps_sdk_release();
        this.style = null;
    }

    @Override // com.mapbox.maps.MapControllable
    public boolean onGenericMotionEvent(MotionEvent event) {
        event.getClass();
        i9k i9kVar = this.pluginRegistry;
        i9kVar.getClass();
        Iterator it = i9kVar.f.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                fle fleVar = (fle) ((tke) it.next());
                fleVar.getClass();
                if ((event.getSource() & 2) == 2 && event.getActionMasked() == 8 && fleVar.V.c) {
                    m04 m04Var = fleVar.l;
                    if (m04Var == null) {
                        Intrinsics.l("cameraAnimationsPlugin");
                        throw null;
                    }
                    ((z04) m04Var).a(CollectionsKt.M0(fleVar.m));
                    float axisValue = event.getAxisValue(9);
                    MapboxMap mapboxMap = fleVar.j;
                    if (mapboxMap == null) {
                        Intrinsics.l("mapCameraManagerDelegate");
                        throw null;
                    }
                    double zoom = mapboxMap.getCameraState().getZoom();
                    m04 m04Var2 = fleVar.l;
                    if (m04Var2 == null) {
                        Intrinsics.l("cameraAnimationsPlugin");
                        throw null;
                    }
                    ScreenCoordinate screenCoordinateH = ((z04) m04Var2).h();
                    ScreenCoordinate screenCoordinateS = cb60.s(event);
                    if (fleVar.l == null) {
                        Intrinsics.l("cameraAnimationsPlugin");
                        throw null;
                    }
                    double dLog = (Math.log(axisValue) / c76.b) + zoom;
                    m04 m04Var3 = fleVar.l;
                    if (m04Var3 == null) {
                        Intrinsics.l("cameraAnimationsPlugin");
                        throw null;
                    }
                    CameraOptions cameraOptionsBuild = new CameraOptions.Builder().anchor(screenCoordinateS).zoom(Double.valueOf(dLog)).build();
                    cameraOptionsBuild.getClass();
                    ((z04) m04Var3).d(cameraOptionsBuild, fle.W, null);
                    m04 m04Var4 = fleVar.l;
                    if (m04Var4 == null) {
                        Intrinsics.l("cameraAnimationsPlugin");
                        throw null;
                    }
                    ((z04) m04Var4).l(screenCoordinateH);
                } else if (z) {
                }
                z = true;
            }
            return z;
        }
    }

    @Override // com.mapbox.maps.MapboxLifecycleObserver
    public void onLowMemory() {
        getMapboxMapDeprecated().reduceMemoryUse();
    }

    @Override // com.mapbox.maps.MapboxLifecycleObserver
    public void onResume() {
        this.renderer.onResume();
    }

    @Override // com.mapbox.maps.MapControllable
    public void onSizeChanged(int w, int h) {
        this.nativeMap.setSizeSet$maps_sdk_release(false);
        this.renderer.queueRenderEvent(new vtj(this, w, h, (byte) 0));
        i9k i9kVar = this.pluginRegistry;
        i9kVar.getClass();
        i9kVar.c = new Pair(Integer.valueOf(w), Integer.valueOf(h));
        Iterator it = i9kVar.h.iterator();
        while (it.hasNext()) {
            ((dbk) it.next()).onSizeChanged(w, h);
        }
    }

    @Override // com.mapbox.maps.MapboxLifecycleObserver
    public void onStart() {
        String styleUri;
        LifecycleState lifecycleState = this.lifecycleState;
        LifecycleState lifecycleState2 = LifecycleState.STATE_STARTED;
        if (lifecycleState == lifecycleState2) {
            return;
        }
        this.lifecycleState = lifecycleState2;
        Style styleDeprecated = getMapboxMapDeprecated().getStyleDeprecated();
        if (styleDeprecated != null && styleDeprecated != this.style) {
            this.style = styleDeprecated;
            i9k i9kVar = this.pluginRegistry;
            i9kVar.getClass();
            Iterator it = i9kVar.g.iterator();
            while (it.hasNext()) {
                ((bck) it.next()).a(styleDeprecated);
            }
        }
        NativeObserver nativeObserver = this.nativeObserver;
        this.cancelableSubscriberSet.add(NativeObserver.subscribeCameraChangedCoalesced$default(nativeObserver, this.cameraChangedCoalescedCallback, null, 2, null));
        this.cancelableSubscriberSet.add(NativeObserver.subscribeStyleDataLoaded$default(nativeObserver, this.styleDataLoadedCallback, null, null, 6, null));
        this.renderer.onStart();
        if (!getMapboxMapDeprecated().getIsStyleLoadInitiated() && (styleUri = this.mapInitOptions.getStyleUri()) != null) {
            MapboxMap.loadStyle$default(getMapboxMapDeprecated(), styleUri, (Style.OnStyleLoaded) null, 2, (Object) null);
        }
        this.pluginRegistry.b(g9k.STARTED);
    }

    @Override // com.mapbox.maps.MapboxLifecycleObserver
    public void onStop() {
        LifecycleState lifecycleState = this.lifecycleState;
        LifecycleState lifecycleState2 = LifecycleState.STATE_STOPPED;
        if (lifecycleState == lifecycleState2) {
            return;
        }
        this.lifecycleState = lifecycleState2;
        Iterator<T> it = this.cancelableSubscriberSet.iterator();
        while (it.hasNext()) {
            ((Cancelable) it.next()).cancel();
        }
        this.cancelableSubscriberSet.clear();
        this.renderer.onStop();
        this.pluginRegistry.b(g9k.STOPPED);
        MapProvider.INSTANCE.flushPendingEvents();
    }

    @Override // com.mapbox.maps.MapControllable
    public boolean onTouchEvent(MotionEvent event) {
        boolean z;
        event.getClass();
        Iterator it = this.pluginRegistry.f.iterator();
        while (true) {
            boolean z2 = false;
            while (it.hasNext()) {
                fle fleVar = (fle) ((tke) it.next());
                ArrayList arrayList = fleVar.Q;
                Handler handler = fleVar.T;
                if (event.getButtonState() == 0 || event.getButtonState() == 1) {
                    if (event.getActionMasked() == 0) {
                        handler.removeCallbacksAndMessages(null);
                        fleVar.Q.clear();
                        fleVar.o(fleVar.O);
                        fleVar.o(fleVar.P);
                    }
                    dr5 dr5Var = fleVar.d;
                    if (dr5Var == null) {
                        Intrinsics.l("gesturesManager");
                        throw null;
                    }
                    z = false;
                    for (h33 h33Var : (CopyOnWriteArrayList) dr5Var.b) {
                        MotionEvent motionEvent = h33Var.e;
                        if (motionEvent != null) {
                            motionEvent.recycle();
                            h33Var.e = null;
                        }
                        MotionEvent motionEvent2 = h33Var.d;
                        if (motionEvent2 != null) {
                            h33Var.e = MotionEvent.obtain(motionEvent2);
                            h33Var.d.recycle();
                            h33Var.d = null;
                        }
                        MotionEvent motionEventObtain = MotionEvent.obtain(event);
                        h33Var.d = motionEventObtain;
                        h33Var.f = motionEventObtain.getEventTime() - h33Var.d.getDownTime();
                        if (h33Var.a(event)) {
                            z = true;
                        }
                    }
                    int actionMasked = event.getActionMasked();
                    if (actionMasked == 1) {
                        fleVar.j();
                        CoreGesturesHandler coreGesturesHandler = fleVar.S;
                        if (coreGesturesHandler == null) {
                            Intrinsics.l("coreGesturesHandler");
                            throw null;
                        }
                        coreGesturesHandler.notifyCoreTouchEnded();
                        if (!arrayList.isEmpty()) {
                            handler.removeCallbacksAndMessages(null);
                            m04 m04Var = fleVar.l;
                            if (m04Var == null) {
                                Intrinsics.l("cameraAnimationsPlugin");
                                throw null;
                            }
                            Object[] array = arrayList.toArray(new ValueAnimator[0]);
                            array.getClass();
                            ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) array;
                            ((z04) m04Var).k((ValueAnimator[]) Arrays.copyOf(valueAnimatorArr, valueAnimatorArr.length));
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                ((ValueAnimator) it2.next()).start();
                            }
                            arrayList.clear();
                        }
                    } else if (actionMasked == 3) {
                        arrayList.clear();
                        CoreGesturesHandler coreGesturesHandler2 = fleVar.S;
                        if (coreGesturesHandler2 == null) {
                            Intrinsics.l("coreGesturesHandler");
                            throw null;
                        }
                        coreGesturesHandler2.notifyCoreTouchEnded();
                        fleVar.j();
                    } else if (actionMasked == 5) {
                        fleVar.j();
                    }
                } else {
                    z = false;
                }
                if (z || z2) {
                    z2 = true;
                }
            }
            return z2;
        }
    }

    @Override // com.mapbox.maps.MapControllable
    public void queueEvent(Runnable event, boolean needRender) {
        event.getClass();
        MapboxRenderer mapboxRenderer = this.renderer;
        if (needRender) {
            mapboxRenderer.queueRenderEvent(event);
        } else {
            mapboxRenderer.queueNonRenderEvent(event);
        }
    }

    public final void removePlugin(String id) {
        id.getClass();
        i9k i9kVar = this.pluginRegistry;
        i9kVar.getClass();
        LinkedHashMap linkedHashMap = i9kVar.d;
        d9k d9kVar = (d9k) linkedHashMap.get(id);
        if (d9kVar instanceof grj) {
            i9kVar.e.remove(d9kVar);
        } else if (d9kVar instanceof tke) {
            i9kVar.f.remove(d9kVar);
        } else if (d9kVar instanceof bck) {
            i9kVar.g.remove(d9kVar);
        } else if (d9kVar instanceof dbk) {
            i9kVar.h.remove(d9kVar);
        } else if (d9kVar instanceof bhk) {
            i9kVar.i = null;
        }
        if (d9kVar != null) {
            d9kVar.c();
        }
        linkedHashMap.remove(id);
        MapboxLogger.logI("MapPluginRegistry", "Removed plugin: " + id + " from the Map.");
    }

    @Override // com.mapbox.maps.MapControllable
    public void removeRendererSetupErrorListener(RendererSetupErrorListener rendererSetupErrorListener) {
        rendererSetupErrorListener.getClass();
        this.renderer.getRenderThread$maps_sdk_release().getRenderHandlerThread().post(new utj(this, rendererSetupErrorListener, (byte) 1));
    }

    @Override // com.mapbox.maps.MapControllable
    public boolean removeWidget(Widget widget) {
        widget.getClass();
        boolean zRemoveWidget = this.renderer.getRenderThread$maps_sdk_release().removeWidget(widget);
        if (zRemoveWidget) {
            this.renderer.scheduleRepaint();
        }
        return zRemoveWidget;
    }

    public final void setLifecycleState$maps_sdk_release(LifecycleState lifecycleState) {
        lifecycleState.getClass();
        this.lifecycleState = lifecycleState;
    }

    @Override // com.mapbox.maps.MapControllable
    public void setMaximumFps(int fps) {
        this.renderer.setMaximumFps(fps);
    }

    @Override // com.mapbox.maps.MapControllable
    public void setOnFpsChangedListener(OnFpsChangedListener listener) {
        listener.getClass();
        this.renderer.setOnFpsChangedListener(listener);
    }

    @Override // com.mapbox.maps.MapControllable
    public void setRenderThreadStatsRecorder(RenderThreadStatsRecorder renderThreadStatsRecorder) {
        renderThreadStatsRecorder.getClass();
        this.renderer.getRenderThread$maps_sdk_release().setRenderThreadStatsRecorder$maps_sdk_release(renderThreadStatsRecorder);
    }

    public final void setScreenRefreshRate$maps_sdk_release(int refreshRate) {
        if (refreshRate > 0) {
            this.renderer.getRenderThread$maps_sdk_release().setScreenRefreshRate(refreshRate);
            return;
        }
        MapboxLogger.logW(TAG, "Invalid refresh rate " + refreshRate + ". It must be positive!");
    }

    @Override // com.mapbox.maps.MapControllable
    public void snapshot(MapView.OnSnapshotReady listener) {
        listener.getClass();
        this.renderer.snapshot(listener);
    }

    /* JADX INFO: renamed from: com.mapbox.maps.MapController$addWidget$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class AnonymousClass1 extends unh implements Function0<Unit> {
        public AnonymousClass1() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m345invoke() {
            MapController.this.getRenderer().scheduleRepaint();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m345invoke();
            return Unit.a;
        }
    }

    @Override // com.mapbox.maps.MapControllable
    public Bitmap snapshot() {
        return this.renderer.snapshot();
    }

    private static /* synthetic */ void getCameraChangedCoalescedCallback$annotations() {
    }

    public static /* synthetic */ void getLifecycleState$maps_sdk_release$annotations() {
    }

    public MapController(MapboxRenderer mapboxRenderer, NativeObserver nativeObserver, MapInitOptions mapInitOptions, ContextMode contextMode, NativeMapImpl nativeMapImpl, MapboxMap mapboxMap, i9k i9kVar, StyleDataLoadedCallback styleDataLoadedCallback) {
        mapboxRenderer.getClass();
        nativeObserver.getClass();
        mapInitOptions.getClass();
        nativeMapImpl.getClass();
        mapboxMap.getClass();
        i9kVar.getClass();
        styleDataLoadedCallback.getClass();
        this.cancelableSubscriberSet = new CopyOnWriteArraySet<>();
        yrx yrxVarF = ln1.f();
        pi9 pi9Var = pi9.a;
        mj6 mj6VarJ = al6.J(f.d(yrxVarF, boj.a.e));
        this.lifecycleScope = new mj6(mj6VarJ.b.plus(new oo6("MapControllerLifecycleScope")));
        this.lifecycleState = LifecycleState.STATE_STOPPED;
        this.renderer = mapboxRenderer;
        this.nativeObserver = nativeObserver;
        this.mapInitOptions = mapInitOptions;
        this.contextMode = contextMode;
        this.nativeMap = nativeMapImpl;
        this._mapboxMap = mapboxMap;
        this.pluginRegistry = i9kVar;
        this.cameraChangedCoalescedCallback = new api(i9kVar, (byte) 12);
        this.styleDataLoadedCallback = styleDataLoadedCallback;
    }
}
