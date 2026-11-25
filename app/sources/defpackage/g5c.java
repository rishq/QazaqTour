package defpackage;

import android.animation.Animator;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class g5c extends f53 {
    public boolean g;
    public final /* synthetic */ ExtendedFloatingActionButton h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5c(ExtendedFloatingActionButton extendedFloatingActionButton, s0f s0fVar) {
        super(extendedFloatingActionButton, s0fVar);
        this.h = extendedFloatingActionButton;
    }

    @Override // defpackage.f53
    public final void d() {
        super.d();
        this.g = true;
    }

    @Override // defpackage.f53
    public final void e() {
        this.d.c = null;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.h;
        extendedFloatingActionButton.t = (byte) 0;
        if (this.g) {
            return;
        }
        extendedFloatingActionButton.setVisibility(8);
    }

    @Override // defpackage.f53
    public final void f(Animator animator) {
        s0f s0fVar = this.d;
        Animator animator2 = (Animator) s0fVar.c;
        if (animator2 != null) {
            animator2.cancel();
        }
        s0fVar.c = animator;
        this.g = false;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.h;
        extendedFloatingActionButton.setVisibility(0);
        extendedFloatingActionButton.t = (byte) 1;
    }

    @Override // defpackage.f53
    public final void g() {
        this.h.setVisibility(8);
    }

    @Override // defpackage.f53
    public final boolean h() {
        zf4 zf4Var = ExtendedFloatingActionButton.G;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.h;
        int visibility = extendedFloatingActionButton.getVisibility();
        byte b = extendedFloatingActionButton.t;
        if (visibility == 0) {
            if (b != 1) {
                return false;
            }
        } else if (b == 2) {
            return false;
        }
        return true;
    }
}
