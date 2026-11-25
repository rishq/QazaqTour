package defpackage;

import android.os.Bundle;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.ui.explore.TrailDetailsActivity;
import com.qazaqtour.qazaqtour.ui.explore.b;
import com.qazaqtour.qazaqtour.ui.trail.TrailDetailsFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qtz implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TrailDetailsFragment c;

    public /* synthetic */ qtz(TrailDetailsFragment trailDetailsFragment, byte b) {
        this.b = b;
        this.c = trailDetailsFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TrailDetailsActivity.Action action;
        byte b = this.b;
        byte b2 = 10;
        TrailDetailsFragment trailDetailsFragment = this.c;
        switch (b) {
            case 0:
                wtz wtzVar = TrailDetailsFragment.A2;
                ((p9b) trailDetailsFragment.s0()).w(false);
                return Unit.a;
            case 1:
                wtz wtzVar2 = TrailDetailsFragment.A2;
                hw6 defaultViewModelCreationExtras = trailDetailsFragment.getDefaultViewModelCreationExtras();
                defaultViewModelCreationExtras.getClass();
                return cvt.F(defaultViewModelCreationExtras, new stz(trailDetailsFragment, (byte) 11));
            case 2:
                wtz wtzVar3 = TrailDetailsFragment.A2;
                Bundle arguments = trailDetailsFragment.getArguments();
                if (arguments == null || (action = (TrailDetailsActivity.Action) w7.l(arguments, "TRAIL_ACTION", TrailDetailsActivity.Action.class)) == null) {
                    return null;
                }
                return b.a(action);
            case 3:
                wtz wtzVar4 = TrailDetailsFragment.A2;
                ((p9b) trailDetailsFragment.s0()).y(true);
                return Unit.a;
            case 4:
                wtz wtzVar5 = TrailDetailsFragment.A2;
                return new srm(trailDetailsFragment, (byte) 2);
            case 5:
                wtz wtzVar6 = TrailDetailsFragment.A2;
                kzz kzzVar = trailDetailsFragment.G;
                if (kzzVar == null) {
                    Intrinsics.l("repository");
                    throw null;
                }
                jpi jpiVar = kzzVar.b;
                hm2 hm2Var = trailDetailsFragment.N;
                if (hm2Var == null) {
                    Intrinsics.l("authenticationManager");
                    throw null;
                }
                a4y a4yVar = new a4y(jpiVar, hm2Var);
                trailDetailsFragment.getLifecycle().a(a4yVar);
                return a4yVar;
            case 6:
                wtz wtzVar7 = TrailDetailsFragment.A2;
                hw6 defaultViewModelCreationExtras2 = trailDetailsFragment.getDefaultViewModelCreationExtras();
                defaultViewModelCreationExtras2.getClass();
                return cvt.F(defaultViewModelCreationExtras2, new stz(trailDetailsFragment, (byte) 12));
            case 7:
                wtz wtzVar8 = TrailDetailsFragment.A2;
                el20 el20Var = trailDetailsFragment.D;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 8:
                wtz wtzVar9 = TrailDetailsFragment.A2;
                el20 el20Var2 = trailDetailsFragment.D;
                if (el20Var2 != null) {
                    return el20Var2;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 9:
                wtz wtzVar10 = TrailDetailsFragment.A2;
                el20 el20Var3 = trailDetailsFragment.D;
                if (el20Var3 != null) {
                    return el20Var3;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 10:
                wtz wtzVar11 = TrailDetailsFragment.A2;
                el20 el20Var4 = trailDetailsFragment.D;
                if (el20Var4 != null) {
                    return el20Var4;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 11:
                wtz wtzVar12 = TrailDetailsFragment.A2;
                al5 al5Var = new al5();
                ftg ftgVar = trailDetailsFragment.R1;
                if (ftgVar == null) {
                    Intrinsics.l("mapDownloadStateMonitorFactory");
                    throw null;
                }
                zyj zyjVar = new zyj((hm2) ftgVar.c, (sfk) ftgVar.d, (cgn) ftgVar.e, (v1k) ftgVar.f, (j1k) ftgVar.g, al5Var, null, (xi50) ftgVar.h);
                trailDetailsFragment.getLifecycle().a(new gd6(zyjVar, al5Var, (byte) 10));
                jb6 jb6Var = new jb6(zyjVar.l);
                mlw mlwVar = trailDetailsFragment.S1;
                if (mlwVar != null) {
                    return new om9(jb6Var, mlwVar);
                }
                Intrinsics.l("smartDownloadDelegate");
                throw null;
            case 12:
                wtz wtzVar13 = TrailDetailsFragment.A2;
                hw6 defaultViewModelCreationExtras3 = trailDetailsFragment.getDefaultViewModelCreationExtras();
                defaultViewModelCreationExtras3.getClass();
                return cvt.F(defaultViewModelCreationExtras3, new stz(trailDetailsFragment, b2));
            case 13:
                wtz wtzVar14 = TrailDetailsFragment.A2;
                q qVarRequireActivity = trailDetailsFragment.requireActivity();
                qVarRequireActivity.getClass();
                p0n.k(qVarRequireActivity);
                return Unit.a;
            case 14:
                wtz wtzVar15 = TrailDetailsFragment.A2;
                vyx vyxVar = trailDetailsFragment.E;
                if (vyxVar != null) {
                    vyxVar.s(p2y.CompletedListItemRemoved);
                    return Unit.a;
                }
                Intrinsics.l("syncOrchestrationService");
                throw null;
            case 15:
                wtz wtzVar16 = TrailDetailsFragment.A2;
                return trailDetailsFragment;
            case 16:
                wtz wtzVar17 = TrailDetailsFragment.A2;
                trailDetailsFragment.L0(true);
                return Unit.a;
            case 17:
                wtz wtzVar18 = TrailDetailsFragment.A2;
                ((p9b) trailDetailsFragment.s0()).y(false);
                return Unit.a;
            case 18:
                wtz wtzVar19 = TrailDetailsFragment.A2;
                Bundle arguments2 = trailDetailsFragment.getArguments();
                return new v30(arguments2 != null ? arguments2.getLong("KEY_TRAIL_REMOTE_ID", 0L) : 0L);
            case 19:
                wtz wtzVar20 = TrailDetailsFragment.A2;
                hw6 defaultViewModelCreationExtras4 = trailDetailsFragment.getDefaultViewModelCreationExtras();
                defaultViewModelCreationExtras4.getClass();
                return cvt.F(defaultViewModelCreationExtras4, new stz(trailDetailsFragment, (byte) 8));
            default:
                wtz wtzVar21 = TrailDetailsFragment.A2;
                hw6 defaultViewModelCreationExtras5 = trailDetailsFragment.getDefaultViewModelCreationExtras();
                defaultViewModelCreationExtras5.getClass();
                return cvt.F(defaultViewModelCreationExtras5, new stz(trailDetailsFragment, (byte) 6));
        }
    }
}
