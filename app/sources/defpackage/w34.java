package defpackage;

import com.google.android.filament.Camera;
import com.google.android.filament.Engine;
import com.google.android.filament.EntityManager;
import com.google.android.filament.View;
import com.google.android.filament.Viewport;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class w34 extends l4n {
    public final double q;
    public float r;
    public float s;
    public View t;

    /* JADX WARN: Illegal instructions before constructor call */
    public w34(Engine engine) {
        int iCreate = EntityManager.get().create();
        this(engine, iCreate);
        engine.createCamera(iCreate).getClass();
        Unit unit = Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003b  */
    public static void C(w34 w34Var, int i) {
        double dDoubleValue;
        double d = w34Var.q;
        float f = (i & 2) != 0 ? w34Var.r : 0.5f;
        float f2 = (i & 4) != 0 ? w34Var.s : 100000.0f;
        View view = w34Var.t;
        Viewport viewport = view != null ? view.getViewport() : null;
        if (viewport != null) {
            double d2 = ((double) viewport.width) / ((double) viewport.height);
            Double dValueOf = Double.isNaN(d2) ? null : Double.valueOf(d2);
            if (dValueOf != null) {
                dDoubleValue = dValueOf.doubleValue();
            } else {
                dDoubleValue = 1.0d;
            }
        } else {
            dDoubleValue = 1.0d;
        }
        if (w34Var.t != null) {
            w34Var.B().setLensProjection(d, dDoubleValue, f, f2);
        }
    }

    public final Camera B() {
        Camera cameraComponent = this.b.getCameraComponent(this.c);
        cameraComponent.getClass();
        return cameraComponent;
    }

    @Override // defpackage.l4n
    public final void a() {
        Camera cameraB = B();
        Engine engine = this.b;
        engine.getClass();
        try {
            ect ectVar = gct.c;
            engine.destroyCameraComponent(cameraB.getEntity());
            Unit unit = Unit.a;
        } catch (Throwable unused) {
            ect ectVar2 = gct.c;
        }
        super.a();
    }

    @Override // defpackage.l4n
    public final boolean k() {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w34(Engine engine, int i) {
        super(engine, i);
        engine.getClass();
        this.q = 28.0d;
        this.r = 0.01f;
        this.s = 1000.0f;
    }
}
