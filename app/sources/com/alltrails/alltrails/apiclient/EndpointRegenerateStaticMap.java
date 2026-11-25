package com.alltrails.alltrails.apiclient;

import defpackage.d6y;
import defpackage.itr;
import defpackage.lro;
import defpackage.pqp;
import defpackage.syx;
import defpackage.xd5;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointRegenerateStaticMap;", "", "", "mapRemoteId", "", "queue", "Lxd5;", "regenerateStaticMap", "(JLjava/lang/String;)Lxd5;", "Lsyx;", "tag", "(JLjava/lang/String;Lsyx;)Lxd5;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointRegenerateStaticMap {
    @lro("maps/{mapRemoteId}/regenerate_static_maps")
    xd5 regenerateStaticMap(@pqp("mapRemoteId") long mapRemoteId, @itr("queue") String queue);

    @lro("maps/{mapRemoteId}/regenerate_static_maps")
    xd5 regenerateStaticMap(@pqp("mapRemoteId") long mapRemoteId, @itr("queue") String queue, @d6y syx tag);
}
