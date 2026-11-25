package com.qazaqtour.qazaqtour.apiclient.adapter;

import defpackage.dor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class AdaptWaypoints_Factory implements dor {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class InstanceHolder {
        static final AdaptWaypoints_Factory INSTANCE = new AdaptWaypoints_Factory();

        private InstanceHolder() {
        }
    }

    public static AdaptWaypoints_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AdaptWaypoints newInstance() {
        return new AdaptWaypoints();
    }

    @Override // defpackage.eor
    public AdaptWaypoints get() {
        return newInstance();
    }
}
