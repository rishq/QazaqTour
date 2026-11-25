package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.qazaqtour.ui.observations.ObservationsActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ivn implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ObservationsActivity c;

    public /* synthetic */ ivn(ObservationsActivity observationsActivity, byte b) {
        this.b = b;
        this.c = observationsActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        h44 h44Var;
        byte b = 2;
        byte b2 = 0;
        byte b3 = 1;
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = ObservationsActivity.F;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    dol dolVarP = ghj.P(new vwl[0], wceVar);
                    ObservationsActivity observationsActivity = this.c;
                    observationsActivity.D = dolVarP;
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1461352638, wceVar, new ivn(observationsActivity, b3)), wceVar, 3072, 6);
                    Uri uri = observationsActivity.E;
                    if (uri != null) {
                        observationsActivity.H(uri);
                        observationsActivity.E = null;
                    }
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            default:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i2 = ObservationsActivity.F;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    Object objO0 = wceVar2.o0();
                    pk5 pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        owm owmVar = new owm((byte) 28);
                        zgl zglVar = (zgl) owmVar.c;
                        zglVar.n(dcg.C0, 0);
                        oo3.y(75, 1, 100, "jpegQuality");
                        zglVar.n(ebg.k, 75);
                        objO0 = owmVar.Y();
                        wceVar2.R0(objO0);
                    }
                    dbg dbgVar = (dbg) objO0;
                    dbgVar.getClass();
                    Context context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
                    Object objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new u4r(context);
                        wceVar2.R0(objO1);
                    }
                    u4r u4rVar = (u4r) objO1;
                    ObservationsActivity observationsActivity2 = this.c;
                    emn emnVar = (emn) observationsActivity2.x.getValue();
                    dol dolVar = observationsActivity2.D;
                    if (dolVar == null) {
                        Intrinsics.l("navController");
                        throw null;
                    }
                    String stringExtra = observationsActivity2.getIntent().getStringExtra("start_destination");
                    if (stringExtra != null) {
                        t8h t8hVar = u8h.d;
                        t8hVar.getClass();
                        ywn ywnVar = (ywn) t8hVar.b(ywn.Companion.serializer(), stringExtra);
                        if (ywnVar != null) {
                            htn htnVar = (htn) observationsActivity2.z.getValue();
                            wpn wpnVar = (wpn) observationsActivity2.A.getValue();
                            jrn jrnVar = (jrn) observationsActivity2.B.getValue();
                            h44 h44Var2 = new h44(dbgVar, u4rVar);
                            boolean zJ = wceVar2.j(observationsActivity2);
                            Object objO2 = wceVar2.o0();
                            if (zJ || objO2 == pk5Var) {
                                h44Var = h44Var2;
                                ijm ijmVar = new ijm(1, observationsActivity2, ObservationsActivity.class, "downloadTrail", "downloadTrail(Lcom/qazaqtour/model/MapIdentifier;)V", 0, (byte) 24);
                                wceVar2.R0(ijmVar);
                                objO2 = ijmVar;
                            } else {
                                h44Var = h44Var2;
                            }
                            dfh dfhVar = (dfh) objO2;
                            boolean zJ2 = wceVar2.j(observationsActivity2);
                            Object objO3 = wceVar2.o0();
                            if (zJ2 || objO3 == pk5Var) {
                                ijm ijmVar2 = new ijm(1, observationsActivity2, ObservationsActivity.class, "navigateToTrailDetails", "navigateToTrailDetails-gfrnxcY(J)V", 0, (byte) 25);
                                wceVar2.R0(ijmVar2);
                                objO3 = ijmVar2;
                            }
                            dfh dfhVar2 = (dfh) objO3;
                            boolean zJ3 = wceVar2.j(observationsActivity2);
                            Object objO4 = wceVar2.o0();
                            if (zJ3 || objO4 == pk5Var) {
                                objO4 = new gvn(observationsActivity2, (byte) 6);
                                wceVar2.R0(objO4);
                            }
                            Function0 function0 = (Function0) objO4;
                            Function1 function1 = (Function1) dfhVar;
                            Function1 function2 = (Function1) dfhVar2;
                            boolean zJ4 = wceVar2.j(observationsActivity2);
                            Object objO5 = wceVar2.o0();
                            if (zJ4 || objO5 == pk5Var) {
                                objO5 = new hvn(observationsActivity2, b);
                                wceVar2.R0(objO5);
                            }
                            Function1 function3 = (Function1) objO5;
                            boolean zJ5 = wceVar2.j(observationsActivity2);
                            Object objO6 = wceVar2.o0();
                            if (zJ5 || objO6 == pk5Var) {
                                objO6 = new hvn(observationsActivity2, b2);
                                wceVar2.R0(objO6);
                            }
                            Function1 function4 = (Function1) objO6;
                            boolean zJ6 = wceVar2.j(observationsActivity2);
                            Object objO7 = wceVar2.o0();
                            if (zJ6 || objO7 == pk5Var) {
                                objO7 = new gvn(observationsActivity2, (byte) 1);
                                wceVar2.R0(objO7);
                            }
                            int i3 = wpn.y;
                            oxn.a(dolVar, ywnVar, emnVar, htnVar, wpnVar, jrnVar, true, h44Var, function0, function1, function2, function3, function4, (Function0) objO7, 0, wceVar2, 18649600, 0, 16384);
                        }
                    }
                    k530.f("Missing start_destination argument");
                    return null;
                }
                wceVar2.w0();
                return Unit.a;
        }
    }
}
