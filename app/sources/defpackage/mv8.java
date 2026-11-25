package defpackage;

import com.qazaqtour.infra.db.database.content.DatabaseContent;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mv8 implements nv8 {
    public final DatabaseContent a;
    public final dc8 b;
    public final ofy c;
    public final io6 d;

    public mv8(DatabaseContent databaseContent, dc8 dc8Var, ofy ofyVar, io6 io6Var) {
        databaseContent.getClass();
        dc8Var.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        this.a = databaseContent;
        this.b = dc8Var;
        this.c = ofyVar;
        this.d = io6Var;
    }

    public final void a(long j, boolean z) {
        Long l;
        ofy ofyVar = this.c;
        tfj.b(ofyVar.a(), "DeleteParkMetadataFromDatabaseUseCase", d6e.i(j, "Deleting metadata for park "), null, 12);
        dc8 dc8Var = this.b;
        uqa uqaVar = (uqa) khg.x0(dc8Var.a, true, false, new ub8(j, (byte) 11));
        bvt bvtVar = dc8Var.a;
        if (uqaVar != null && (l = uqaVar.d) != null) {
            khg.x0(bvtVar, false, true, new ub8(l.longValue(), (byte) 15));
        }
        khg.x0(bvtVar, false, true, new ub8(j, (byte) 24));
        khg.x0(bvtVar, false, true, new ub8(j, (byte) 16));
        khg.x0(bvtVar, false, true, new ub8(j, (byte) 22));
        khg.x0(bvtVar, false, true, new ub8(j, (byte) 10));
        khg.x0(bvtVar, false, true, new ub8(j, (byte) 25));
        if (z) {
            tfj.b(ofyVar.a(), "DeleteParkMetadataFromDatabaseUseCase", d6e.i(j, "Deleting trail mappings for park "), null, 12);
            khg.x0(bvtVar, false, true, new ub8(j, (byte) 9));
        }
    }
}
