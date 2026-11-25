package defpackage;

import com.mapbox.common.MapboxServices;
import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f1t extends r3l {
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
        nfu nfuVar3 = nfu.STRING;
        ifu ifuVar5 = new ifu(LinkHeader.Parameters.Type, nfuVar3, y9aVar);
        ifu ifuVar6 = new ifu("slug", nfuVar3, y9aVar);
        ifu ifuVar7 = new ifu("name", nfuVar3, y9aVar);
        ifu ifuVar8 = new ifu("description", nfuVar3, y9aVar);
        ifu ifuVar9 = new ifu("user_id", nfuVar, y9aVar);
        ifu ifuVar10 = new ifu("location_id", nfuVar, y9aVar);
        ifu ifuVar11 = new ifu("bounds_id", nfuVar, y9aVar);
        ifu ifuVar12 = new ifu("trail_id", nfuVar, y9aVar);
        ifu ifuVar13 = new ifu("is_marked_for_deletion", nfuVar, new kfu());
        ifu ifuVar14 = new ifu("is_marked_for_modification", nfuVar, new kfu());
        ifu ifuVar15 = new ifu("original_map_remote_id", nfuVar, new kfu());
        ifu ifuVar16 = new ifu("is_private", nfuVar, new kfu());
        jfu jfuVar = jfu.c;
        ifu ifuVar17 = new ifu("description_source", nfuVar3, jfuVar);
        lfu lfuVar = lfu.b;
        d = iz4.j(ifuVar, ifuVar2, ifuVar3, ifuVar4, ifuVar5, ifuVar6, ifuVar7, ifuVar8, ifuVar9, ifuVar10, ifuVar11, ifuVar12, ifuVar13, ifuVar14, ifuVar15, ifuVar16, ifuVar17, new ifu("data_uid", nfuVar2, iz4.j(lfuVar, new kfu("'PLACEHOLDER'"))), new ifu("photo_count", nfuVar, iz4.j(lfuVar, new kfu())), new ifu("privacy_level", nfuVar3, y9aVar), new ifu("profile_photo_id", nfuVar, iz4.j(lfuVar, new kfu())), new ifu("detail_level", nfuVar, new kfu()), new ifu("splits_json", nfuVar2, y9aVar), new ifu("rating", nfuVar, new kfu()), new ifu("activity_id", nfuVar, jfuVar), new ifu("review_comment", nfuVar2, y9aVar), new ifu("summary_stats_json", nfuVar2, y9aVar));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1t(ofy ofyVar) {
        super(71, 72);
        ofyVar.getClass();
        this.c = ofyVar;
    }

    @Override // defpackage.r3l
    public final void a(q0e q0eVar) {
        q0eVar.getClass();
        new vis(MapboxServices.MAPS, d, a.c("is_private"), this.c).d(q0eVar, "RemoveIsPrivateColumnFromMapsTableMigration");
    }
}
