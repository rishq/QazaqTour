package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.apiclient.IAllTrailsMapCreationService;
import com.alltrails.invalid.localmunity.service.privacy.a;
import com.alltrails.model.rpc.response.WaypointCollectionResponse;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xu6 {
    public final IAllTrailsMapCreationService a;
    public final s9 b;
    public final su6 c;
    public final sfk d;
    public final tfj e;

    public xu6(IAllTrailsMapCreationService iAllTrailsMapCreationService, s9 s9Var, su6 su6Var, sfk sfkVar, tfj tfjVar) {
        iAllTrailsMapCreationService.getClass();
        s9Var.getClass();
        su6Var.getClass();
        sfkVar.getClass();
        tfjVar.getClass();
        this.a = iAllTrailsMapCreationService;
        this.b = s9Var;
        this.c = su6Var;
        this.d = sfkVar;
        this.e = tfjVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, h50 h50Var, yk6 yk6Var) {
        tu6 tu6Var;
        u7r level;
        zq20 zq20Var;
        if (yk6Var instanceof tu6) {
            tu6Var = (tu6) yk6Var;
            int i = tu6Var.j;
            if ((i & Level.ALL_INT) != 0) {
                tu6Var.j = i - Level.ALL_INT;
            } else {
                tu6Var = new tu6(this, yk6Var);
            }
        } else {
            tu6Var = new tu6(this, yk6Var);
        }
        Object objO = tu6Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = tu6Var.j;
        if (i2 == 0) {
            hzg.W(objO);
            IAllTrailsMapCreationService.WaypointCreationRequestApi waypointCreationRequestApi = new IAllTrailsMapCreationService.WaypointCreationRequestApi();
            waypointCreationRequestApi.name = h50Var.d;
            String str = h50Var.g;
            if (str == null) {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            waypointCreationRequestApi.description = str;
            vie vieVar = h50Var.k.b;
            waypointCreationRequestApi.latitude = vieVar.b;
            waypointCreationRequestApi.longitude = vieVar.c;
            g50 g50Var = h50Var.l;
            waypointCreationRequestApi.waypointCategoryId = g50Var != null ? Long.valueOf(g50Var.m423getCanonicalId8pZCcOg()) : null;
            a aVar = h50Var.m;
            a.c cVar = aVar instanceof a.c ? (a.c) aVar : null;
            waypointCreationRequestApi.contentPrivacy = (cVar == null || (level = cVar.getLevel()) == null) ? null : level.getApiValue();
            waypointCreationRequestApi.isGlobal = h50Var.n;
            qgn<WaypointCollectionResponse> qgnVarCreateWaypoint = this.a.createWaypoint(j, waypointCreationRequestApi);
            qgnVarCreateWaypoint.getClass();
            tu6Var.j = 1;
            objO = p45.o(qgnVarCreateWaypoint, k6l.FIRST_OR_DEFAULT, tu6Var);
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objO);
        }
        WaypointCollectionResponse waypointCollectionResponse = (WaypointCollectionResponse) objO;
        if (waypointCollectionResponse != null) {
            List<zq20> waypoints = waypointCollectionResponse.getWaypoints();
            h50 h50VarB = (waypoints == null || (zq20Var = (zq20) CollectionsKt.firstOrNull(waypoints)) == null) ? null : a5i.b(zq20Var, zq20Var.getOrder());
            if (h50VarB != null) {
                return new d50(h50VarB.b);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006a, code lost:
    
        if (r2 == r4) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.b40 r17, defpackage.h50 r18, defpackage.yk6 r19) {
        /*
            r16 = this;
            r1 = r16
            r0 = r18
            r2 = r19
            boolean r3 = r2 instanceof defpackage.uu6
            if (r3 == 0) goto L19
            r3 = r2
            uu6 r3 = (defpackage.uu6) r3
            int r4 = r3.j
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.j = r4
            goto L1e
        L19:
            uu6 r3 = new uu6
            r3.<init>(r1, r2)
        L1e:
            java.lang.Object r2 = r3.h
            vo6 r4 = defpackage.vo6.COROUTINE_SUSPENDED
            int r5 = r3.j
            r6 = 2
            r7 = 1
            r8 = 0
            if (r5 == 0) goto L3d
            if (r5 == r7) goto L39
            if (r5 != r6) goto L33
            defpackage.hzg.W(r2)     // Catch: java.lang.Throwable -> L31
            goto L6d
        L31:
            r0 = move-exception
            goto L74
        L33:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            return r8
        L39:
            defpackage.hzg.W(r2)     // Catch: java.lang.Throwable -> L31
            goto L5d
        L3d:
            defpackage.hzg.W(r2)
            ect r2 = defpackage.gct.c     // Catch: java.lang.Throwable -> L31
            long r9 = r17.getRemoteId()     // Catch: java.lang.Throwable -> L31
            r11 = 0
            int r2 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r2 <= 0) goto L70
            boolean r2 = r0.s     // Catch: java.lang.Throwable -> L31
            if (r2 == 0) goto L60
            long r5 = r17.getRemoteId()     // Catch: java.lang.Throwable -> L31
            r3.j = r7     // Catch: java.lang.Throwable -> L31
            java.lang.Object r2 = r1.d(r5, r0, r3)     // Catch: java.lang.Throwable -> L31
            if (r2 != r4) goto L5d
            goto L6c
        L5d:
            d50 r2 = (defpackage.d50) r2     // Catch: java.lang.Throwable -> L31
            goto L71
        L60:
            long r9 = r17.getRemoteId()     // Catch: java.lang.Throwable -> L31
            r3.j = r6     // Catch: java.lang.Throwable -> L31
            java.lang.Object r2 = r1.a(r9, r0, r3)     // Catch: java.lang.Throwable -> L31
            if (r2 != r4) goto L6d
        L6c:
            return r4
        L6d:
            d50 r2 = (defpackage.d50) r2     // Catch: java.lang.Throwable -> L31
            goto L71
        L70:
            r2 = r8
        L71:
            ect r0 = defpackage.gct.c     // Catch: java.lang.Throwable -> L31
            goto L7b
        L74:
            ect r2 = defpackage.gct.c
            fct r2 = new fct
            r2.<init>(r0)
        L7b:
            java.lang.Throwable r12 = defpackage.gct.b(r2)
            if (r12 != 0) goto L85
            r8 = r2
            d50 r8 = (defpackage.d50) r8
            goto L92
        L85:
            r14 = 0
            r15 = 24
            tfj r9 = r1.e
            java.lang.String r10 = "CreateOrUpdateWaypointUseCase"
            java.lang.String r11 = "failed to create or update waypoint remotely!"
            r13 = 0
            defpackage.tfj.k(r9, r10, r11, r12, r13, r14, r15)
        L92:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xu6.b(b40, h50, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x007e A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x0031, B:34:0x007a, B:36:0x007e, B:39:0x0085, B:38:0x0082, B:20:0x0043, B:27:0x0065, B:30:0x006a, B:23:0x0050), top: B:47:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0082 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x0031, B:34:0x007a, B:36:0x007e, B:39:0x0085, B:38:0x0082, B:20:0x0043, B:27:0x0065, B:30:0x006a, B:23:0x0050), top: B:47:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object c(h50 h50Var, yk6 yk6Var) {
        vu6 vu6Var;
        Object fctVar;
        Object obj;
        xu6 xu6Var;
        h50 h50Var2;
        xu6 xu6Var2;
        d50 d50Var;
        long j;
        h50 h50Var3 = h50Var;
        if (yk6Var instanceof vu6) {
            vu6Var = (vu6) yk6Var;
            int i = vu6Var.l;
            if ((i & Level.ALL_INT) != 0) {
                vu6Var.l = i - Level.ALL_INT;
            } else {
                vu6Var = new vu6(this, yk6Var);
            }
        } else {
            vu6Var = new vu6(this, yk6Var);
        }
        Object obj2 = vu6Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vu6Var.l;
        try {
            if (i2 == 0) {
                hzg.W(obj2);
                ect ectVar = gct.c;
                sfk sfkVar = this.d;
                long j2 = h50Var3.c;
                vu6Var.h = h50Var3;
                vu6Var.i = this;
                vu6Var.l = 1;
                Object objE0 = sfkVar.e0(j2, vu6Var);
                if (objE0 != vo6Var) {
                    obj = objE0;
                    xu6Var = this;
                }
                return vo6Var;
            }
            if (i2 == 1) {
                xu6 xu6Var3 = vu6Var.i;
                h50 h50Var4 = vu6Var.h;
                hzg.W(obj2);
                xu6Var = xu6Var3;
                h50Var3 = h50Var4;
                obj = obj2;
            } else {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xu6Var2 = vu6Var.i;
                h50 h50Var5 = vu6Var.h;
                hzg.W(obj2);
                h50Var2 = h50Var5;
            }
            d50Var = (d50) obj2;
            if (d50Var != null) {
                j = d50Var.a;
            } else {
                j = h50Var2.b;
            }
            long j3 = j;
            xu6Var2.getClass();
            fctVar = h50.a(h50Var2, ((v78) xu6Var2.c).L(gr20.a(h50.a(h50Var2, 0L, j3, null, null, null, null, null, null, 0, null, null, null, false, false, 131069))), j3, null, null, null, null, null, null, 0, null, null, null, false, false, 131068);
            sfk sfkVar2 = xu6Var2.d;
            long j4 = h50Var2.c;
            ws10 ws10Var = xu6Var2.b.a.k;
            ws10Var.getClass();
            sfkVar2.k0(j4, ws10Var.p());
            ect ectVar2 = gct.c;
            if (gct.b(fctVar) == null) {
                return (h50) fctVar;
            }
            tfj.k(this.e, "CreateOrUpdateWaypointUseCase", "failed to create or update waypoint!", null, null, null, 28);
            return null;
            b40 b40Var = (b40) obj;
            if (b40Var == null) {
                return null;
            }
            vu6Var.h = h50Var3;
            vu6Var.i = xu6Var;
            vu6Var.l = 2;
            Object objB = xu6Var.b(b40Var, h50Var3, vu6Var);
            if (objB != vo6Var) {
                h50Var2 = h50Var3;
                xu6Var2 = xu6Var;
                obj2 = objB;
                d50Var = (d50) obj2;
                if (d50Var != null) {
                    j = d50Var.a;
                } else {
                    j = h50Var2.b;
                }
                long j5 = j;
                xu6Var2.getClass();
                fctVar = h50.a(h50Var2, ((v78) xu6Var2.c).L(gr20.a(h50.a(h50Var2, 0L, j5, null, null, null, null, null, null, 0, null, null, null, false, false, 131069))), j5, null, null, null, null, null, null, 0, null, null, null, false, false, 131068);
                sfk sfkVar3 = xu6Var2.d;
                long j6 = h50Var2.c;
                ws10 ws10Var2 = xu6Var2.b.a.k;
                ws10Var2.getClass();
                sfkVar3.k0(j6, ws10Var2.p());
                ect ectVar3 = gct.c;
                if (gct.b(fctVar) == null) {
                    return (h50) fctVar;
                }
                tfj.k(this.e, "CreateOrUpdateWaypointUseCase", "failed to create or update waypoint!", null, null, null, 28);
                return null;
            }
            return vo6Var;
        } catch (Throwable th) {
            ect ectVar4 = gct.c;
            fctVar = new fct(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object d(long j, h50 h50Var, yk6 yk6Var) {
        wu6 wu6Var;
        h50 h50Var2;
        u7r level;
        zq20 zq20Var;
        if (yk6Var instanceof wu6) {
            wu6Var = (wu6) yk6Var;
            int i = wu6Var.j;
            if ((i & Level.ALL_INT) != 0) {
                wu6Var.j = i - Level.ALL_INT;
            } else {
                wu6Var = new wu6(this, yk6Var);
            }
        } else {
            wu6Var = new wu6(this, yk6Var);
        }
        Object objO = wu6Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wu6Var.j;
        if (i2 == 0) {
            hzg.W(objO);
            long j2 = h50Var.b;
            String str = h50Var.d;
            String str2 = h50Var.g;
            if (str2 == null) {
                str2 = null;
            }
            if (str2 == null) {
                str2 = "";
            }
            String str3 = str2;
            vie vieVar = h50Var.k.b;
            double d = vieVar.b;
            h50Var2 = null;
            double d2 = vieVar.c;
            g50 g50Var = h50Var.l;
            Long l = g50Var != null ? new Long(g50Var.m423getCanonicalId8pZCcOg()) : null;
            a aVar = h50Var.m;
            a.c cVar = aVar instanceof a.c ? (a.c) aVar : null;
            qgn<WaypointCollectionResponse> qgnVarUpdateWaypoint = this.a.updateWaypoint(j, j2, str, str3, d, d2, false, l, (cVar == null || (level = cVar.getLevel()) == null) ? null : level.getApiValue(), h50Var.n);
            qgnVarUpdateWaypoint.getClass();
            wu6Var.j = 1;
            objO = p45.o(qgnVarUpdateWaypoint, k6l.FIRST_OR_DEFAULT, wu6Var);
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objO);
            h50Var2 = null;
        }
        WaypointCollectionResponse waypointCollectionResponse = (WaypointCollectionResponse) objO;
        if (waypointCollectionResponse != null) {
            List<zq20> waypoints = waypointCollectionResponse.getWaypoints();
            h50 h50VarB = (waypoints == null || (zq20Var = (zq20) CollectionsKt.firstOrNull(waypoints)) == null) ? h50Var2 : a5i.b(zq20Var, zq20Var.getOrder());
            if (h50VarB != null) {
                return new d50(h50VarB.b);
            }
        }
        return h50Var2;
    }
}
