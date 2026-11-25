package defpackage;

import android.util.Log;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dxd implements f8i {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dxd(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // defpackage.f8i
    public final void z4(l8i l8iVar, j7i j7iVar) {
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                fxd fxdVar = (fxd) obj2;
                nml nmlVar = (nml) obj;
                if (j7iVar == j7i.ON_RESUME && ((List) fxdVar.b().e.b.getValue()).contains(nmlVar)) {
                    if (fxd.n()) {
                        Log.v("FragmentNavigator", "Marking transition complete for entry " + nmlVar + " due to fragment " + l8iVar + " view lifecycle reaching RESUMED");
                    }
                    fxdVar.b().b(nmlVar);
                }
                if (j7iVar == j7i.ON_DESTROY) {
                    if (fxd.n()) {
                        Log.v("FragmentNavigator", "Marking transition complete for entry " + nmlVar + " due to fragment " + l8iVar + " view lifecycle reaching DESTROYED");
                    }
                    fxdVar.b().b(nmlVar);
                }
                break;
            case 1:
                uhl uhlVar = (uhl) obj;
                if (j7iVar == ((j7i) obj2)) {
                    ((Function0) uhlVar.getValue()).invoke();
                }
                break;
            default:
                mzk mzkVar = (mzk) obj2;
                g0l g0lVar = (g0l) obj;
                mzkVar.getClass();
                if (j7iVar == j7i.ON_DESTROY) {
                    mzkVar.a(g0lVar);
                }
                break;
        }
    }
}
