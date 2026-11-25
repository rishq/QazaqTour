package defpackage;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.SurfaceView;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.y;
import com.google.android.filament.Camera;
import com.google.android.filament.Colors;
import com.google.android.filament.Engine;
import com.google.android.filament.Filament;
import com.google.android.filament.IndirectLight;
import com.google.android.filament.Renderer;
import com.google.android.filament.Scene;
import com.google.android.filament.Skybox;
import com.google.android.filament.SwapChain;
import com.google.android.filament.View;
import com.google.android.filament.android.DisplayHelper;
import com.google.android.filament.android.UiHelper;
import com.google.android.filament.gltfio.Gltfio;
import com.google.android.filament.utils.Float2;
import com.google.android.filament.utils.Utils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ivu extends SurfaceView {
    public static final vbd K;
    public final EGLContext A;
    public final Engine B;
    public final Scene C;
    public final View D;
    public final Renderer E;
    public final t6l F;
    public final wlk G;
    public final ssa H;
    public final fvu I;
    public final gvu J;
    public Function2 b;
    public final Engine c;
    public final t6l d;
    public final wlk e;
    public final ssa f;
    public rsa g;
    public final View h;
    public final Renderer i;
    public final UiHelper j;
    public w34 k;
    public g9i l;
    public List m;
    public final uz4 n;
    public Function1 o;
    public final lke p;
    public final f34 q;
    public final ComponentActivity r;
    public m7i s;
    public boolean t;
    public final DisplayHelper u;
    public SwapChain v;
    public final o7i w;
    public final ke1 x;
    public MotionEvent y;
    public Long z;

    static {
        Gltfio.init();
        Filament.init();
        Utils.INSTANCE.init();
        float[] fArrCct = Colors.cct(6500.0f);
        fArrCct.getClass();
        float f = fArrCct[0];
        float f2 = fArrCct[1];
        float f3 = fArrCct[2];
        Float fValueOf = 3 < fArrCct.length ? Float.valueOf(fArrCct[3]) : null;
        K = new vbd(f, f2, f3, fValueOf != null ? fValueOf.floatValue() : 1.0f);
    }

    public ivu(Context context, Engine engine, t6l t6lVar, wlk wlkVar, ssa ssaVar, Scene scene, View view, Renderer renderer, w34 w34Var, g9i g9iVar, rsa rsaVar, boolean z, uz4 uz4Var, b34 b34Var, jke jkeVar, ComponentActivity componentActivity, m7i m7iVar) {
        View viewD;
        Scene sceneCreateScene;
        Renderer rendererCreateRenderer;
        g9i g9iVar2;
        w34 w34Var2;
        super(context, null, 0, 0);
        this.b = null;
        if (engine == null) {
            EGLContext eGLContextA = evu.a();
            this.A = eGLContextA;
            engine = Engine.create(eGLContextA);
            engine.getClass();
            this.B = engine;
        }
        this.c = engine;
        if (t6lVar == null) {
            t6lVar = new t6l(engine, context);
            this.F = t6lVar;
        }
        this.d = t6lVar;
        if (wlkVar == null) {
            wlkVar = new wlk(engine, context);
            this.G = wlkVar;
        }
        this.e = wlkVar;
        if (ssaVar == null) {
            ssaVar = new ssa(engine, context);
            this.H = ssaVar;
        }
        this.f = ssaVar;
        this.g = rsaVar == null ? evu.b(ssaVar, z) : rsaVar;
        if (view == null) {
            viewD = evu.d(engine);
            this.D = viewD;
        } else {
            viewD = view;
        }
        viewD.setBlendMode(z ? View.BlendMode.OPAQUE : View.BlendMode.TRANSLUCENT);
        if (scene == null) {
            sceneCreateScene = engine.createScene();
            sceneCreateScene.getClass();
            this.C = sceneCreateScene;
        } else {
            sceneCreateScene = scene;
        }
        sceneCreateScene.setIndirectLight(this.g.a);
        sceneCreateScene.setSkybox(this.g.b);
        viewD.setScene(sceneCreateScene);
        this.h = viewD;
        if (renderer == null) {
            rendererCreateRenderer = engine.createRenderer();
            rendererCreateRenderer.getClass();
            this.E = rendererCreateRenderer;
        } else {
            rendererCreateRenderer = renderer;
        }
        if (!z) {
            Renderer.ClearOptions clearOptions = rendererCreateRenderer.getClearOptions();
            clearOptions.clear = !z;
            rendererCreateRenderer.setClearOptions(clearOptions);
        }
        this.i = rendererCreateRenderer;
        UiHelper uiHelper = new UiHelper(UiHelper.ContextErrorPolicy.DONT_CHECK);
        uiHelper.setRenderCallback(new hvu(this));
        uiHelper.setOpaque(z);
        uiHelper.attachTo(this);
        this.j = uiHelper;
        if (g9iVar == null) {
            gvu gvuVarC = evu.c(engine);
            this.J = gvuVarC;
            g9iVar2 = gvuVarC;
        } else {
            g9iVar2 = g9iVar;
        }
        this.l = g9iVar2;
        this.m = y9a.b;
        this.n = uz4Var == null ? new uz4(viewD) : uz4Var;
        this.p = new lke(context, jkeVar);
        this.q = new f34(new fru(0, this, ivu.class, "getHeight", "getHeight()I", 0, (byte) 14), b34Var);
        this.r = componentActivity;
        this.s = m7iVar;
        this.u = new DisplayHelper(context);
        byte b = 1;
        o7i o7iVar = new o7i(this, b);
        this.w = o7iVar;
        this.x = new ke1(this, b);
        l4n l4nVar = this.l;
        if (l4nVar != null) {
            a(l4nVar);
        }
        if (w34Var == null) {
            fvu fvuVar = new fvu(engine);
            fvuVar.z(x2j.B(new ubd(0.0f, 0.0f, 1.0f)));
            fvuVar.B().setExposure(16.0f, 0.008f, 100.0f);
            this.I = fvuVar;
            w34Var2 = fvuVar;
        } else {
            w34Var2 = w34Var;
        }
        setCameraNode(w34Var2);
        m7i lifecycle = getLifecycle();
        if (lifecycle != null) {
            lifecycle.a(o7iVar);
        }
    }

    public final void a(l4n l4nVar) {
        l4nVar.getClass();
        l4nVar.x(this.n);
        List list = l4nVar.m;
        if (!list.isEmpty()) {
            getScene().addEntities(CollectionsKt.L0(list));
        }
        int i = 0;
        int i2 = 1;
        Class<ivu> cls = ivu.class;
        l4nVar.n.add(new esu(i2, this, cls, "addNode", "addNode$sceneview_release(Lio/github/sceneview/node/Node;)V", i, (byte) 1));
        l4nVar.o.add(new esu(i2, this, cls, "removeNode", "removeNode$sceneview_release(Lio/github/sceneview/node/Node;)V", i, (byte) 2));
        getScene().getClass();
        Iterator it = l4nVar.i.iterator();
        while (it.hasNext()) {
            a((l4n) it.next());
        }
    }

    public final void b() {
        if (this.t) {
            return;
        }
        setLifecycle(null);
        Choreographer.getInstance().removeFrameCallback(this.x);
        try {
            ect ectVar = gct.c;
            this.j.detach();
            Unit unit = Unit.a;
        } catch (Throwable unused) {
            ect ectVar2 = gct.c;
        }
        fvu fvuVar = this.I;
        if (fvuVar != null) {
            fvuVar.a();
        }
        gvu gvuVar = this.J;
        if (gvuVar != null) {
            gvuVar.a();
        }
        Engine engine = this.c;
        Renderer renderer = this.E;
        if (renderer != null) {
            engine.getClass();
            try {
                engine.destroyRenderer(renderer);
                Unit unit2 = Unit.a;
            } catch (Throwable unused2) {
                ect ectVar3 = gct.c;
            }
        }
        View view = this.D;
        if (view != null) {
            engine.getClass();
            try {
                engine.destroyView(view);
                Unit unit3 = Unit.a;
            } catch (Throwable unused3) {
                ect ectVar4 = gct.c;
            }
        }
        Scene scene = this.C;
        if (scene != null) {
            engine.getClass();
            try {
                engine.destroyScene(scene);
                Unit unit4 = Unit.a;
            } catch (Throwable unused4) {
                ect ectVar5 = gct.c;
            }
        }
        ssa ssaVar = this.H;
        if (ssaVar != null) {
            ssaVar.a();
        }
        wlk wlkVar = this.G;
        if (wlkVar != null) {
            engine.getClass();
            try {
                wlkVar.b();
                Unit unit5 = Unit.a;
            } catch (Throwable unused5) {
                ect ectVar6 = gct.c;
            }
        }
        t6l t6lVar = this.F;
        if (t6lVar != null) {
            engine.getClass();
            try {
                t6lVar.a();
                Unit unit6 = Unit.a;
            } catch (Throwable unused6) {
                ect ectVar7 = gct.c;
            }
        }
        Engine engine2 = this.B;
        if (engine2 != null) {
            nn1.D(engine2);
        }
        EGLContext eGLContext = this.A;
        if (eGLContext == null || EGL14.eglDestroyContext(EGL14.eglGetDisplay(0), eGLContext)) {
            this.t = true;
        } else {
            k530.f("Error destroying GL context.");
        }
    }

    public final void c(l4n l4nVar) {
        l4nVar.getClass();
        l4nVar.x(null);
        List list = l4nVar.m;
        if (!list.isEmpty()) {
            getScene().removeEntities(CollectionsKt.L0(list));
        }
        Class<ivu> cls = ivu.class;
        l4nVar.n.remove(new esu(1, this, cls, "addNode", "addNode$sceneview_release(Lio/github/sceneview/node/Node;)V", 0, (byte) 3));
        l4nVar.o.remove(new esu(1, this, cls, "removeNode", "removeNode$sceneview_release(Lio/github/sceneview/node/Node;)V", 0, (byte) 4));
        getScene().getClass();
        Iterator it = l4nVar.i.iterator();
        while (it.hasNext()) {
            c((l4n) it.next());
        }
    }

    public ComponentActivity getActivity() {
        ComponentActivity componentActivity = this.r;
        if (componentActivity != null) {
            return componentActivity;
        }
        try {
            return y.D(this).requireActivity();
        } catch (Exception unused) {
            Context context = getContext();
            if (context instanceof ComponentActivity) {
                return (ComponentActivity) context;
            }
            return null;
        }
    }

    public final f34 getCameraGestureDetector() {
        return this.q;
    }

    public final b34 getCameraManipulator() {
        return null;
    }

    public w34 getCameraNode() {
        w34 w34Var = this.k;
        w34Var.getClass();
        return w34Var;
    }

    public final List<l4n> getChildNodes() {
        return this.m;
    }

    public final uz4 getCollisionSystem() {
        return this.n;
    }

    public final Engine getEngine() {
        return this.c;
    }

    public final rsa getEnvironment() {
        return this.g;
    }

    public final ssa getEnvironmentLoader() {
        return this.f;
    }

    public final lke getGestureDetector() {
        return this.p;
    }

    public IndirectLight getIndirectLight() {
        return getScene().getIndirectLight();
    }

    public m7i getLifecycle() {
        return this.s;
    }

    public g9i getMainLightNode() {
        return this.l;
    }

    public final wlk getMaterialLoader() {
        return this.e;
    }

    public final t6l getModelLoader() {
        return this.d;
    }

    public final Function1<Long, Unit> getOnFrame() {
        return this.o;
    }

    public final jke getOnGestureListener() {
        lke lkeVar = this.p;
        if (lkeVar != null) {
            return lkeVar.a;
        }
        return null;
    }

    public final Function2<MotionEvent, xuf, Boolean> getOnTouchEvent() {
        return this.b;
    }

    public final Renderer getRenderer() {
        return this.i;
    }

    public final Scene getScene() {
        Scene scene = this.h.getScene();
        scene.getClass();
        return scene;
    }

    public final Skybox getSkybox() {
        return getScene().getSkybox();
    }

    public final UiHelper getUiHelper() {
        return this.j;
    }

    public final View getView() {
        return this.h;
    }

    public final pl20 getViewNodeWindowManager() {
        return null;
    }

    public final w34 get_cameraNode() {
        return this.k;
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onAttachedToWindow() {
        Object fctVar;
        super.onAttachedToWindow();
        if (getLifecycle() == null) {
            try {
                ect ectVar = gct.c;
                l8i l8iVarC = jiz.c(this);
                fctVar = l8iVarC != null ? l8iVarC.getLifecycle() : null;
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            setLifecycle((m7i) (fctVar instanceof fct ? null : fctVar));
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        if (!this.t) {
            b();
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:106:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:107:0x0201  */
    /* JADX WARN: Code duplicated, block: B:109:0x0207  */
    /* JADX WARN: Code duplicated, block: B:110:0x020e  */
    /* JADX WARN: Code duplicated, block: B:116:0x022d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0234  */
    /* JADX WARN: Code duplicated, block: B:180:0x0380  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:74:0x0188  */
    /* JADX WARN: Code duplicated, block: B:75:0x018a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x018c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0191  */
    /* JADX WARN: Code duplicated, block: B:82:0x0199  */
    /* JADX WARN: Code duplicated, block: B:84:0x019d  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:89:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:92:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x01da  */
    /* JADX WARN: Code duplicated, block: B:98:0x01dd  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        l4n l4nVar;
        Object next;
        lke lkeVar;
        fwt fwtVar;
        tab tabVar;
        lke lkeVar2;
        int action;
        Pair pair;
        MotionEvent motionEvent2;
        l4n l4nVar2;
        jke jkeVar;
        int i;
        l4n l4nVar3;
        jke jkeVar2;
        l4n l4nVar4;
        motionEvent.getClass();
        if (super.onTouchEvent(motionEvent)) {
            return false;
        }
        this.y = motionEvent;
        uz4 uz4Var = this.n;
        uz4Var.getClass();
        View view = uz4Var.a;
        view.getClass();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        Camera camera = view.getCamera();
        camera.getClass();
        sbd sbdVar = new sbd(x / view.getViewport().width, 1.0f - (y / view.getViewport().height));
        ubd ubdVarF0 = psg.f0(camera, sbdVar, 0.0f);
        ubd ubdVarF1 = psg.f0(camera, sbdVar, 1.0f);
        Iterator it = uz4Var.a(new tzr(ubdVarF0, new ubd(ubdVarF1.a - ubdVarF0.a, ubdVarF1.b - ubdVarF0.b, ubdVarF1.c - ubdVarF0.c))).iterator();
        do {
            l4nVar = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            l4nVar4 = ((xuf) next).c;
            l4nVar4.getClass();
        } while (!l4nVar4.k());
        xuf xufVar = (xuf) next;
        Function2 function2 = this.b;
        if (function2 == null || !((Boolean) function2.invoke(motionEvent, xufVar)).booleanValue()) {
            if (xufVar != null) {
                xufVar.c.getClass();
            }
            lke lkeVar3 = this.p;
            if (lkeVar3 != null) {
                if (xufVar != null) {
                    l4nVar = xufVar.c;
                    l4nVar.getClass();
                }
                lkeVar3.b = l4nVar;
                lkeVar3.c.onTouchEvent(motionEvent);
                gcl gclVar = lkeVar3.d;
                p9b p9bVar = gclVar.a;
                lke lkeVar4 = (lke) p9bVar.d;
                int pointerCount = motionEvent.getPointerCount();
                boolean z = gclVar.b;
                if (pointerCount > 1) {
                    if (z || gclVar.c) {
                        p9bVar.r(gclVar, motionEvent);
                        gclVar.a();
                    }
                } else if (z || gclVar.c) {
                    int actionMasked = motionEvent.getActionMasked();
                    if (actionMasked == 1) {
                        lkeVar = lkeVar3;
                        gclVar.a();
                        p9bVar.r(gclVar, motionEvent);
                    } else if (actionMasked == 2) {
                        gclVar.b(motionEvent);
                        if (gclVar.c) {
                            Float f = gclVar.d;
                            float fPow = (float) Math.pow(f != null ? f.floatValue() : 0.0f, 2.0d);
                            Float f2 = gclVar.e;
                            lkeVar = lkeVar3;
                            if (fPow + ((float) Math.pow(f2 != null ? f2.floatValue() : 0.0f, 2.0d)) >= 1000.0f) {
                                gclVar.c = false;
                                gclVar.b = true;
                                l4n l4nVar5 = lkeVar4.b;
                                p9bVar.c = new Pair(motionEvent, l4nVar5);
                                if (l4nVar5 != null) {
                                    l4nVar5.n(gclVar, motionEvent);
                                }
                                jke jkeVar3 = lkeVar4.a;
                                if (jkeVar3 != null) {
                                    ((xuu) jkeVar3).k.invoke(gclVar, motionEvent, lkeVar4.b);
                                }
                            }
                        } else {
                            lkeVar = lkeVar3;
                        }
                        Pair pair2 = (Pair) p9bVar.c;
                        if (pair2 != null) {
                            MotionEvent motionEvent3 = (MotionEvent) pair2.b;
                            l4n l4nVar6 = (l4n) pair2.c;
                            if (l4nVar6 != null) {
                                l4nVar6.m(gclVar, motionEvent3);
                            }
                            jke jkeVar4 = lkeVar4.a;
                            if (jkeVar4 != null) {
                                motionEvent3.getClass();
                                ((xuu) jkeVar4).l.invoke(gclVar, motionEvent3, l4nVar6);
                            }
                        }
                    } else if (actionMasked == 3 || actionMasked == 5) {
                        lkeVar = lkeVar3;
                        gclVar.a();
                        p9bVar.r(gclVar, motionEvent);
                    }
                    fwtVar = lkeVar.e;
                    tabVar = fwtVar.a;
                    lkeVar2 = (lke) tabVar.c;
                    action = motionEvent.getAction() & 255;
                    if (fwtVar.j) {
                        if (action != 2) {
                            if (action != 3) {
                                tabVar.G(fwtVar, motionEvent);
                                fwtVar.a();
                            } else if (action == 6) {
                                fwtVar.b(motionEvent);
                                if (motionEvent.getActionIndex() == 0) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                motionEvent.getX(i);
                                motionEvent.getY(i);
                                tabVar.G(fwtVar, motionEvent);
                                fwtVar.a();
                            }
                        } else if (motionEvent.getPointerCount() > 2) {
                            tabVar.G(fwtVar, motionEvent);
                            fwtVar.a();
                        } else {
                            fwtVar.b(motionEvent);
                            if (fwtVar.i / fwtVar.h > 0.67f && (pair = (Pair) tabVar.b) != null) {
                                motionEvent2 = (MotionEvent) pair.b;
                                l4nVar2 = (l4n) pair.c;
                                if (l4nVar2 != null) {
                                    l4nVar2.p(fwtVar, motionEvent2);
                                }
                                jkeVar = lkeVar2.a;
                                if (jkeVar != null) {
                                    motionEvent2.getClass();
                                    ((xuu) jkeVar).o.invoke(fwtVar, motionEvent2, l4nVar2);
                                }
                            }
                        }
                    } else if (action == 1) {
                        fwtVar.a();
                    } else if (action != 2) {
                        if (action == 3) {
                            fwtVar.a();
                        }
                    } else if (motionEvent.getPointerCount() == 2) {
                        if (fwtVar.b == null) {
                            fwtVar.b = MotionEvent.obtain(motionEvent);
                        } else {
                            fwtVar.b(motionEvent);
                            if (Math.abs(fwtVar.m) > 2.0f) {
                                l4nVar3 = lkeVar2.b;
                                tabVar.b = new Pair(motionEvent, l4nVar3);
                                if (l4nVar3 != null) {
                                    l4nVar3.q(fwtVar, motionEvent);
                                }
                                jkeVar2 = lkeVar2.a;
                                if (jkeVar2 != null) {
                                    ((xuu) jkeVar2).n.invoke(fwtVar, motionEvent, lkeVar2.b);
                                }
                                fwtVar.j = true;
                            }
                        }
                    }
                    lkeVar.f.onTouchEvent(motionEvent);
                } else if (motionEvent.getActionMasked() == 0) {
                    gclVar.b(motionEvent);
                    gclVar.c = true;
                }
                lkeVar = lkeVar3;
                fwtVar = lkeVar.e;
                tabVar = fwtVar.a;
                lkeVar2 = (lke) tabVar.c;
                action = motionEvent.getAction() & 255;
                if (fwtVar.j) {
                    if (action == 1) {
                        fwtVar.a();
                    } else if (action != 2) {
                        if (action == 3) {
                            fwtVar.a();
                        }
                    } else if (motionEvent.getPointerCount() == 2) {
                        if (fwtVar.b == null) {
                            fwtVar.b = MotionEvent.obtain(motionEvent);
                        } else {
                            fwtVar.b(motionEvent);
                            if (Math.abs(fwtVar.m) > 2.0f) {
                                l4nVar3 = lkeVar2.b;
                                tabVar.b = new Pair(motionEvent, l4nVar3);
                                if (l4nVar3 != null) {
                                    l4nVar3.q(fwtVar, motionEvent);
                                }
                                jkeVar2 = lkeVar2.a;
                                if (jkeVar2 != null) {
                                    ((xuu) jkeVar2).n.invoke(fwtVar, motionEvent, lkeVar2.b);
                                }
                                fwtVar.j = true;
                            }
                        }
                    }
                } else if (action != 2) {
                    if (action != 3) {
                        tabVar.G(fwtVar, motionEvent);
                        fwtVar.a();
                    } else if (action == 6) {
                        fwtVar.b(motionEvent);
                        if (motionEvent.getActionIndex() == 0) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        motionEvent.getX(i);
                        motionEvent.getY(i);
                        tabVar.G(fwtVar, motionEvent);
                        fwtVar.a();
                    }
                } else if (motionEvent.getPointerCount() > 2) {
                    tabVar.G(fwtVar, motionEvent);
                    fwtVar.a();
                } else {
                    fwtVar.b(motionEvent);
                    if (fwtVar.i / fwtVar.h > 0.67f) {
                        motionEvent2 = (MotionEvent) pair.b;
                        l4nVar2 = (l4n) pair.c;
                        if (l4nVar2 != null) {
                            l4nVar2.p(fwtVar, motionEvent2);
                        }
                        jkeVar = lkeVar2.a;
                        if (jkeVar != null) {
                            motionEvent2.getClass();
                            ((xuu) jkeVar).o.invoke(fwtVar, motionEvent2, l4nVar2);
                        }
                    }
                }
                lkeVar.f.onTouchEvent(motionEvent);
            }
            f34 f34Var = this.q;
            if (f34Var != null) {
                ArrayList arrayList = f34Var.f;
                ArrayList arrayList2 = f34Var.d;
                ArrayList arrayList3 = f34Var.e;
                int iIntValue = ((Number) f34Var.a.invoke()).intValue();
                e34 e34Var = new e34();
                if (motionEvent.getPointerCount() >= 1) {
                    Float2 float2 = new Float2(motionEvent.getX(0), iIntValue - motionEvent.getY(0));
                    e34Var.a = float2;
                    e34Var.b = float2;
                    e34Var.c = 1;
                }
                if (motionEvent.getPointerCount() >= 2) {
                    e34Var.b = new Float2(motionEvent.getX(1), iIntValue - motionEvent.getY(1));
                    e34Var.c++;
                }
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 1) {
                    f34Var.a();
                } else if (actionMasked2 != 2) {
                    if (actionMasked2 == 3) {
                        f34Var.a();
                    }
                } else {
                    if ((motionEvent.getPointerCount() != 1 && f34Var.b == d34.ORBIT) || ((motionEvent.getPointerCount() != 2 && f34Var.b == d34.PAN) || (motionEvent.getPointerCount() != 2 && f34Var.b == d34.ZOOM))) {
                        f34Var.a();
                        return true;
                    }
                    d34 d34Var = f34Var.b;
                    d34 d34Var2 = d34.ZOOM;
                    if (d34Var == d34Var2) {
                        f34Var.c.b();
                        e34Var.b();
                        f34Var.c = e34Var;
                        return true;
                    }
                    if (d34Var == d34.NONE) {
                        if (motionEvent.getPointerCount() == 1) {
                            arrayList3.add(e34Var);
                        }
                        if (motionEvent.getPointerCount() == 2) {
                            arrayList2.add(e34Var);
                            arrayList.add(e34Var);
                        }
                        if (arrayList3.size() > 2) {
                            f34Var.b = d34.ORBIT;
                            return true;
                        }
                        if (arrayList.size() > 2) {
                            if (Math.abs(((e34) CollectionsKt.d0(arrayList)).b() - ((e34) CollectionsKt.U(arrayList)).b()) > 10.0f) {
                                f34Var.b = d34Var2;
                                f34Var.c = e34Var;
                                return true;
                            }
                        }
                        if (arrayList2.size() > 2) {
                            Float2 float2A = ((e34) CollectionsKt.U(arrayList2)).a();
                            Float2 float2A2 = ((e34) CollectionsKt.d0(arrayList2)).a();
                            Float2 float3 = new Float2(float2A.getX() - float2A2.getX(), float2A.getY() - float2A2.getY());
                            if (((float) Math.sqrt((float3.getY() * float3.getY()) + (float3.getX() * float3.getX()))) > 10.0f) {
                                f34Var.b = d34.PAN;
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    public final void setCameraNode(w34 w34Var) {
        w34Var.getClass();
        if (Intrinsics.f(this.k, w34Var)) {
            return;
        }
        w34 w34Var2 = this.k;
        if (w34Var2 != null) {
            w34Var2.x(null);
        }
        this.k = w34Var;
        w34Var.x(this.n);
        View view = this.h;
        view.getClass();
        w34Var.t = view;
        w34.C(w34Var, 15);
        view.setCamera(w34Var.B());
    }

    public final void setChildNodes(List<? extends l4n> list) {
        list.getClass();
        List<? extends l4n> list2 = list;
        List listP0 = CollectionsKt.p0(this.m, CollectionsKt.Q0(list2));
        List listP1 = CollectionsKt.p0(list2, CollectionsKt.Q0(this.m));
        this.m = CollectionsKt.M0(list2);
        Iterator it = listP0.iterator();
        while (it.hasNext()) {
            c((l4n) it.next());
        }
        Iterator it2 = listP1.iterator();
        while (it2.hasNext()) {
            a((l4n) it2.next());
        }
    }

    public final void setDestroyed(boolean z) {
        this.t = z;
    }

    public final void setEnvironment(rsa rsaVar) {
        rsaVar.getClass();
        if (Intrinsics.f(this.g, rsaVar)) {
            return;
        }
        this.g = rsaVar;
        setIndirectLight(rsaVar.a);
        setSkybox(this.g.b);
    }

    public final void setFrontFaceWindingInverted(boolean z) {
        this.h.setFrontFaceWindingInverted(z);
    }

    public void setIndirectLight(IndirectLight indirectLight) {
        if (Intrinsics.f(getScene().getIndirectLight(), indirectLight)) {
            return;
        }
        getScene().setIndirectLight(indirectLight);
    }

    public void setLifecycle(m7i m7iVar) {
        m7i m7iVar2 = this.s;
        o7i o7iVar = this.w;
        if (m7iVar2 != null) {
            m7iVar2.c(o7iVar);
        }
        this.s = m7iVar;
        if (m7iVar != null) {
            m7iVar.a(o7iVar);
        }
    }

    public void setMainLightNode(g9i g9iVar) {
        if (Intrinsics.f(this.l, g9iVar)) {
            return;
        }
        g9i g9iVar2 = this.l;
        if (g9iVar2 != null) {
            c(g9iVar2);
        }
        this.l = g9iVar;
        if (g9iVar != null) {
            a(g9iVar);
        }
    }

    public final void setOnFrame(Function1<? super Long, Unit> function1) {
        this.o = function1;
    }

    public final void setOnGestureListener(jke jkeVar) {
        lke lkeVar = this.p;
        if (lkeVar != null) {
            lkeVar.a = jkeVar;
        }
    }

    public final void setOnTouchEvent(Function2<? super MotionEvent, ? super xuf, Boolean> function2) {
        this.b = function2;
    }

    public final void setScene(Scene scene) {
        scene.getClass();
        View view = this.h;
        if (Intrinsics.f(view.getScene(), scene)) {
            return;
        }
        view.setScene(scene);
    }

    public final void setSkybox(Skybox skybox) {
        if (Intrinsics.f(getScene().getSkybox(), skybox)) {
            return;
        }
        getScene().setSkybox(skybox);
    }

    public final void set_cameraNode(w34 w34Var) {
        this.k = w34Var;
    }

    public final void setCameraManipulator(b34 b34Var) {
    }

    public final void setViewNodeWindowManager(pl20 pl20Var) {
    }
}
