package defpackage;

import com.alltrails.alltrails.ui.navigator.NavigatorComposeFragment;
import com.alltrails.alltrails.ui.navigator.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t8m implements fu20 {
    public final /* synthetic */ fu20 b;
    public final /* synthetic */ NavigatorComposeFragment c;

    public t8m(a9m a9mVar, NavigatorComposeFragment navigatorComposeFragment) {
        this.b = a9mVar;
        this.c = navigatorComposeFragment;
    }

    @Override // defpackage.fu20
    public final boolean G4(eu20 eu20Var) {
        return this.b.G4(eu20Var);
    }

    @Override // defpackage.fu20
    public final void W2(eu20 eu20Var, vie vieVar) {
        this.b.W2(eu20Var, vieVar);
    }

    @Override // defpackage.fu20
    public final boolean f6(eu20 eu20Var) {
        NavigatorComposeFragment navigatorComposeFragment = this.c;
        z1o z1oVarMo38pixelForCoordinatex9fifI = navigatorComposeFragment.s0().mo38pixelForCoordinatex9fifI(eu20Var.j);
        if (z1oVarMo38pixelForCoordinatex9fifI == null) {
            return true;
        }
        navigatorComposeFragment.t0().R(new dcy(new xev(eu20Var), z1oVarMo38pixelForCoordinatex9fifI.a, new hsk(1, navigatorComposeFragment.r0(), a.class, "canAddWaypointAtTap", "canAddWaypointAtTap(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 12)));
        return true;
    }
}
