package com.alltrails.infra.db.database.liveshare;

import defpackage.ec8;
import defpackage.mkg;
import defpackage.myh;
import defpackage.pri;
import defpackage.rog;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/alltrails/infra/db/database/liveshare/LiveShareDatabase_Impl;", "Lcom/alltrails/infra/db/database/liveshare/LiveShareDatabase;", "<init>", "()V", "infra-db"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class LiveShareDatabase_Impl extends LiveShareDatabase {
    public final v2y m = myh.b(new rog(this, (byte) 20));

    @Override // defpackage.bvt
    public final List e(LinkedHashMap linkedHashMap) {
        return new ArrayList();
    }

    @Override // defpackage.bvt
    public final xzg f() {
        return new xzg(this, new LinkedHashMap(), new LinkedHashMap(), "lifelines");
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
        linkedHashMap.put(tos.a.b(pri.class), y9a.b);
        return linkedHashMap;
    }

    @Override // com.alltrails.infra.db.database.liveshare.LiveShareDatabase
    public final pri z() {
        return (pri) this.m.getValue();
    }
}
