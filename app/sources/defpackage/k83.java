package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import ch.qos.logback.core.net.SyslogConstants;
import com.mapbox.maps.MapboxMap;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class k83 {
    public final ArrayList a;

    public k83(byte b) {
        switch (b) {
            case 1:
                this.a = new ArrayList();
                break;
            default:
                this.a = new ArrayList();
                break;
        }
    }

    public void a(MapboxMap mapboxMap, rk5 rk5Var, int i) {
        mapboxMap.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(134101520);
        b(mapboxMap, wceVar, (i & SyslogConstants.LOG_ALERT) | 520);
        isg.f(Unit.a, new d81(this, mapboxMap, (byte) 5), wceVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new i83(this, mapboxMap, i, (byte) 0);
    }

    public void b(MapboxMap mapboxMap, rk5 rk5Var, int i) {
        mapboxMap.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-934899378);
        wceVar.G0(-492369756);
        Object objO0 = wceVar.o0();
        if (objO0 == qk5.a) {
            objO0 = new SnapshotStateList();
            wceVar.R0(objO0);
        }
        wceVar.w(false);
        isg.f(this.a, new cc1(this, (SnapshotStateList) objO0, mapboxMap), wceVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new i83(this, mapboxMap, i, (byte) 1);
    }

    public boolean c(int i, yce yceVar, Object obj) {
        ArrayList arrayList = yceVar.a;
        if (arrayList == null) {
            d(i, yceVar, null);
            return true;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj2 = arrayList.get(i2);
            if (!(obj2 instanceof s01)) {
                if (!(obj2 instanceof yce)) {
                    lr6.i(obj2, "Unexpected child source info ");
                    break;
                }
                if (c(i, (yce) obj2, obj)) {
                    d(0, yceVar, obj2);
                    return true;
                }
            } else if (obj2.equals(obj)) {
                d(0, yceVar, obj2);
                return true;
            }
        }
        return false;
    }

    public void d(int i, yce yceVar, Object obj) {
        this.a.add(new bk5(i, null, null));
    }

    public void e(int i, Object obj, yce yceVar, Object obj2) {
        if (Intrinsics.f(obj, qk5.a)) {
            d(i, yceVar, null);
        }
    }
}
