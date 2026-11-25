package com.mapbox.maps;

import com.mapbox.bindgen.DataRef;
import defpackage.unh;
import defpackage.yqi;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J*\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u000eH\u0007J\u0012\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u0010H\u0007J\u0006\u0010\u0011\u001a\u00020\nJ\u0006\u0010\u0012\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/mapbox/maps/MapboxMapRecorder;", "", "mapRecorder", "Lcom/mapbox/maps/MapRecorder;", "(Lcom/mapbox/maps/MapRecorder;)V", "getPlaybackState", "", "replay", "", "recordedSequence", "Ljava/nio/ByteBuffer;", "options", "Lcom/mapbox/maps/MapPlayerOptions;", "onEnded", "Lkotlin/Function0;", "startRecording", "Lcom/mapbox/maps/MapRecorderOptions;", "stopRecording", "togglePauseReplay", "maps-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MapboxMapRecorder {
    private final MapRecorder mapRecorder;

    public MapboxMapRecorder(MapRecorder mapRecorder) {
        mapRecorder.getClass();
        this.mapRecorder = mapRecorder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void replay$default(MapboxMapRecorder mapboxMapRecorder, ByteBuffer byteBuffer, MapPlayerOptions mapPlayerOptions, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            mapPlayerOptions = new MapPlayerOptions.Builder().build();
            mapPlayerOptions.getClass();
        }
        if ((i & 4) != 0) {
            function0 = AnonymousClass2.INSTANCE;
        }
        mapboxMapRecorder.replay(byteBuffer, mapPlayerOptions, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void replay$lambda$4(Function0 function0) {
        function0.getClass();
        function0.invoke();
    }

    public static /* synthetic */ void startRecording$default(MapboxMapRecorder mapboxMapRecorder, MapRecorderOptions mapRecorderOptions, int i, Object obj) {
        if ((i & 1) != 0) {
            mapRecorderOptions = new MapRecorderOptions.Builder().build();
            mapRecorderOptions.getClass();
        }
        mapboxMapRecorder.startRecording(mapRecorderOptions);
    }

    public final String getPlaybackState() {
        String playbackState = this.mapRecorder.getPlaybackState();
        playbackState.getClass();
        return playbackState;
    }

    public final void replay(ByteBuffer recordedSequence, MapPlayerOptions options, Function0<Unit> onEnded) {
        recordedSequence.getClass();
        options.getClass();
        onEnded.getClass();
        DataRef dataRefAllocateNative = DataRef.allocateNative(recordedSequence.limit());
        ByteBuffer buffer = dataRefAllocateNative.getBuffer();
        recordedSequence.rewind();
        buffer.put(recordedSequence).rewind();
        this.mapRecorder.replay(dataRefAllocateNative, options, new yqi(onEnded));
    }

    public final void startRecording(MapRecorderOptions options) {
        options.getClass();
        this.mapRecorder.startRecording(options);
    }

    public final ByteBuffer stopRecording() {
        ByteBuffer buffer = this.mapRecorder.stopRecording().getBuffer();
        buffer.getClass();
        buffer.rewind();
        return buffer;
    }

    public final void togglePauseReplay() {
        this.mapRecorder.togglePauseReplay();
    }

    /* JADX INFO: renamed from: com.mapbox.maps.MapboxMapRecorder$replay$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class AnonymousClass2 extends unh implements Function0<Unit> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m347invoke();
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m347invoke() {
        }
    }

    public final void startRecording() {
        startRecording$default(this, null, 1, null);
    }

    public final void replay(ByteBuffer byteBuffer, MapPlayerOptions mapPlayerOptions) {
        byteBuffer.getClass();
        mapPlayerOptions.getClass();
        replay$default(this, byteBuffer, mapPlayerOptions, null, 4, null);
    }

    public final void replay(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        replay$default(this, byteBuffer, null, null, 6, null);
    }
}
