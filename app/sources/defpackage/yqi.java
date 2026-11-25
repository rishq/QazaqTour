package defpackage;

import com.mapbox.maps.MapboxMapRecorder;
import com.mapbox.maps.PlaybackFinished;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class yqi implements dxx, PlaybackFinished {
    public final /* synthetic */ Function0 b;

    public /* synthetic */ yqi(Function0 function0) {
        this.b = function0;
    }

    @Override // defpackage.dxx
    public void onRefresh() {
        this.b.invoke();
    }

    @Override // com.mapbox.maps.PlaybackFinished
    public void run() {
        MapboxMapRecorder.replay$lambda$4(this.b);
    }
}
