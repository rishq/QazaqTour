package defpackage;

import android.content.ComponentName;
import com.alltrails.alltrails.ui.parks.ParkActivity;
import com.alltrails.alltrails.ui.parks.b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h4p implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ParkActivity c;

    public /* synthetic */ h4p(ParkActivity parkActivity, byte b) {
        this.b = b;
        this.c = parkActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String packageName;
        byte b = this.b;
        Continuation continuation = null;
        ParkActivity parkActivity = this.c;
        switch (b) {
            case 0:
                qn10 qn10Var = (qn10) obj;
                int i = ParkActivity.L;
                qn10Var.getClass();
                ofy ofyVar = parkActivity.B;
                if (ofyVar == null) {
                    Intrinsics.l("telemetry");
                    throw null;
                }
                tfj.i(ofyVar.a(), "ParkActivity", "Upsell result " + qn10Var, null, 12);
                if (qn10Var instanceof ln10) {
                    dol dolVar = parkActivity.v;
                    if (dolVar == null) {
                        Intrinsics.l("navController");
                        throw null;
                    }
                    if (!dolVar.b.C()) {
                        parkActivity.finish();
                    }
                }
                return Unit.a;
            case 1:
                qn10 qn10Var2 = (qn10) obj;
                int i2 = ParkActivity.L;
                qn10Var2.getClass();
                ofy ofyVar2 = parkActivity.B;
                if (ofyVar2 == null) {
                    Intrinsics.l("telemetry");
                    throw null;
                }
                tfj.i(ofyVar2.a(), "ParkActivity", "Upsell result " + qn10Var2, null, 12);
                if (qn10Var2 instanceof pn10) {
                    parkActivity.H().J6();
                }
                return Unit.a;
            case 2:
                qn10 qn10Var3 = (qn10) obj;
                int i3 = ParkActivity.L;
                qn10Var3.getClass();
                ofy ofyVar3 = parkActivity.B;
                if (ofyVar3 == null) {
                    Intrinsics.l("telemetry");
                    throw null;
                }
                tfj.i(ofyVar3.a(), "ParkActivity", "Upsell result " + qn10Var3, null, 12);
                if (qn10Var3 instanceof ln10) {
                    lce lceVar = parkActivity.x;
                    if (lceVar == null) {
                        Intrinsics.l("galleryEventBridge");
                        throw null;
                    }
                    lceVar.a(jce.a, vbh.B(parkActivity.getLifecycle()));
                }
                return Unit.a;
            case 3:
                qn10 qn10Var4 = (qn10) obj;
                int i4 = ParkActivity.L;
                qn10Var4.getClass();
                ofy ofyVar4 = parkActivity.B;
                if (ofyVar4 == null) {
                    Intrinsics.l("telemetry");
                    throw null;
                }
                tfj.i(ofyVar4.a(), "ParkActivity", "Upsell result " + qn10Var4, null, 12);
                if (qn10Var4 instanceof pn10) {
                    parkActivity.H().J6();
                }
                return Unit.a;
            case 4:
                ComponentName componentName = (ComponentName) obj;
                int i5 = ParkActivity.L;
                b bVarH = parkActivity.H();
                if (componentName == null || (packageName = componentName.getPackageName()) == null) {
                    packageName = "";
                }
                String str = packageName;
                bVarH.getClass();
                bVarH.h.a.b(new lyv(str, null, null, null, ys0.Park, 479));
                return Unit.a;
            default:
                ln1.f0(vbh.B(parkActivity.getLifecycle()), null, null, new xko((Object) parkActivity, obj, continuation, (byte) 7), 3);
                return Unit.a;
        }
    }
}
