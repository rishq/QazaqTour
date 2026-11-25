package defpackage;

import java.util.List;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class us extends r3l {
    public final ofy c;
    public final List d;
    public final List e;
    public final List f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public us(ofy ofyVar) {
        super(15, 16);
        ofyVar.getClass();
        this.c = ofyVar;
        ifu ifuVar = ifu.d;
        nfu nfuVar = nfu.INTEGER;
        lfu lfuVar = lfu.b;
        ifu ifuVar2 = new ifu("canonical_trail_id", nfuVar, lfuVar);
        ifu ifuVar3 = new ifu("name", nfu.TEXT, lfuVar);
        nfu nfuVar2 = nfu.REAL;
        this.d = iz4.j(ifuVar, ifuVar2, ifuVar3, new ifu("rating", nfuVar2, lfuVar), new ifu("length", nfuVar2, lfuVar), new ifu("difficulty", nfuVar2, lfuVar));
        this.e = a.c(new ifu("map_id", nfuVar, lfuVar));
        this.f = a.c(new ifu("map_id", nfuVar, iz4.j(lfuVar, new kfu())));
    }

    @Override // defpackage.r3l
    public final void a(q0e q0eVar) {
        List list = this.d;
        ofy ofyVar = this.c;
        q0eVar.getClass();
        q0eVar.g("DELETE FROM table_join_poi_to_poi_trail_nearby;");
        q0eVar.g("DELETE FROM table_poi_trail_nearby;");
        try {
            new n640("table_poi_trail_nearby", list, this.e, ofyVar).J(q0eVar, "AddMapIdToPoiNearbyTrailsMigration");
        } catch (Exception e) {
            tfj.k(ofyVar.a(), "AddMapIdToPoiNearbyTrailsMigration", "Problem running AddColumnMigration to table table_poi_trail_nearby, falling back to default value migration", e, null, null, 24);
            new n640("table_poi_trail_nearby", list, this.f, ofyVar).J(q0eVar, "AddMapIdToPoiNearbyTrailsMigration");
        }
    }
}
