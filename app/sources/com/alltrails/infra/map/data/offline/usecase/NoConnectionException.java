package com.alltrails.infra.map.data.offline.usecase;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/alltrails/infra/map/data/offline/usecase/NoConnectionException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "<init>", "()V", "infra-map-data-offline"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NoConnectionException extends RuntimeException {
    public static final NoConnectionException b = new NoConnectionException();

    private NoConnectionException() {
        super("Connection required but was not available");
    }
}
