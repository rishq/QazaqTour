package defpackage;

import android.os.Build;
import android.view.SurfaceView;
import android.view.View;
import android.widget.ImageView;
import androidx.media3.ui.PlayerView;
import androidx.media3.ui.SubtitleView;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fjq implements xhq, View.OnClickListener, jiq, ciq {
    public final suy b = new suy();
    public Object c;
    public final /* synthetic */ PlayerView d;

    public fjq(PlayerView playerView) {
        this.d = playerView;
    }

    @Override // defpackage.xhq
    public final void C(int i, boolean z) {
        int i2 = PlayerView.H;
        PlayerView playerView = this.d;
        playerView.k();
        if (!playerView.c() || !playerView.E) {
            playerView.e(false);
            return;
        }
        kiq kiqVar = playerView.m;
        if (kiqVar != null) {
            kiqVar.f();
        }
    }

    @Override // defpackage.xhq
    public final void E(e07 e07Var) {
        SubtitleView subtitleView = this.d.j;
        if (subtitleView != null) {
            subtitleView.setCues(e07Var.a);
        }
    }

    @Override // defpackage.xhq
    public final void F(lfz lfzVar) {
        PlayerView playerView = this.d;
        zhq zhqVar = playerView.t;
        zhqVar.getClass();
        m2b m2bVar = (m2b) zhqVar;
        avy avyVarL = m2bVar.u(17) ? m2bVar.l() : avy.a;
        if (avyVarL.p()) {
            this.c = null;
        } else {
            boolean zU = m2bVar.u(30);
            suy suyVar = this.b;
            if (!zU || m2bVar.m().a.isEmpty()) {
                Object obj = this.c;
                if (obj != null) {
                    int iB = avyVarL.b(obj);
                    if (iB != -1) {
                        if (m2bVar.h() == avyVarL.f(iB, suyVar, false).c) {
                            return;
                        }
                    }
                    this.c = null;
                }
            } else {
                this.c = avyVarL.f(m2bVar.i(), suyVar, true).b;
            }
        }
        playerView.n(false);
    }

    @Override // defpackage.xhq
    public final void b(pi20 pi20Var) {
        PlayerView playerView;
        zhq zhqVar;
        if (pi20Var.equals(pi20.d) || (zhqVar = (playerView = this.d).t) == null || ((m2b) zhqVar).q() == 1) {
            return;
        }
        playerView.j();
    }

    @Override // defpackage.xhq
    public final void g(int i) {
        int i2 = PlayerView.H;
        PlayerView playerView = this.d;
        playerView.k();
        playerView.m();
        if (!playerView.c() || !playerView.E) {
            playerView.e(false);
            return;
        }
        kiq kiqVar = playerView.m;
        if (kiqVar != null) {
            kiqVar.f();
        }
    }

    @Override // defpackage.xhq
    public final void k(int i, yhq yhqVar, yhq yhqVar2) {
        kiq kiqVar;
        int i2 = PlayerView.H;
        PlayerView playerView = this.d;
        if (playerView.c() && playerView.E && (kiqVar = playerView.m) != null) {
            kiqVar.f();
        }
    }

    @Override // defpackage.xhq
    public final void n() {
        PlayerView playerView = this.d;
        View view = playerView.d;
        if (view != null) {
            view.setVisibility(4);
            if (!playerView.a()) {
                playerView.b();
                return;
            }
            ImageView imageView = playerView.h;
            if (imageView != null) {
                imageView.setVisibility(4);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        OnClickBytecodeEntrypoint.onClick(view);
        int i = PlayerView.H;
        this.d.i();
    }

    @Override // defpackage.xhq
    public final void x(int i, int i2) {
        PlayerView playerView = this.d;
        View view = playerView.e;
        if (Build.VERSION.SDK_INT == 34 && (view instanceof SurfaceView) && playerView.G) {
            ijq ijqVar = playerView.g;
            ijqVar.getClass();
            playerView.p.post(new h1(ijqVar, (SurfaceView) view, new vke(playerView, (byte) 18), (byte) 26));
        }
    }
}
