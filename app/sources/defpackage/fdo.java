package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.outdoor.lens.ui.OutdoorLensActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class fdo implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ OutdoorLensActivity c;

    public /* synthetic */ fdo(OutdoorLensActivity outdoorLensActivity, byte b) {
        this.b = b;
        this.c = outdoorLensActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        OutdoorLensActivity outdoorLensActivity = this.c;
        byte b2 = 2;
        byte b3 = 1;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = OutdoorLensActivity.t;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    outdoorLensActivity.s = ghj.P(new vwl[0], wceVar);
                    bx9 bx9Var = p7j.a;
                    ofy ofyVar = outdoorLensActivity.k;
                    if (ofyVar == null) {
                        Intrinsics.l("telemetry");
                        throw null;
                    }
                    cor corVarA = bx9Var.a(ofyVar);
                    bx9 bx9Var2 = t5j.a;
                    ofy ofyVar2 = outdoorLensActivity.k;
                    if (ofyVar2 == null) {
                        Intrinsics.l("telemetry");
                        throw null;
                    }
                    isg.c(new cor[]{corVarA, bx9Var2.a(ofyVar2.a())}, szr.K(380089300, wceVar, new fdo(outdoorLensActivity, b3)), wceVar, 48);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i2 = OutdoorLensActivity.t;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1458425182, wceVar2, new fdo(outdoorLensActivity, b2)), wceVar2, 3072, 6);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            default:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                int i3 = OutdoorLensActivity.t;
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    OutdoorLensActivity outdoorLensActivity2 = this.c;
                    uhl uhlVarD0 = ut3.d0(outdoorLensActivity2.s().e, wceVar3, 0);
                    dol dolVar = outdoorLensActivity2.s;
                    if (dolVar == null) {
                        Intrinsics.l("navHostController");
                        throw null;
                    }
                    heo heoVar = (heo) uhlVarD0.getValue();
                    geo geoVarS = outdoorLensActivity2.s();
                    geo geoVarS2 = outdoorLensActivity2.s();
                    ky1 ky1Var = (ky1) outdoorLensActivity2.m.getValue();
                    cph cphVar = (cph) outdoorLensActivity2.n.getValue();
                    aqu aquVar = outdoorLensActivity2.i;
                    if (aquVar == null) {
                        Intrinsics.l("savedStateViewModelFactory");
                        throw null;
                    }
                    emn emnVar = (emn) outdoorLensActivity2.o.getValue();
                    htn htnVar = (htn) outdoorLensActivity2.p.getValue();
                    wpn wpnVar = (wpn) outdoorLensActivity2.q.getValue();
                    jrn jrnVar = (jrn) outdoorLensActivity2.r.getValue();
                    String stringExtra = outdoorLensActivity2.getIntent().getStringExtra("start_destination");
                    if (stringExtra != null) {
                        t8h t8hVar = u8h.d;
                        t8hVar.getClass();
                        ywn ywnVar = (ywn) t8hVar.b(ywn.Companion.serializer(), stringExtra);
                        if (ywnVar != null) {
                            t4x t4xVar = ky1.P;
                            int i4 = wpn.y;
                            j61.A(dolVar, heoVar, geoVarS, geoVarS2, ky1Var, cphVar, outdoorLensActivity2, emnVar, htnVar, wpnVar, jrnVar, aquVar, ywnVar, wceVar3, 1224769536);
                        }
                    }
                    k530.f("Missing start_destination argument");
                    return null;
                }
                wceVar3.w0();
                return Unit.a;
        }
    }
}
