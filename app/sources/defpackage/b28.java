package defpackage;

import com.qazaqtour.qazaqtour.ui.referral.invite.ReferralInviteFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b28 implements o61 {
    public final /* synthetic */ byte a;
    public final p28 b;
    public final gw7 c;

    public /* synthetic */ b28(p28 p28Var, gw7 gw7Var, byte b) {
        this.a = b;
        this.b = p28Var;
        this.c = gw7Var;
    }

    @Override // defpackage.o61
    public final p61 a(Object obj) {
        byte b = this.a;
        gw7 gw7Var = this.c;
        p28 p28Var = this.b;
        switch (b) {
            case 0:
                return new c28(p28Var, gw7Var);
            case 1:
                return new d28(p28Var, gw7Var);
            default:
                return new hy7(p28Var, gw7Var, new cv5(), (ReferralInviteFragment) obj);
        }
    }
}
