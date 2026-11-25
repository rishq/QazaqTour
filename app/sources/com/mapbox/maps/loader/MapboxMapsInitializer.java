package com.mapbox.maps.loader;

import com.mapbox.common.BaseMapboxInitializer;
import defpackage.klg;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class MapboxMapsInitializer extends BaseMapboxInitializer<MapboxMaps> {
    @Override // com.mapbox.common.BaseMapboxInitializer
    public Class<? extends klg> getInitializerClass() {
        return MapboxMapsInitializerImpl.class;
    }
}
