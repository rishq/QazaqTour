package defpackage;

import android.animation.Animator;
import com.alltrails.alltrails.R;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class h5c extends f53 {
    public final /* synthetic */ ExtendedFloatingActionButton g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5c(ExtendedFloatingActionButton extendedFloatingActionButton, s0f s0fVar) {
        super(extendedFloatingActionButton, s0fVar);
        this.g = extendedFloatingActionButton;
    }

    @Override // defpackage.f53
    public final int c() {
        return R.animator.mtrl_extended_fab_show_motion_spec;
    }

    @Override // defpackage.f53
    public final void e() {
        this.d.c = null;
        this.g.t = (byte) 0;
    }

    @Override // defpackage.f53
    public final void f(Animator animator) {
        s0f s0fVar = this.d;
        Animator animator2 = (Animator) s0fVar.c;
        if (animator2 != null) {
            animator2.cancel();
        }
        s0fVar.c = animator;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.g;
        extendedFloatingActionButton.setVisibility(0);
        extendedFloatingActionButton.t = (byte) 2;
    }

    @Override // defpackage.f53
    public final void g() {
        ExtendedFloatingActionButton extendedFloatingActionButton = this.g;
        extendedFloatingActionButton.setVisibility(0);
        extendedFloatingActionButton.setAlpha(1.0f);
        extendedFloatingActionButton.setScaleY(1.0f);
        extendedFloatingActionButton.setScaleX(1.0f);
    }

    @Override // defpackage.f53
    public final boolean h() {
        zf4 zf4Var = ExtendedFloatingActionButton.G;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.g;
        int visibility = extendedFloatingActionButton.getVisibility();
        byte b = extendedFloatingActionButton.t;
        if (visibility != 0) {
            if (b != 2) {
                return false;
            }
        } else if (b == 1) {
            return false;
        }
        return true;
    }
}
