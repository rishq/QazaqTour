package com.alltrails.alltrails.apiclient;

import com.alltrails.model.rpc.response.SyncStatusResponse;
import defpackage.c6e;
import defpackage.d6y;
import defpackage.itr;
import defpackage.qgn;
import defpackage.syx;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J+\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointSyncUserPhotos;", "", "", "lastSyncTime", "Lsyx;", "tag", "Lqgn;", "Lcom/alltrails/model/rpc/response/SyncStatusResponse;", "syncUserPhotos", "(Ljava/lang/String;Lsyx;)Lqgn;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointSyncUserPhotos {
    @c6e("photos/sync")
    qgn<SyncStatusResponse> syncUserPhotos(@itr("last_sync_time") String lastSyncTime, @d6y syx tag);
}
