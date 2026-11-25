package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.landmarklens.pngtoglb.CreateDemGlbNativeUseCase;
import com.qazaqtour.landmarklens.pngtoglb.DownSamplingConfig;
import com.qazaqtour.landmarklens.pngtoglb.NativeTile;
import com.qazaqtour.landmarklens.pngtoglb.TileSource;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sr6 implements qr6 {
    public final koe a;
    public final ofy b;
    public final v2y c;

    public sr6(koe koeVar, ofy ofyVar) {
        koeVar.getClass();
        ofyVar.getClass();
        this.a = koeVar;
        this.b = ofyVar;
        this.c = myh.b(new nj5((byte) 17));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object a(yk6 yk6Var, vie vieVar, ArrayList arrayList) {
        rr6 rr6Var;
        if (yk6Var instanceof rr6) {
            rr6Var = (rr6) yk6Var;
            int i = rr6Var.k;
            if ((i & Level.ALL_INT) != 0) {
                rr6Var.k = i - Level.ALL_INT;
            } else {
                rr6Var = new rr6(this, yk6Var);
            }
        } else {
            rr6Var = new rr6(this, yk6Var);
        }
        rr6 rr6Var2 = rr6Var;
        Object obj = rr6Var2.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = rr6Var2.k;
        if (i2 != 0) {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str = rr6Var2.h;
            hzg.W(obj);
            return str;
        }
        hzg.W(obj);
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((dw8) it.next()).a);
        }
        joe joeVar = joe.Glb;
        koe koeVar = this.a;
        Serializable serializableA = koeVar.a(arrayList2, joeVar);
        Throwable thB = gct.b(serializableA);
        ofy ofyVar = this.b;
        if (thB != null) {
            tfj.h(ofyVar.a(), "ARFinder-DEM--CreateDemGlbUseCaseImpl", "Problem creating DEM glb file", thB, null, null, 24);
            return null;
        }
        String str2 = (String) serializableA;
        tfj.i(ofyVar.a(), "ARFinder-DEM--CreateDemGlbUseCaseImpl", "Creating DEM GLB for ".concat(str2), null, 12);
        CreateDemGlbNativeUseCase createDemGlbNativeUseCase = (CreateDemGlbNativeUseCase) this.c.getValue();
        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            dw8 dw8Var = (dw8) it2.next();
            Serializable serializableB = koe.b(koeVar, dw8Var.a);
            hzg.W(serializableB);
            nhy nhyVar = dw8Var.a;
            nhyVar.getClass();
            arrayList3.add(new NativeTile((String) serializableB, 12, nhyVar.a, nhyVar.b));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList3) {
            Integer numValueOf = Integer.valueOf(((NativeTile) obj2).getY());
            Object arrayList4 = linkedHashMap.get(numValueOf);
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList4);
            }
            ((List) arrayList4).add(obj2);
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it3 = linkedHashMap.entrySet().iterator();
        while (it3.hasNext()) {
            oz4.w(arrayList5, a.c(CollectionsKt.B0((Iterable) ((Map.Entry) it3.next()).getValue(), new gp6((byte) 28))));
        }
        DownSamplingConfig downSamplingConfig = new DownSamplingConfig(vieVar.b, vieVar.c, 3.0f, 300.0f);
        TileSource.Mapzen mapzen = TileSource.Mapzen.INSTANCE;
        rr6Var2.h = str2;
        rr6Var2.k = 1;
        return CreateDemGlbNativeUseCase.glbFromPngs$default(createDemGlbNativeUseCase, (List) arrayList5, str2, (TileSource) mapzen, downSamplingConfig, false, (Continuation) rr6Var2, 16, (Object) null) == vo6Var ? vo6Var : str2;
    }
}
