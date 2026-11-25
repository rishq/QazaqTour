package defpackage;

import android.app.Application;
import android.content.Context;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class llg implements qlg {
    public final /* synthetic */ byte a;
    public final wvh b;
    public final plg c;

    public llg(wvh wvhVar, byte b) {
        this.a = b;
        wvhVar.getClass();
        switch (b) {
            case 1:
                this.b = wvhVar;
                this.c = plg.AfterAnalytics;
                break;
            case 2:
                this.b = wvhVar;
                this.c = plg.AfterDagger;
                break;
            case 3:
                this.b = wvhVar;
                this.c = plg.AfterDagger;
                break;
            case 4:
                this.b = wvhVar;
                this.c = plg.AfterDagger;
                break;
            case 5:
                this.b = wvhVar;
                this.c = plg.AfterDagger;
                break;
            default:
                this.b = wvhVar;
                this.c = plg.AfterDagger;
                break;
        }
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
        }
        return this.c;
    }

    @Override // defpackage.qlg
    public final Object b(lvw lvwVar, Context context, Continuation continuation) {
        byte b = this.a;
        wvh wvhVar = this.b;
        switch (b) {
            case 0:
                ofy ofyVar = lvwVar.a;
                eaz eazVar = lvwVar.b;
                ruw ruwVar = new ruw("initializeAmplitude", lvwVar.c);
                lvw lvwVar2 = new lvw(ofyVar, eazVar, ruwVar);
                ofy ofyVar2 = lvwVar.a;
                phd.r("initializeAmplitude", ofyVar2.o(), eazVar, ruwVar);
                try {
                    phd.k("initializeAmplitude", ofyVar2.o(), eazVar, ruwVar);
                    return Unit.a;
                } catch (Throwable th) {
                    phd.k("initializeAmplitude", ofyVar2.o(), eazVar, lvwVar2.c);
                    throw th;
                }
            case 1:
                ofy ofyVar3 = lvwVar.a;
                eaz eazVar2 = lvwVar.b;
                ruw ruwVar2 = new ruw("initializeAnalyticsNetworkConstraintsListener", lvwVar.c);
                lvw lvwVar3 = new lvw(ofyVar3, eazVar2, ruwVar2);
                ofy ofyVar4 = lvwVar.a;
                phd.r("initializeAnalyticsNetworkConstraintsListener", ofyVar4.o(), eazVar2, ruwVar2);
                try {
                    lz0 lz0Var = (lz0) wvhVar.get();
                    ln1.f0(lz0Var.c, null, null, new l0(lz0Var, null, (byte) 10), 3);
                    Unit unit = Unit.a;
                    phd.k("initializeAnalyticsNetworkConstraintsListener", ofyVar4.o(), eazVar2, ruwVar2);
                    return Unit.a;
                } catch (Throwable th2) {
                    phd.k("initializeAnalyticsNetworkConstraintsListener", ofyVar4.o(), eazVar2, lvwVar3.c);
                    throw th2;
                }
            case 2:
                nn3.Companion.getClass();
                if (!mn3.a().hasDebugDrawer()) {
                    return Unit.a;
                }
                ofy ofyVar5 = lvwVar.a;
                eaz eazVar3 = lvwVar.b;
                ruw ruwVar3 = new ruw("initializeComposeDebugDrawer", lvwVar.c);
                lvw lvwVar4 = new lvw(ofyVar5, eazVar3, ruwVar3);
                phd.r("initializeComposeDebugDrawer", ofyVar5.o(), eazVar3, ruwVar3);
                try {
                    cf8 cf8Var = cf8.b;
                    context.getClass();
                    Object obj = wvhVar.get();
                    obj.getClass();
                    cf8.d = (ze8) obj;
                    ((Application) context).registerActivityLifecycleCallbacks(cf8Var);
                    Unit unit2 = Unit.a;
                    phd.k("initializeComposeDebugDrawer", ofyVar5.o(), eazVar3, ruwVar3);
                    return Unit.a;
                } catch (Throwable th3) {
                    phd.k("initializeComposeDebugDrawer", ofyVar5.o(), eazVar3, lvwVar4.c);
                    throw th3;
                }
            case 3:
                ofy ofyVar6 = lvwVar.a;
                eaz eazVar4 = lvwVar.b;
                ruw ruwVar4 = new ruw("initializeFinalizeAtLogger", lvwVar.c);
                lvw lvwVar5 = new lvw(ofyVar6, eazVar4, ruwVar4);
                ofy ofyVar7 = lvwVar.a;
                phd.r("initializeFinalizeAtLogger", ofyVar7.o(), eazVar4, ruwVar4);
                try {
                    y.a = new WeakReference(wvhVar.get());
                    Unit unit3 = Unit.a;
                    phd.k("initializeFinalizeAtLogger", ofyVar7.o(), eazVar4, ruwVar4);
                    return Unit.a;
                } catch (Throwable th4) {
                    phd.k("initializeFinalizeAtLogger", ofyVar7.o(), eazVar4, lvwVar5.c);
                    throw th4;
                }
            case 4:
                ofy ofyVar8 = lvwVar.a;
                eaz eazVar5 = lvwVar.b;
                ruw ruwVar5 = new ruw("InitializerNetworkCallbackOfflineController", lvwVar.c);
                lvw lvwVar6 = new lvw(ofyVar8, eazVar5, ruwVar5);
                ofy ofyVar9 = lvwVar.a;
                phd.r("InitializerNetworkCallbackOfflineController", ofyVar9.o(), eazVar5, ruwVar5);
                try {
                    ((s0o) wvhVar.get()).start();
                    Unit unit4 = Unit.a;
                    phd.k("InitializerNetworkCallbackOfflineController", ofyVar9.o(), eazVar5, ruwVar5);
                    return Unit.a;
                } catch (Throwable th5) {
                    phd.k("InitializerNetworkCallbackOfflineController", ofyVar9.o(), eazVar5, lvwVar6.c);
                    throw th5;
                }
            default:
                ofy ofyVar10 = lvwVar.a;
                eaz eazVar6 = lvwVar.b;
                ruw ruwVar6 = new ruw("initializeUserLocationProperties", lvwVar.c);
                lvw lvwVar7 = new lvw(ofyVar10, eazVar6, ruwVar6);
                ofy ofyVar11 = lvwVar.a;
                phd.r("initializeUserLocationProperties", ofyVar11.o(), eazVar6, ruwVar6);
                try {
                    ztv ztvVar = (ztv) wvhVar.get();
                    to6 to6Var = ztvVar.d;
                    ra0 ra0Var = new ra0(ztvVar, (Continuation) null, HttpConstants.CR);
                    y1x y1xVar = ztvVar.f;
                    if (y1xVar != null) {
                        y1xVar.a(null);
                    }
                    ztvVar.f = ln1.f0(to6Var, null, null, new oa0(ra0Var, null, (byte) 28), 3);
                    Unit unit5 = Unit.a;
                    phd.k("initializeUserLocationProperties", ofyVar11.o(), eazVar6, ruwVar6);
                    return Unit.a;
                } catch (Throwable th6) {
                    phd.k("initializeUserLocationProperties", ofyVar11.o(), eazVar6, lvwVar7.c);
                    throw th6;
                }
        }
    }
}
