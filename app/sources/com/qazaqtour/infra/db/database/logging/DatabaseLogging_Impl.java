package com.qazaqtour.infra.db.database.logging;

import defpackage.ec8;
import defpackage.id8;
import defpackage.jb8;
import defpackage.mkg;
import defpackage.myh;
import defpackage.p37;
import defpackage.tos;
import defpackage.v2y;
import defpackage.xzg;
import defpackage.y9a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/infra/db/database/logging/DatabaseLogging_Impl;", "Lcom/qazaqtour/infra/db/database/logging/DatabaseLogging;", "<init>", "()V", "infra-db"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DatabaseLogging_Impl extends DatabaseLogging {
    public final v2y n = myh.b(new p37(this, 8));

    @Override // defpackage.bvt
    public final List e(LinkedHashMap linkedHashMap) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jb8(1, 2, (byte) 22));
        return arrayList;
    }

    @Override // defpackage.bvt
    public final xzg f() {
        return new xzg(this, new LinkedHashMap(), new LinkedHashMap(), "table_log_session", "table_log_event", "table_log_property", "table_log_location", "table_log_span");
    }

    @Override // defpackage.bvt
    public final mkg g() {
        return new ec8(this);
    }

    @Override // defpackage.bvt
    public final Set n() {
        return new LinkedHashSet();
    }

    @Override // defpackage.bvt
    public final LinkedHashMap p() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(tos.a.b(id8.class), y9a.b);
        return linkedHashMap;
    }

    @Override // com.qazaqtour.infra.db.database.logging.DatabaseLogging
    public final id8 z() {
        return (id8) this.n.getValue();
    }
}
