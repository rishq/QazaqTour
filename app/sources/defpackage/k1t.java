package defpackage;

import java.util.List;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k1t extends r3l {
    public static final List d;
    public final ofy c;

    static {
        nfu nfuVar = nfu.INTEGER;
        ifu ifuVar = new ifu("_id", nfuVar, lfu.c);
        y9a y9aVar = y9a.b;
        ifu ifuVar2 = new ifu("remote_id", nfuVar, y9aVar);
        nfu nfuVar2 = nfu.TEXT;
        ifu ifuVar3 = new ifu("created_at", nfuVar2, y9aVar);
        ifu ifuVar4 = new ifu("updated_at", nfuVar2, y9aVar);
        ifu ifuVar5 = new ifu("private", nfuVar, y9aVar);
        ifu ifuVar6 = new ifu("pro", nfuVar, y9aVar);
        nfu nfuVar3 = nfu.STRING;
        d = iz4.j(ifuVar, ifuVar2, ifuVar3, ifuVar4, ifuVar5, ifuVar6, new ifu("user_name", nfuVar3, y9aVar), new ifu("first_name", nfuVar3, y9aVar), new ifu("last_name", nfuVar3, y9aVar), new ifu("reputation_score", nfuVar, y9aVar), new ifu("review_count", nfuVar, y9aVar), new ifu("completed_count", nfuVar, y9aVar), new ifu("following_count", nfuVar, y9aVar), new ifu("follower_count", nfuVar, y9aVar), new ifu("track_count", nfuVar, y9aVar), new ifu("map_count", nfuVar, y9aVar), new ifu("list_count", nfuVar, y9aVar), new ifu("photo_count", nfuVar, y9aVar), new ifu("location_id", nfuVar, y9aVar), new ifu("metric", nfuVar, y9aVar), new ifu("isMarkedForSync", nfuVar, new kfu()), new ifu("slug", nfuVar3, y9aVar), new ifu("garmin_connected", nfuVar, new kfu()), new ifu("facebook_connected", nfuVar, new kfu()), new ifu("calorie_info", nfuVar2, y9aVar), new ifu("referral_link", nfuVar2, y9aVar), new ifu("trees_planted", nfuVar, y9aVar), new ifu("is_promo_eligible", nfuVar, new kfu()), new ifu("feature_audiences", nfuVar2, y9aVar));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1t(ofy ofyVar) {
        super(69, 70);
        ofyVar.getClass();
        this.c = ofyVar;
    }

    @Override // defpackage.r3l
    public final void a(q0e q0eVar) {
        q0eVar.getClass();
        new vis("users", d, a.c("private"), this.c).d(q0eVar, "RemovePrivateColumnFromUsersTableMigration");
    }
}
