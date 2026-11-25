package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g54 implements s96 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g54(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.s96
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((Surface) obj3).release();
                ((SurfaceTexture) obj2).release();
                break;
            case 1:
                gr8 gr8Var = (gr8) obj3;
                ttx ttxVar = (ttx) obj2;
                ttxVar.close();
                Surface surface = (Surface) gr8Var.i.remove(ttxVar);
                if (surface != null) {
                    gbl gblVar = gr8Var.b;
                    j6e.d((AtomicBoolean) gblVar.c, true);
                    j6e.c((Thread) gblVar.e);
                    gblVar.n(surface, true);
                }
                break;
            default:
                su9 su9Var = (su9) obj3;
                ttx ttxVar2 = (ttx) obj2;
                ttxVar2.close();
                Surface surface2 = (Surface) su9Var.i.remove(ttxVar2);
                if (surface2 != null) {
                    qu9 qu9Var = su9Var.b;
                    j6e.d((AtomicBoolean) qu9Var.c, true);
                    j6e.c((Thread) qu9Var.e);
                    qu9Var.n(surface2, true);
                }
                break;
        }
    }
}
