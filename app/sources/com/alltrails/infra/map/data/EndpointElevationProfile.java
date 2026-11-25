package com.alltrails.infra.map.data;

import defpackage.c6e;
import defpackage.pqp;
import defpackage.y2a;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/alltrails/infra/map/data/EndpointElevationProfile;", "", "", "mapRemoteId", "Ly2a;", "elevationProfile", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AllTrails.infra:infra-map-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointElevationProfile {
    @c6e("maps/{mapRemoteId}/elevation_profile")
    Object elevationProfile(@pqp("mapRemoteId") long j, Continuation<? super y2a> continuation);
}
