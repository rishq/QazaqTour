package defpackage;

import com.google.android.gms.common.api.Status;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class z060 extends po60 {
    public final /* synthetic */ byte d = 0;
    public final WeakReference e;
    public final WeakReference f;

    public z060(HashMap map, e140 e140Var, vo30 vo30Var) {
        super(vo30Var);
        this.e = new WeakReference(map);
        this.f = new WeakReference(e140Var);
    }

    @Override // defpackage.mq30
    public final void a4(Status status) {
        switch (this.d) {
            case 0:
                Map map = (Map) this.e.get();
                Object obj = this.f.get();
                status.getClass();
                if (!status.isSuccess() && map != null && obj != null) {
                    synchronized (map) {
                        try {
                            vq60 vq60Var = (vq60) map.remove(obj);
                            if (vq60Var != null) {
                                vq60Var.n3();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                i4(status);
                return;
            default:
                Map map2 = (Map) this.e.get();
                Object obj2 = this.f.get();
                status.getClass();
                if (status.b == 4002 && map2 != null && obj2 != null) {
                    synchronized (map2) {
                        try {
                            vq60 vq60Var2 = (vq60) map2.remove(obj2);
                            if (vq60Var2 != null) {
                                vq60Var2.n3();
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                }
                i4(status);
                return;
        }
    }

    public z060(HashMap map, e140 e140Var, ym60 ym60Var) {
        super(ym60Var);
        this.e = new WeakReference(map);
        this.f = new WeakReference(e140Var);
    }
}
