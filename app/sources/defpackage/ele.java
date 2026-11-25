package defpackage;

import android.graphics.PointF;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.InteractionContext;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.util.CoreGesturesHandler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ele extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ fle i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ele(fle fleVar, byte b) {
        super(1);
        this.h = b;
        this.i = fleVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        fle fleVar = this.i;
        switch (b) {
            case 0:
                InteractionContext interactionContext = (InteractionContext) obj;
                interactionContext.getClass();
                ScreenCoordinate screenCoordinate = interactionContext.getScreenCoordinate();
                screenCoordinate.getClass();
                CopyOnWriteArraySet copyOnWriteArraySet = fleVar.n;
                if (!copyOnWriteArraySet.isEmpty()) {
                    MapboxMap mapboxMap = fleVar.j;
                    if (mapboxMap == null) {
                        Intrinsics.l("mapCameraManagerDelegate");
                        throw null;
                    }
                    Point pointCoordinateForPixel = mapboxMap.coordinateForPixel(screenCoordinate);
                    Iterator it = copyOnWriteArraySet.iterator();
                    while (it.hasNext() && !((o5o) it.next()).a(pointCoordinateForPixel)) {
                    }
                }
                return Boolean.TRUE;
            case 1:
                InteractionContext interactionContext2 = (InteractionContext) obj;
                interactionContext2.getClass();
                ScreenCoordinate screenCoordinate2 = interactionContext2.getScreenCoordinate();
                screenCoordinate2.getClass();
                CopyOnWriteArraySet copyOnWriteArraySet2 = fleVar.o;
                if (!copyOnWriteArraySet2.isEmpty()) {
                    MapboxMap mapboxMap2 = fleVar.j;
                    if (mapboxMap2 == null) {
                        Intrinsics.l("mapCameraManagerDelegate");
                        throw null;
                    }
                    Point pointCoordinateForPixel2 = mapboxMap2.coordinateForPixel(screenCoordinate2);
                    Iterator it2 = copyOnWriteArraySet2.iterator();
                    while (it2.hasNext() && !((s5o) it2.next()).a(pointCoordinateForPixel2)) {
                    }
                }
                return Boolean.TRUE;
            case 2:
                ((InteractionContext) obj).getClass();
                fleVar.e();
                wke wkeVar = fleVar.e;
                if (wkeVar == null) {
                    Intrinsics.l("moveGestureListener");
                    throw null;
                }
                hcl hclVar = wkeVar.a;
                if (hclVar == null) {
                    Intrinsics.l("detector");
                    throw null;
                }
                Iterator it3 = fleVar.q.iterator();
                while (it3.hasNext()) {
                    ((u5o) it3.next()).c(hclVar);
                }
                return Boolean.TRUE;
            case 3:
                InteractionContext interactionContext3 = (InteractionContext) obj;
                interactionContext3.getClass();
                ScreenCoordinate screenCoordinate3 = interactionContext3.getScreenCoordinate();
                screenCoordinate3.getClass();
                wke wkeVar2 = fleVar.e;
                if (wkeVar2 == null) {
                    Intrinsics.l("moveGestureListener");
                    throw null;
                }
                hcl hclVar2 = wkeVar2.a;
                if (hclVar2 == null) {
                    Intrinsics.l("detector");
                    throw null;
                }
                Iterator it4 = fleVar.q.iterator();
                while (it4.hasNext()) {
                    ((u5o) it4.next()).b(hclVar2);
                }
                PointF pointF = hclVar2.n;
                double d = pointF.x;
                double d2 = pointF.y;
                CoreGesturesHandler coreGesturesHandler = fleVar.S;
                if (coreGesturesHandler == null) {
                    Intrinsics.l("coreGesturesHandler");
                    throw null;
                }
                coreGesturesHandler.notifyCoreGestureStarted();
                MapboxMap mapboxMap3 = fleVar.j;
                if (mapboxMap3 == null) {
                    Intrinsics.l("mapCameraManagerDelegate");
                    throw null;
                }
                CameraOptions cameraOptionsCameraForDrag = mapboxMap3.cameraForDrag(new ScreenCoordinate(d, d2), screenCoordinate3);
                m04 m04Var = fleVar.l;
                if (m04Var != null) {
                    ((z04) m04Var).d(cameraOptionsCameraForDrag, fle.W, null);
                    return Unit.a;
                }
                Intrinsics.l("cameraAnimationsPlugin");
                throw null;
            default:
                ((InteractionContext) obj).getClass();
                wke wkeVar3 = fleVar.e;
                if (wkeVar3 == null) {
                    Intrinsics.l("moveGestureListener");
                    throw null;
                }
                hcl hclVar3 = wkeVar3.a;
                if (hclVar3 == null) {
                    Intrinsics.l("detector");
                    throw null;
                }
                Iterator it5 = fleVar.q.iterator();
                while (it5.hasNext()) {
                    ((u5o) it5.next()).a(hclVar3);
                }
                return Unit.a;
        }
    }
}
