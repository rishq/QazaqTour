package com.mapbox.maps.plugin;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/maps/plugin/InvalidPluginConfigurationException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "sdk-base_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class InvalidPluginConfigurationException extends Exception {
    public InvalidPluginConfigurationException() {
        super("Can't look up an instance of plugin, is it available on the clazz path and loaded through the map?");
    }
}
