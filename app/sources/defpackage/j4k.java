package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j4k {
    public static final LinkedHashSet c;
    public final s0o a;
    public final x1k b;

    static {
        Set setA0 = w52.a0(new h7c[]{h7c.YourWaypoints, h7c.CommunityWaypoints});
        h7c.Companion.getClass();
        c = nuv.h(setA0, h7c.f);
    }

    public j4k(s0o s0oVar, x1k x1kVar) {
        s0oVar.getClass();
        x1kVar.getClass();
        this.a = s0oVar;
        this.b = x1kVar;
    }

    public static h4k d(h4k h4kVar, boolean z) {
        h4kVar.getClass();
        return h4k.d(h4kVar, null, 0, z, false, null, null, null, null, null, false, null, null, false, null, 65527);
    }

    public static h4k e(h4k h4kVar, boolean z) {
        h4kVar.getClass();
        return h4k.d(h4kVar, null, 0, false, false, null, null, null, null, null, false, null, null, z, null, 49151);
    }

    public final ith a(ith ithVar) {
        if (!this.a.isConnected()) {
            jba jbaVarC = ithVar.c();
            gba gbaVar = jbaVarC instanceof gba ? (gba) jbaVarC : null;
            if (!Intrinsics.f(gbaVar != null ? gbaVar.a.b : null, pn9.a)) {
                return ithVar.o();
            }
        }
        if (!(ithVar instanceof dth)) {
            return new dth(ithVar.j(), ithVar.d(), ithVar.n(), ithVar.l(), ithVar.k(), ithVar.c(), ithVar.e(), (gth) null, ithVar.g(), ithVar.h(), ithVar.f(), ithVar.i(), ithVar.a(), 384);
        }
        ithVar.getClass();
        return (dth) ithVar;
    }

    public final h4k b(h4k h4kVar, r2k r2kVar, boolean z, boolean z2) {
        ith ithVarP;
        h4kVar.getClass();
        r2kVar.getClass();
        int iM = h4kVar.m(r2kVar);
        tfg tfgVar = h4kVar.b;
        b3k b3kVar = (b3k) tfgVar.b.get(iM);
        LinkedHashMap linkedHashMapN = sjk.n(b3kVar.i);
        ith ithVar = (ith) linkedHashMapN.get(r2kVar);
        if (ithVar != null) {
            if (r2kVar instanceof h7c) {
                h7c h7cVar = (h7c) r2kVar;
                ithVarP = h7cVar.toLayerMenuItemViewState(this.a.isConnected() || h7cVar.isAvailableOffline(), !(ithVar instanceof fth));
            } else {
                ithVarP = (z2 && !(ithVar instanceof fth)) ? ithVar.p() : a(ithVar);
            }
            if (ithVarP != null) {
                linkedHashMapN.put(r2kVar, ithVarP);
                if (z) {
                    for (Map.Entry entry : linkedHashMapN.entrySet()) {
                        r2k r2kVar2 = (r2k) entry.getKey();
                        ith ithVar2 = (ith) entry.getValue();
                        if (!Intrinsics.f(r2kVar2, r2kVar)) {
                            ithVar2.getClass();
                            if (ithVar2 instanceof fth) {
                                linkedHashMapN.put(r2kVar2, a(ithVar2));
                            }
                        }
                    }
                }
                vei veiVarB = a.b();
                veiVarB.addAll(tfgVar);
                veiVarB.set(iM, b3k.a(b3kVar, new yfg(linkedHashMapN)));
                return h4k.d(h4kVar, isg.c0(a.a(veiVarB)), 0, false, false, null, null, null, null, null, false, null, null, false, null, 65534);
            }
        }
        vgk.m(r2kVar, " was not found in options map");
        return null;
    }

    public final h4k c(h4k h4kVar) {
        h4kVar.getClass();
        tfg tfgVar = h4kVar.b;
        ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
        for (b3k b3kVar : tfgVar.b) {
            yfg yfgVar = b3kVar.i;
            LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(yfgVar.b.size()));
            for (Map.Entry entry : yfgVar.b.entrySet()) {
                Object key = entry.getKey();
                r2k r2kVar = (r2k) entry.getKey();
                ith ithVarA = (ith) entry.getValue();
                if (!(ithVarA instanceof fth)) {
                    jba jbaVarC = ithVarA.c();
                    gba gbaVar = jbaVarC instanceof gba ? (gba) jbaVarC : null;
                    if (!Intrinsics.f(gbaVar != null ? gbaVar.a.b : null, pn9.a)) {
                        if (r2kVar instanceof h7c) {
                            h7c h7cVar = (h7c) r2kVar;
                            ithVarA = h7cVar.toLayerMenuItemViewState(this.a.isConnected() || h7cVar.isAvailableOffline(), false);
                        } else {
                            ithVarA = a(ithVarA);
                        }
                    }
                }
                linkedHashMap.put(key, ithVarA);
            }
            arrayList.add(b3k.a(b3kVar, new yfg(linkedHashMap)));
        }
        return h4k.d(h4kVar, isg.c0(arrayList), 0, false, false, null, null, null, null, null, false, null, null, false, null, 65534);
    }

    public final h4k f(h4k h4kVar, int i) {
        h4kVar.getClass();
        h4k h4kVarD = h4k.d(h4kVar, null, i, false, false, null, null, null, null, null, false, null, null, false, null, 65533);
        this.b.a = i;
        return h4kVarD;
    }
}
