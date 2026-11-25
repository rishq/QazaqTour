package defpackage;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jo8 implements f8i {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;

    public jo8(k8i k8iVar) {
        this.b = (byte) 2;
        this.c = k8iVar;
        xn4 xn4Var = xn4.c;
        Class<?> cls = k8iVar.getClass();
        vn4 vn4Var = (vn4) xn4Var.a.get(cls);
        this.d = vn4Var == null ? xn4Var.a(cls, null) : vn4Var;
    }

    @Override // defpackage.f8i
    public final void z4(l8i l8iVar, j7i j7iVar) {
        byte b = this.b;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ho8 ho8Var = (ho8) obj;
                switch (io8.a[j7iVar.ordinal()]) {
                    case 1:
                        ho8Var.h6(l8iVar);
                        break;
                    case 2:
                        ho8Var.onStart(l8iVar);
                        break;
                    case 3:
                        ho8Var.onResume(l8iVar);
                        break;
                    case 4:
                        ho8Var.onPause(l8iVar);
                        break;
                    case 5:
                        ho8Var.onStop(l8iVar);
                        break;
                    case 6:
                        ho8Var.onDestroy(l8iVar);
                        break;
                    case 7:
                        k530.l("ON_ANY must not been send by anybody");
                        break;
                    default:
                        k530.a();
                        break;
                }
                f8i f8iVar = (f8i) obj2;
                if (f8iVar != null) {
                    f8iVar.z4(l8iVar, j7iVar);
                }
                break;
            case 1:
                if (j7iVar == j7i.ON_START) {
                    ((m7i) obj).c(this);
                    ((fqu) obj2).a();
                }
                break;
            default:
                k8i k8iVar = (k8i) obj;
                HashMap map = ((vn4) obj2).a;
                vn4.a((List) map.get(j7iVar), l8iVar, j7iVar, k8iVar);
                vn4.a((List) map.get(j7i.ON_ANY), l8iVar, j7iVar, k8iVar);
                break;
        }
    }

    public /* synthetic */ jo8(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
