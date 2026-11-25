package com.google.android.gms.common.internal;

import com.google.android.gms.common.ConnectionResult;
import defpackage.cn1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzaf extends Exception {
    public final ConnectionResult b;

    public zzaf(ConnectionResult connectionResult) {
        cn1.o("ResolvableConnectionException can only be created with a connection result containing a resolution.", (connectionResult.c == 0 || connectionResult.d == null) ? false : true);
        this.b = connectionResult;
    }
}
