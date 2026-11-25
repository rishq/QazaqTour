package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g2k {
    public static final Set c;
    public static final Set d;
    public static final Set e;
    public static final Set f;
    public static final Set g;
    public final k98 a;
    public final tfj b;

    static {
        qlo qloVar = qlo.YourWaypointsOverlay;
        qlo qloVar2 = qlo.CommunityWaypointsOverlay;
        qlo qloVar3 = qlo.CommunityWaypointsOvernightSpotsOverlay;
        qlo qloVar4 = qlo.CommunityWaypointsWaterSourcesOverlay;
        qlo qloVar5 = qlo.CommunityWaypointsLandmarksOverlay;
        qlo qloVar6 = qlo.LastSavedRouteOverlay;
        qlo qloVar7 = qlo.NearbyTrailsOverlay;
        qlo qloVar8 = qlo.GroundReportsOverlay;
        c = w52.a0(new qlo[]{qloVar, qloVar2, qloVar3, qloVar4, qloVar5, qloVar6, qloVar7, qloVar8});
        d = w52.a0(new qlo[]{qloVar7, qloVar8});
        e = luv.b(qloVar6);
        f = w52.a0(new qlo[]{qloVar7, qlo.PoiOverlay, qloVar3, qloVar4, qloVar5, qloVar6});
        g = luv.b(qloVar8);
    }

    public g2k(k98 k98Var, tfj tfjVar) {
        k98Var.getClass();
        tfjVar.getClass();
        this.a = k98Var;
        this.b = tfjVar;
    }

    public static boolean a(qlo qloVar) {
        return f.contains(qloVar) || g.contains(qloVar);
    }

    public static d0r b(qlo qloVar) {
        return new d0r(rr4.l("MapLayerMenuExtrasDatastoreRepository.ExtrasOverlayState.", qloVar.key()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(qlo qloVar, yk6 yk6Var) {
        b2k b2kVar;
        boolean zA;
        if (yk6Var instanceof b2k) {
            b2kVar = (b2k) yk6Var;
            int i = b2kVar.k;
            if ((i & Level.ALL_INT) != 0) {
                b2kVar.k = i - Level.ALL_INT;
            } else {
                b2kVar = new b2k(this, yk6Var);
            }
        } else {
            b2kVar = new b2k(this, yk6Var);
        }
        Object objM = b2kVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = b2kVar.k;
        try {
            if (i2 == 0) {
                hzg.W(objM);
                ycd data = this.a.getData();
                b2kVar.h = qloVar;
                b2kVar.k = 1;
                objM = cn3.M(data, b2kVar);
                if (objM == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                qloVar = b2kVar.h;
                hzg.W(objM);
            }
            Boolean bool = (Boolean) ((ghl) objM).c(b(qloVar));
            zA = bool != null ? bool.booleanValue() : a(qloVar);
        } catch (Exception e2) {
            tfj.k(this.b, "MapLayerMenuExtrasDatastoreRepository", "Error reading extras overlay state from DataStore", e2, null, null, 24);
            zA = a(qloVar);
        }
        return Boolean.valueOf(zA);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v6 */
    public final Object d(qlo qloVar, boolean z, yk6 yk6Var) {
        f2k f2kVar;
        if (yk6Var instanceof f2k) {
            f2kVar = (f2k) yk6Var;
            int i = f2kVar.j;
            if ((i & Level.ALL_INT) != 0) {
                f2kVar.j = i - Level.ALL_INT;
            } else {
                f2kVar = new f2k(this, yk6Var);
            }
        } else {
            f2kVar = new f2k(this, yk6Var);
        }
        Object obj = f2kVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = f2kVar.j;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                k98 k98Var = this.a;
                n0j n0jVar = new n0j(this, qloVar, z, (Continuation) null);
                f2kVar.j = 1;
                Object objX = jq6.x(k98Var, n0jVar, f2kVar);
                this = objX;
                if (objX == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                this = this;
            }
        } catch (Exception e2) {
            tfj.k(this.b, "MapLayerMenuExtrasDatastoreRepository", "Error writing extras overlay states to DataStore", e2, null, null, 24);
        }
        return Unit.a;
    }
}
