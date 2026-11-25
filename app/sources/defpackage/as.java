package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.mapbox.common.Cancelable;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class as implements fj9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ as(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // defpackage.fj9
    public final void dispose() {
        m7i lifecycle;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                sqw sqwVar = ((bs) obj3).a;
                f8v f8vVar = (f8v) obj2;
                if (sqwVar.get(f8vVar) == ((c8v) ((uhl) obj).getValue())) {
                    sqwVar.remove(f8vVar);
                }
                break;
            case 1:
                ((Cancelable) obj3).cancel();
                if (((String) obj2) != null) {
                    ((MapboxMap) obj).getStyle(x90.b);
                }
                break;
            case 2:
                ((SnapshotStateList) obj3).remove(obj2);
                ((qc1) obj).e.j(obj2);
                break;
            case 3:
                ((bc5) obj3).cancel();
                xb5 xb5Var = (xb5) obj2;
                xb5Var.getClass();
                if (Intrinsics.f(xb5Var.a, (MapView) obj)) {
                    xb5Var.a = null;
                }
                break;
            case 4:
                nml nmlVar = (nml) obj2;
                ((pd9) obj3).b().b(nmlVar);
                ((SnapshotStateList) obj).remove(nmlVar);
                break;
            case 5:
                ((l8i) obj3).getLifecycle().c((z7i) obj2);
                m8i m8iVar = (m8i) ((els) obj).b;
                if (m8iVar != null) {
                    m8iVar.a();
                }
                break;
            case 6:
                ((l8i) obj3).getLifecycle().c((z7i) obj2);
                vx2 vx2Var = (vx2) ((els) obj).b;
                if (vx2Var != null) {
                    vx2Var.a();
                }
                break;
            case 7:
                ((npj) obj3).a.removePlugin((String) obj2);
                ((uhl) obj).setValue(null);
                break;
            case 8:
                HashMap map = (HashMap) obj;
                els elsVar = (els) obj2;
                els elsVar2 = (els) obj3;
                Cancelable cancelable = (Cancelable) elsVar2.b;
                if (cancelable != null) {
                    cancelable.cancel();
                }
                elsVar2.b = null;
                Cancelable cancelable2 = (Cancelable) elsVar.b;
                if (cancelable2 != null) {
                    cancelable2.cancel();
                }
                elsVar.b = null;
                Collection collectionValues = map.values();
                collectionValues.getClass();
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    ((Cancelable) it.next()).cancel();
                }
                map.clear();
                break;
            case 9:
                ((zks) obj3).b = false;
                ((Cancelable) obj2).cancel();
                ((Function1) obj).invoke(null);
                break;
            case 10:
                uny.d((MapView) obj3).c.remove((qek) obj2);
                rek rekVar = (rek) obj;
                ((nqw) rekVar.c).setValue(null);
                ((nqw) rekVar.d).setValue(null);
                break;
            case 11:
                m7h m7hVar = (m7h) ((els) obj3).b;
                if (m7hVar != null) {
                    m7hVar.a(null);
                }
                ((Cancelable) obj2).cancel();
                ((Cancelable) obj).cancel();
                break;
            case 12:
                l8i l8iVar = (l8i) obj3;
                if (l8iVar != null && (lifecycle = l8iVar.getLifecycle()) != null) {
                    lifecycle.c((cxd) obj2);
                }
                jj5 jj5Var = (jj5) obj;
                j7i j7iVar = j7i.ON_DESTROY;
                jj5Var.getClass();
                jj5Var.c = j7iVar.getTargetState();
                jj5Var.a();
                break;
            case 13:
                fju fjuVar = (fju) obj3;
                mju mjuVar = (mju) obj;
                if (fjuVar.c.j(obj2) == mjuVar) {
                    Map map2 = fjuVar.b;
                    Map mapE = mjuVar.e();
                    if (!mapE.isEmpty()) {
                        map2.put(obj2, mapE);
                    } else {
                        map2.remove(obj2);
                    }
                }
                break;
            default:
                ((e64) obj3).invoke();
                ((l8i) obj2).getLifecycle().c((pp) obj);
                break;
        }
    }
}
