package defpackage;

import com.alltrails.alltrails.ui.trail.flyovers.ui.FlyoverFragment;
import com.alltrails.alltrails.ui.user.detail.UserDetailsFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pv8 implements hu5 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pv8(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.hu5
    public final void Q() {
        cu10 cu10Var;
        sdi sdiVar;
        kx10 kx10Var;
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((ov8) obj).e();
                break;
            case 1:
                ((FlyoverFragment) obj).c0().C6();
                break;
            default:
                kmu kmuVar = UserDetailsFragment.z;
                jx10 jx10VarB0 = ((UserDetailsFragment) obj).b0();
                no6 no6Var = jx10VarB0.L;
                kx10 kx10Var2 = (kx10) no6Var.d();
                if (kx10Var2 != null && (cu10Var = kx10Var2.n) != null && (sdiVar = cu10Var.f) != null && (kx10Var = (kx10) no6Var.d()) != null) {
                    long j = kx10Var.a;
                    jx10VarB0.u.v(j, sdiVar, new tb2(jx10VarB0, j, sdiVar, (byte) 3));
                    break;
                }
                break;
        }
    }
}
