package defpackage;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.e;
import androidx.fragment.app.f0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zq8 extends e {
    public final Object b;
    public final boolean c;
    public final Object d;

    public zq8(f0 f0Var, boolean z, boolean z2) {
        super(f0Var);
        Fragment fragment = f0Var.c;
        mww mwwVar = f0Var.a;
        mww mwwVar2 = mww.VISIBLE;
        this.b = mwwVar == mwwVar2 ? z ? fragment.getReenterTransition() : fragment.getEnterTransition() : z ? fragment.getReturnTransition() : fragment.getExitTransition();
        this.c = f0Var.a == mwwVar2 ? z ? fragment.getAllowReturnTransitionOverlap() : fragment.getAllowEnterTransitionOverlap() : true;
        this.d = z2 ? z ? fragment.getSharedElementReturnTransition() : fragment.getSharedElementEnterTransition() : null;
    }

    public final uzd b() {
        Object obj = this.b;
        uzd uzdVarC = c(obj);
        Object obj2 = this.d;
        uzd uzdVarC2 = c(obj2);
        if (uzdVarC == null || uzdVarC2 == null || uzdVarC == uzdVarC2) {
            return uzdVarC == null ? uzdVarC2 : uzdVarC;
        }
        nxa.c("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ", this.a.c, " returned Transition ", obj, " which uses a different Transition  type than its shared element transition ", obj2);
        return null;
    }

    public final uzd c(Object obj) {
        if (obj == null) {
            return null;
        }
        szd szdVar = nzd.a;
        if (szdVar.g(obj)) {
            return szdVar;
        }
        uzd uzdVar = nzd.b;
        if (uzdVar != null && uzdVar.g(obj)) {
            return uzdVar;
        }
        StringBuilder sb = new StringBuilder("Transition ");
        sb.append(obj);
        Fragment fragment = this.a.c;
        sb.append(" for fragment ");
        sb.append(fragment);
        sb.append(" is not a valid framework Transition or AndroidX Transition");
        throw new IllegalArgumentException(sb.toString());
    }
}
