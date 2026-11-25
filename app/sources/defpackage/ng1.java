package defpackage;

import android.graphics.PointF;
import com.mapbox.geojson.Point;
import com.mapbox.maps.InteractionContext;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.PlatformEventInfo;
import com.mapbox.maps.PlatformEventType;
import com.mapbox.maps.ScreenCoordinate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ng1 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ og1 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ng1(og1 og1Var, byte b) {
        super(1);
        this.h = b;
        this.i = og1Var;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0081  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1;
        Function1 function2;
        byte b = this.h;
        og1 og1Var = this.i;
        switch (b) {
            case 0:
                ((InteractionContext) obj).getClass();
                int i = og1.v;
                LinkedHashMap linkedHashMap = og1Var.g;
                MapboxMap mapboxMap = og1Var.c;
                hcl hclVar = og1Var.m;
                lrq lrqVar = og1Var.f;
                if (lrqVar != null) {
                    String str = lrqVar.a;
                    PointF pointF = hclVar.n;
                    ArrayList arrayList = hclVar.l;
                    ScreenCoordinate screenCoordinate = new ScreenCoordinate(pointF.x, pointF.y);
                    if (arrayList.size() <= 1 && lrqVar.d) {
                        fcl fclVar = (!hclVar.q || arrayList.size() <= 0) ? null : (fcl) hclVar.x.get(arrayList.get(0));
                        PointF pointF2 = new PointF(fclVar.c, fclVar.d);
                        float f = pointF2.x;
                        if (f >= 0.0f) {
                            float f2 = pointF2.y;
                            if (f2 < 0.0f || f > og1Var.d || f2 > og1Var.e) {
                                og1Var.l();
                                mapboxMap.dispatch(new PlatformEventInfo(PlatformEventType.DRAG_END, screenCoordinate));
                            }
                        } else {
                            og1Var.l();
                            mapboxMap.dispatch(new PlatformEventInfo(PlatformEventType.DRAG_END, screenCoordinate));
                        }
                        if (linkedHashMap.containsKey(str)) {
                            linkedHashMap.remove(str);
                            og1Var.h.put(str, lrqVar);
                            og1Var.p();
                            og1Var.o();
                        }
                        MapboxMap mapboxMap2 = (MapboxMap) og1Var.a.c;
                        mapboxMap2.getClass();
                        Point pointCoordinateForPixel = mapboxMap2.coordinateForPixel(new ScreenCoordinate(fclVar.c, fclVar.d));
                        if (pointCoordinateForPixel.latitude() > 85.05112877980659d || pointCoordinateForPixel.latitude() < -85.05112877980659d) {
                            pointCoordinateForPixel = null;
                        }
                        if (pointCoordinateForPixel != null) {
                            lrqVar.c = pointCoordinateForPixel;
                            og1Var.o();
                            for (prq prqVar : og1Var.r) {
                                byte b2 = prqVar.a;
                                lrqVar.getClass();
                                switch (b2) {
                                    case 0:
                                        lrq lrqVar2 = lrqVar instanceof lrq ? lrqVar : null;
                                        if (lrqVar2 != null && (function2 = (Function1) ((nqw) ((rrq) prqVar.b).i).getValue()) != null) {
                                            function2.invoke(lrqVar2);
                                        }
                                        break;
                                    default:
                                        lrq lrqVar3 = lrqVar instanceof lrq ? lrqVar : null;
                                        if (lrqVar3 != null && (function1 = (Function1) ((nqw) ((yrq) prqVar.b).g).getValue()) != null) {
                                            function1.invoke(lrqVar3);
                                        }
                                        break;
                                }
                            }
                        }
                    } else {
                        og1Var.l();
                        mapboxMap.dispatch(new PlatformEventInfo(PlatformEventType.DRAG_END, screenCoordinate));
                    }
                }
                break;
            default:
                ((InteractionContext) obj).getClass();
                int i2 = og1.v;
                og1Var.l();
                break;
        }
        return Unit.a;
    }
}
