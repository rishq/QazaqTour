package defpackage;

import ch.qos.logback.classic.Level;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.MapboxMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class oqe {
    public MapboxMap a;

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object a(List list, CameraOptions cameraOptions, aaj aajVar, yk6 yk6Var) {
        nqe nqeVar;
        List list2;
        CameraOptions cameraOptions2;
        MapboxMap mapboxMap;
        aaj aajVar2;
        if (yk6Var instanceof nqe) {
            nqeVar = (nqe) yk6Var;
            int i = nqeVar.n;
            if ((i & Level.ALL_INT) != 0) {
                nqeVar.n = i - Level.ALL_INT;
            } else {
                nqeVar = new nqe(this, yk6Var);
            }
        } else {
            nqeVar = new nqe(this, yk6Var);
        }
        nqe nqeVar2 = nqeVar;
        Object objK0 = nqeVar2.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = nqeVar2.n;
        if (i2 == 0) {
            hzg.W(objK0);
            MapboxMap mapboxMap2 = this.a;
            if (mapboxMap2 == null) {
                return Unit.a;
            }
            List list3 = list;
            Continuation continuation = null;
            if (list3 == null || list3.isEmpty()) {
                vu9 vu9Var = wu9.c;
                aajVar.invoke(new x7k(cameraOptions, new soj(null, Long.valueOf(wu9.f(bb20.G0(1, cv9.SECONDS))), null, new kbc((byte) 1))));
            } else {
                nqeVar2.h = list;
                nqeVar2.i = cameraOptions;
                nqeVar2.j = aajVar;
                nqeVar2.k = mapboxMap2;
                nqeVar2.n = 1;
                objK0 = ln1.K0(pi9.b, new snc(list, cameraOptions, mapboxMap2, continuation, (byte) 7), nqeVar2);
                if (objK0 == vo6Var) {
                    return vo6Var;
                }
                list2 = list;
                cameraOptions2 = cameraOptions;
                mapboxMap = mapboxMap2;
                aajVar2 = aajVar;
            }
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        MapboxMap mapboxMap3 = nqeVar2.k;
        aajVar2 = nqeVar2.j;
        CameraOptions cameraOptions3 = nqeVar2.i;
        list2 = nqeVar2.h;
        hzg.W(objK0);
        mapboxMap = mapboxMap3;
        cameraOptions2 = cameraOptions3;
        uxd uxdVar = new uxd(aajVar2, this, (soj) objK0);
        List list4 = list2;
        ArrayList arrayList = new ArrayList(jz4.q(10, list4));
        Iterator it = list4.iterator();
        while (it.hasNext()) {
            arrayList.add(tsi.R((vie) it.next()));
        }
        EdgeInsets padding = cameraOptions2.getPadding();
        mapboxMap.getClass();
        if (padding == null) {
            padding = new EdgeInsets(0.0d, 0.0d, 0.0d, 0.0d);
        }
        EdgeInsets padding2 = mapboxMap.getCameraState().getPadding();
        padding2.getClass();
        mapboxMap.cameraForCoordinates(arrayList, cameraOptions2, new EdgeInsets(Math.max(padding.getTop() - padding2.getTop(), 0.0d), Math.max(padding.getLeft() - padding2.getLeft(), 0.0d), Math.max(padding.getBottom() - padding2.getBottom(), 0.0d), Math.max(padding.getRight() - padding2.getRight(), 0.0d)), null, null, new ojd(uxdVar, (byte) 8));
        return Unit.a;
    }
}
