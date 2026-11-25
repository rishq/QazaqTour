package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import ch.qos.logback.core.net.SyslogConstants;
import com.mapbox.maps.MapboxMap;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vsh extends k83 {
    public final ArrayList b;

    public vsh() {
        super((byte) 0);
        this.b = new ArrayList();
    }

    public final void f(MapboxMap mapboxMap, String str, rk5 rk5Var, int i) {
        mapboxMap.getClass();
        str.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-956196705);
        int i2 = i & 896;
        a(mapboxMap, wceVar, i2 | 8);
        g(mapboxMap, str, wceVar, i2 | (i & SyslogConstants.LOG_ALERT) | 8);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new ush(this, mapboxMap, str, i, (byte) 0);
    }

    public final void g(MapboxMap mapboxMap, String str, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(80087338);
        wceVar.G0(-492369756);
        Object objO0 = wceVar.o0();
        if (objO0 == qk5.a) {
            objO0 = new SnapshotStateList();
            wceVar.R0(objO0);
        }
        wceVar.w(false);
        isg.f(this.b, new wkh((byte) 1, str, this, (SnapshotStateList) objO0, mapboxMap), wceVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new ush(this, mapboxMap, str, i, (byte) 1);
    }
}
