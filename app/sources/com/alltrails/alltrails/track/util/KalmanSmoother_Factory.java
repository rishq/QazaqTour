package com.alltrails.alltrails.track.util;

import defpackage.dor;
import defpackage.ofy;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class KalmanSmoother_Factory implements dor {
    private final dor telemetryProvider;

    private KalmanSmoother_Factory(dor dorVar) {
        this.telemetryProvider = dorVar;
    }

    public static KalmanSmoother_Factory create(dor dorVar) {
        return new KalmanSmoother_Factory(dorVar);
    }

    public static KalmanSmoother newInstance(ofy ofyVar) {
        return new KalmanSmoother(ofyVar);
    }

    @Override // defpackage.eor
    public KalmanSmoother get() {
        return newInstance((ofy) this.telemetryProvider.get());
    }
}
