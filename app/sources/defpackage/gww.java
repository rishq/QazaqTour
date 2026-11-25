package defpackage;

import android.adservices.topics.TopicsManager;
import android.media.AudioProfile;
import android.window.SplashScreenView;
import com.mapbox.bindgen.Expected;
import com.mapbox.maps.MapboxLogger;
import com.typesafe.config.ConfigException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gww implements Expected.Action {
    public final /* synthetic */ byte b;

    public static /* bridge */ /* synthetic */ TopicsManager d(Object obj) {
        return (TopicsManager) obj;
    }

    public static /* bridge */ /* synthetic */ AudioProfile f(Object obj) {
        return (AudioProfile) obj;
    }

    public static /* bridge */ /* synthetic */ SplashScreenView h(Object obj) {
        return (SplashScreenView) obj;
    }

    public static /* bridge */ /* synthetic */ Class i() {
        return TopicsManager.class;
    }

    public static /* synthetic */ void k(Object obj, String str) {
        throw new ConfigException.BugOrBroken(str + obj, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void l(String str, Object obj, Object obj2, int i, int i2) {
        throw new IllegalArgumentException(str + obj + obj2 + i + ((char) i2));
    }

    public static /* bridge */ /* synthetic */ boolean m(Object obj) {
        return obj instanceof SplashScreenView;
    }

    @Override // com.mapbox.bindgen.Expected.Action
    public void run(Object obj) {
        String str = (String) obj;
        str.getClass();
        MapboxLogger.logE("TerrainStateApplier", "Failed to add terrain: ".concat(str));
    }
}
