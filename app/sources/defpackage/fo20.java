package defpackage;

import android.os.Handler;
import android.os.Looper;
import com.mapbox.common.Cancelable;
import com.mapbox.maps.MapController;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fo20 implements d9k {
    public Cancelable d;
    public xs2 e;
    public m04 f;
    public final Handler b = new Handler(Looper.getMainLooper());
    public final CopyOnWriteArraySet c = new CopyOnWriteArraySet();
    public final eo20 g = new eo20(this);
    public pny h = go20.b;
    public final co20 i = new co20();

    public final void a(pny pnyVar, jo20 jo20Var) {
        if (pnyVar.equals(this.h)) {
            return;
        }
        pny pnyVar2 = this.h;
        this.h = pnyVar;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            pny pnyVar3 = pnyVar;
            this.b.post(new fr8((qek) it.next(), pnyVar2, pnyVar3, jo20Var, (byte) 10));
            pnyVar = pnyVar3;
        }
    }

    @Override // defpackage.d9k
    public final void c() {
        m04 m04Var = this.f;
        if (m04Var == null) {
            Intrinsics.l("cameraPlugin");
            throw null;
        }
        eo20 eo20Var = this.g;
        eo20Var.getClass();
        ((z04) m04Var).k.remove(eo20Var);
    }

    @Override // defpackage.d9k
    public final void g(xs2 xs2Var) {
        this.e = xs2Var;
        m04 m04VarD = isg.D((MapController) xs2Var.g);
        this.f = m04VarD;
        eo20 eo20Var = this.g;
        eo20Var.getClass();
        ((z04) m04VarD).k.add(eo20Var);
        new g7(xs2Var, new xs8());
    }

    @Override // defpackage.d9k
    public final void initialize() {
    }
}
