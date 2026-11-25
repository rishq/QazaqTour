package com.qazaqtour.qazaqtour.util.network;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"com/qazaqtour/qazaqtour/util/network/ExecuteNetworkCall$ResponseFailureException", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "QazaqTour.infra:infra-network"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ExecuteNetworkCall$ResponseFailureException extends IllegalStateException {
    public final int b;
    public final String c;
    public final String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExecuteNetworkCall$ResponseFailureException(int i, String str, String str2) {
        super("Response failed with code " + i + ": \"" + str + "\"");
        str.getClass();
        this.b = i;
        this.c = str;
        this.d = str2;
    }
}
