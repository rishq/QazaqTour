package defpackage;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InvalidRegistrarException;
import com.google.firebase.components.MissingDependencyException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bh5 implements ng5 {
    public static final zg5 h = new zg5(0);
    public final dxa e;
    public final ug5 g;
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashSet d = new HashSet();
    public final AtomicReference f = new AtomicReference();

    public bh5(z810 z810Var, ArrayList arrayList, ArrayList arrayList2, ug5 ug5Var) {
        dxa dxaVar = new dxa(z810Var);
        this.e = dxaVar;
        this.g = ug5Var;
        ArrayList<yf5> arrayList3 = new ArrayList();
        arrayList3.add(yf5.c(dxaVar, dxa.class, yhx.class, jpr.class));
        byte b = 0;
        arrayList3.add(yf5.c(this, bh5.class, new Class[0]));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            yf5 yf5Var = (yf5) it.next();
            if (yf5Var != null) {
                arrayList3.add(yf5Var);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList4.add(it2.next());
        }
        ArrayList arrayList5 = new ArrayList();
        synchronized (this) {
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((Cfor) it3.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(this.g.s(componentRegistrar));
                        it3.remove();
                    }
                } catch (InvalidRegistrarException e) {
                    it3.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                for (Object obj : ((yf5) it4.next()).b.toArray()) {
                    if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                        if (this.d.contains(obj.toString())) {
                            it4.remove();
                            break;
                        }
                        this.d.add(obj.toString());
                    }
                }
            }
            if (this.a.isEmpty()) {
                vbh.r(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(this.a.keySet());
                arrayList6.addAll(arrayList3);
                vbh.r(arrayList6);
            }
            for (yf5 yf5Var2 : arrayList3) {
                this.a.put(yf5Var2, new yvh(new ah5(this, yf5Var2, b)));
            }
            arrayList5.addAll(i(arrayList3));
            arrayList5.addAll(j());
            h();
        }
        Iterator it5 = arrayList5.iterator();
        while (it5.hasNext()) {
            ((Runnable) it5.next()).run();
        }
        Boolean bool = (Boolean) this.f.get();
        if (bool != null) {
            g(this.a, bool.booleanValue());
        }
    }

    @Override // defpackage.ng5
    public final synchronized Cfor a(ftr ftrVar) {
        u1i u1iVar = (u1i) this.c.get(ftrVar);
        if (u1iVar != null) {
            return u1iVar;
        }
        return h;
    }

    @Override // defpackage.ng5
    public final synchronized Cfor b(ftr ftrVar) {
        eo1.n(ftrVar, "Null interface requested.");
        return (Cfor) this.b.get(ftrVar);
    }

    @Override // defpackage.ng5
    public final abo f(ftr ftrVar) {
        Cfor cforB = b(ftrVar);
        if (cforB == null) {
            return new abo(abo.c, abo.d);
        }
        return cforB instanceof abo ? (abo) cforB : new abo(null, cforB);
    }

    public final void g(HashMap map, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : map.entrySet()) {
            yf5 yf5Var = (yf5) entry.getKey();
            Cfor cfor = (Cfor) entry.getValue();
            byte b = yf5Var.d;
            if (b == 1 || (b == 2 && z)) {
                cfor.get();
            }
        }
        dxa dxaVar = this.e;
        synchronized (dxaVar) {
            try {
                arrayDeque = dxaVar.b;
                if (arrayDeque != null) {
                    dxaVar.b = null;
                } else {
                    arrayDeque = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw u.e(it);
            }
        }
    }

    public final void h() {
        HashMap map = this.b;
        HashMap map2 = this.c;
        for (yf5 yf5Var : this.a.keySet()) {
            for (p39 p39Var : yf5Var.c) {
                boolean z = p39Var.b == 2;
                ftr ftrVar = p39Var.a;
                if (z && !map2.containsKey(ftrVar)) {
                    Set set = Collections.EMPTY_SET;
                    u1i u1iVar = new u1i();
                    u1iVar.b = null;
                    u1iVar.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    u1iVar.a.addAll(set);
                    map2.put(ftrVar, u1iVar);
                } else if (map.containsKey(ftrVar)) {
                    continue;
                } else {
                    byte b = p39Var.b;
                    if (b == 1) {
                        throw new MissingDependencyException("Unsatisfied dependency for component " + yf5Var + ": " + ftrVar);
                    }
                    if (b != 2) {
                        map.put(ftrVar, new abo(abo.c, abo.d));
                    }
                }
            }
        }
    }

    public final ArrayList i(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            yf5 yf5Var = (yf5) it.next();
            if (!yf5Var.e) {
                Cfor cfor = (Cfor) this.a.get(yf5Var);
                for (ftr ftrVar : yf5Var.b) {
                    HashMap map = this.b;
                    if (map.containsKey(ftrVar)) {
                        arrayList2.add(new z21((abo) ((Cfor) map.get(ftrVar)), cfor, (byte) 3));
                    } else {
                        map.put(ftrVar, cfor);
                    }
                }
            }
        }
        return arrayList2;
    }

    public final ArrayList j() {
        HashMap map = this.c;
        ArrayList arrayList = new ArrayList();
        HashMap map2 = new HashMap();
        for (Map.Entry entry : this.a.entrySet()) {
            yf5 yf5Var = (yf5) entry.getKey();
            if (yf5Var.e) {
                Cfor cfor = (Cfor) entry.getValue();
                for (ftr ftrVar : yf5Var.b) {
                    if (!map2.containsKey(ftrVar)) {
                        map2.put(ftrVar, new HashSet());
                    }
                    ((Set) map2.get(ftrVar)).add(cfor);
                }
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (map.containsKey(entry2.getKey())) {
                u1i u1iVar = (u1i) map.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new z21(u1iVar, (Cfor) it.next(), (byte) 4));
                }
            } else {
                ftr ftrVar2 = (ftr) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                u1i u1iVar2 = new u1i();
                u1iVar2.b = null;
                u1iVar2.a = Collections.newSetFromMap(new ConcurrentHashMap());
                u1iVar2.a.addAll(set);
                map.put(ftrVar2, u1iVar2);
            }
        }
        return arrayList;
    }
}
