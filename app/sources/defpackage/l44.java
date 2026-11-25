package defpackage;

import io.embrace.android.embracesdk.internal.config.instrumented.schema.OtelLimitsConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class l44 {
    public final Object a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final Object j;
    public volatile Object k;

    public l44(Executor executor) {
        this.b = executor;
        this.a = new Object();
        this.f = new k44(this, (byte) 0);
        this.k = y9a.b;
        this.g = new AtomicBoolean(false);
        this.h = new CopyOnWriteArrayList();
        this.i = new CopyOnWriteArrayList();
        this.j = new LinkedHashMap();
    }

    public void a(String str) {
        p44 p44Var = (p44) this.d;
        if (p44Var == null) {
            return;
        }
        try {
            i34 i34VarG = p44Var.b(str).g();
            i34VarG.getClass();
            h(i34VarG);
        } catch (IllegalArgumentException unused) {
            chj.c0("CameraPresencePrvdr", "CameraInternal not found for " + str + ". Cannot setup state observer.");
        }
    }

    public s7a b(String str, v7a v7aVar, d5a d5aVar, boolean z, boolean z2, s9j s9jVar) {
        str.getClass();
        d5aVar.getClass();
        s9jVar.getClass();
        dgn dgnVar = (dgn) this.k;
        if (dgnVar == null) {
            return s5n.a;
        }
        if (StringsKt.T(str) || !((Boolean) ((q31) this.d).invoke(v7aVar, Boolean.valueOf(z), d5aVar)).booleanValue()) {
            return s5n.a;
        }
        ox50 ox50Var = (ox50) this.f;
        String strZ = ((pl40) this.c).z(str, z);
        paz pazVar = (paz) dgnVar.c;
        s7a s7aVar = v7aVar instanceof s7a ? (s7a) v7aVar : null;
        return new z7a(new cf7(strZ, d5aVar, z, z2, pazVar, s9jVar, s7aVar != null ? khg.t(s7aVar, (y8o) dgnVar.d) : null, null, null, (y8o) dgnVar.d, 384), (k3l) ox50Var.c);
    }

    public void c(long j) {
        if (((dgn) this.k) != null) {
            return;
        }
        synchronized (this.a) {
            if (((dgn) this.k) != null) {
                return;
            }
            dgn dgnVar = new dgn((paz) ((b9o) this.g).invoke(), (y8o) ((b9o) this.h).invoke());
            ((sxn) this.e).invoke(Long.valueOf(j));
            synchronized (this.i) {
                try {
                    for (mvw mvwVar : (x42) this.j) {
                        e(dgnVar, mvwVar.a, mvwVar.b, mvwVar.c, mvwVar.d, mvwVar.e, mvwVar.f, mvwVar.g, mvwVar.h, mvwVar.i, mvwVar.j);
                    }
                    ((x42) this.j).clear();
                    this.k = dgnVar;
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void d(Set set, Set set2) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.i;
        if (!set.isEmpty()) {
            chj.K("CameraPresencePrvdr", "Notifying " + set.size() + " cameras added.");
            Iterator it = copyOnWriteArrayList.iterator();
            if (it.hasNext()) {
                throw u.e(it);
            }
        }
        if (set2.isEmpty()) {
            return;
        }
        chj.K("CameraPresencePrvdr", "Notifying " + set2.size() + " cameras removed.");
        Iterator it2 = copyOnWriteArrayList.iterator();
        if (it2.hasNext()) {
            throw u.e(it2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX WARN: Code duplicated, block: B:18:0x0088  */
    /* JADX WARN: Code duplicated, block: B:20:0x0097  */
    /* JADX WARN: Code duplicated, block: B:21:0x009a  */
    /* JADX WARN: Code duplicated, block: B:23:0x009d  */
    /* JADX WARN: Code duplicated, block: B:26:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:29:0x00dd A[LOOP:0: B:27:0x00d7->B:29:0x00dd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ff A[LOOP:1: B:31:0x00f9->B:33:0x00ff, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x0122 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    public boolean e(dgn dgnVar, String str, long j, long j2, v7a v7aVar, d5a d5aVar, boolean z, boolean z2, Map map, List list, hta htaVar) {
        List<nuw> list2;
        List listF0;
        Map mapY;
        s7a s7aVar;
        z7a z7aVar;
        pl40 pl40Var = (pl40) this.c;
        long jM = iym.M(j);
        if (jM > iym.M(j2)) {
            return false;
        }
        String strZ = pl40Var.z(str, z);
        OtelLimitsConfig otelLimitsConfig = (OtelLimitsConfig) pl40Var.c;
        list.getClass();
        if (!z) {
            if (((Boolean) ((Function0) pl40Var.d).invoke()).booleanValue()) {
                list2 = list;
            } else {
                listF0 = CollectionsKt.F0(otelLimitsConfig.getMaxCustomEventCount(), list);
            }
            if (list2.size() < list.size()) {
                ((g8a) pl40Var.e).c("span_event", vq1.DROP);
            }
            mapY = pl40Var.y(map, z, null);
            if (((Boolean) ((q31) this.d).invoke(v7aVar, Boolean.valueOf(z), d5aVar)).booleanValue()) {
                return false;
            }
            ox50 ox50Var = (ox50) this.f;
            paz pazVar = (paz) dgnVar.c;
            if (v7aVar instanceof s7a) {
                s7aVar = (s7a) v7aVar;
            } else {
                s7aVar = null;
            }
            z7aVar = new z7a(new cf7(strZ, d5aVar, z, z2, pazVar, null, s7aVar != null ? khg.t(s7aVar, (y8o) dgnVar.d) : null, null, null, (y8o) dgnVar.d, 416), (k3l) ox50Var.c);
            if (z7aVar.k(Long.valueOf(jM))) {
                return false;
            }
            for (Map.Entry entry : mapY.entrySet()) {
                z7aVar.q((String) entry.getKey(), (String) entry.getValue());
            }
            for (nuw nuwVar : list2) {
                z7aVar.o(nuwVar.a, Long.valueOf(nuwVar.b / 1000000), nuwVar.c);
            }
            return z7aVar.m(htaVar, Long.valueOf(j2));
        }
        listF0 = CollectionsKt.F0(otelLimitsConfig.getMaxSystemEventCount(), list);
        list2 = listF0;
        if (list2.size() < list.size()) {
            ((g8a) pl40Var.e).c("span_event", vq1.DROP);
        }
        mapY = pl40Var.y(map, z, null);
        if (((Boolean) ((q31) this.d).invoke(v7aVar, Boolean.valueOf(z), d5aVar)).booleanValue()) {
            return false;
        }
        ox50 ox50Var2 = (ox50) this.f;
        paz pazVar2 = (paz) dgnVar.c;
        if (v7aVar instanceof s7a) {
            s7aVar = (s7a) v7aVar;
        } else {
            s7aVar = null;
        }
        z7aVar = new z7a(new cf7(strZ, d5aVar, z, z2, pazVar2, null, s7aVar != null ? khg.t(s7aVar, (y8o) dgnVar.d) : null, null, null, (y8o) dgnVar.d, 416), (k3l) ox50Var2.c);
        if (z7aVar.k(Long.valueOf(jM))) {
            return false;
        }
        while (r0.hasNext()) {
            z7aVar.q((String) entry.getKey(), (String) entry.getValue());
        }
        while (r0.hasNext()) {
            z7aVar.o(nuwVar.a, Long.valueOf(nuwVar.b / 1000000), nuwVar.c);
        }
        return z7aVar.m(htaVar, Long.valueOf(j2));
    }

    public boolean f(String str, long j, long j2, v7a v7aVar, d5a d5aVar, boolean z, boolean z2, Map map, List list, hta htaVar) {
        boolean z3;
        str.getClass();
        d5aVar.getClass();
        map.getClass();
        list.getClass();
        dgn dgnVar = (dgn) this.k;
        if (dgnVar == null) {
            synchronized (this.i) {
                dgn dgnVar2 = (dgn) this.k;
                if (dgnVar2 == null) {
                    x42 x42Var = (x42) this.j;
                    if (x42Var.d >= 1000) {
                        z3 = false;
                    } else {
                        x42Var.addLast(new mvw(str, j, j2, v7aVar, d5aVar, z, z2, map, list, htaVar));
                        z3 = true;
                    }
                    return z3;
                }
                dgnVar = dgnVar2;
            }
        }
        return e(dgnVar, str, j, j2, v7aVar, d5aVar, z, z2, map, list, htaVar);
    }

    public void g(String str) {
        synchronized (this.a) {
            nzn nznVar = (nzn) ((LinkedHashMap) this.j).remove(str);
            p44 p44Var = (p44) this.d;
            if (nznVar != null && p44Var != null) {
                try {
                    ((dif) doj.D()).execute(new s41(p44Var.b(str), nznVar, (byte) 22));
                    chj.D("CameraPresencePrvdr", "Removed state observer for: " + str);
                } catch (IllegalArgumentException unused) {
                }
            }
            Unit unit = Unit.a;
        }
    }

    public void h(i34 i34Var) {
        final String strC = i34Var.c();
        strC.getClass();
        if (((AtomicBoolean) this.g).get()) {
            synchronized (this.a) {
                if (((LinkedHashMap) this.j).containsKey(strC)) {
                    return;
                }
                nzn nznVar = new nzn() { // from class: j44
                    @Override // defpackage.nzn
                    public final void a(Object obj) {
                        yq2 yq2Var = (yq2) obj;
                        l44 l44Var = this.b;
                        if (!((AtomicBoolean) l44Var.g).get()) {
                            chj.D("CameraPresencePrvdr", "Ignore camera state change handling since already stop monitoring");
                            return;
                        }
                        if ((yq2Var != null ? yq2Var.b : null) == null) {
                            if ((yq2Var != null ? yq2Var.a : null) != u44.CLOSED) {
                                return;
                            }
                        }
                        StringBuilder sbU = u.u("Camera ", strC, " state changed to ");
                        sbU.append(yq2Var.a);
                        sbU.append(" with error: ");
                        zq2 zq2Var = yq2Var.b;
                        sbU.append(zq2Var != null ? Integer.valueOf(zq2Var.a) : null);
                        sbU.append(". Triggering refresh.");
                        chj.c0("CameraPresencePrvdr", sbU.toString());
                        f04 f04Var = (f04) l44Var.e;
                        if (f04Var != null) {
                            f04Var.a();
                        }
                    }
                };
                ((dif) doj.D()).execute(new s41(i34Var, nznVar, (byte) 23));
                ((LinkedHashMap) this.j).put(strC, nznVar);
                chj.D("CameraPresencePrvdr", "Registered state observer for camera: ".concat(strC));
                Unit unit = Unit.a;
            }
        }
    }

    public void i() {
        if (!((AtomicBoolean) this.g).getAndSet(false)) {
            chj.D("CameraPresencePrvdr", "Shutdown called when not monitoring. Ignoring.");
            return;
        }
        chj.K("CameraPresencePrvdr", "Shutting down CameraPresenceProvider monitoring.");
        f04 f04Var = (f04) this.e;
        if (f04Var != null) {
            f04Var.d((k44) this.f);
        }
        synchronized (this.a) {
            if (!((LinkedHashMap) this.j).isEmpty()) {
                Map mapM = sjk.m((LinkedHashMap) this.j);
                ((LinkedHashMap) this.j).clear();
                Unit unit = Unit.a;
                p44 p44Var = (p44) this.d;
                if (p44Var != null) {
                    LinkedHashSet linkedHashSetC = p44Var.c();
                    ArrayList arrayList = new ArrayList(jz4.q(10, linkedHashSetC));
                    Iterator it = linkedHashSetC.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((k34) it.next()).g());
                    }
                    chj.D("CameraPresencePrvdr", "Clearing all " + mapM.size() + " state observers.");
                    ArrayList arrayList2 = new ArrayList(mapM.size());
                    for (Map.Entry entry : mapM.entrySet()) {
                        String str = (String) entry.getKey();
                        ((dif) doj.D()).execute(new h1(arrayList, (nzn) entry.getValue(), str, (byte) 8));
                        arrayList2.add(Unit.a);
                    }
                }
            }
        }
        ((CopyOnWriteArrayList) this.h).clear();
        ((CopyOnWriteArrayList) this.i).clear();
        this.k = y9a.b;
        this.c = null;
        this.d = null;
    }

    public void j(oy3 oy3Var, p44 p44Var) {
        oy3Var.getClass();
        p44Var.getClass();
        if (((AtomicBoolean) this.g).compareAndSet(false, true)) {
            chj.K("CameraPresencePrvdr", "Starting CameraPresenceProvider monitoring.");
            LinkedHashSet<String> linkedHashSetA = oy3Var.a();
            ArrayList arrayList = new ArrayList(jz4.q(10, linkedHashSetA));
            for (String str : linkedHashSetA) {
                str.getClass();
                arrayList.add(new h34(iz4.l(str), null));
            }
            this.k = arrayList;
            this.c = oy3Var;
            this.d = p44Var;
            f04 f04Var = oy3Var.j;
            this.e = f04Var;
            if (f04Var != null) {
                f04Var.f((Executor) this.b, (k44) this.f);
            }
        }
    }

    public l44(euw euwVar, pl40 pl40Var, q31 q31Var, sxn sxnVar, ox50 ox50Var, b9o b9oVar, b9o b9oVar2) {
        this.b = euwVar;
        this.c = pl40Var;
        this.d = q31Var;
        this.e = sxnVar;
        this.f = ox50Var;
        this.g = b9oVar;
        this.h = b9oVar2;
        this.a = new Object();
        this.i = new Object();
        this.j = new x42();
    }
}
