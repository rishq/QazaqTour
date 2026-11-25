package defpackage;

import android.content.Context;
import com.alltrails.trails.data.legacy.EvacuateLegacyTrailsToContentDatabaseWorker;
import com.mapbox.common.HttpServiceFactory;
import com.mapbox.common.MapboxOptions;
import java.util.HashMap;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class slg implements qlg {
    public final /* synthetic */ byte a;
    public final plg b;
    public final Object c;

    public slg(guv guvVar) {
        this.a = (byte) 8;
        guvVar.getClass();
        this.c = guvVar;
        this.b = plg.AfterDagger;
    }

    @Override // defpackage.qlg
    public final plg a() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
        }
        return this.b;
    }

    @Override // defpackage.qlg
    public final Object b(lvw lvwVar, Context context, Continuation continuation) throws Throwable {
        byte b = this.a;
        byte b2 = 9;
        byte b3 = 2;
        Continuation continuation2 = null;
        Object obj = this.c;
        switch (b) {
            case 0:
                ofy ofyVar = lvwVar.a;
                eaz eazVar = lvwVar.b;
                ruw ruwVar = new ruw("initializeEngagementService", lvwVar.c);
                lvw lvwVar2 = new lvw(ofyVar, eazVar, ruwVar);
                ofy ofyVar2 = lvwVar.a;
                phd.r("initializeEngagementService", ofyVar2.o(), eazVar, ruwVar);
                try {
                    vge vgeVar = (vge) obj;
                    ln1.f0((to6) vgeVar.c, null, null, new ea(vgeVar, continuation2, b2), 3);
                    lvwVar2.b("EngagementService Configured");
                    Unit unit = Unit.a;
                    phd.k("initializeEngagementService", ofyVar2.o(), eazVar, ruwVar);
                    return Unit.a;
                } catch (Throwable th) {
                    phd.k("initializeEngagementService", ofyVar2.o(), eazVar, lvwVar2.c);
                    throw th;
                }
            case 1:
                y830 y830Var = (y830) obj;
                y830Var.getClass();
                v1b v1bVar = v1b.KEEP;
                oh9 oh9Var = new oh9(EvacuateLegacyTrailsToContentDatabaseWorker.class);
                HashMap map = new HashMap();
                map.put("WORKER_CLASS_KEY", "EvacuateLegacyTrailsToContentDatabaseWorker");
                z58 z58Var = new z58(map);
                z58.e(z58Var);
                ((t930) oh9Var.b).e = z58Var;
                ((Set) oh9Var.d).add("EvacuateLegacyTrailsToContentDatabaseWorker");
                y830Var.c("EvacuateLegacyTrailsToContentDatabaseWorker", v1bVar, oh9Var.b());
                return Unit.a;
            case 2:
                ofy ofyVar3 = lvwVar.a;
                eaz eazVar2 = lvwVar.b;
                ruw ruwVar2 = new ruw("initializeLegacyDownloadTileServer", lvwVar.c);
                lvw lvwVar3 = new lvw(ofyVar3, eazVar2, ruwVar2);
                ofy ofyVar4 = lvwVar.a;
                phd.r("initializeLegacyDownloadTileServer", ofyVar4.o(), eazVar2, ruwVar2);
                try {
                    o3i o3iVar = (o3i) obj;
                    ln1.f0(o3iVar.c, o3iVar.d, null, new n3i(o3iVar, 41141, null), 2);
                    phd.k("initializeLegacyDownloadTileServer", ofyVar4.o(), eazVar2, ruwVar2);
                    return Unit.a;
                } catch (Throwable th2) {
                    phd.k("initializeLegacyDownloadTileServer", ofyVar4.o(), eazVar2, lvwVar3.c);
                    throw th2;
                }
            case 3:
                ofy ofyVar5 = lvwVar.a;
                eaz eazVar3 = lvwVar.b;
                ruw ruwVar3 = new ruw("initializeMapboxAuthInterceptor", lvwVar.c);
                lvw lvwVar4 = new lvw(ofyVar5, eazVar3, ruwVar3);
                ofy ofyVar6 = lvwVar.a;
                phd.r("initializeMapboxAuthInterceptor", ofyVar6.o(), eazVar3, ruwVar3);
                try {
                    MapboxOptions.setAccessToken(z7v.a("ESxoFiB5XT8IBlgyDiAfHgQdPlE2PywwMyAvKh8RUiYMFjoVAhl8OVFkJxAlGjQUNUFNFwJ3d30NJVoDAAwZOnQlHwQ4HxghCV8AeA86alkEIhYPIn4QCg8IIBY="));
                    HttpServiceFactory.setHttpServiceInterceptor((xgk) obj);
                    Unit unit2 = Unit.a;
                    phd.k("initializeMapboxAuthInterceptor", ofyVar6.o(), eazVar3, ruwVar3);
                    return Unit.a;
                } catch (Throwable th3) {
                    phd.k("initializeMapboxAuthInterceptor", ofyVar6.o(), eazVar3, lvwVar4.c);
                    throw th3;
                }
            case 4:
                ofy ofyVar7 = lvwVar.a;
                eaz eazVar4 = lvwVar.b;
                ruw ruwVar4 = new ruw("initializeMetricMigration", lvwVar.c);
                lvw lvwVar5 = new lvw(ofyVar7, eazVar4, ruwVar4);
                ofy ofyVar8 = lvwVar.a;
                phd.r("initializeMetricMigration", ofyVar8.o(), eazVar4, ruwVar4);
                try {
                    g7 g7Var = (g7) obj;
                    ln1.f0((to6) g7Var.e, (io6) g7Var.f, null, new rv6(g7Var, null, (byte) 5), 2);
                    phd.k("initializeMetricMigration", ofyVar8.o(), eazVar4, ruwVar4);
                    return Unit.a;
                } catch (Throwable th4) {
                    phd.k("initializeMetricMigration", ofyVar8.o(), eazVar4, lvwVar5.c);
                    throw th4;
                }
            case 5:
                ofy ofyVar9 = lvwVar.a;
                eaz eazVar5 = lvwVar.b;
                ruw ruwVar5 = new ruw("initializeUgcFilter", lvwVar.c);
                lvw lvwVar6 = new lvw(ofyVar9, eazVar5, ruwVar5);
                ofy ofyVar10 = lvwVar.a;
                phd.r("initializeUgcFilter", ofyVar10.o(), eazVar5, ruwVar5);
                try {
                    tuc tucVar = (tuc) obj;
                    uq50.O(new ced(j740.v(new a90((e1s) ((hm2) tucVar.c).c.d, (byte) 6)), new q1d(tucVar, null, (byte) 9), (byte) 2), (to6) tucVar.d);
                    Unit unit3 = Unit.a;
                    phd.k("initializeUgcFilter", ofyVar10.o(), eazVar5, ruwVar5);
                    return Unit.a;
                } catch (Throwable th5) {
                    phd.k("initializeUgcFilter", ofyVar10.o(), eazVar5, lvwVar6.c);
                    throw th5;
                }
            case 6:
                ofy ofyVar11 = lvwVar.a;
                eaz eazVar6 = lvwVar.b;
                ruw ruwVar6 = new ruw("initializeUpgradeVersionAndAssociateCurrentUser", lvwVar.c);
                lvw lvwVar7 = new lvw(ofyVar11, eazVar6, ruwVar6);
                ofy ofyVar12 = lvwVar.a;
                phd.r("initializeUpgradeVersionAndAssociateCurrentUser", ofyVar12.o(), eazVar6, ruwVar6);
                try {
                    zt9 zt9Var = (zt9) obj;
                    ln1.f0((to6) zt9Var.f, (io6) zt9Var.g, null, new q1d(zt9Var, null, (byte) 10), 2);
                    phd.k("initializeUpgradeVersionAndAssociateCurrentUser", ofyVar12.o(), eazVar6, ruwVar6);
                    return Unit.a;
                } catch (Throwable th6) {
                    phd.k("initializeUpgradeVersionAndAssociateCurrentUser", ofyVar12.o(), eazVar6, lvwVar7.c);
                    throw th6;
                }
            case 7:
                ofy ofyVar13 = lvwVar.a;
                eaz eazVar7 = lvwVar.b;
                ruw ruwVar7 = new ruw("initializeVerifyOrMigrateDefaultMapType", lvwVar.c);
                lvw lvwVar8 = new lvw(ofyVar13, eazVar7, ruwVar7);
                ofy ofyVar14 = lvwVar.a;
                phd.r("initializeVerifyOrMigrateDefaultMapType", ofyVar14.o(), eazVar7, ruwVar7);
                try {
                    ((fzq) obj).H();
                    Unit unit4 = Unit.a;
                    phd.k("initializeVerifyOrMigrateDefaultMapType", ofyVar14.o(), eazVar7, ruwVar7);
                    return Unit.a;
                } catch (Throwable th7) {
                    phd.k("initializeVerifyOrMigrateDefaultMapType", ofyVar14.o(), eazVar7, lvwVar8.c);
                    throw th7;
                }
            default:
                ofy ofyVar15 = lvwVar.a;
                eaz eazVar8 = lvwVar.b;
                ruw ruwVar8 = new ruw("initializeWearProperties", lvwVar.c);
                lvw lvwVar9 = new lvw(ofyVar15, eazVar8, ruwVar8);
                ofy ofyVar16 = lvwVar.a;
                phd.r("initializeWearProperties", ofyVar16.o(), eazVar8, ruwVar8);
                try {
                    guv guvVar = (guv) obj;
                    ln1.f0(guvVar.c, guvVar.d, null, new wi1(guvVar, continuation2, b3), 2);
                    Unit unit5 = Unit.a;
                    phd.k("initializeWearProperties", ofyVar16.o(), eazVar8, ruwVar8);
                    return Unit.a;
                } catch (Throwable th8) {
                    phd.k("initializeWearProperties", ofyVar16.o(), eazVar8, lvwVar9.c);
                    throw th8;
                }
        }
    }

    public slg(o3i o3iVar) {
        this.a = (byte) 2;
        o3iVar.getClass();
        this.c = o3iVar;
        this.b = plg.AfterDagger;
    }

    public slg(fzq fzqVar) {
        this.a = (byte) 7;
        this.c = fzqVar;
        this.b = plg.AfterDagger;
    }

    public slg(g7 g7Var) {
        this.a = (byte) 4;
        this.c = g7Var;
        this.b = plg.AfterDagger;
    }

    public slg(y830 y830Var) {
        this.a = (byte) 1;
        y830Var.getClass();
        this.c = y830Var;
        this.b = plg.AfterAnalytics;
    }

    public slg(vge vgeVar) {
        this.a = (byte) 0;
        this.c = vgeVar;
        this.b = plg.AfterDagger;
    }

    public slg(xgk xgkVar) {
        this.a = (byte) 3;
        this.c = xgkVar;
        this.b = plg.AfterDagger;
    }

    public slg(tuc tucVar) {
        this.a = (byte) 5;
        this.c = tucVar;
        this.b = plg.AfterDagger;
    }

    public slg(zt9 zt9Var) {
        this.a = (byte) 6;
        this.c = zt9Var;
        this.b = plg.AfterDagger;
    }
}
