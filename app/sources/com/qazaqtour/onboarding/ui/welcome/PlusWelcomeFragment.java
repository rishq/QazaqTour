package com.qazaqtour.onboarding.ui.welcome;

import android.os.Bundle;
import android.view.View;
import com.qazaqtour.infra.ui.compose.fragment.ComposeFragment;
import defpackage.a3k;
import defpackage.bio;
import defpackage.dfh;
import defpackage.dni;
import defpackage.egn;
import defpackage.f2i;
import defpackage.f6s;
import defpackage.f8q;
import defpackage.g7;
import defpackage.gg10;
import defpackage.ghj;
import defpackage.h4o;
import defpackage.hlq;
import defpackage.ln1;
import defpackage.myh;
import defpackage.qk5;
import defpackage.qyn;
import defpackage.rk5;
import defpackage.szr;
import defpackage.tos;
import defpackage.uhl;
import defpackage.ut3;
import defpackage.vbh;
import defpackage.wce;
import defpackage.wyp;
import defpackage.xvh;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/qazaqtour/onboarding/ui/welcome/PlusWelcomeFragment;", "Lcom/qazaqtour/infra/ui/compose/fragment/ComposeFragment;", "<init>", "()V", "Lgg10;", "state", "onboarding-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class PlusWelcomeFragment extends ComposeFragment {
    public final g7 b;

    public PlusWelcomeFragment() {
        qyn qynVar = new qyn(this, (byte) 25);
        xvh xvhVarA = myh.a(f2i.NONE, new dni(new dni(this, (byte) 20), (byte) 21));
        this.b = new g7(tos.a.b(hlq.class), new a3k(xvhVarA, (byte) 10), qynVar, new a3k(xvhVarA, (byte) 11));
    }

    @Override // com.qazaqtour.infra.ui.compose.fragment.ComposeFragment
    public final void Content(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1594990685);
        int i2 = (wceVar.h(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            g7 g7Var = this.b;
            uhl uhlVarD0 = ut3.d0(((hlq) g7Var.getValue()).E6(), wceVar, 0);
            hlq hlqVar = (hlq) g7Var.getValue();
            boolean zJ = wceVar.j(hlqVar);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new wyp(hlqVar);
                wceVar.R0(objO0);
            }
            ghj.k((Function1) ((dfh) objO0), (gg10) uhlVarD0.getValue(), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new f8q(this, i, (byte) 8);
        }
    }

    @Override // com.qazaqtour.infra.ui.compose.fragment.ComposeFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        h4o onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
        onBackPressedDispatcher.getClass();
        szr.f(onBackPressedDispatcher, this, new egn((Object) this, (byte) 23), 2);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        ln1.f0(vbh.B(getLifecycle()), null, null, new bio((Object) this, (Continuation) null, (byte) 9), 3);
        super.onViewCreated(view, bundle);
    }
}
