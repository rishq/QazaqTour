package defpackage;

import com.mapbox.maps.MapboxStyleManager;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class jfx extends t5k {
    public final MapboxStyleManager b;
    public final to6 c;
    public final e6x d;

    public jfx(MapboxStyleManager mapboxStyleManager, to6 to6Var) {
        mapboxStyleManager.getClass();
        this.b = mapboxStyleManager;
        this.c = to6Var;
        this.d = al6.O(null);
    }

    @Override // defpackage.t5k
    public void d(t5k t5kVar) {
        t5kVar.getClass();
        if (!(t5kVar instanceof gex)) {
            this.d.l(this.b);
            return;
        }
        ln1.f0(this.c, null, null, new mtv((Object) t5kVar, (Object) this, (Continuation) null, (byte) 22), 3);
    }

    public final void h(Function1 function1) {
        MapboxStyleManager mapboxStyleManager = (MapboxStyleManager) this.d.getValue();
        if (mapboxStyleManager != null) {
            function1.invoke(mapboxStyleManager);
            return;
        }
        ln1.f0(this.c, null, null, new mtv((Object) this, (Object) function1, (Continuation) null, (byte) 21), 3);
    }
}
