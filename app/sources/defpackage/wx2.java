package defpackage;

import android.animation.ValueAnimator;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import androidx.fragment.app.y;
import com.google.android.filament.Engine;
import com.google.android.filament.Renderer;
import com.google.android.filament.Scene;
import com.google.android.filament.View;
import com.mapbox.common.Cancelable;
import com.mapbox.maps.MapView;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wx2 implements fj9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wx2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.fj9
    public final void dispose() throws Exception {
        zhq zhqVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((rx2) obj2).b((vi5) obj);
                break;
            case 1:
                ((p8i) ((nml) obj2).i.k).c((kd9) obj);
                break;
            case 2:
                ((ybb) obj2).invoke(null);
                ((xab) obj).b.a();
                break;
            case 3:
                ((y) obj2).o.remove((vxd) obj);
                break;
            case 4:
                uhl uhlVar = (uhl) obj;
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    ((Function0) obj2).invoke();
                    uhlVar.setValue(Boolean.FALSE);
                }
                break;
            case 5:
                Boolean bool = (Boolean) obj2;
                if (bool != null) {
                    ((n530) obj).b(bool.booleanValue());
                }
                break;
            case 6:
                ((gkg) obj2).a.l((ekg) obj);
                break;
            case 7:
                ((q1i) obj2).d.k(obj);
                break;
            case 8:
                ((l8i) obj2).getLifecycle().c((dxd) obj);
                break;
            case 9:
                ((l8i) obj2).getLifecycle().c((cxd) obj);
                break;
            case 10:
                ((x9k) obj2).a.removePlugin((String) obj);
                break;
            case 11:
                fo20 fo20VarD = uny.d((MapView) obj2);
                pny pnyVar = fo20VarD.h;
                go20 go20Var = go20.b;
                if (!Intrinsics.f(pnyVar, go20Var)) {
                    Cancelable cancelable = fo20VarD.d;
                    if (cancelable != null) {
                        cancelable.cancel();
                    }
                    fo20VarD.d = null;
                    fo20VarD.a(go20Var, jo20.b);
                }
                fzq fzqVar = rek.e;
                ((rek) obj).getClass();
                break;
            case 12:
                Iterator it = ((List) ((w5x) obj2).getValue()).iterator();
                while (it.hasNext()) {
                    ((qj5) obj).b().b((nml) it.next());
                }
                break;
            case 13:
                ((oj5) obj2).f();
                ((gvl) obj).e = null;
                break;
            case 14:
                ((m7i) obj2).c((f8i) obj);
                break;
            case 15:
                cjq cjqVar = (cjq) obj2;
                if (cjqVar != null && (zhqVar = (zhq) obj) != null) {
                    ((m2b) zhqVar).D(cjqVar);
                    break;
                }
                break;
            case 16:
                ((ValueAnimator) obj2).removeUpdateListener((or8) obj);
                break;
            case 17:
                ((rx2) obj2).b((wj5) obj);
                break;
            case 18:
                nn1.D((Engine) obj2);
                EGLContext eGLContext = (EGLContext) obj;
                eGLContext.getClass();
                if (!EGL14.eglDestroyContext(EGL14.eglGetDisplay(0), eGLContext)) {
                    k530.f("Error destroying GL context.");
                    break;
                }
                break;
            case 19:
                ((ssa) obj2).b((rsa) obj);
                break;
            case 20:
                wlk wlkVar = (wlk) obj;
                ((Engine) obj2).getClass();
                wlkVar.getClass();
                try {
                    ect ectVar = gct.c;
                    wlkVar.b();
                    Unit unit = Unit.a;
                } catch (Throwable unused) {
                    ect ectVar2 = gct.c;
                    return;
                }
                break;
            case 21:
                t6l t6lVar = (t6l) obj;
                ((Engine) obj2).getClass();
                t6lVar.getClass();
                try {
                    ect ectVar3 = gct.c;
                    t6lVar.a();
                    Unit unit2 = Unit.a;
                } catch (Throwable unused2) {
                    ect ectVar4 = gct.c;
                    return;
                }
                break;
            case 22:
                Engine engine = (Engine) obj2;
                Renderer renderer = (Renderer) obj;
                renderer.getClass();
                try {
                    ect ectVar5 = gct.c;
                    engine.destroyRenderer(renderer);
                    Unit unit3 = Unit.a;
                } catch (Throwable unused3) {
                    ect ectVar6 = gct.c;
                    return;
                }
                break;
            case 23:
                Engine engine2 = (Engine) obj2;
                Scene scene = (Scene) obj;
                scene.getClass();
                try {
                    ect ectVar7 = gct.c;
                    engine2.destroyScene(scene);
                    Unit unit4 = Unit.a;
                } catch (Throwable unused4) {
                    ect ectVar8 = gct.c;
                    return;
                }
                break;
            case 24:
                Engine engine3 = (Engine) obj2;
                View view = (View) obj;
                engine3.getClass();
                view.getClass();
                try {
                    ect ectVar9 = gct.c;
                    engine3.destroyView(view);
                    Unit unit5 = Unit.a;
                } catch (Throwable unused5) {
                    ect ectVar10 = gct.c;
                    return;
                }
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                uhl uhlVar2 = (uhl) obj2;
                c4r c4rVar = (c4r) uhlVar2.getValue();
                if (c4rVar != null) {
                    b4r b4rVar = new b4r(c4rVar);
                    lgl lglVar = (lgl) obj;
                    if (lglVar != null) {
                        lglVar.b(b4rVar);
                    }
                    uhlVar2.setValue(null);
                }
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((iny) obj2).c.remove((Function1) obj);
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((pp00) obj2).j.remove((pp00) obj);
                break;
            default:
                pp00 pp00Var = (pp00) obj2;
                pp00Var.getClass();
                bp00 bp00Var = (bp00) ((nqw) ((cp00) obj).b).getValue();
                if (bp00Var != null) {
                    pp00Var.i.remove(bp00Var.b);
                }
                break;
        }
    }
}
