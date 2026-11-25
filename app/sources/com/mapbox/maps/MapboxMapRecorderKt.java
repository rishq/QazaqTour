package com.mapbox.maps;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a,\u0010\u0006\u001a\u00020\u00052\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a,\u0010\n\u001a\u00020\t2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\f"}, d2 = {"Lkotlin/Function1;", "Lcom/mapbox/maps/MapRecorderOptions$Builder;", "", "Lr5c;", "block", "Lcom/mapbox/maps/MapRecorderOptions;", "mapRecorderOptions", "(Lkotlin/jvm/functions/Function1;)Lcom/mapbox/maps/MapRecorderOptions;", "Lcom/mapbox/maps/MapPlayerOptions$Builder;", "Lcom/mapbox/maps/MapPlayerOptions;", "mapPlayerOptions", "(Lkotlin/jvm/functions/Function1;)Lcom/mapbox/maps/MapPlayerOptions;", "maps-sdk_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class MapboxMapRecorderKt {
    public static final MapPlayerOptions mapPlayerOptions(Function1<? super MapPlayerOptions.Builder, Unit> function1) {
        function1.getClass();
        MapPlayerOptions.Builder builder = new MapPlayerOptions.Builder();
        function1.invoke(builder);
        MapPlayerOptions mapPlayerOptionsBuild = builder.build();
        mapPlayerOptionsBuild.getClass();
        return mapPlayerOptionsBuild;
    }

    public static final MapRecorderOptions mapRecorderOptions(Function1<? super MapRecorderOptions.Builder, Unit> function1) {
        function1.getClass();
        MapRecorderOptions.Builder builder = new MapRecorderOptions.Builder();
        function1.invoke(builder);
        MapRecorderOptions mapRecorderOptionsBuild = builder.build();
        mapRecorderOptionsBuild.getClass();
        return mapRecorderOptionsBuild;
    }
}
