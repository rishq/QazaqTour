package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dqw implements Set, pfh {
    public final sqw b;
    public final /* synthetic */ byte c;

    public dqw(sqw sqwVar, byte b) {
        this.c = b;
        this.b = sqwVar;
    }

    private final boolean d(Collection collection) {
        b3q b3qVar;
        int i;
        wpw wpwVarH;
        boolean zA;
        Set setQ0 = CollectionsKt.Q0(collection);
        sqw sqwVar = this.b;
        boolean z = false;
        do {
            synchronized (psg.i) {
                rqw rqwVar = (rqw) cqw.f(sqwVar.b);
                b3qVar = rqwVar.c;
                i = rqwVar.d;
                Unit unit = Unit.a;
            }
            b3qVar.getClass();
            t2q t2qVarBuilder = b3qVar.builder();
            Iterator it = sqwVar.c.iterator();
            while (((j6x) it).hasNext()) {
                Map.Entry entry = (Map.Entry) ((j6x) it).next();
                if (!setQ0.contains(entry.getKey())) {
                    t2qVarBuilder.remove(entry.getKey());
                    z = true;
                }
            }
            Unit unit2 = Unit.a;
            b3q b3qVarH = t2qVarBuilder.h();
            if (Intrinsics.f(b3qVarH, b3qVar)) {
                break;
            }
            rqw rqwVar2 = sqwVar.b;
            synchronized (cqw.c) {
                wpwVarH = cqw.h();
                zA = sqw.a((rqw) cqw.w(rqwVar2, sqwVar, wpwVarH), i, b3qVarH);
            }
            cqw.l(wpwVarH, sqwVar);
        } while (!zA);
        return z;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.c) {
            case 0:
                psg.e0();
                throw null;
            case 1:
                psg.e0();
                throw null;
            default:
                psg.e0();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.c) {
            case 0:
                psg.e0();
                throw null;
            case 1:
                psg.e0();
                throw null;
            default:
                psg.e0();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.b.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.c;
        sqw sqwVar = this.b;
        switch (b) {
            case 0:
                if (!(obj instanceof Map.Entry) || ((obj instanceof efh) && !(obj instanceof hfh))) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return Intrinsics.f(sqwVar.get(entry.getKey()), entry.getValue());
            case 1:
                return sqwVar.containsKey(obj);
            default:
                return sqwVar.containsValue(obj);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        byte b = this.c;
        sqw sqwVar = this.b;
        switch (b) {
            case 0:
                Collection collection2 = collection;
                if (!(collection2 instanceof Collection) || !collection2.isEmpty()) {
                    Iterator it = collection2.iterator();
                    while (it.hasNext()) {
                        if (!contains((Map.Entry) it.next())) {
                            return false;
                        }
                    }
                }
                return true;
            case 1:
                Collection collection3 = collection;
                if (!(collection3 instanceof Collection) || !collection3.isEmpty()) {
                    Iterator it2 = collection3.iterator();
                    while (it2.hasNext()) {
                        if (!sqwVar.containsKey(it2.next())) {
                            return false;
                        }
                    }
                }
                return true;
            default:
                Collection collection4 = collection;
                if (!(collection4 instanceof Collection) || !collection4.isEmpty()) {
                    Iterator it3 = collection4.iterator();
                    while (it3.hasNext()) {
                        if (!sqwVar.containsValue(it3.next())) {
                            return false;
                        }
                    }
                }
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.c;
        sqw sqwVar = this.b;
        switch (b) {
            case 0:
                return new j6x(sqwVar, ((dgg) sqwVar.b().c.entrySet()).iterator(), (byte) 0);
            case 1:
                return new j6x(sqwVar, ((dgg) sqwVar.b().c.entrySet()).iterator(), (byte) 1);
            default:
                return new j6x(sqwVar, ((dgg) sqwVar.b().c.entrySet()).iterator(), (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v8 java.lang.Object, still in use, count: 2, list:
          (r3v8 java.lang.Object) from 0x002e: PHI (r3 I:??) = (r3v3 java.lang.Object), (r3v8 java.lang.Object) binds: [B:10:0x002d, B:30:0x002e] A[DONT_GENERATE, DONT_INLINE]
          (r3v8 java.lang.Object) from 0x0020: CHECK_CAST (java.util.Map$Entry) (r3v8 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // java.util.Set, java.util.Collection
    public final boolean remove(java.lang.Object r6) {
        /*
            r5 = this;
            byte r0 = r5.c
            r1 = 0
            r2 = 1
            sqw r5 = r5.b
            switch(r0) {
                case 0: goto L43;
                case 1: goto L3b;
                default: goto L9;
            }
        L9:
            dqw r0 = r5.c
            java.util.Iterator r0 = r0.iterator()
        Lf:
            r3 = r0
            j6x r3 = (defpackage.j6x) r3
            boolean r3 = r3.hasNext()
            if (r3 == 0) goto L2d
            r3 = r0
            j6x r3 = (defpackage.j6x) r3
            java.lang.Object r3 = r3.next()
            r4 = r3
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r4 = r4.getValue()
            boolean r4 = kotlin.jvm.internal.Intrinsics.f(r4, r6)
            if (r4 == 0) goto Lf
            goto L2e
        L2d:
            r3 = 0
        L2e:
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            if (r3 == 0) goto L3a
            java.lang.Object r6 = r3.getKey()
            r5.remove(r6)
            r1 = r2
        L3a:
            return r1
        L3b:
            java.lang.Object r5 = r5.remove(r6)
            if (r5 == 0) goto L42
            r1 = r2
        L42:
            return r1
        L43:
            boolean r0 = r6 instanceof java.util.Map.Entry
            if (r0 == 0) goto L5c
            boolean r0 = r6 instanceof defpackage.efh
            if (r0 == 0) goto L4f
            boolean r0 = r6 instanceof defpackage.hfh
            if (r0 == 0) goto L5c
        L4f:
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r6 = r6.getKey()
            java.lang.Object r5 = r5.remove(r6)
            if (r5 == 0) goto L5c
            r1 = r2
        L5c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dqw.remove(java.lang.Object):boolean");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        b3q b3qVar;
        int i;
        wpw wpwVarH;
        boolean zA;
        boolean z = false;
        switch (this.c) {
            case 0:
                Iterator it = collection.iterator();
                while (true) {
                    boolean z2 = false;
                    while (it.hasNext()) {
                        if (this.b.remove(((Map.Entry) it.next()).getKey()) != null || z2) {
                            z2 = true;
                        }
                    }
                    return z2;
                }
            case 1:
                Iterator it2 = collection.iterator();
                while (true) {
                    boolean z3 = false;
                    while (it2.hasNext()) {
                        if (this.b.remove(it2.next()) != null || z3) {
                            z3 = true;
                        }
                    }
                    return z3;
                }
            default:
                Set setQ0 = CollectionsKt.Q0(collection);
                sqw sqwVar = this.b;
                do {
                    synchronized (psg.i) {
                        rqw rqwVar = (rqw) cqw.f(sqwVar.b);
                        b3qVar = rqwVar.c;
                        i = rqwVar.d;
                        Unit unit = Unit.a;
                    }
                    b3qVar.getClass();
                    t2q t2qVarBuilder = b3qVar.builder();
                    Iterator it3 = sqwVar.c.iterator();
                    while (((j6x) it3).hasNext()) {
                        Map.Entry entry = (Map.Entry) ((j6x) it3).next();
                        if (setQ0.contains(entry.getValue())) {
                            t2qVarBuilder.remove(entry.getKey());
                            z = true;
                        }
                    }
                    Unit unit2 = Unit.a;
                    b3q b3qVarH = t2qVarBuilder.h();
                    if (!Intrinsics.f(b3qVarH, b3qVar)) {
                        rqw rqwVar2 = sqwVar.b;
                        synchronized (cqw.c) {
                            wpwVarH = cqw.h();
                            zA = sqw.a((rqw) cqw.w(rqwVar2, sqwVar, wpwVarH), i, b3qVarH);
                        }
                        cqw.l(wpwVarH, sqwVar);
                    }
                    return z;
                } while (!zA);
                return z;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        b3q b3qVar;
        int i;
        wpw wpwVarH;
        boolean zA;
        b3q b3qVar2;
        int i2;
        wpw wpwVarH2;
        boolean zA2;
        boolean z = false;
        switch (this.c) {
            case 0:
                Collection<Map.Entry> collection2 = collection;
                int iA = rjk.a(jz4.q(10, collection2));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                for (Map.Entry entry : collection2) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
                sqw sqwVar = this.b;
                do {
                    synchronized (psg.i) {
                        rqw rqwVar = (rqw) cqw.f(sqwVar.b);
                        b3qVar = rqwVar.c;
                        i = rqwVar.d;
                        Unit unit = Unit.a;
                    }
                    b3qVar.getClass();
                    t2q t2qVarBuilder = b3qVar.builder();
                    Iterator it = sqwVar.c.iterator();
                    while (((j6x) it).hasNext()) {
                        Map.Entry entry2 = (Map.Entry) ((j6x) it).next();
                        if (!linkedHashMap.containsKey(entry2.getKey()) || !Intrinsics.f(linkedHashMap.get(entry2.getKey()), entry2.getValue())) {
                            t2qVarBuilder.remove(entry2.getKey());
                            z = true;
                        }
                    }
                    Unit unit2 = Unit.a;
                    b3q b3qVarH = t2qVarBuilder.h();
                    if (!Intrinsics.f(b3qVarH, b3qVar)) {
                        rqw rqwVar2 = sqwVar.b;
                        synchronized (cqw.c) {
                            wpwVarH = cqw.h();
                            zA = sqw.a((rqw) cqw.w(rqwVar2, sqwVar, wpwVarH), i, b3qVarH);
                        }
                        cqw.l(wpwVarH, sqwVar);
                    }
                    return z;
                } while (!zA);
                return z;
            case 1:
                return d(collection);
            default:
                Set setQ0 = CollectionsKt.Q0(collection);
                sqw sqwVar2 = this.b;
                do {
                    synchronized (psg.i) {
                        rqw rqwVar3 = (rqw) cqw.f(sqwVar2.b);
                        b3qVar2 = rqwVar3.c;
                        i2 = rqwVar3.d;
                        Unit unit3 = Unit.a;
                    }
                    b3qVar2.getClass();
                    t2q t2qVarBuilder2 = b3qVar2.builder();
                    Iterator it2 = sqwVar2.c.iterator();
                    while (((j6x) it2).hasNext()) {
                        Map.Entry entry3 = (Map.Entry) ((j6x) it2).next();
                        if (!setQ0.contains(entry3.getValue())) {
                            t2qVarBuilder2.remove(entry3.getKey());
                            z = true;
                        }
                    }
                    Unit unit4 = Unit.a;
                    b3q b3qVarH2 = t2qVarBuilder2.h();
                    if (!Intrinsics.f(b3qVarH2, b3qVar2)) {
                        rqw rqwVar4 = sqwVar2.b;
                        synchronized (cqw.c) {
                            wpwVarH2 = cqw.h();
                            zA2 = sqw.a((rqw) cqw.w(rqwVar4, sqwVar2, wpwVarH2), i2, b3qVarH2);
                        }
                        cqw.l(wpwVarH2, sqwVar2);
                    }
                    return z;
                } while (!zA2);
                return z;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.b.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return vbh.f0(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return vbh.g0(this, objArr);
    }
}
