package defpackage;

import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xis extends r3l {
    public static final List d;
    public final ofy c;

    static {
        nfu nfuVar = nfu.INTEGER;
        lfu lfuVar = lfu.b;
        ifu ifuVar = new ifu("_id", nfuVar, iz4.j(lfu.c, lfuVar));
        ifu ifuVar2 = new ifu("remote_id", nfuVar, lfuVar);
        nfu nfuVar2 = nfu.TEXT;
        y9a y9aVar = y9a.b;
        d = iz4.j(ifuVar, ifuVar2, new ifu("created_at", nfuVar2, y9aVar), new ifu("updated_at", nfuVar2, y9aVar), new ifu("user_id", nfuVar, lfuVar), new ifu("name", nfuVar2, lfuVar), new ifu("description", nfuVar2, y9aVar), new ifu(LinkHeader.Parameters.Type, nfuVar2, lfuVar), new ifu("needs_reorder", nfuVar, a.c(lfuVar)), new ifu("sort_order", nfuVar, a.c(new kfu())), new ifu("privacy_level", nfuVar2, lfuVar), new ifu("isCollaborative", nfuVar, a.c(lfuVar)), new ifu("isMarkedForSync", nfuVar, a.c(lfuVar)), new ifu("isMarkedForDeletion", nfuVar, a.c(lfuVar)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xis(ofy ofyVar) {
        super(79, 80);
        ofyVar.getClass();
        this.c = ofyVar;
    }

    @Override // defpackage.r3l
    public final void a(q0e q0eVar) {
        q0eVar.getClass();
        sfs sfsVar = new sfs(1, this, xis.class, "onDestructiveMigration", "onDestructiveMigration(Landroidx/sqlite/db/SupportSQLiteDatabase;)V", 0, (byte) 3);
        List list = d;
        list.getClass();
        ofy ofyVar = this.c;
        ofyVar.getClass();
        new vis("userlists", list, ofyVar, sfsVar).d(q0eVar, "RecreateUserListTableMigration");
    }
}
