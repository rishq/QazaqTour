package defpackage;

import com.qazaqtour.qazaqtour.ui.user.detail.UserDetailsFragment;
import com.qazaqtour.qazaqtour.ui.user.followlists.FollowListsFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dod implements q4y {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ dod(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.p4y
    public final void a(t4y t4yVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (t4yVar != null) {
                    FollowListsFragment followListsFragment = (FollowListsFragment) obj;
                    ga6 ga6Var = FollowListsFragment.o;
                    jod jodVarB0 = followListsFragment.b0();
                    followListsFragment.d0((iod) jodVarB0.b.get(t4yVar.b));
                }
                break;
            case 1:
                ((lm20) obj).setCurrentItem(t4yVar.b);
                break;
            default:
                if (t4yVar != null) {
                    int i = t4yVar.b;
                    UserDetailsFragment userDetailsFragment = (UserDetailsFragment) obj;
                    kmu kmuVar = UserDetailsFragment.z;
                    jx10 jx10VarB0 = userDetailsFragment.b0();
                    qer qerVar = (qer) userDetailsFragment.v.get(i);
                    boolean z = userDetailsFragment.u;
                    qerVar.getClass();
                    tnt tntVar = jx10VarB0.y;
                    e6x e6xVar = jx10VarB0.K;
                    kx10 kx10Var = (kx10) e6xVar.getValue();
                    hm2 hm2Var = (hm2) tntVar.d;
                    hz0 hz0Var = (hz0) tntVar.c;
                    kx10Var.getClass();
                    long j = kx10Var.a;
                    if (!(qerVar instanceof ler) && !(qerVar instanceof mer)) {
                        if (qerVar instanceof oer) {
                            hz0Var.b(new pcq(String.valueOf(j), hm2Var.k.r(j)));
                        } else if (qerVar instanceof per) {
                            hz0Var.b(new vtt(String.valueOf(j), hm2Var.k.r(j)));
                        } else if (!(qerVar instanceof ner)) {
                            k530.a();
                        }
                    }
                    lx10 lx10Var = jx10VarB0.c;
                    kx10 kx10VarD6 = jx10VarB0.D6();
                    Integer numValueOf = Integer.valueOf(i);
                    lx10Var.getClass();
                    kx10VarD6.getClass();
                    e6xVar.m(null, kx10.a(kx10VarD6, 0L, false, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, false, false, null, null, null, null, 0, 0, z, numValueOf, false, null, 872415231));
                }
                break;
        }
    }

    @Override // defpackage.p4y
    public final void b() {
        byte b = this.a;
    }

    private final void c() {
    }

    private final void d() {
    }

    private final void e() {
    }
}
