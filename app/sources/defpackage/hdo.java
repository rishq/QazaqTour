package defpackage;

import com.qazaqtour.outdoor.lens.ui.OutdoorLensActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hdo implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ OutdoorLensActivity c;

    public /* synthetic */ hdo(OutdoorLensActivity outdoorLensActivity, byte b) {
        this.b = b;
        this.c = outdoorLensActivity;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        Object value;
        byte b = this.b;
        OutdoorLensActivity outdoorLensActivity = this.c;
        switch (b) {
            case 0:
                ty1 ty1Var = (ty1) obj;
                if (ty1Var != null) {
                    if (ty1Var instanceof ry1) {
                        outdoorLensActivity.finish();
                    } else if (ty1Var instanceof sy1) {
                        int i = OutdoorLensActivity.t;
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 1:
                int i2 = OutdoorLensActivity.t;
                geo geoVarS = outdoorLensActivity.s();
                boolean z = !((fmn) obj).d;
                e6x e6xVar = geoVarS.d;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, heo.a((heo) value, null, null, z, false, false, 27)));
                return Unit.a;
            default:
                tdo tdoVar = (tdo) obj;
                if (tdoVar != null) {
                    if (tdoVar instanceof sdo) {
                        pdo pdoVar = ((sdo) tdoVar).a;
                        int i3 = OutdoorLensActivity.t;
                        dol dolVar = outdoorLensActivity.s;
                        if (dolVar == null) {
                            Intrinsics.l("navHostController");
                            throw null;
                        }
                        dol.c(dolVar, pdoVar, null, 6);
                    } else if (tdoVar instanceof rdo) {
                        outdoorLensActivity.finish();
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
        }
    }
}
