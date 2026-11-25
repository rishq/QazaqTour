package defpackage;

import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface$SurfaceClosedException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mtx implements d72 {
    public final /* synthetic */ otx b;
    public final /* synthetic */ ntx c;
    public final /* synthetic */ int d;
    public final /* synthetic */ hv2 e;
    public final /* synthetic */ hv2 f;

    public /* synthetic */ mtx(otx otxVar, ntx ntxVar, int i, hv2 hv2Var, hv2 hv2Var2) {
        this.b = otxVar;
        this.c = ntxVar;
        this.d = i;
        this.e = hv2Var;
        this.f = hv2Var2;
    }

    @Override // defpackage.d72
    /* JADX INFO: renamed from: apply */
    public final lpi mo567apply(Object obj) {
        ntx ntxVar = this.c;
        Surface surface = (Surface) obj;
        otx otxVar = this.b;
        otxVar.getClass();
        surface.getClass();
        try {
            ntxVar.d();
            ttx ttxVar = new ttx(surface, this.d, otxVar.g.a, this.e, this.f);
            ttxVar.l.c.k(new jtx(ntxVar, (byte) 0), pg9.b());
            oo3.D("Consumer can only be linked once.", ntxVar.r == null);
            ntxVar.r = ttxVar;
            return k4q.T(ttxVar);
        } catch (DeferrableSurface$SurfaceClosedException e) {
            return new dfg(e, (byte) 1);
        }
    }
}
