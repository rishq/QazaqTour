package defpackage;

import com.google.android.filament.Camera;
import com.google.android.filament.Engine;
import com.google.android.filament.EntityManager;
import com.google.android.filament.View;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class n4n extends l4n {
    public n4n(Engine engine) {
        super(engine, EntityManager.get().create());
    }

    public final sbd B(View view) {
        Camera camera = view.getCamera();
        camera.getClass();
        wkk wkkVarO = psg.O(camera);
        float[] fArr = new float[16];
        camera.getViewMatrix(fArr);
        vbd vbdVarA = wkkVarO.b(x2j.o0(fArr)).a(new vbd(i(), 1.0f));
        float f = vbdVarA.d;
        float f2 = ((vbdVarA.a / f) / 2.0f) + 0.5f;
        sbd sbdVar = new sbd(f2, ((vbdVarA.b / f) / 2.0f) + 0.5f);
        sbdVar.a = f2 * view.getViewport().width;
        sbdVar.b = (1.0f - sbdVar.b) * view.getViewport().height;
        return sbdVar;
    }

    @Override // defpackage.l4n
    public final boolean k() {
        return false;
    }
}
