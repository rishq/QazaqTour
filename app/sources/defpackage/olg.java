package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.qazaqtour.qazaqtour.R;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class olg implements qlg {
    public final /* synthetic */ byte a;

    public /* synthetic */ olg(byte b) {
        this.a = b;
    }

    @Override // defpackage.qlg
    public final plg a() {
        switch (this.a) {
            case 0:
                return plg.Init;
            case 1:
                return plg.Init;
            case 2:
                return plg.Init;
            default:
                return plg.AfterAnalytics;
        }
    }

    @Override // defpackage.qlg
    public final Object b(lvw lvwVar, Context context, Continuation continuation) {
        boolean zEquals;
        switch (this.a) {
            case 0:
                ofy ofyVar = lvwVar.a;
                eaz eazVar = lvwVar.b;
                ruw ruwVar = new ruw("initializeApiHost", lvwVar.c);
                lvw lvwVar2 = new lvw(ofyVar, eazVar, ruwVar);
                ofy ofyVar2 = lvwVar.a;
                phd.r("initializeApiHost", ofyVar2.o(), eazVar, ruwVar);
                try {
                    ri1 ri1Var = ri1.a;
                    String[] stringArray = context.getResources().getStringArray(R.array.api_url_list);
                    List listAsList = Arrays.asList(Arrays.copyOf(stringArray, stringArray.length));
                    listAsList.getClass();
                    ri1Var.getClass();
                    ri1.c = listAsList;
                    ri1Var.e(context.getString(R.string.api_default_baseurl));
                    Unit unit = Unit.a;
                    phd.k("initializeApiHost", ofyVar2.o(), eazVar, ruwVar);
                    return Unit.a;
                } catch (Throwable th) {
                    phd.k("initializeApiHost", ofyVar2.o(), eazVar, lvwVar2.c);
                    throw th;
                }
            case 1:
                ofy ofyVar3 = lvwVar.a;
                eaz eazVar2 = lvwVar.b;
                ruw ruwVar2 = new ruw("initializeFirebase", lvwVar.c);
                new lvw(ofyVar3, eazVar2, ruwVar2);
                ofy ofyVar4 = lvwVar.a;
                phd.r("initializeFirebase", ofyVar4.o(), eazVar2, ruwVar2);
                try {
                    a3d.f(context);
                    try {
                        zEquals = "DEV".equals(context.getString(R.string.env));
                        break;
                    } catch (Exception e) {
                        y.b("QazaqTour", "Error getting crashlytics disabled", e);
                        zEquals = false;
                    }
                    if (zEquals) {
                        y.e("QazaqTour", "Disabling crashlytics");
                        FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(false);
                    } else {
                        FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(true);
                    }
                    FirebaseCrashlytics.getInstance().checkForUnsentReports().addOnSuccessListener(new mqe(new hyf((byte) 23), (byte) 23));
                    FirebaseCrashlytics.getInstance().setCustomKey("user_installer_source", p0n.b(context));
                    lvwVar.b("Crashlytics configured");
                    Unit unit2 = Unit.a;
                    phd.k("initializeFirebase", ofyVar4.o(), eazVar2, ruwVar2);
                    return Unit.a;
                } catch (Throwable th2) {
                    phd.k("initializeFirebase", ofyVar4.o(), eazVar2, ruwVar2);
                    throw th2;
                }
            case 2:
                ofy ofyVar5 = lvwVar.a;
                eaz eazVar3 = lvwVar.b;
                ruw ruwVar3 = new ruw("initializeLogging", lvwVar.c);
                lvw lvwVar3 = new lvw(ofyVar5, eazVar3, ruwVar3);
                ofy ofyVar6 = lvwVar.a;
                phd.r("initializeLogging", ofyVar6.o(), eazVar3, ruwVar3);
                try {
                    HandlerThread handlerThread = new HandlerThread("LoggingHandlerThread");
                    handlerThread.start();
                    Handler handler = new Handler(handlerThread.getLooper());
                    handler.post(new om8(context, handler, (byte) 28));
                    phd.k("initializeLogging", ofyVar6.o(), eazVar3, ruwVar3);
                    return Unit.a;
                } catch (Throwable th3) {
                    phd.k("initializeLogging", ofyVar6.o(), eazVar3, lvwVar3.c);
                    throw th3;
                }
            default:
                ofy ofyVar7 = lvwVar.a;
                eaz eazVar4 = lvwVar.b;
                ruw ruwVar4 = new ruw("initializing Mux", lvwVar.c);
                lvw lvwVar4 = new lvw(ofyVar7, eazVar4, ruwVar4);
                ofy ofyVar8 = lvwVar.a;
                phd.r("initializing Mux", ofyVar8.o(), eazVar4, ruwVar4);
                try {
                    vil.a(context);
                    Unit unit3 = Unit.a;
                    phd.k("initializing Mux", ofyVar8.o(), eazVar4, ruwVar4);
                    return Unit.a;
                } catch (Throwable th4) {
                    phd.k("initializing Mux", ofyVar8.o(), eazVar4, lvwVar4.c);
                    throw th4;
                }
        }
    }
}
