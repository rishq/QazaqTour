package defpackage;

import android.app.Application;
import android.content.Context;
import ch.qos.logback.classic.Level;
import com.braze.BrazeActivityLifecycleCallbackListener;
import com.braze.ui.inappmessage.BrazeInAppMessageManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mlg implements qlg {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public mlg(y830 y830Var, g0r g0rVar) {
        this.a = (byte) 2;
        y830Var.getClass();
        g0rVar.getClass();
        this.b = y830Var;
        this.c = g0rVar;
        this.d = plg.AfterAnalytics;
    }

    @Override // defpackage.qlg
    public final plg a() {
        switch (this.a) {
            case 0:
                return (plg) this.d;
            case 1:
                return plg.AfterAnalyticsUtil;
            case 2:
                return (plg) this.d;
            case 3:
                return (plg) this.d;
            default:
                return (plg) this.d;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0025  */
    @Override // defpackage.qlg
    public final Object b(lvw lvwVar, Context context, Continuation continuation) throws Throwable {
        wlg wlgVar;
        lvw lvwVar2;
        String str;
        lvw lvwVar3 = lvwVar;
        byte b = this.a;
        byte b2 = 3;
        Object obj = this.c;
        Continuation continuation2 = null;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ofy ofyVar = lvwVar3.a;
                eaz eazVar = lvwVar3.b;
                ruw ruwVar = new ruw("initializeAnalyticsUtil", lvwVar3.c);
                lvw lvwVar4 = new lvw(ofyVar, eazVar, ruwVar);
                ofy ofyVar2 = lvwVar3.a;
                phd.r("initializeAnalyticsUtil", ofyVar2.o(), eazVar, ruwVar);
                try {
                    FirebaseAnalytics firebaseAnalytics = r01.a;
                    r01.a = FirebaseAnalytics.getInstance(context);
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    ((xs4) obj2).r(applicationContext);
                    hal halVar = (hal) obj;
                    uq50.O(p45.G(new ced(j740.v(halVar.i.a()), new w8l(halVar, continuation2, b2), (byte) 2), halVar.k), halVar.j);
                    Unit unit = Unit.a;
                    phd.k("initializeAnalyticsUtil", ofyVar2.o(), eazVar, ruwVar);
                    return Unit.a;
                } catch (Throwable th) {
                    phd.k("initializeAnalyticsUtil", ofyVar2.o(), eazVar, lvwVar4.c);
                    throw th;
                }
            case 1:
                ofy ofyVar3 = lvwVar3.a;
                eaz eazVar2 = lvwVar3.b;
                ruw ruwVar2 = new ruw("initializeBraze", lvwVar3.c);
                lvw lvwVar5 = new lvw(ofyVar3, eazVar2, ruwVar2);
                ofy ofyVar4 = lvwVar3.a;
                phd.r("initializeBraze", ofyVar4.o(), eazVar2, ruwVar2);
                try {
                    z930 z930Var = (z930) obj2;
                    ln1.f0((to6) z930Var.d, null, null, new ra0((Object) z930Var, continuation2, (byte) 12), 3);
                    r01.e = (wk3) obj;
                    rk3 rk3Var = (rk3) this.d;
                    ykg ykgVar = rk3Var.c;
                    ((Application) ykgVar.c).registerActivityLifecycleCallbacks(new BrazeActivityLifecycleCallbackListener(false, false, null, null, 15, null));
                    BrazeInAppMessageManager.INSTANCE.getInstance().setCustomInAppMessageManagerListener(rk3Var);
                    Unit unit2 = Unit.a;
                    phd.k("initializeBraze", ofyVar4.o(), eazVar2, ruwVar2);
                    return Unit.a;
                } catch (Throwable th2) {
                    phd.k("initializeBraze", ofyVar4.o(), eazVar2, lvwVar5.c);
                    throw th2;
                }
            case 2:
                ((y830) obj2).a("ContactUploadWorker");
                ((g0r) obj).f("SYNC_CONTACTS");
                return Unit.a;
            case 3:
                ln1.f0((to6) obj2, null, null, new h2f(this, continuation2, (byte) 11), 3);
                return Unit.a;
            default:
                if (continuation instanceof wlg) {
                    wlgVar = (wlg) continuation;
                    int i = wlgVar.m;
                    if ((i & Level.ALL_INT) != 0) {
                        wlgVar.m = i - Level.ALL_INT;
                    } else {
                        wlgVar = new wlg(this, (yk6) continuation);
                    }
                } else {
                    wlgVar = new wlg(this, (yk6) continuation);
                }
                Object obj3 = wlgVar.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = wlgVar.m;
                if (i2 == 0) {
                    hzg.W(obj3);
                    ofy ofyVar5 = lvwVar3.a;
                    ruw ruwVar3 = lvwVar3.c;
                    eaz eazVar3 = lvwVar3.b;
                    ruw ruwVar4 = new ruw("initializePushNotifications", ruwVar3);
                    lvw lvwVar6 = new lvw(ofyVar5, eazVar3, ruwVar4);
                    phd.r("initializePushNotifications", ofyVar5.o(), eazVar3, ruwVar4);
                    try {
                        ((vwh) obj2).H(context);
                        Unit unit3 = Unit.a;
                        ofyVar5.o().y(eazVar3, ruwVar4, new hvw("initializePushNotifications"));
                        ruw ruwVar5 = new ruw("initializePushConfiguration", ruwVar3);
                        lvwVar2 = new lvw(ofyVar5, eazVar3, ruwVar5);
                        phd.r("initializePushConfiguration", ofyVar5.o(), eazVar3, ruwVar5);
                        try {
                            lvwVar2.b("Push configuration started");
                            xme xmeVar = (xme) obj;
                            y1x y1xVarF0 = ln1.f0((to6) xmeVar.c, (io6) xmeVar.d, null, new snc(context, lvwVar2.d, xmeVar, null, (byte) 12), 2);
                            wlgVar.h = lvwVar3;
                            wlgVar.i = "initializePushConfiguration";
                            wlgVar.j = lvwVar2;
                            wlgVar.m = 1;
                            if (y1xVarF0.w(wlgVar) == vo6Var) {
                                return vo6Var;
                            }
                            str = "initializePushConfiguration";
                            Unit unit4 = Unit.a;
                            phd.l(str, str, lvwVar3.a.o(), lvwVar3.b, lvwVar2.c);
                            return Unit.a;
                        } catch (Throwable th3) {
                            th = th3;
                            str = "initializePushConfiguration";
                        }
                    } catch (Throwable th4) {
                        phd.k("initializePushNotifications", ofyVar5.o(), eazVar3, lvwVar6.c);
                        throw th4;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    lvw lvwVar7 = wlgVar.j;
                    str = wlgVar.i;
                    lvw lvwVar8 = wlgVar.h;
                    try {
                        hzg.W(obj3);
                        lvwVar2 = lvwVar7;
                        lvwVar3 = lvwVar8;
                        try {
                            Unit unit5 = Unit.a;
                            phd.l(str, str, lvwVar3.a.o(), lvwVar3.b, lvwVar2.c);
                            return Unit.a;
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        lvwVar2 = lvwVar7;
                        lvwVar3 = lvwVar8;
                    }
                }
                phd.l(str, str, lvwVar3.a.o(), lvwVar3.b, lvwVar2.c);
                throw th;
        }
    }

    public mlg(xs4 xs4Var, hal halVar) {
        this.a = (byte) 0;
        halVar.getClass();
        this.b = xs4Var;
        this.c = halVar;
        this.d = plg.AfterDagger;
    }

    public mlg(to6 to6Var, tnl tnlVar) {
        this.a = (byte) 3;
        to6Var.getClass();
        this.b = to6Var;
        this.c = tnlVar;
        this.d = plg.AfterAnalytics;
    }

    public mlg(z930 z930Var, wk3 wk3Var, hz0 hz0Var, rk3 rk3Var) {
        this.a = (byte) 1;
        wk3Var.getClass();
        hz0Var.getClass();
        this.b = z930Var;
        this.c = wk3Var;
        this.d = rk3Var;
    }

    public mlg(vwh vwhVar, xme xmeVar) {
        this.a = (byte) 4;
        this.b = vwhVar;
        this.c = xmeVar;
        this.d = plg.AfterDagger;
    }
}
