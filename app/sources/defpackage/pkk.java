package defpackage;

import android.os.HandlerThread;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.Style;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class pkk implements gzj {
    public final String b;
    public final CopyOnWriteArrayList c;
    public wje d;

    public pkk(String str) {
        str.getClass();
        this.b = str;
        this.c = new CopyOnWriteArrayList();
    }

    public static void g(pkk pkkVar, Style style, String str) {
        str.getClass();
        rsw rswVarG = jq6.G(style, str);
        if (!(rswVarG instanceof wje)) {
            MapboxLogger.logW("StyleSourcePlugin", "Given sourceId = " + str + " is not requested type in getSourceAs.");
            rswVarG = null;
        }
        wje wjeVar = (wje) rswVarG;
        pkkVar.d = wjeVar;
        if (wjeVar == null) {
            wje wjeVarQ = cn3.Q(str);
            wjeVarQ.b(style);
            pkkVar.d = wjeVarQ;
            y.e("MarkerDataFactory", "Added source ".concat(str));
            if (pkkVar.c.isEmpty()) {
                return;
            }
            y.e("MarkerDataFactory", "Features already exist, refreshing");
            pkkVar.j();
        }
    }

    public static void h(Style style, String str, String str2, String str3, boolean z, Function1 function1) {
        if (vbh.I(style, str2) == null) {
            ayx ayxVar = new ayx(str2, str);
            ayx ayxVar2 = (ayx) function1.invoke(ayxVar);
            if (ayxVar2 != null) {
                ayxVar = ayxVar2;
            }
            if (z) {
                vbh.b(style, ayxVar, str3);
            } else {
                vbh.c(style, ayxVar, str3);
            }
        }
    }

    public static void i(Style style, String str, String str2, String str3, Function1 function1) {
        d6e.y(str, str2, str3);
        h(style, str, str2, str3, false, function1);
    }

    public final void j() {
        FeatureCollection featureCollectionFromFeatures = FeatureCollection.fromFeatures(new ArrayList(this.c));
        wje wjeVar = this.d;
        if (wjeVar != null) {
            featureCollectionFromFeatures.getClass();
            HandlerThread handlerThread = wje.j;
            wjeVar.g(featureCollectionFromFeatures, "");
        }
    }
}
