package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import io.embrace.android.embracesdk.spans.ErrorCode;
import java.time.Clock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i7a implements ofy, oe20 {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final vfy f;

    public i7a(f8a f8aVar) {
        this.b = (byte) 0;
        Clock clockSystemUTC = Clock.systemUTC();
        clockSystemUTC.getClass();
        this.c = f8aVar;
        this.d = clockSystemUTC;
        this.e = new gw7((byte) 23);
        this.f = new z340(this, (byte) 21);
    }

    @Override // defpackage.oe20
    public void b(String str, long j, long j2, ErrorCode errorCode, v7a v7aVar, Map map, List list) {
        str.getClass();
        map.getClass();
        list.getClass();
        ((ne20) this.c).b(str, j, j2, errorCode, v7aVar, map, list);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0078  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v8 java.lang.Object, still in use, count: 2, list:
          (r1v8 java.lang.Object) from 0x0074: PHI (r1 I:??) = (r1v4 java.lang.Object), (r1v8 java.lang.Object) binds: [B:20:0x0073, B:28:0x0074] A[DONT_GENERATE, DONT_INLINE]
          (r1v8 java.lang.Object) from 0x0060: CHECK_CAST (r7a) (r1v8 java.lang.Object)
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
    @Override // defpackage.ofy
    public final void c(defpackage.eaz r8) {
        /*
            r7 = this;
            byte r0 = r7.b
            java.lang.Object r1 = r7.e
            r8.getClass()
            switch(r0) {
                case 0: goto L9f;
                case 1: goto L4e;
                default: goto La;
            }
        La:
            yup r0 = new yup
            java.lang.String r1 = r8.getId()
            java.lang.String r2 = r8.getId()
            int r3 = r8.getInstance()
            java.lang.String r4 = "-"
            java.lang.String r5 = "at:"
            if (r3 != 0) goto L23
            java.lang.String r2 = defpackage.rr4.l(r5, r2)
            goto L27
        L23:
            java.lang.String r2 = defpackage.coi.g(r5, r3, r4, r2)
        L27:
            r3 = 127(0x7f, float:1.78E-43)
            java.lang.String r2 = defpackage.sdx.K(r3, r2)
            r0.<init>(r8, r1, r2)
            java.lang.String r1 = r8.getId()
            int r2 = r8.getInstance()
            if (r2 != 0) goto L3f
            java.lang.String r1 = defpackage.rr4.l(r5, r1)
            goto L43
        L3f:
            java.lang.String r1 = defpackage.coi.g(r5, r2, r4, r1)
        L43:
            java.lang.String r1 = defpackage.sdx.K(r3, r1)
            r7.r(r0, r1)
            r7.q(r8)
            return
        L4e:
            java.util.concurrent.ConcurrentLinkedQueue r1 = (java.util.concurrent.ConcurrentLinkedQueue) r1
            java.util.Iterator r0 = r1.iterator()
        L54:
            boolean r1 = r0.hasNext()
            r2 = 0
            if (r1 == 0) goto L73
            java.lang.Object r1 = r0.next()
            r3 = r1
            r7a r3 = (defpackage.r7a) r3
            eaz r3 = r3.a
            java.lang.String r3 = r3.getId()
            java.lang.String r4 = r8.getId()
            boolean r3 = kotlin.jvm.internal.Intrinsics.f(r3, r4)
            if (r3 == 0) goto L54
            goto L74
        L73:
            r1 = r2
        L74:
            r7a r1 = (defpackage.r7a) r1
            if (r1 == 0) goto L9e
            p7a r0 = new p7a
            nh60 r3 = r1.b
            long r3 = r3.o()
            long r5 = java.lang.System.currentTimeMillis()
            r0.<init>(r3, r5)
            r1.b = r0
            java.lang.Object r7 = r7.d
            z r7 = (defpackage.z) r7
            java.lang.String r8 = r8.getId()
            java.lang.String r0 = "Ending trace "
            java.lang.String r8 = defpackage.rr4.l(r0, r8)
            r0 = 12
            java.lang.String r1 = "EmbraceQueuedPerformanceLogger"
            defpackage.tfj.b(r7, r1, r8, r2, r0)
        L9e:
            return
        L9f:
            gw7 r1 = (defpackage.gw7) r1
            b6a r0 = new b6a
            r2 = 1
            r0.<init>(r8, r7, r2)
            r1.A(r0)
            java.lang.Object r7 = r7.c
            f8a r7 = (defpackage.f8a) r7
            r7.c(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i7a.c(eaz):void");
    }

    @Override // defpackage.ofy
    public final void d(lfy lfyVar) {
        Object obj;
        z zVar;
        i7a i7aVar = this;
        switch (i7aVar.b) {
            case 1:
                z zVar2 = (z) i7aVar.d;
                if (lfyVar instanceof m7a) {
                    ConcurrentLinkedQueue<r7a> concurrentLinkedQueue = (ConcurrentLinkedQueue) i7aVar.e;
                    tfj.b(zVar2, "EmbraceQueuedPerformanceLogger", d6e.h(concurrentLinkedQueue.size(), "Flushing ", " traces to Embrace"), null, 12);
                    for (r7a r7aVar : concurrentLinkedQueue) {
                        nh60 nh60Var = r7aVar.b;
                        eaz eazVar = r7aVar.a;
                        if (nh60Var instanceof p7a) {
                            List list = r7aVar.d;
                            ArrayList arrayList = new ArrayList();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                Pair pair = ((n7a) it.next()).a;
                                String str = (String) pair.b;
                                long jLongValue = ((Number) pair.c).longValue();
                                str.getClass();
                                long nanos = TimeUnit.MILLISECONDS.toNanos(jLongValue);
                                aaa aaaVar = aaa.b;
                                aaaVar.getClass();
                                arrayList.add(new w7a(str, aaaVar, nanos));
                            }
                            p7a p7aVar = (p7a) nh60Var;
                            oe20.g(i7aVar, eazVar.getId(), p7aVar.g, p7aVar.h, null, r7aVar.c, arrayList, null, 72);
                            obj = null;
                            tfj.b(zVar2, "EmbraceQueuedPerformanceLogger", d6e.B("Embrace trace ", eazVar.getId(), " ended"), null, 12);
                        } else {
                            if (!(nh60Var instanceof o7a)) {
                                obj = null;
                                if (!(nh60Var instanceof q7a)) {
                                    k530.a();
                                } else {
                                    zVar = zVar2;
                                    tfj.h(zVar, "EmbraceQueuedPerformanceLogger", d6e.B("Embrace trace ", eazVar.getId(), " was started but has not yet ended"), null, null, null, 28);
                                }
                            } else {
                                o7a o7aVar = (o7a) nh60Var;
                                oe20.g(this, eazVar.getId(), o7aVar.g, o7aVar.h, null, null, null, ErrorCode.UNKNOWN, 56);
                                obj = null;
                                tfj.b(zVar2, "EmbraceQueuedPerformanceLogger", d6e.B("Embrace trace ", eazVar.getId(), " cancelled"), null, 12);
                            }
                            i7aVar = this;
                            zVar2 = zVar;
                        }
                        zVar = zVar2;
                        i7aVar = this;
                        zVar2 = zVar;
                        break;
                    }
                    concurrentLinkedQueue.removeIf(new qe(new b7a((byte) 2), (byte) 1));
                }
                break;
        }
    }

    @Override // defpackage.ofy
    public final laz f(eaz eazVar) {
        byte b = this.b;
        Object obj = this.e;
        eazVar.getClass();
        switch (b) {
            case 0:
                ((gw7) obj).A(new ql5(eazVar, (byte) 2));
                ((f8a) this.c).f(eazVar);
                break;
            case 1:
                ((ConcurrentLinkedQueue) obj).add(new r7a(eazVar, new q7a(System.currentTimeMillis())));
                break;
            default:
                String id = eazVar.getId();
                String id2 = eazVar.getId();
                int eazVar2 = eazVar.getInstance();
                yup yupVar = new yup(eazVar, id, sdx.K(ModuleDescriptor.MODULE_VERSION, eazVar2 == 0 ? rr4.l("at:", id2) : coi.g("at:", eazVar2, "-", id2)));
                String id3 = eazVar.getId();
                int eazVar3 = eazVar.getInstance();
                p(yupVar, sdx.K(ModuleDescriptor.MODULE_VERSION, eazVar3 == 0 ? rr4.l("at:", id3) : coi.g("at:", eazVar3, "-", id3)));
                break;
        }
        return new laz(this, eazVar);
    }

    @Override // defpackage.ofy
    public final nfy h() {
        switch (this.b) {
            case 0:
                return ss4.x;
            case 1:
                return egc.y;
            default:
                return e0t.v;
        }
    }

    @Override // defpackage.ofy
    public final void i(eaz eazVar) {
        byte b = this.b;
        eazVar.getClass();
        switch (b) {
            case 0:
                ((f8a) this.c).i(eazVar);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a5  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v9 java.lang.Object, still in use, count: 2, list:
          (r1v9 java.lang.Object) from 0x00a1: PHI (r1 I:??) = (r1v4 java.lang.Object), (r1v9 java.lang.Object) binds: [B:28:0x00a0, B:36:0x00a1] A[DONT_GENERATE, DONT_INLINE]
          (r1v9 java.lang.Object) from 0x008d: CHECK_CAST (r7a) (r1v9 java.lang.Object)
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
    @Override // defpackage.ofy
    public final void j(defpackage.eaz r8) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i7a.j(eaz):void");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v5 java.lang.Object, still in use, count: 2, list:
          (r0v5 java.lang.Object) from 0x0062: PHI (r0 I:??) = (r0v2 java.lang.Object), (r0v5 java.lang.Object) binds: [B:19:0x0061, B:26:0x0062] A[DONT_GENERATE, DONT_INLINE]
          (r0v5 java.lang.Object) from 0x0056: CHECK_CAST (r7a) (r0v5 java.lang.Object)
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
    @Override // defpackage.ofy
    public final void m(defpackage.dvp r4, defpackage.eaz r5) {
        /*
            r3 = this;
            byte r0 = r3.b
            java.lang.Object r1 = r3.c
            r4.getClass()
            r5.getClass()
            switch(r0) {
                case 0: goto L77;
                case 1: goto L43;
                default: goto Ld;
            }
        Ld:
            java.lang.String r3 = r5.getId()
            int r5 = r5.getInstance()
            java.lang.String r0 = "at:"
            if (r5 != 0) goto L1e
            java.lang.String r3 = defpackage.rr4.l(r0, r3)
            goto L24
        L1e:
            java.lang.String r2 = "-"
            java.lang.String r3 = defpackage.coi.g(r0, r5, r2, r3)
        L24:
            r5 = 127(0x7f, float:1.78E-43)
            java.lang.String r3 = defpackage.sdx.K(r5, r3)
            java.lang.String r4 = r4.a
            java.lang.String r5 = "#attr("
            java.lang.String r0 = ")"
            java.lang.String r3 = defpackage.u.j(r3, r5, r4, r0)
            d92 r1 = (defpackage.d92) r1
            s21 r1 = (defpackage.s21) r1
            boolean r4 = r1.d()
            if (r4 != 0) goto L3f
            goto L42
        L3f:
            r1.c(r3)
        L42:
            return
        L43:
            java.lang.Object r3 = r3.e
            java.util.concurrent.ConcurrentLinkedQueue r3 = (java.util.concurrent.ConcurrentLinkedQueue) r3
            java.util.Iterator r3 = r3.iterator()
        L4b:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L61
            java.lang.Object r0 = r3.next()
            r1 = r0
            r7a r1 = (defpackage.r7a) r1
            eaz r1 = r1.a
            boolean r1 = kotlin.jvm.internal.Intrinsics.f(r1, r5)
            if (r1 == 0) goto L4b
            goto L62
        L61:
            r0 = 0
        L62:
            r7a r0 = (defpackage.r7a) r0
            if (r0 == 0) goto L76
            java.util.Map r3 = r0.c
            java.lang.String r5 = r4.a
            java.lang.Object r4 = r4.b
            java.lang.String r4 = r4.toString()
            java.lang.Object r3 = r3.put(r5, r4)
            java.lang.String r3 = (java.lang.String) r3
        L76:
            return
        L77:
            f8a r1 = (defpackage.f8a) r1
            r1.m(r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i7a.m(dvp, eaz):void");
    }

    @Override // defpackage.ofy
    public final vfy o() {
        byte b = this.b;
        vfy vfyVar = this.f;
        switch (b) {
            case 0:
                return (z340) vfyVar;
            case 1:
                return (kx50) vfyVar;
            default:
                return (kvf) vfyVar;
        }
    }

    public void p(yup yupVar, String str) {
        s21 s21Var = (s21) ((d92) this.c);
        if (s21Var.d()) {
            int iIncrementAndGet = ((AtomicInteger) this.e).incrementAndGet();
            if (((ConcurrentHashMap) this.d).putIfAbsent(yupVar, Integer.valueOf(iIncrementAndGet)) == null) {
                s21Var.a(iIncrementAndGet, str);
            }
        }
    }

    public void q(eaz eazVar) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.d;
        Set setKeySet = concurrentHashMap.keySet();
        setKeySet.getClass();
        ArrayList<yup> arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (Intrinsics.f(((yup) obj).a, eazVar)) {
                arrayList.add(obj);
            }
        }
        for (yup yupVar : arrayList) {
            Integer num = (Integer) concurrentHashMap.remove(yupVar);
            if (num != null) {
                int iIntValue = num.intValue();
                ((s21) ((d92) this.c)).b(iIntValue, yupVar.c);
            }
        }
    }

    public void r(yup yupVar, String str) {
        Integer num = (Integer) ((ConcurrentHashMap) this.d).remove(yupVar);
        if (num != null) {
            ((s21) ((d92) this.c)).b(num.intValue(), str);
        }
    }

    public void s(h7a h7aVar, g7a g7aVar, boolean z) {
        f8a f8aVar = (f8a) this.c;
        String id = g7aVar.a.getId();
        id.getClass();
        v7a v7aVarM = ((ne20) f8aVar.f).m(id);
        LinkedHashMap linkedHashMap = h7aVar.b;
        Object obj = linkedHashMap.get(g7aVar);
        if (v7aVarM == null || obj == null) {
            return;
        }
        f7a f7aVar = (f7a) obj;
        long jMillis = ((Clock) this.d).millis();
        long j = f7aVar.c;
        if (j != -1) {
            f7aVar.a = (jMillis - j) + f7aVar.a;
            f7aVar.c = -1L;
            int i = f7aVar.b + 1;
            f7aVar.b = i;
            Integer num = (Integer) h7aVar.a.get(g7aVar);
            if (i >= (num != null ? num.intValue() : 25) || z) {
                long j2 = (f7aVar.d + jMillis) / 2;
                long j3 = (f7aVar.a / ((long) f7aVar.b)) / 2;
                oe20.g(f8aVar, fbu.j(g7aVar.a.getId(), "_", g7aVar.b, "_aggregate"), j2 - j3, j3 + j2, v7aVarM, null, null, null, SyslogConstants.LOG_ALERT);
                f7a f7aVar2 = (f7a) linkedHashMap.get(g7aVar);
                if (f7aVar2 != null) {
                    f7aVar2.a = 0L;
                    f7aVar2.b = 0;
                    f7aVar2.c = -1L;
                    f7aVar2.d = -1L;
                }
            }
        }
    }

    private final void t(lfy lfyVar) {
    }

    private final void u(lfy lfyVar) {
    }

    public i7a(z zVar, fvw fvwVar) {
        this.b = (byte) 1;
        this.c = new ne20(fvwVar);
        this.d = zVar;
        this.e = new ConcurrentLinkedQueue();
        this.f = new kx50(this, (byte) 18);
    }

    public i7a() {
        this.b = (byte) 2;
        this.c = new s21();
        this.d = new ConcurrentHashMap();
        this.e = new AtomicInteger(0);
        this.f = new kvf(this);
    }
}
