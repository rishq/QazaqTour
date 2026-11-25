package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sqw implements k6x, Map, ifh {
    public rqw b;
    public final dqw c;
    public final dqw d;
    public final dqw e;

    public sqw() {
        r2q r2qVar = r2q.g;
        wpw wpwVarH = cqw.h();
        rqw rqwVar = new rqw(wpwVarH.g(), r2qVar);
        if (!(wpwVarH instanceof a1f)) {
            rqwVar.b = new rqw(1L, r2qVar);
        }
        this.b = rqwVar;
        this.c = new dqw(this, (byte) 0);
        this.d = new dqw(this, (byte) 1);
        this.e = new dqw(this, (byte) 2);
    }

    public static boolean a(rqw rqwVar, int i, b3q b3qVar) {
        boolean z;
        synchronized (psg.i) {
            int i2 = rqwVar.d;
            if (i2 == i) {
                rqwVar.c = b3qVar;
                z = true;
                rqwVar.d = i2 + 1;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final rqw b() {
        return (rqw) cqw.s(this.b, this);
    }

    @Override // java.util.Map
    public final void clear() {
        wpw wpwVarH;
        b3q b3qVar = ((rqw) cqw.f(this.b)).c;
        r2q r2qVar = r2q.g;
        if (r2qVar != b3qVar) {
            rqw rqwVar = this.b;
            synchronized (cqw.c) {
                wpwVarH = cqw.h();
                rqw rqwVar2 = (rqw) cqw.w(rqwVar, this, wpwVarH);
                synchronized (psg.i) {
                    rqwVar2.c = r2qVar;
                    rqwVar2.d++;
                }
            }
            cqw.l(wpwVarH, this);
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return b().c.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return b().c.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.c;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return b().c.get(obj);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return b().c.isEmpty();
    }

    @Override // defpackage.k6x
    public final void k(n6x n6xVar) {
        this.b = (rqw) n6xVar;
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.d;
    }

    @Override // defpackage.k6x
    public final n6x l() {
        return this.b;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        b3q b3qVar;
        int i;
        Object objPut;
        wpw wpwVarH;
        boolean zA;
        do {
            synchronized (psg.i) {
                rqw rqwVar = (rqw) cqw.f(this.b);
                b3qVar = rqwVar.c;
                i = rqwVar.d;
                Unit unit = Unit.a;
            }
            b3qVar.getClass();
            t2q t2qVarBuilder = b3qVar.builder();
            objPut = t2qVarBuilder.put(obj, obj2);
            b3q b3qVarH = t2qVarBuilder.h();
            if (Intrinsics.f(b3qVarH, b3qVar)) {
                break;
            }
            rqw rqwVar2 = this.b;
            synchronized (cqw.c) {
                wpwVarH = cqw.h();
                zA = a((rqw) cqw.w(rqwVar2, this, wpwVarH), i, b3qVarH);
            }
            cqw.l(wpwVarH, this);
        } while (!zA);
        return objPut;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        b3q b3qVar;
        int i;
        wpw wpwVarH;
        boolean zA;
        do {
            synchronized (psg.i) {
                rqw rqwVar = (rqw) cqw.f(this.b);
                b3qVar = rqwVar.c;
                i = rqwVar.d;
                Unit unit = Unit.a;
            }
            b3qVar.getClass();
            t2q t2qVarBuilder = b3qVar.builder();
            t2qVarBuilder.putAll(map);
            b3q b3qVarH = t2qVarBuilder.h();
            if (Intrinsics.f(b3qVarH, b3qVar)) {
                return;
            }
            rqw rqwVar2 = this.b;
            synchronized (cqw.c) {
                wpwVarH = cqw.h();
                zA = a((rqw) cqw.w(rqwVar2, this, wpwVarH), i, b3qVarH);
            }
            cqw.l(wpwVarH, this);
        } while (!zA);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        b3q b3qVar;
        int i;
        V vRemove;
        wpw wpwVarH;
        boolean zA;
        do {
            synchronized (psg.i) {
                rqw rqwVar = (rqw) cqw.f(this.b);
                b3qVar = rqwVar.c;
                i = rqwVar.d;
                Unit unit = Unit.a;
            }
            b3qVar.getClass();
            t2q t2qVarBuilder = b3qVar.builder();
            vRemove = t2qVarBuilder.remove(obj);
            b3q b3qVarH = t2qVarBuilder.h();
            if (Intrinsics.f(b3qVarH, b3qVar)) {
                break;
            }
            rqw rqwVar2 = this.b;
            synchronized (cqw.c) {
                wpwVarH = cqw.h();
                zA = a((rqw) cqw.w(rqwVar2, this, wpwVarH), i, b3qVarH);
            }
            cqw.l(wpwVarH, this);
        } while (!zA);
        return vRemove;
    }

    @Override // java.util.Map
    public final int size() {
        return b().c.size();
    }

    public final String toString() {
        return "SnapshotStateMap(value=" + ((rqw) cqw.f(this.b)).c + ")@" + hashCode();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.e;
    }
}
