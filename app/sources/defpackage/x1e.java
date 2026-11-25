package defpackage;

import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class x1e {
    public static final t0b l = new t0b((byte) 3);
    public final va0 a;
    public final zgj b;
    public final u61 c;
    public final float d;
    public boolean e;
    public final Object f;
    public long g;
    public y1x h;
    public final LinkedHashMap i;
    public final LinkedHashMap j;
    public final ArrayDeque k;

    public x1e(va0 va0Var, zgj zgjVar, float f, u61 u61Var) {
        zgjVar.getClass();
        this.a = va0Var;
        this.b = zgjVar;
        this.c = u61Var;
        this.d = f * 50.0f;
        this.f = new Object();
        this.i = new LinkedHashMap();
        this.j = new LinkedHashMap();
        this.k = new ArrayDeque(32);
    }

    public static String b(long j) {
        Object obj = l.get();
        obj.getClass();
        String str = ((SimpleDateFormat) obj).format(new Date(j));
        str.getClass();
        return str;
    }

    public final v1e a(String str, v1e v1eVar, long j) {
        ArrayList arrayList = v1eVar.g;
        int size = arrayList.size() - 3;
        if (size >= 0 && j - ((t1e) arrayList.get(size)).c >= 1000) {
            if (size == 0) {
                arrayList.remove(0);
                v1eVar.c = arrayList.size();
                t1e t1eVar = (t1e) CollectionsKt.U(arrayList);
                v1eVar.a = t1eVar.c;
                v1eVar.d = t1eVar.a;
                v1eVar.e = t1eVar.b;
                return null;
            }
            this.i.remove(str);
            if (v1eVar.c >= 4) {
                return v1eVar;
            }
        }
        return null;
    }

    public final void c() {
        vei veiVarA;
        synchronized (this.f) {
            try {
                vei veiVarB = a.b();
                Collection collectionValues = this.i.values();
                ArrayList arrayList = new ArrayList();
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    y1x y1xVar = ((v1e) it.next()).j;
                    if (y1xVar != null) {
                        arrayList.add(y1xVar);
                    }
                }
                veiVarB.addAll(arrayList);
                Collection collectionValues2 = this.j.values();
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = collectionValues2.iterator();
                while (it2.hasNext()) {
                    ((u1e) it2.next()).getClass();
                }
                veiVarB.addAll(arrayList2);
                y1x y1xVar2 = this.h;
                if (y1xVar2 != null) {
                    veiVarB.add(y1xVar2);
                }
                veiVarA = a.a(veiVarB);
                this.e = false;
                this.g++;
                this.j.clear();
                this.k.clear();
                this.i.clear();
                this.h = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        ListIterator listIterator = veiVarA.listIterator(0);
        while (true) {
            uei ueiVar = (uei) listIterator;
            if (!ueiVar.hasNext()) {
                this.b.debug("FrustrationInteractionsDetector stopped - UI change collection is now inactive");
                return;
            }
            ((m7h) ueiVar.next()).a(null);
        }
    }

    public final void d(v1e v1eVar) {
        Map mapI = qej.I(v1eVar.h, v1eVar.i);
        Pair pair = new Pair("[Amplitude] Begin Time", b(v1eVar.a));
        Pair pair2 = new Pair("[Amplitude] End Time", b(v1eVar.b));
        Pair pair3 = new Pair("[Amplitude] Duration", Long.valueOf(v1eVar.b - v1eVar.a));
        Pair pair4 = new Pair("[Amplitude] X", Integer.valueOf((int) v1eVar.d));
        Pair pair5 = new Pair("[Amplitude] Y", Integer.valueOf((int) v1eVar.e));
        Pair pair6 = new Pair("[Amplitude] Click Count", Integer.valueOf(v1eVar.c));
        ArrayList arrayList = v1eVar.g;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            t1e t1eVar = (t1e) it.next();
            arrayList2.add(sjk.e(new Pair("[Amplitude] X", Integer.valueOf((int) t1eVar.a)), new Pair("[Amplitude] Y", Integer.valueOf((int) t1eVar.b)), new Pair("Time", b(t1eVar.c))));
            it = it;
            pair = pair;
        }
        va0.r(this.a, "[Amplitude] Rage Click", sjk.h(mapI, sjk.e(pair, pair2, pair3, pair4, pair5, pair6, new Pair("[Amplitude] Clicks", arrayList2))), 4);
        this.b.debug("Rage click detected with " + v1eVar.c + " clicks");
    }
}
