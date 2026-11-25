package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class d950 implements sl60 {
    public final /* synthetic */ byte a;
    public final q050 b;

    public /* synthetic */ d950(q050 q050Var, byte b) {
        this.a = b;
        this.b = q050Var;
    }

    @Override // defpackage.wl60
    public final /* bridge */ /* synthetic */ Object g() {
        byte b = this.a;
        q050 q050Var = this.b;
        switch (b) {
            case 0:
                j840 j840Var = q050Var.a().o.b == 3 ? j840.REWARDED_INTERSTITIAL : j840.REWARD_BASED_VIDEO_AD;
                av50.b(j840Var);
                return j840Var;
            default:
                return q050Var.a().o.b == 3 ? "rewarded_interstitial" : "rewarded";
        }
    }
}
