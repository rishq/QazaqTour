package com.google.android.filament.utils;

import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import com.google.android.filament.Camera;
import com.google.android.filament.Colors;
import com.google.android.filament.Engine;
import com.google.android.filament.EntityManager;
import com.google.android.filament.Fence;
import com.google.android.filament.LightManager;
import com.google.android.filament.RenderableManager;
import com.google.android.filament.Renderer;
import com.google.android.filament.Scene;
import com.google.android.filament.SwapChain;
import com.google.android.filament.TransformManager;
import com.google.android.filament.Viewport;
import com.google.android.filament.android.DisplayHelper;
import com.google.android.filament.android.UiHelper;
import com.google.android.filament.gltfio.Animator;
import com.google.android.filament.gltfio.AssetLoader;
import com.google.android.filament.gltfio.FilamentAsset;
import com.google.android.filament.gltfio.MaterialProvider;
import com.google.android.filament.gltfio.ResourceLoader;
import com.google.android.filament.gltfio.UbershaderProvider;
import defpackage.al6;
import defpackage.boj;
import defpackage.cls;
import defpackage.hzg;
import defpackage.k530;
import defpackage.ln1;
import defpackage.lwx;
import defpackage.m7h;
import defpackage.pf8;
import defpackage.pi9;
import defpackage.to6;
import defpackage.vo6;
import defpackage.w52;
import defpackage.yn8;
import java.nio.Buffer;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\b\n\u0018\u0000 \u0096\u00012\u00020\u0001:\u0004\u0097\u0001\u0096\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B1\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fB1\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0015¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00100\u0015¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u00122\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0012¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0012¢\u0006\u0004\b!\u0010 J\u0015\u0010$\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0015\u0010(\u001a\u00020\u00122\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u001f\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020*2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u00122\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00122\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b3\u00104J,\u00105\u001a\u00020\u00122\u0006\u00100\u001a\u00020/2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00100\u0015H\u0082@¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0012H\u0002¢\u0006\u0004\b7\u0010 J\u0017\u00108\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b8\u00109R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010:\u001a\u0004\b;\u0010<R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010=R(\u00100\u001a\u0004\u0018\u00010/2\b\u0010>\u001a\u0004\u0018\u00010/8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b0\u0010?\u001a\u0004\b@\u0010AR(\u0010C\u001a\u0004\u0018\u00010B2\b\u0010>\u001a\u0004\u0018\u00010B8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\"\u0010G\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR*\u0010N\u001a\u00020M2\u0006\u0010>\u001a\u00020M8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR*\u0010T\u001a\u00020M2\u0006\u0010>\u001a\u00020M8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010O\u001a\u0004\bU\u0010Q\"\u0004\bV\u0010SR*\u0010W\u001a\u00020M2\u0006\u0010>\u001a\u00020M8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010O\u001a\u0004\bX\u0010Q\"\u0004\bY\u0010SR\u0017\u0010[\u001a\u00020Z8\u0006¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u0017\u0010+\u001a\u00020_8\u0006¢\u0006\f\n\u0004\b+\u0010`\u001a\u0004\ba\u0010bR\u0017\u0010d\u001a\u00020c8\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u0017\u0010i\u001a\u00020h8\u0006¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010lR\u001a\u0010n\u001a\u00020m8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bn\u0010o\u001a\u0004\bp\u0010qR\u0016\u0010s\u001a\u00020r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010u\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bu\u0010vR\u0016\u0010x\u001a\u00020w8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bx\u0010yR\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010zR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010{R\u0018\u0010}\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u001b\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001a\u0010\u0083\u0001\u001a\u00030\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001a\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001a\u0010\u0089\u0001\u001a\u00030\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0018\u0010\u008c\u0001\u001a\u00030\u008b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0018\u0010\u008f\u0001\u001a\u00030\u008e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0018\u0010\u0091\u0001\u001a\u00030\u008e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0090\u0001R\u0018\u0010\u0092\u0001\u001a\u00030\u008e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0090\u0001R\u001a\u0010\u0095\u0001\u001a\u00020M8F¢\u0006\u000e\u0012\u0005\b\u0094\u0001\u0010 \u001a\u0005\b\u0093\u0001\u0010Q¨\u0006\u0098\u0001"}, d2 = {"Lcom/google/android/filament/utils/ModelViewer;", "Landroid/view/View$OnTouchListener;", "Lcom/google/android/filament/Engine;", "engine", "Lcom/google/android/filament/android/UiHelper;", "uiHelper", "<init>", "(Lcom/google/android/filament/Engine;Lcom/google/android/filament/android/UiHelper;)V", "Landroid/view/SurfaceView;", "surfaceView", "Lcom/google/android/filament/utils/Manipulator;", "manipulator", "(Landroid/view/SurfaceView;Lcom/google/android/filament/Engine;Lcom/google/android/filament/android/UiHelper;Lcom/google/android/filament/utils/Manipulator;)V", "Landroid/view/TextureView;", "textureView", "(Landroid/view/TextureView;Lcom/google/android/filament/Engine;Lcom/google/android/filament/android/UiHelper;Lcom/google/android/filament/utils/Manipulator;)V", "Ljava/nio/Buffer;", "buffer", "", "loadModelGlb", "(Ljava/nio/Buffer;)V", "Lkotlin/Function1;", "", "callback", "loadModelGltf", "(Ljava/nio/Buffer;Lkotlin/jvm/functions/Function1;)V", "loadModelGltfAsync", "Lcom/google/android/filament/utils/Float3;", "centerPoint", "transformToUnitCube", "(Lcom/google/android/filament/utils/Float3;)V", "clearRootTransform", "()V", "destroyModel", "", "frameTimeNanos", "render", "(J)V", "Landroid/view/MotionEvent;", "event", "onTouchEvent", "(Landroid/view/MotionEvent;)V", "Landroid/view/View;", "view", "", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "Lcom/google/android/filament/gltfio/FilamentAsset;", "asset", "populateScene", "(Lcom/google/android/filament/gltfio/FilamentAsset;)V", "addDetachListener", "(Landroid/view/View;)V", "fetchResources", "(Lcom/google/android/filament/gltfio/FilamentAsset;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCameraProjection", "synchronizePendingFrames", "(Lcom/google/android/filament/Engine;)V", "Lcom/google/android/filament/Engine;", "getEngine", "()Lcom/google/android/filament/Engine;", "Lcom/google/android/filament/android/UiHelper;", "value", "Lcom/google/android/filament/gltfio/FilamentAsset;", "getAsset", "()Lcom/google/android/filament/gltfio/FilamentAsset;", "Lcom/google/android/filament/gltfio/Animator;", "animator", "Lcom/google/android/filament/gltfio/Animator;", "getAnimator", "()Lcom/google/android/filament/gltfio/Animator;", "normalizeSkinningWeights", "Z", "getNormalizeSkinningWeights", "()Z", "setNormalizeSkinningWeights", "(Z)V", "", "cameraFocalLength", "F", "getCameraFocalLength", "()F", "setCameraFocalLength", "(F)V", "cameraNear", "getCameraNear", "setCameraNear", "cameraFar", "getCameraFar", "setCameraFar", "Lcom/google/android/filament/Scene;", "scene", "Lcom/google/android/filament/Scene;", "getScene", "()Lcom/google/android/filament/Scene;", "Lcom/google/android/filament/View;", "Lcom/google/android/filament/View;", "getView", "()Lcom/google/android/filament/View;", "Lcom/google/android/filament/Camera;", "camera", "Lcom/google/android/filament/Camera;", "getCamera", "()Lcom/google/android/filament/Camera;", "Lcom/google/android/filament/Renderer;", "renderer", "Lcom/google/android/filament/Renderer;", "getRenderer", "()Lcom/google/android/filament/Renderer;", "", "light", "I", "getLight", "()I", "Lcom/google/android/filament/android/DisplayHelper;", "displayHelper", "Lcom/google/android/filament/android/DisplayHelper;", "cameraManipulator", "Lcom/google/android/filament/utils/Manipulator;", "Lcom/google/android/filament/utils/GestureDetector;", "gestureDetector", "Lcom/google/android/filament/utils/GestureDetector;", "Landroid/view/SurfaceView;", "Landroid/view/TextureView;", "Lm7h;", "fetchResourcesJob", "Lm7h;", "Lcom/google/android/filament/SwapChain;", "swapChain", "Lcom/google/android/filament/SwapChain;", "Lcom/google/android/filament/gltfio/AssetLoader;", "assetLoader", "Lcom/google/android/filament/gltfio/AssetLoader;", "Lcom/google/android/filament/gltfio/MaterialProvider;", "materialProvider", "Lcom/google/android/filament/gltfio/MaterialProvider;", "Lcom/google/android/filament/gltfio/ResourceLoader;", "resourceLoader", "Lcom/google/android/filament/gltfio/ResourceLoader;", "", "readyRenderables", "[I", "", "eyePos", "[D", "target", "upward", "getProgress", "getProgress$annotations", "progress", "Companion", "SurfaceCallback", "filament-utils-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ModelViewer implements View.OnTouchListener {
    private static final Float3 kDefaultObjectPosition = new Float3(0.0f, 0.0f, -4.0f);
    private Animator animator;
    private FilamentAsset asset;
    private AssetLoader assetLoader;
    private final Camera camera;
    private float cameraFar;
    private float cameraFocalLength;
    private Manipulator cameraManipulator;
    private float cameraNear;
    private DisplayHelper displayHelper;
    private final Engine engine;
    private final double[] eyePos;
    private m7h fetchResourcesJob;
    private GestureDetector gestureDetector;
    private final int light;
    private MaterialProvider materialProvider;
    private boolean normalizeSkinningWeights;
    private final int[] readyRenderables;
    private final Renderer renderer;
    private ResourceLoader resourceLoader;
    private final Scene scene;
    private SurfaceView surfaceView;
    private SwapChain swapChain;
    private final double[] target;
    private TextureView textureView;
    private final UiHelper uiHelper;
    private final double[] upward;
    private final com.google.android.filament.View view;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¨\u0006\r"}, d2 = {"Lcom/google/android/filament/utils/ModelViewer$SurfaceCallback;", "Lcom/google/android/filament/android/UiHelper$RendererCallback;", "<init>", "(Lcom/google/android/filament/utils/ModelViewer;)V", "onNativeWindowChanged", "", "surface", "Landroid/view/Surface;", "onDetachedFromSurface", "onResized", "width", "", "height", "filament-utils-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class SurfaceCallback implements UiHelper.RendererCallback {
        public SurfaceCallback() {
        }

        @Override // com.google.android.filament.android.UiHelper.RendererCallback
        public void onDetachedFromSurface() {
            DisplayHelper displayHelper = ModelViewer.this.displayHelper;
            if (displayHelper == null) {
                Intrinsics.l("displayHelper");
                throw null;
            }
            displayHelper.detach();
            SwapChain swapChain = ModelViewer.this.swapChain;
            if (swapChain != null) {
                ModelViewer modelViewer = ModelViewer.this;
                modelViewer.getEngine().destroySwapChain(swapChain);
                modelViewer.getEngine().flushAndWait();
                modelViewer.swapChain = null;
            }
        }

        @Override // com.google.android.filament.android.UiHelper.RendererCallback
        public void onNativeWindowChanged(Surface surface) {
            surface.getClass();
            SwapChain swapChain = ModelViewer.this.swapChain;
            if (swapChain != null) {
                ModelViewer.this.getEngine().destroySwapChain(swapChain);
            }
            ModelViewer modelViewer = ModelViewer.this;
            modelViewer.swapChain = modelViewer.getEngine().createSwapChain(surface);
            SurfaceView surfaceView = ModelViewer.this.surfaceView;
            if (surfaceView != null) {
                ModelViewer modelViewer2 = ModelViewer.this;
                DisplayHelper displayHelper = modelViewer2.displayHelper;
                if (displayHelper == null) {
                    Intrinsics.l("displayHelper");
                    throw null;
                }
                displayHelper.attach(modelViewer2.getRenderer(), surfaceView.getDisplay());
            }
            TextureView textureView = ModelViewer.this.textureView;
            if (textureView != null) {
                ModelViewer modelViewer3 = ModelViewer.this;
                DisplayHelper displayHelper2 = modelViewer3.displayHelper;
                if (displayHelper2 != null) {
                    displayHelper2.attach(modelViewer3.getRenderer(), textureView.getDisplay());
                } else {
                    Intrinsics.l("displayHelper");
                    throw null;
                }
            }
        }

        @Override // com.google.android.filament.android.UiHelper.RendererCallback
        public void onResized(int width, int height) {
            ModelViewer.this.getView().setViewport(new Viewport(0, 0, width, height));
            Manipulator manipulator = ModelViewer.this.cameraManipulator;
            if (manipulator == null) {
                Intrinsics.l("cameraManipulator");
                throw null;
            }
            manipulator.setViewport(width, height);
            ModelViewer.this.updateCameraProjection();
            ModelViewer modelViewer = ModelViewer.this;
            modelViewer.synchronizePendingFrames(modelViewer.getEngine());
        }
    }

    /* JADX INFO: renamed from: com.google.android.filament.utils.ModelViewer$fetchResources$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 0, 0})
    @pf8(c = "com.google.android.filament.utils.ModelViewer$fetchResources$2", f = "ModelViewer.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        final /* synthetic */ FilamentAsset $asset;
        final /* synthetic */ HashMap<String, Buffer> $items;
        int label;
        final /* synthetic */ ModelViewer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(HashMap<String, Buffer> map, ModelViewer modelViewer, FilamentAsset filamentAsset, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$items = map;
            this.this$0 = modelViewer;
            this.$asset = filamentAsset;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$items, this.this$0, this.$asset, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            for (Map.Entry<String, Buffer> entry : this.$items.entrySet()) {
                this.this$0.resourceLoader.addResourceData(entry.getKey(), entry.getValue());
            }
            this.this$0.resourceLoader.asyncBeginLoad(this.$asset);
            this.this$0.animator = this.$asset.getInstance().getAnimator();
            this.$asset.releaseSourceData();
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.google.android.filament.utils.ModelViewer$loadModelGltfAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 0, 0})
    @pf8(c = "com.google.android.filament.utils.ModelViewer$loadModelGltfAsync$1", f = "ModelViewer.kt", l = {231}, m = "invokeSuspend")
    public static final class C02991 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<String, Buffer> $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C02991(Function1<? super String, ? extends Buffer> function1, Continuation<? super C02991> continuation) {
            super(2, continuation);
            this.$callback = function1;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ModelViewer.this.new C02991(this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((C02991) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                ModelViewer modelViewer = ModelViewer.this;
                FilamentAsset asset = modelViewer.getAsset();
                asset.getClass();
                Function1<String, Buffer> function1 = this.$callback;
                this.label = 1;
                if (modelViewer.fetchResources(asset, function1, this) == vo6Var) {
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
    }

    public ModelViewer(Engine engine, UiHelper uiHelper) {
        engine.getClass();
        uiHelper.getClass();
        this.engine = engine;
        this.uiHelper = uiHelper;
        this.normalizeSkinningWeights = true;
        this.cameraFocalLength = 28.0f;
        this.cameraNear = 0.05f;
        this.cameraFar = 1000.0f;
        this.readyRenderables = new int[128];
        this.eyePos = new double[3];
        this.target = new double[3];
        this.upward = new double[3];
        this.renderer = engine.createRenderer();
        Scene sceneCreateScene = engine.createScene();
        this.scene = sceneCreateScene;
        Camera cameraCreateCamera = engine.createCamera(engine.getEntityManager().create());
        cameraCreateCamera.getClass();
        cameraCreateCamera.setExposure(16.0f, 0.008f, 100.0f);
        this.camera = cameraCreateCamera;
        com.google.android.filament.View viewCreateView = engine.createView();
        this.view = viewCreateView;
        viewCreateView.setScene(sceneCreateScene);
        viewCreateView.setCamera(cameraCreateCamera);
        UbershaderProvider ubershaderProvider = new UbershaderProvider(engine);
        this.materialProvider = ubershaderProvider;
        this.assetLoader = new AssetLoader(engine, ubershaderProvider, EntityManager.get());
        this.resourceLoader = new ResourceLoader(engine, this.normalizeSkinningWeights);
        int iCreate = EntityManager.get().create();
        this.light = iCreate;
        float[] fArrCct = Colors.cct(6500.0f);
        fArrCct.getClass();
        new LightManager.Builder(LightManager.Type.DIRECTIONAL).color(fArrCct[0], fArrCct[1], fArrCct[2]).intensity(100000.0f).direction(0.0f, -1.0f, 0.0f).castShadows(true).build(engine, iCreate);
        sceneCreateScene.addEntity(iCreate);
    }

    private final void addDetachListener(View view) {
        view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.google.android.filament.utils.ModelViewer.addDetachListener.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View v) {
                v.getClass();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View v) {
                v.getClass();
                ModelViewer.this.uiHelper.detach();
                ModelViewer.this.destroyModel();
                ModelViewer.this.assetLoader.destroy();
                ModelViewer.this.materialProvider.destroyMaterials();
                ModelViewer.this.materialProvider.destroy();
                ModelViewer.this.resourceLoader.destroy();
                ModelViewer.this.getEngine().destroyEntity(ModelViewer.this.getLight());
                ModelViewer.this.getEngine().destroyRenderer(ModelViewer.this.getRenderer());
                ModelViewer.this.getEngine().destroyView(ModelViewer.this.getView());
                ModelViewer.this.getEngine().destroyScene(ModelViewer.this.getScene());
                ModelViewer.this.getEngine().destroyCameraComponent(ModelViewer.this.getCamera().getEntity());
                EntityManager.get().destroy(ModelViewer.this.getCamera().getEntity());
                EntityManager.get().destroy(ModelViewer.this.getLight());
                ModelViewer.this.getEngine().destroy();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchResources(FilamentAsset filamentAsset, Function1<? super String, ? extends Buffer> function1, Continuation<? super Unit> continuation) {
        HashMap map = new HashMap();
        String[] resourceUris = filamentAsset.getResourceUris();
        resourceUris.getClass();
        for (String str : resourceUris) {
            str.getClass();
            map.put(str, function1.invoke(str));
        }
        pi9 pi9Var = pi9.a;
        Object objK0 = ln1.K0(boj.a, new AnonymousClass2(map, this, filamentAsset, null), continuation);
        return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
    }

    private final void populateScene(FilamentAsset asset) {
        RenderableManager renderableManager = this.engine.getRenderableManager();
        renderableManager.getClass();
        cls clsVar = new cls();
        while (populateScene$lambda$9(clsVar, asset, this)) {
            int i = clsVar.b;
            for (int i2 = 0; i2 < i; i2++) {
                renderableManager.setScreenSpaceContactShadows(renderableManager.getInstance(this.readyRenderables[i2]), true);
            }
            this.scene.addEntities(CollectionsKt.L0(w52.Q(clsVar.b, this.readyRenderables)));
        }
        this.scene.addEntities(asset.getLightEntities());
    }

    private static final boolean populateScene$lambda$9(cls clsVar, FilamentAsset filamentAsset, ModelViewer modelViewer) {
        int iPopRenderables = filamentAsset.popRenderables(modelViewer.readyRenderables);
        clsVar.b = iPopRenderables;
        return iPopRenderables != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void synchronizePendingFrames(Engine engine) {
        Fence fenceCreateFence = engine.createFence();
        fenceCreateFence.getClass();
        fenceCreateFence.wait(Fence.Mode.FLUSH, -1L);
        engine.destroyFence(fenceCreateFence);
    }

    public static /* synthetic */ void transformToUnitCube$default(ModelViewer modelViewer, Float3 float3, int i, Object obj) {
        if ((i & 1) != 0) {
            float3 = kDefaultObjectPosition;
        }
        modelViewer.transformToUnitCube(float3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateCameraProjection() {
        this.camera.setLensProjection(this.cameraFocalLength, ((double) this.view.getViewport().width) / ((double) this.view.getViewport().height), this.cameraNear, this.cameraFar);
    }

    public final void clearRootTransform() {
        FilamentAsset filamentAsset = this.asset;
        if (filamentAsset != null) {
            TransformManager transformManager = this.engine.getTransformManager();
            transformManager.getClass();
            transformManager.setTransform(transformManager.getInstance(filamentAsset.getRoot()), new Mat4((Float4) null, (Float4) null, (Float4) null, (Float4) null, 15, (DefaultConstructorMarker) null).toFloatArray());
        }
    }

    public final void destroyModel() {
        m7h m7hVar = this.fetchResourcesJob;
        if (m7hVar != null) {
            m7hVar.a(null);
        }
        this.resourceLoader.asyncCancelLoad();
        this.resourceLoader.evictResourceData();
        FilamentAsset filamentAsset = this.asset;
        if (filamentAsset != null) {
            this.scene.removeEntities(filamentAsset.getEntities());
            this.assetLoader.destroyAsset(filamentAsset);
            this.asset = null;
            this.animator = null;
        }
    }

    public final Animator getAnimator() {
        return this.animator;
    }

    public final FilamentAsset getAsset() {
        return this.asset;
    }

    public final Camera getCamera() {
        return this.camera;
    }

    public final float getCameraFar() {
        return this.cameraFar;
    }

    public final float getCameraFocalLength() {
        return this.cameraFocalLength;
    }

    public final float getCameraNear() {
        return this.cameraNear;
    }

    public final Engine getEngine() {
        return this.engine;
    }

    public final int getLight() {
        return this.light;
    }

    public final boolean getNormalizeSkinningWeights() {
        return this.normalizeSkinningWeights;
    }

    public final float getProgress() {
        return this.resourceLoader.asyncGetLoadProgress();
    }

    public final Renderer getRenderer() {
        return this.renderer;
    }

    public final Scene getScene() {
        return this.scene;
    }

    public final com.google.android.filament.View getView() {
        return this.view;
    }

    public final void loadModelGlb(Buffer buffer) {
        buffer.getClass();
        destroyModel();
        FilamentAsset filamentAssetCreateAsset = this.assetLoader.createAsset(buffer);
        this.asset = filamentAssetCreateAsset;
        if (filamentAssetCreateAsset != null) {
            this.resourceLoader.asyncBeginLoad(filamentAssetCreateAsset);
            this.animator = filamentAssetCreateAsset.getInstance().getAnimator();
            filamentAssetCreateAsset.releaseSourceData();
        }
    }

    public final void loadModelGltf(Buffer buffer, Function1<? super String, ? extends Buffer> callback) {
        buffer.getClass();
        callback.getClass();
        destroyModel();
        FilamentAsset filamentAssetCreateAsset = this.assetLoader.createAsset(buffer);
        this.asset = filamentAssetCreateAsset;
        if (filamentAssetCreateAsset != null) {
            for (String str : filamentAssetCreateAsset.getResourceUris()) {
                str.getClass();
                Buffer buffer2 = (Buffer) callback.invoke(str);
                if (buffer2 == null) {
                    this.asset = null;
                    return;
                }
                this.resourceLoader.addResourceData(str, buffer2);
            }
            this.resourceLoader.asyncBeginLoad(filamentAssetCreateAsset);
            this.animator = filamentAssetCreateAsset.getInstance().getAnimator();
            filamentAssetCreateAsset.releaseSourceData();
        }
    }

    public final void loadModelGltfAsync(Buffer buffer, Function1<? super String, ? extends Buffer> callback) {
        buffer.getClass();
        callback.getClass();
        destroyModel();
        this.asset = this.assetLoader.createAsset(buffer);
        pi9 pi9Var = pi9.a;
        this.fetchResourcesJob = ln1.f0(al6.J(yn8.b), null, null, new C02991(callback, null), 3);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent event) {
        view.getClass();
        event.getClass();
        onTouchEvent(event);
        return true;
    }

    public final void onTouchEvent(MotionEvent event) {
        event.getClass();
        GestureDetector gestureDetector = this.gestureDetector;
        if (gestureDetector != null) {
            gestureDetector.onTouchEvent(event);
        } else {
            Intrinsics.l("gestureDetector");
            throw null;
        }
    }

    public final void render(long frameTimeNanos) {
        if (this.uiHelper.isReadyToRender()) {
            this.resourceLoader.asyncUpdateLoad();
            FilamentAsset filamentAsset = this.asset;
            if (filamentAsset != null) {
                populateScene(filamentAsset);
            }
            Manipulator manipulator = this.cameraManipulator;
            if (manipulator == null) {
                Intrinsics.l("cameraManipulator");
                throw null;
            }
            manipulator.getLookAt(this.eyePos, this.target, this.upward);
            Camera camera = this.camera;
            double[] dArr = this.eyePos;
            double d = dArr[0];
            double d2 = dArr[1];
            double d3 = dArr[2];
            double[] dArr2 = this.target;
            double d4 = dArr2[0];
            double d5 = dArr2[1];
            double d6 = dArr2[2];
            double[] dArr3 = this.upward;
            camera.lookAt(d, d2, d3, d4, d5, d6, dArr3[0], dArr3[1], dArr3[2]);
            Renderer renderer = this.renderer;
            SwapChain swapChain = this.swapChain;
            swapChain.getClass();
            if (renderer.beginFrame(swapChain, frameTimeNanos)) {
                this.renderer.render(this.view);
                this.renderer.endFrame();
            }
        }
    }

    public final void setCameraFar(float f) {
        this.cameraFar = f;
        updateCameraProjection();
    }

    public final void setCameraFocalLength(float f) {
        this.cameraFocalLength = f;
        updateCameraProjection();
    }

    public final void setCameraNear(float f) {
        this.cameraNear = f;
        updateCameraProjection();
    }

    public final void setNormalizeSkinningWeights(boolean z) {
        this.normalizeSkinningWeights = z;
    }

    public final void transformToUnitCube(Float3 centerPoint) {
        centerPoint.getClass();
        FilamentAsset filamentAsset = this.asset;
        if (filamentAsset != null) {
            TransformManager transformManager = this.engine.getTransformManager();
            transformManager.getClass();
            float[] center = filamentAsset.getBoundingBox().getCenter();
            Float3 float3 = new Float3(center[0], center[1], center[2]);
            float[] halfExtent = filamentAsset.getBoundingBox().getHalfExtent();
            Float3 float4 = new Float3(halfExtent[0], halfExtent[1], halfExtent[2]);
            float fMax = 2.0f / (Math.max(float4.getX(), Math.max(float4.getY(), float4.getZ())) * 2.0f);
            Float3 float5 = new Float3(centerPoint.getX() / fMax, centerPoint.getY() / fMax, centerPoint.getZ() / fMax);
            transformManager.setTransform(transformManager.getInstance(filamentAsset.getRoot()), MatrixKt.transpose(MatrixKt.scale(new Float3(fMax)).times(MatrixKt.translation(new Float3(float3.getX() - float5.getX(), float3.getY() - float5.getY(), float3.getZ() - float5.getZ()).unaryMinus()))).toFloatArray());
        }
    }

    public static /* synthetic */ void getProgress$annotations() {
    }

    public /* synthetic */ ModelViewer(SurfaceView surfaceView, Engine engine, UiHelper uiHelper, Manipulator manipulator, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(surfaceView, (i & 2) != 0 ? Engine.create() : engine, (i & 4) != 0 ? new UiHelper(UiHelper.ContextErrorPolicy.DONT_CHECK) : uiHelper, (i & 8) != 0 ? null : manipulator);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ModelViewer(SurfaceView surfaceView, Engine engine, UiHelper uiHelper, Manipulator manipulator) {
        this(engine, uiHelper);
        surfaceView.getClass();
        engine.getClass();
        uiHelper.getClass();
        if (manipulator == null) {
            Manipulator.Builder builder = new Manipulator.Builder();
            Float3 float3 = kDefaultObjectPosition;
            manipulator = builder.targetPosition(float3.getX(), float3.getY(), float3.getZ()).viewport(surfaceView.getWidth(), surfaceView.getHeight()).build(Manipulator.Mode.ORBIT);
            manipulator.getClass();
        }
        this.cameraManipulator = manipulator;
        this.surfaceView = surfaceView;
        if (manipulator != null) {
            this.gestureDetector = new GestureDetector(surfaceView, manipulator);
            this.displayHelper = new DisplayHelper(surfaceView.getContext());
            uiHelper.setRenderCallback(new SurfaceCallback());
            uiHelper.attachTo(surfaceView);
            addDetachListener(surfaceView);
            return;
        }
        Intrinsics.l("cameraManipulator");
        throw null;
    }

    public /* synthetic */ ModelViewer(TextureView textureView, Engine engine, UiHelper uiHelper, Manipulator manipulator, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textureView, (i & 2) != 0 ? Engine.create() : engine, (i & 4) != 0 ? new UiHelper(UiHelper.ContextErrorPolicy.DONT_CHECK) : uiHelper, (i & 8) != 0 ? null : manipulator);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ModelViewer(TextureView textureView, Engine engine, UiHelper uiHelper, Manipulator manipulator) {
        this(engine, uiHelper);
        textureView.getClass();
        engine.getClass();
        uiHelper.getClass();
        if (manipulator == null) {
            Manipulator.Builder builder = new Manipulator.Builder();
            Float3 float3 = kDefaultObjectPosition;
            manipulator = builder.targetPosition(float3.getX(), float3.getY(), float3.getZ()).viewport(textureView.getWidth(), textureView.getHeight()).build(Manipulator.Mode.ORBIT);
            manipulator.getClass();
        }
        this.cameraManipulator = manipulator;
        this.textureView = textureView;
        if (manipulator != null) {
            this.gestureDetector = new GestureDetector(textureView, manipulator);
            this.displayHelper = new DisplayHelper(textureView.getContext());
            uiHelper.setRenderCallback(new SurfaceCallback());
            uiHelper.attachTo(textureView);
            addDetachListener(textureView);
            return;
        }
        Intrinsics.l("cameraManipulator");
        throw null;
    }
}
