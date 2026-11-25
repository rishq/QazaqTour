package defpackage;

import com.mapbox.geojson.Point;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class z9m implements bam {
    public final io6 b;
    public final x7s c;
    public final pcz d;
    public final j3h e;
    public final e6x f;
    public final g1s g;
    public final e6x h;
    public final e6x i;
    public final e6x j;
    public final e6x k;
    public final e6x l;

    public z9m(io6 io6Var, x7s x7sVar, pcz pczVar, j3h j3hVar) {
        io6Var.getClass();
        x7sVar.getClass();
        this.b = io6Var;
        this.c = x7sVar;
        this.d = pczVar;
        this.e = j3hVar;
        e6x e6xVarO = al6.O(new iam(isg.H(new dam[0]), null, isg.H(new Point[0]), null));
        this.f = e6xVarO;
        this.g = oo3.s(e6xVarO);
        this.h = al6.O(y9a.b);
        this.i = al6.O(null);
        this.j = al6.O(eez.OFF);
        this.k = al6.O(mx10.Forward);
        this.l = al6.O(null);
    }

    public static ycd a(ycd ycdVar, Function0 function0, Function0 function1) {
        return j740.v(ued.c(ycdVar, new jz(null, function0, function1, (byte) 10)));
    }

    @Override // defpackage.cam
    public final c6x J0() {
        return this.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7, types: [y9a] */
    @Override // defpackage.hhm
    public final void R(fhm fhmVar) {
        e6x e6xVar;
        Object value;
        ?? arrayList;
        Object value2;
        Object value3;
        fhmVar.getClass();
        if (fhmVar instanceof d9m) {
            d9m d9mVar = (d9m) fhmVar;
            boolean z = d9mVar instanceof c68;
            e6x e6xVar2 = this.i;
            if (z) {
                do {
                    value3 = e6xVar2.getValue();
                } while (!e6xVar2.k(value3, null));
                return;
            }
            if (d9mVar instanceof d68) {
                p0u p0uVar = ((d68) fhmVar).b;
                do {
                    value2 = e6xVar2.getValue();
                } while (!e6xVar2.k(value2, p0uVar.a));
                return;
            }
            if (!(d9mVar instanceof e68)) {
                k530.a();
                return;
            }
            b40 b40Var = ((e68) fhmVar).b;
            Double dValueOf = Double.valueOf(100000.0d);
            int iA = f6j.M().a(fg9.LATITUDE);
            int iA2 = f6j.M().a(fg9.LONGITUDE);
            int iA3 = f6j.L().a(fg9.ELEVATION);
            List<xwt> routes = b40Var.getRoutes();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = routes.iterator();
            while (it.hasNext()) {
                List<bci> lineSegments = ((xwt) it.next()).getLineSegments();
                lineSegments.getClass();
                ArrayList arrayList3 = new ArrayList();
                for (bci bciVar : lineSegments) {
                    vtq polyline = bciVar.getPolyline();
                    String pointsData = polyline != null ? polyline.getPointsData() : null;
                    vtq polyline2 = bciVar.getPolyline();
                    String indexedElevationData = polyline2 != null ? polyline2.getIndexedElevationData() : null;
                    if (pointsData == null || indexedElevationData == null) {
                        arrayList = 0;
                    } else {
                        ArrayList<Pair> arrayListE0 = w52.e0(l3j.D(pointsData, new guq(iz4.j(fg9.LATITUDE, fg9.LONGITUDE), iz4.j(dValueOf, dValueOf))).a, l3j.D(indexedElevationData, new guq(iz4.j(fg9.REFERENCE_INDEX, fg9.ELEVATION), iz4.j(dValueOf, dValueOf))).a);
                        arrayList = new ArrayList(jz4.q(10, arrayListE0));
                        for (Pair pair : arrayListE0) {
                            double[] dArr = (double[]) pair.b;
                            arrayList.add(new vie(dArr[iA], dArr[iA2], Double.valueOf(((double[]) pair.c)[iA3])));
                        }
                    }
                    if (arrayList == 0) {
                        arrayList = y9a.b;
                    }
                    oz4.w(arrayList3, (Iterable) arrayList);
                }
                oz4.w(arrayList2, arrayList3);
            }
            do {
                e6xVar = this.h;
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, arrayList2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0081, code lost:
    
        if (defpackage.uq50.r((defpackage.ycd) r9, r2, r0) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.yk6 r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.m9m
            if (r0 == 0) goto L13
            r0 = r9
            m9m r0 = (defpackage.m9m) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            m9m r0 = new m9m
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L35
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            defpackage.hzg.W(r9)
            goto L84
        L2b:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r3
        L31:
            defpackage.hzg.W(r9)
            goto L73
        L35:
            defpackage.hzg.W(r9)
            mn3 r9 = defpackage.nn3.Companion
            r9.getClass()
            nn3 r9 = defpackage.mn3.a()
            nn3 r2 = defpackage.nn3.Prod
            if (r9 != r2) goto L4d
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            gv6 r2 = new gv6
            r2.<init>(r9, r4)
            goto L5b
        L4d:
            j3h r9 = r8.e
            java.lang.Object r9 = r9.c
            ozq r9 = (defpackage.ozq) r9
            gqm r2 = defpackage.gqm.CurrentSegmentHighlightEnabled
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            ycd r2 = r9.b(r2, r6)
        L5b:
            ycd r9 = defpackage.j740.v(r2)
            e9m r2 = new e9m
            r2.<init>(r8, r5)
            m4m r6 = new m4m
            r7 = 6
            r6.<init>(r7)
            r0.j = r5
            ycd r9 = a(r9, r2, r6)
            if (r9 != r1) goto L73
            goto L83
        L73:
            ycd r9 = (defpackage.ycd) r9
            o9m r2 = new o9m
            r5 = 0
            r2.<init>(r8, r3, r5)
            r0.j = r4
            java.lang.Object r8 = defpackage.uq50.r(r9, r2, r0)
            if (r8 != r1) goto L84
        L83:
            return r1
        L84:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z9m.b(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0081, code lost:
    
        if (defpackage.uq50.r((defpackage.ycd) r9, r2, r0) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.yk6 r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.p9m
            if (r0 == 0) goto L13
            r0 = r9
            p9m r0 = (defpackage.p9m) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            p9m r0 = new p9m
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L35
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            defpackage.hzg.W(r9)
            goto L84
        L2b:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r3
        L31:
            defpackage.hzg.W(r9)
            goto L74
        L35:
            defpackage.hzg.W(r9)
            mn3 r9 = defpackage.nn3.Companion
            r9.getClass()
            nn3 r9 = defpackage.mn3.a()
            nn3 r2 = defpackage.nn3.Prod
            if (r9 != r2) goto L4d
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            gv6 r2 = new gv6
            r2.<init>(r9, r4)
            goto L5b
        L4d:
            j3h r9 = r8.e
            java.lang.Object r9 = r9.c
            ozq r9 = (defpackage.ozq) r9
            gqm r2 = defpackage.gqm.CueMarkersEnabled
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            ycd r2 = r9.b(r2, r6)
        L5b:
            ycd r9 = defpackage.j740.v(r2)
            e9m r2 = new e9m
            r6 = 0
            r2.<init>(r8, r6)
            m4m r6 = new m4m
            r7 = 5
            r6.<init>(r7)
            r0.j = r5
            ycd r9 = a(r9, r2, r6)
            if (r9 != r1) goto L74
            goto L83
        L74:
            ycd r9 = (defpackage.ycd) r9
            o9m r2 = new o9m
            r2.<init>(r8, r3, r5)
            r0.j = r4
            java.lang.Object r8 = defpackage.uq50.r(r9, r2, r0)
            if (r8 != r1) goto L84
        L83:
            return r1
        L84:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z9m.c(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0082, code lost:
    
        if (((defpackage.ycd) r8).collect(r2, r0) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.yk6 r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof defpackage.r9m
            if (r0 == 0) goto L13
            r0 = r8
            r9m r0 = (defpackage.r9m) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            r9m r0 = new r9m
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2a
            defpackage.hzg.W(r8)
            goto L85
        L2a:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            r7 = 0
            return r7
        L31:
            defpackage.hzg.W(r8)
            goto L75
        L35:
            defpackage.hzg.W(r8)
            tck r8 = new tck
            r2 = 11
            j3h r5 = r7.e
            r8.<init>(r5, r2)
            mn3 r2 = defpackage.nn3.Companion
            r2.getClass()
            nn3 r2 = defpackage.mn3.a()
            nn3 r5 = defpackage.nn3.Prod
            if (r2 != r5) goto L56
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            gv6 r2 = new gv6
            r2.<init>(r8, r3)
            goto L5d
        L56:
            java.lang.Object r8 = r8.invoke()
            r2 = r8
            ycd r2 = (defpackage.ycd) r2
        L5d:
            ycd r8 = defpackage.j740.v(r2)
            e9m r2 = new e9m
            r2.<init>(r7, r3)
            m4m r5 = new m4m
            r6 = 7
            r5.<init>(r6)
            r0.j = r4
            ycd r8 = a(r8, r2, r5)
            if (r8 != r1) goto L75
            goto L84
        L75:
            ycd r8 = (defpackage.ycd) r8
            j9m r2 = new j9m
            r2.<init>(r7, r3)
            r0.j = r3
            java.lang.Object r7 = r8.collect(r2, r0)
            if (r7 != r1) goto L85
        L84:
            return r1
        L85:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z9m.d(yk6):java.lang.Object");
    }

    @Override // defpackage.uo6
    public final void d4(mr4 mr4Var) {
        Continuation continuation = null;
        g9m g9mVar = new g9m(this, continuation, (byte) 0);
        io6 io6Var = this.b;
        ln1.f0(mr4Var, io6Var, null, g9mVar, 2);
        ln1.f0(mr4Var, io6Var, null, new g9m(this, continuation, (byte) 1), 2);
        ln1.f0(mr4Var, io6Var, null, new g9m(this, continuation, (byte) 2), 2);
        ln1.f0(mr4Var, io6Var, null, new g9m(this, continuation, (byte) 3), 2);
        ln1.f0(mr4Var, io6Var, null, new g9m(this, continuation, (byte) 4), 2);
        ln1.f0(mr4Var, io6Var, null, new g9m(this, continuation, (byte) 5), 2);
        ln1.f0(mr4Var, io6Var, null, new g9m(this, continuation, (byte) 6), 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0082, code lost:
    
        if (defpackage.uq50.r((defpackage.ycd) r9, r2, r0) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.yk6 r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.u9m
            if (r0 == 0) goto L13
            r0 = r9
            u9m r0 = (defpackage.u9m) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            u9m r0 = new u9m
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L35
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            defpackage.hzg.W(r9)
            goto L85
        L2b:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r3
        L31:
            defpackage.hzg.W(r9)
            goto L75
        L35:
            defpackage.hzg.W(r9)
            mn3 r9 = defpackage.nn3.Companion
            r9.getClass()
            nn3 r9 = defpackage.mn3.a()
            nn3 r2 = defpackage.nn3.Prod
            if (r9 != r2) goto L4d
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            gv6 r2 = new gv6
            r2.<init>(r9, r4)
            goto L5b
        L4d:
            j3h r9 = r8.e
            java.lang.Object r9 = r9.c
            ozq r9 = (defpackage.ozq) r9
            gqm r2 = defpackage.gqm.TrailSessionOverlayVisible
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            ycd r2 = r9.b(r2, r6)
        L5b:
            ycd r9 = defpackage.j740.v(r2)
            e9m r2 = new e9m
            r6 = 3
            r2.<init>(r8, r6)
            m4m r6 = new m4m
            r7 = 8
            r6.<init>(r7)
            r0.j = r5
            ycd r9 = a(r9, r2, r6)
            if (r9 != r1) goto L75
            goto L84
        L75:
            ycd r9 = (defpackage.ycd) r9
            o9m r2 = new o9m
            r2.<init>(r8, r3, r4)
            r0.j = r4
            java.lang.Object r8 = defpackage.uq50.r(r9, r2, r0)
            if (r8 != r1) goto L85
        L84:
            return r1
        L85:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z9m.e(yk6):java.lang.Object");
    }
}
