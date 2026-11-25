package com.qazaqtour.infra.map.data.offline;

import defpackage.ec8;
import defpackage.jb8;
import defpackage.lc8;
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
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/infra/map/data/offline/DatabaseDownloadStatus_Impl;", "Lcom/qazaqtour/infra/map/data/offline/DatabaseDownloadStatus;", "<init>", "()V", "infra-map-data-offline"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DatabaseDownloadStatus_Impl extends DatabaseDownloadStatus {
    public final v2y n = myh.b(new p37(this, 7));

    @Override // defpackage.bvt
    public final List e(LinkedHashMap linkedHashMap) {
        ArrayList arrayList = new ArrayList();
        int i = 2;
        arrayList.add(new jb8(1, i, (byte) 18));
        int i2 = 3;
        arrayList.add(new jb8(i, i2, (byte) 19));
        int i3 = 4;
        arrayList.add(new jb8(i2, i3, (byte) 20));
        arrayList.add(new jb8(i3, 5, (byte) 21));
        return arrayList;
    }

    @Override // defpackage.bvt
    public final xzg f() {
        return new xzg(this, new LinkedHashMap(), new LinkedHashMap(), "table_area_download_request", "table_join_area_download_request_trails", "table_smart_download");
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
        linkedHashMap.put(tos.a.b(lc8.class), y9a.b);
        return linkedHashMap;
    }

    @Override // com.qazaqtour.infra.map.data.offline.DatabaseDownloadStatus
    public final lc8 z() {
        return (lc8) this.n.getValue();
    }
}
