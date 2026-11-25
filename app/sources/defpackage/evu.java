package defpackage;

import android.content.res.AssetManager;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import com.google.android.filament.ColorGrading;
import com.google.android.filament.Engine;
import com.google.android.filament.EntityManager;
import com.google.android.filament.IndirectLight;
import com.google.android.filament.LightManager;
import com.google.android.filament.Skybox;
import com.google.android.filament.ToneMapper;
import com.google.android.filament.View;
import com.google.android.filament.utils.KTX1Loader;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class evu {
    public static EGLContext a() {
        EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        EGL14.eglInitialize(eGLDisplayEglGetDisplay, null, 0, null, 0);
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12352, 64, 12344}, 0, eGLConfigArr, 0, 1, new int[]{0}, 0);
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfigArr[0], eGLContext, new int[]{12440, 3, 12344}, 0);
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplayEglGetDisplay, eGLConfigArr[0], new int[]{12375, 1, 12374, 1, 12344}, 0);
        if (EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext)) {
            eGLContextEglCreateContext.getClass();
            return eGLContextEglCreateContext;
        }
        k530.f("Error making GL context.");
        return null;
    }

    public static rsa b(ssa ssaVar, boolean z) throws IOException {
        Engine engine = ssaVar.a;
        KTX1Loader kTX1Loader = KTX1Loader.INSTANCE;
        AssetManager assets = ssaVar.b.getAssets();
        assets.getClass();
        InputStream inputStreamOpen = assets.open("environments/neutral/neutral_ibl.ktx");
        inputStreamOpen.getClass();
        IndirectLight indirectLightCreateIndirectLight$default = KTX1Loader.createIndirectLight$default(kTX1Loader, engine, oie.D(inputStreamOpen), null, 4, null);
        Skybox skyboxBuild = new Skybox.Builder().color(new float[]{0.0f, 0.0f, 0.0f, z ? 1.0f : 0.0f}).build(engine);
        engine.getClass();
        return new rsa(indirectLightCreateIndirectLight$default, skyboxBuild);
    }

    public static gvu c(Engine engine) {
        LightManager.Type type = LightManager.Type.DIRECTIONAL;
        int iCreate = EntityManager.get().create();
        type.getClass();
        LightManager.Builder builder = new LightManager.Builder(type);
        vbd vbdVar = ivu.K;
        vbdVar.getClass();
        builder.color(vbdVar.a, vbdVar.b, vbdVar.c);
        builder.intensity(100000.0f);
        builder.direction(0.0f, -1.0f, 0.0f);
        builder.castShadows(true);
        Unit unit = Unit.a;
        gvu gvuVar = new gvu(engine, iCreate);
        builder.build(engine, iCreate);
        return gvuVar;
    }

    public static View d(Engine engine) {
        engine.getClass();
        View viewCreateView = engine.createView();
        View.RenderQuality renderQuality = viewCreateView.getRenderQuality();
        View.QualityLevel qualityLevel = View.QualityLevel.MEDIUM;
        renderQuality.hdrColorBuffer = qualityLevel;
        viewCreateView.setRenderQuality(renderQuality);
        View.DynamicResolutionOptions dynamicResolutionOptions = viewCreateView.getDynamicResolutionOptions();
        dynamicResolutionOptions.enabled = false;
        dynamicResolutionOptions.homogeneousScaling = true;
        dynamicResolutionOptions.quality = qualityLevel;
        viewCreateView.setDynamicResolutionOptions(dynamicResolutionOptions);
        View.MultiSampleAntiAliasingOptions multiSampleAntiAliasingOptions = viewCreateView.getMultiSampleAntiAliasingOptions();
        multiSampleAntiAliasingOptions.enabled = false;
        viewCreateView.setMultiSampleAntiAliasingOptions(multiSampleAntiAliasingOptions);
        viewCreateView.setAntiAliasing(View.AntiAliasing.FXAA);
        View.AmbientOcclusionOptions ambientOcclusionOptions = viewCreateView.getAmbientOcclusionOptions();
        ambientOcclusionOptions.enabled = false;
        viewCreateView.setAmbientOcclusionOptions(ambientOcclusionOptions);
        viewCreateView.setColorGrading(new ColorGrading.Builder().toneMapper(new ToneMapper.Filmic()).build(engine));
        viewCreateView.setShadowingEnabled(false);
        return viewCreateView;
    }
}
