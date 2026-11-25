package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qez implements ho8 {
    public final /* synthetic */ sez b;

    public qez(sez sezVar) {
        this.b = sezVar;
    }

    @Override // defpackage.ho8
    public final void h6(l8i l8iVar) {
        l8iVar.getClass();
        w7i w7iVarB = vbh.B(l8iVar.getLifecycle());
        sez sezVar = this.b;
        Continuation continuation = null;
        ln1.f0(w7iVarB, null, null, new nez(sezVar, continuation, (byte) 0), 3);
        ln1.f0(vbh.B(l8iVar.getLifecycle()), null, null, new nez(sezVar, continuation, (byte) 1), 3);
    }

    @Override // defpackage.ho8
    public final void onDestroy(l8i l8iVar) {
        sez sezVar = this.b;
        sezVar.B.d();
        sezVar.A.d();
        y1x y1xVar = sezVar.v;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        sezVar.v = null;
        y1x y1xVar2 = sezVar.u;
        if (y1xVar2 != null) {
            y1xVar2.a(null);
        }
        sezVar.u = null;
    }

    @Override // defpackage.ho8
    public final void onPause(l8i l8iVar) {
        sez sezVar = this.b;
        sezVar.C.g(Boolean.FALSE);
        sezVar.z.d();
        y1x y1xVar = sezVar.v;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        sezVar.F = true;
        sezVar.J = false;
        b40 b40Var = (b40) sezVar.e.K();
        sezVar.w = b40Var != null ? !b40Var.equals(b40.NONE) : false;
    }

    @Override // defpackage.ho8
    public final void onResume(l8i l8iVar) {
        l8iVar.getClass();
        sez sezVar = this.b;
        x93 x93Var = sezVar.C;
        al5 al5Var = sezVar.z;
        gif gifVar = sezVar.h;
        y1x y1xVar = sezVar.v;
        Continuation continuation = null;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        ycd ycdVarT = sezVar.o.t();
        vu9 vu9Var = wu9.c;
        sezVar.v = uq50.O(new ced(o41.u(ycdVarT, bb20.G0(500, cv9.MILLISECONDS)), new lhy((Object) this, (Object) sezVar, continuation, (byte) 3), (byte) 2), vbh.B(l8iVar.getLifecycle()));
        int i = 0;
        int i2 = 1;
        Class<sez> cls = sez.class;
        al5Var.a(cn1.l0(sezVar.a.P.q(sezVar.g).f(100L).j(gifVar), new ylx(i2, sezVar, cls, "onTrackRecordingError", "onTrackRecordingError(Ljava/lang/Throwable;)V", i, (byte) 16), new ylx(i2, sezVar, cls, "onGpsStatusChanged", "onGpsStatusChanged(Lcom/alltrails/base/trackrecorder/GpsStatus;)V", i, (byte) 15), 2));
        al5Var.a(ln1.D0(new qin(ln1.I(new vf3(sezVar.b.j(), (byte) 5), new nhn(x93Var, (byte) 1)).q(new s3x(new fmy((byte) 18), (byte) 21)), new s3x(new fmy((byte) 19), (byte) 22), (byte) 0).z(iez.a, new s3x(new xhw((byte) 21), (byte) 23)).x(jez.class).E(tvu.a).w(gifVar), "TrackRecorderWatcher", null, null, new hez(sezVar, (byte) 5), 6));
        ln1.f0(vbh.B(l8iVar.getLifecycle()), null, null, new nez(sezVar, continuation, (byte) 2), 3);
        x93Var.g(Boolean.TRUE);
        sezVar.J = true;
    }
}
