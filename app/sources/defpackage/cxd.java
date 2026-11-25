package defpackage;

import android.util.Log;
import androidx.fragment.app.Fragment;
import com.mapbox.maps.MapView;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cxd implements f8i {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cxd(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.f8i
    public final void z4(l8i l8iVar, j7i j7iVar) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                fxd fxdVar = (fxd) obj;
                if (j7iVar == j7i.ON_DESTROY) {
                    Fragment fragment = (Fragment) l8iVar;
                    Object obj2 = null;
                    for (Object obj3 : (Iterable) fxdVar.b().f.b.getValue()) {
                        if (((nml) obj3).g.equals(fragment.getTag())) {
                            obj2 = obj3;
                        }
                    }
                    nml nmlVar = (nml) obj2;
                    if (nmlVar != null) {
                        if (fxd.n()) {
                            Log.v("FragmentNavigator", "Marking transition complete for entry " + nmlVar + " due to fragment " + l8iVar + " lifecycle reaching DESTROYED");
                        }
                        fxdVar.b().b(nmlVar);
                    }
                }
                break;
            case 1:
                ((Function2) obj).invoke(l8iVar, j7iVar);
                break;
            case 2:
                MapView mapView = (MapView) obj;
                mapView.getClass();
                switch (kek.a[j7iVar.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                        break;
                    case 4:
                        mapView.onStart();
                        break;
                    case 5:
                        mapView.onStop();
                        break;
                    case 6:
                        mapView.onResume();
                        break;
                    default:
                        ea20.q();
                        break;
                }
                break;
            case 3:
                vml vmlVar = (vml) obj;
                vmlVar.r = j7iVar.getTargetState();
                if (vmlVar.c != null) {
                    for (nml nmlVar2 : CollectionsKt.O0(vmlVar.f)) {
                        nmlVar2.getClass();
                        ivf ivfVar = nmlVar2.i;
                        nml nmlVar3 = (nml) ivfVar.d;
                        k7i targetState = j7iVar.getTargetState();
                        targetState.getClass();
                        nmlVar3.e = targetState;
                        ivfVar.g = j7iVar.getTargetState();
                        ivfVar.n();
                    }
                }
                break;
            case 4:
                jj5 jj5Var = (jj5) obj;
                jj5Var.getClass();
                jj5Var.c = j7iVar.getTargetState();
                jj5Var.a();
                break;
            default:
                hqu hquVar = (hqu) obj;
                if (j7iVar == j7i.ON_START) {
                    hquVar.h = true;
                } else if (j7iVar == j7i.ON_STOP) {
                    hquVar.h = false;
                }
                break;
        }
    }
}
