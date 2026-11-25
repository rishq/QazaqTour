package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m85 implements sy0, xa0, kk3 {
    public final /* synthetic */ byte a;

    public /* synthetic */ m85(byte b) {
        this.a = b;
    }

    @Override // defpackage.kk3
    public final void a(s0f s0fVar) {
        switch (this.a) {
            case 0:
                ((xk3) ((wk3) s0fVar.c)).a("Community_Feed_Viewed", new LinkedHashMap());
                break;
            default:
                ((xk3) ((wk3) s0fVar.c)).a("Observation_On_Trail_Notification_Shown", new LinkedHashMap());
                break;
        }
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        switch (this.a) {
            case 0:
                gb0Var.b("community feed viewed", u.w(gb0Var));
                break;
            default:
                gb0Var.b("observation on trail notification shown", u.w(gb0Var));
                break;
        }
    }

    @Override // defpackage.sy0
    public final String c() {
        switch (this.a) {
            case 0:
                aaa aaaVar = aaa.b;
                return u.g(aaaVar, "CommunityFeedViewed : ", aaaVar);
            default:
                aaa aaaVar2 = aaa.b;
                return u.g(aaaVar2, "ObservationOnTrailNotificationShown : ", aaaVar2);
        }
    }
}
