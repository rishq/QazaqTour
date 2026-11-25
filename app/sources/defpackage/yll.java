package defpackage;

import android.app.Activity;
import com.mapbox.maps.NativeObserver;
import com.mapbox.maps.RenderFrameStarted;
import com.mapbox.maps.RenderFrameStartedCallback;
import com.mapbox.maps.SourceAdded;
import com.mapbox.maps.SourceAddedCallback;
import com.mapbox.maps.SourceDataLoaded;
import com.mapbox.maps.SourceDataLoadedCallback;
import com.mapbox.maps.SourceRemoved;
import com.mapbox.maps.SourceRemovedCallback;
import com.mapbox.maps.StyleDataLoaded;
import com.mapbox.maps.StyleDataLoadedCallback;
import com.mapbox.maps.StyleLoaded;
import com.mapbox.maps.StyleLoadedCallback;
import com.typesafe.config.ConfigException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class yll implements SourceRemovedCallback, StyleDataLoadedCallback, RenderFrameStartedCallback, StyleLoadedCallback, SourceAddedCallback, SourceDataLoadedCallback, f7c {
    public static /* bridge */ /* synthetic */ Activity.ScreenCaptureCallback d(Object obj) {
        return (Activity.ScreenCaptureCallback) obj;
    }

    public static /* synthetic */ void m(Object obj, Object obj2, long j, Object obj3) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        sb.append(j);
        sb.append(obj3);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void n(String str, Throwable th) {
        throw new ConfigException.BugOrBroken(str, th);
    }

    @Override // defpackage.f7c
    public c7c[] c() {
        return new c7c[]{new j2o()};
    }

    @Override // com.mapbox.maps.RenderFrameStartedCallback
    public void run(RenderFrameStarted renderFrameStarted) {
        NativeObserver.addOnRenderFrameStartedListener$lambda$13(null, renderFrameStarted);
    }

    @Override // com.mapbox.maps.SourceAddedCallback
    public void run(SourceAdded sourceAdded) {
        NativeObserver.addOnSourceAddedListener$lambda$9(null, sourceAdded);
    }

    @Override // com.mapbox.maps.SourceDataLoadedCallback
    public void run(SourceDataLoaded sourceDataLoaded) {
        NativeObserver.addOnSourceDataLoadedListener$lambda$8(null, sourceDataLoaded);
    }

    @Override // com.mapbox.maps.SourceRemovedCallback
    public void run(SourceRemoved sourceRemoved) {
        NativeObserver.addOnSourceRemovedListener$lambda$10(null, sourceRemoved);
    }

    @Override // com.mapbox.maps.StyleDataLoadedCallback
    public void run(StyleDataLoaded styleDataLoaded) {
        NativeObserver.addOnStyleDataLoadedListener$lambda$7(null, styleDataLoaded);
    }

    @Override // com.mapbox.maps.StyleLoadedCallback
    public void run(StyleLoaded styleLoaded) {
        NativeObserver.addOnStyleLoadedListener$lambda$6(null, styleLoaded);
    }
}
