package defpackage;

import com.alltrails.alltrails.ui.user.detail.UserDetailsFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class du10 implements g5y, dxx, cxx {
    public final /* synthetic */ UserDetailsFragment b;

    public /* synthetic */ du10(UserDetailsFragment userDetailsFragment) {
        this.b = userDetailsFragment;
    }

    @Override // defpackage.g5y
    public void b(t4y t4yVar, int i) {
        kmu kmuVar = UserDetailsFragment.z;
        UserDetailsFragment userDetailsFragment = this.b;
        t4yVar.a(userDetailsFragment.getString(((qer) userDetailsFragment.v.get(i)).b()));
    }

    @Override // defpackage.dxx
    public void onRefresh() {
        kmu kmuVar = UserDetailsFragment.z;
        UserDetailsFragment userDetailsFragment = this.b;
        jx10 jx10VarB0 = userDetailsFragment.b0();
        jx10VarB0.B6();
        if (jx10VarB0.A.isConnected()) {
            e6x e6xVar = jx10VarB0.K;
            lx10 lx10Var = jx10VarB0.c;
            kx10 kx10Var = (kx10) e6xVar.getValue();
            lx10Var.getClass();
            e6xVar.m(null, lx10.b(kx10Var, true, null));
            jx10VarB0.J.g();
        }
        rcr rcrVarY = userDetailsFragment.Y();
        if (rcrVarY != null) {
            rcrVarY.b();
        }
    }
}
