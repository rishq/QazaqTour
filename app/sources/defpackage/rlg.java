package defpackage;

import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rlg implements qlg {
    public final /* synthetic */ byte a;
    public final plg b;

    public rlg(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = plg.AfterDagger;
                break;
            case 2:
                this.b = plg.AfterDagger;
                break;
            default:
                this.b = plg.AfterDagger;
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
        }
        return this.b;
    }

    @Override // defpackage.qlg
    public final Object b(lvw lvwVar, Context context, Continuation continuation) {
        switch (this.a) {
            case 0:
                ofy ofyVar = lvwVar.a;
                eaz eazVar = lvwVar.b;
                ruw ruwVar = new ruw("initializeDateFormat", lvwVar.c);
                lvw lvwVar2 = new lvw(ofyVar, eazVar, ruwVar);
                ofy ofyVar2 = lvwVar.a;
                phd.r("initializeDateFormat", ofyVar2.o(), eazVar, ruwVar);
                try {
                    yd8.b(context);
                    Unit unit = Unit.a;
                    phd.k("initializeDateFormat", ofyVar2.o(), eazVar, ruwVar);
                    return Unit.a;
                } catch (Throwable th) {
                    phd.k("initializeDateFormat", ofyVar2.o(), eazVar, lvwVar2.c);
                    throw th;
                }
            case 1:
                ofy ofyVar3 = lvwVar.a;
                eaz eazVar2 = lvwVar.b;
                ruw ruwVar2 = new ruw("initializeDisplayCompositingFix", lvwVar.c);
                lvw lvwVar3 = new lvw(ofyVar3, eazVar2, ruwVar2);
                ofy ofyVar4 = lvwVar.a;
                phd.r("initializeDisplayCompositingFix", ofyVar4.o(), eazVar2, ruwVar2);
                try {
                    c66.h();
                    Unit unit2 = Unit.a;
                    phd.k("initializeDisplayCompositingFix", ofyVar4.o(), eazVar2, ruwVar2);
                    return Unit.a;
                } catch (Throwable th2) {
                    phd.k("initializeDisplayCompositingFix", ofyVar4.o(), eazVar2, lvwVar3.c);
                    throw th2;
                }
            default:
                ofy ofyVar5 = lvwVar.a;
                eaz eazVar3 = lvwVar.b;
                ruw ruwVar3 = new ruw("initializeKmpLogging", lvwVar.c);
                lvw lvwVar4 = new lvw(ofyVar5, eazVar3, ruwVar3);
                ofy ofyVar6 = lvwVar.a;
                phd.r("initializeKmpLogging", ofyVar6.o(), eazVar3, ruwVar3);
                try {
                    wgj.L(new m63(lvwVar4, (byte) 2), new m63(lvwVar4, (byte) 3), new m63(lvwVar4, (byte) 4), new m63(lvwVar4, (byte) 5));
                    Unit unit3 = Unit.a;
                    phd.k("initializeKmpLogging", ofyVar6.o(), eazVar3, ruwVar3);
                    return Unit.a;
                } catch (Throwable th3) {
                    phd.k("initializeKmpLogging", ofyVar6.o(), eazVar3, lvwVar4.c);
                    throw th3;
                }
        }
    }
}
