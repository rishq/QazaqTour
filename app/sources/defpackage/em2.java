package defpackage;

import com.alltrails.alltrails.manager.AuthenticationManager$UserData;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class em2 implements xs10 {
    public final /* synthetic */ hm2 a;

    public /* synthetic */ em2(hm2 hm2Var) {
        this.a = hm2Var;
    }

    public void a(wq10 wq10Var, AuthenticationManager$UserData authenticationManager$UserData) {
        long remoteId = wq10Var.getRemoteId();
        String str = authenticationManager$UserData.email;
        hm2 hm2Var = this.a;
        ws10 ws10Var = hm2Var.k;
        boolean zT = ws10Var.t();
        onx subscriptionTierDomain = wq10Var.getSubscriptionTierDomain();
        ct10 ct10VarI = ws10Var.a.i();
        hm2Var.a(remoteId, str, zT, subscriptionTierDomain, ct10VarI != null ? ct10VarI.S() : null, ws10Var.o());
    }
}
