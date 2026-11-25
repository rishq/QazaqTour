package defpackage;

import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ns extends r3l {
    public static final List d;
    public static final List e;
    public final ofy c;

    static {
        nfu nfuVar = nfu.INTEGER;
        ifu ifuVar = new ifu("_id", nfuVar, lfu.c);
        y9a y9aVar = y9a.b;
        ifu ifuVar2 = new ifu("remote_id", nfuVar, y9aVar);
        nfu nfuVar2 = nfu.TEXT;
        ifu ifuVar3 = new ifu("created_at", nfuVar2, y9aVar);
        ifu ifuVar4 = new ifu("updated_at", nfuVar2, y9aVar);
        lfu lfuVar = lfu.b;
        ifu ifuVar5 = new ifu("user_id", nfuVar, lfuVar);
        nfu nfuVar3 = nfu.STRING;
        d = iz4.j(ifuVar, ifuVar2, ifuVar3, ifuVar4, ifuVar5, new ifu("name", nfuVar3, lfuVar), new ifu("description", nfuVar3, y9aVar), new ifu(LinkHeader.Parameters.Type, nfuVar2, lfuVar), new ifu("privacy_level", nfuVar3, y9aVar), new ifu("isMarkedForSync", nfuVar, new kfu()), new ifu("isMarkedForDeletion", nfuVar, new kfu()), new ifu("needs_reorder", nfuVar, new kfu()), new ifu("sort_order", nfuVar, new kfu()));
        e = a.c(new ifu("isCollaborative", nfuVar, new kfu()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ns(ofy ofyVar) {
        super(78, 79);
        ofyVar.getClass();
        this.c = ofyVar;
    }

    @Override // defpackage.r3l
    public final void a(q0e q0eVar) {
        q0eVar.getClass();
        new n640("userlists", d, e, this.c).J(q0eVar, "AddIsCollaborativeColumnToUserListsTableMigration");
    }
}
