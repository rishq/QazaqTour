package defpackage;

import android.content.Context;
import android.net.Uri;
import com.mapbox.common.MapboxOptions;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.Style;
import com.mapbox.maps.attribution.AttributionParser;
import com.mapbox.maps.geofencing.MapGeofencingConsent;
import com.mapbox.maps.module.MapTelemetry;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uoj {
    public final MapboxMap a;
    public final MapTelemetry b;
    public final MapGeofencingConsent c;
    public final y9a d;

    public uoj(MapboxMap mapboxMap, MapTelemetry mapTelemetry, MapGeofencingConsent mapGeofencingConsent) {
        mapboxMap.getClass();
        mapTelemetry.getClass();
        mapGeofencingConsent.getClass();
        this.a = mapboxMap;
        this.b = mapTelemetry;
        this.c = mapGeofencingConsent;
        this.d = y9a.b;
    }

    public final String a(Context context) {
        context.getClass();
        Uri.Builder builderBuildUpon = Uri.parse("https://apps.mapbox.com/feedback").buildUpon();
        MapboxMap mapboxMap = this.a;
        CameraState cameraState = mapboxMap.getCameraState();
        Point center = cameraState.getCenter();
        builderBuildUpon.encodedFragment("/" + center.longitude() + '/' + center.latitude() + '/' + cameraState.getZoom() + '/' + cameraState.getBearing() + '/' + cameraState.getPitch());
        String packageName = context.getApplicationContext().getPackageName();
        if (packageName != null) {
            builderBuildUpon.appendQueryParameter("referrer", packageName);
        }
        builderBuildUpon.appendQueryParameter("access_token", MapboxOptions.getAccessToken());
        Style styleDeprecated = mapboxMap.getStyleDeprecated();
        if (styleDeprecated != null) {
            Pattern patternCompile = Pattern.compile("^(.*://[^:^/]*)/(.*)/(.*)");
            patternCompile.getClass();
            Matcher matcher = patternCompile.matcher(styleDeprecated.getStyleURI());
            matcher.getClass();
            if (matcher.find()) {
                builderBuildUpon.appendQueryParameter("owner", matcher.group(2)).appendQueryParameter("id", matcher.group(3));
            }
        }
        String string = builderBuildUpon.build().toString();
        string.getClass();
        return string;
    }

    public final List b(Context context, gc2 gc2Var) {
        context.getClass();
        Object[] array = this.a.getAttributions().toArray(new String[0]);
        array.getClass();
        String[] strArr = (String[]) array;
        return CollectionsKt.B0(new AttributionParser.Options(context).withCopyrightSign(true).withImproveMap(true).withTelemetryAttribution(true).withMapboxAttribution(true).withMapboxPrivacyPolicy(true).withMapboxGeofencingConsent(gc2Var.a).withAttributionData((String[]) Arrays.copyOf(strArr, strArr.length)).withExtraAttributions(this.d).build().getAttributions(), new lff((byte) 18));
    }
}
