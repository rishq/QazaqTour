package defpackage;

import android.graphics.PointF;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.PlatformEventInfo;
import com.mapbox.maps.PlatformEventType;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.plugin.gestures.generated.GesturesSettings;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wke {
    public hcl a;
    public final /* synthetic */ fle b;

    public wke(fle fleVar) {
        this.b = fleVar;
    }

    public final void a(hcl hclVar, float f, float f2) {
        ArrayList arrayList = hclVar.l;
        if (!(f == 0.0f && f2 == 0.0f) && arrayList.size() <= 2) {
            fle fleVar = this.b;
            if (fleVar.V.r || arrayList.size() <= 1) {
                dr5 dr5Var = fleVar.d;
                if (dr5Var == null) {
                    Intrinsics.l("gesturesManager");
                    throw null;
                }
                if (((p9w) dr5Var.f).q) {
                    return;
                }
                PointF pointF = hclVar.n;
                double d = pointF.x;
                double d2 = pointF.y;
                if (Double.isInfinite(d) || Double.isNaN(d) || Double.isInfinite(d2) || Double.isNaN(d2)) {
                    MapboxLogger.logE("Gestures", "Invalid focal point=" + hclVar.n + " to perform map panning!");
                    return;
                }
                if (Float.isInfinite(f) || Float.isNaN(f) || Float.isInfinite(f2) || Float.isNaN(f2)) {
                    MapboxLogger.logE("Gestures", "Invalid distanceX=" + f + " or distanceY=" + f2 + " to perform map panning!");
                    return;
                }
                if (fleVar.m(new ScreenCoordinate(d, d2))) {
                    return;
                }
                GesturesSettings gesturesSettings = fleVar.V;
                gesturesSettings.getClass();
                double d3 = gesturesSettings.g == lyu.VERTICAL ? 0.0d : f;
                GesturesSettings gesturesSettings2 = fleVar.V;
                gesturesSettings2.getClass();
                fleVar.k().dispatch(new PlatformEventInfo(PlatformEventType.DRAG, new ScreenCoordinate(d - d3, d2 - (gesturesSettings2.g != lyu.HORIZONTAL ? f2 : 0.0d))));
            }
        }
    }
}
