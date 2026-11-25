package defpackage;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dd50 implements sl60 {
    public final wl60 a;
    public final wl60 b;
    public final wl60 c;
    public final wl60 d;
    public final wl60 e;
    public final wl60 f;
    public final wl60 g;
    public final wl60 h;

    public dd50(tl60 tl60Var, iu40 iu40Var, su40 su40Var, q050 q050Var, wl60 wl60Var, rl60 rl60Var, rl60 rl60Var2, rl60 rl60Var3) {
        this.a = tl60Var;
        this.b = iu40Var;
        this.c = su40Var;
        this.d = q050Var;
        this.e = wl60Var;
        this.f = rl60Var;
        this.g = rl60Var2;
        this.h = rl60Var3;
    }

    @Override // defpackage.wl60
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final cd50 g() {
        av40 av40Var = (av40) this.a.g();
        Context contextA = ((iu40) this.b).a();
        VersionInfoParcel versionInfoParcelA = ((su40) this.c).a();
        dq50 dq50VarA = ((q050) this.d).a();
        pp40 pp40Var = qp40.a;
        av50.b(pp40Var);
        return new cd50(av40Var, contextA, versionInfoParcelA, dq50VarA, pp40Var, (String) this.e.g(), (hs50) this.f.g(), (ia50) this.g.g(), new u4u((byte) 16), (ScheduledExecutorService) this.h.g());
    }
}
