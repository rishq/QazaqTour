package defpackage;

import android.content.Context;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.view.View;
import android.view.Window;
import androidx.camera.core.CameraControl$OperationCanceledException;
import com.mapbox.maps.MapView;
import com.mapbox.maps.renderer.MapboxRenderer;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hmd implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ hmd(MapView.OnSnapshotReady onSnapshotReady, MapboxRenderer mapboxRenderer, boolean z) {
        this.b = (byte) 1;
        this.d = onSnapshotReady;
        this.e = mapboxRenderer;
        this.c = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [imd, jy3] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                final jmd jmdVar = (jmd) this.d;
                boolean z = this.c;
                final tw3 tw3Var = (tw3) this.e;
                ky3 ky3Var = jmdVar.a;
                ((HashSet) ky3Var.b.b).remove(jmdVar.t);
                jmdVar.s = z;
                if (!jmdVar.d) {
                    tw3Var.b(new CameraControl$OperationCanceledException("Camera is not active."));
                } else {
                    final long jW = jmdVar.a.w();
                    ?? r3 = new jy3() { // from class: imd
                        @Override // defpackage.jy3
                        public final boolean a(TotalCaptureResult totalCaptureResult) {
                            boolean z2 = ((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_MODE)).intValue() == 5;
                            chj.D("FocusMeteringControl", "enableExternalFlashAeMode: isAeModeExternalFlash = " + z2);
                            if (z2 != jmdVar.s || !ky3.s(totalCaptureResult, jW)) {
                                return false;
                            }
                            chj.D("FocusMeteringControl", "enableExternalFlashAeMode: session updated with isAeModeExternalFlash = " + z2);
                            tw3Var.a(null);
                            return true;
                        }
                    };
                    jmdVar.t = r3;
                    jmdVar.a.k(r3);
                }
                break;
            case 1:
                MapboxRenderer.snapshot$lambda$4((MapView.OnSnapshotReady) this.d, (MapboxRenderer) this.e, this.c);
                break;
            case 2:
                c31.f((Context) this.d, this.c, (hey) this.e);
                break;
            default:
                boolean z2 = this.c;
                f04 f04Var = (f04) this.d;
                View view = (View) this.e;
                if (!z2) {
                    Window windowA = j630.a(view);
                    if (windowA != null) {
                        f04Var.j(windowA);
                    }
                } else {
                    f04Var.c(view);
                }
                break;
        }
    }

    public /* synthetic */ hmd(Object obj, boolean z, Object obj2, byte b) {
        this.b = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
    }

    public /* synthetic */ hmd(boolean z, f04 f04Var, View view) {
        this.b = (byte) 3;
        this.c = z;
        this.d = f04Var;
        this.e = view;
    }
}
