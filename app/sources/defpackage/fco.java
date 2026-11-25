package defpackage;

import android.util.Log;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class fco implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ gco c;

    public /* synthetic */ fco(gco gcoVar, byte b) {
        this.b = b;
        this.c = gcoVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        e0t e0tVar;
        e0t e0tVar2;
        byte b = this.b;
        gco gcoVar = this.c;
        switch (b) {
            case 0:
                vb2 vb2Var = (vb2) obj;
                vb2Var.getClass();
                vb2Var.s("service.name", gcoVar.d);
                vb2Var.s("service.version", gcoVar.c);
                r3y r3yVar = gcoVar.e;
                vb2Var.s("os.name", r3yVar.a);
                vb2Var.s("os.version", r3yVar.d);
                vb2Var.s("os.type", r3yVar.b);
                vb2Var.s("os.build_id", r3yVar.c);
                vb2Var.s("android.os.api_level", r3yVar.e);
                vb2Var.s("device.manufacturer", r3yVar.f);
                String str = r3yVar.g;
                vb2Var.s("device.model.identifier", str);
                vb2Var.s("device.model.name", str);
                vb2Var.s("telemetry.distro.name", gcoVar.a);
                vb2Var.s("telemetry.distro.version", gcoVar.b);
                for (Map.Entry entry : gcoVar.l.entrySet()) {
                    vb2Var.s((String) entry.getKey(), (String) entry.getValue());
                }
                return Unit.a;
            case 1:
                vd5 vd5Var = (vd5) obj;
                vd5Var.getClass();
                evw[] evwVarArr = (evw[]) CollectionsKt.s0(a.c((evw) gcoVar.u.getValue()), CollectionsKt.M0(gcoVar.o)).toArray(new evw[0]);
                evw[] evwVarArr2 = (evw[]) Arrays.copyOf(evwVarArr, evwVarArr.length);
                if (evwVarArr2.length == 0) {
                    Log.d("OpenTelemetry", "At least one processor must be provided");
                    return f6n.a;
                }
                List listX = w52.X(evwVarArr2);
                switch (vd5Var.a) {
                    case 0:
                        e0tVar = e0t.n;
                        break;
                    default:
                        e0tVar = e0t.n;
                        break;
                }
                return new ol5(listX, e0tVar);
            default:
                od5 od5Var = (od5) obj;
                od5Var.getClass();
                afj[] afjVarArr = (afj[]) CollectionsKt.s0(a.c((afj) gcoVar.w.getValue()), CollectionsKt.M0(gcoVar.q)).toArray(new afj[0]);
                afj[] afjVarArr2 = (afj[]) Arrays.copyOf(afjVarArr, afjVarArr.length);
                if (afjVarArr2.length == 0) {
                    Log.d("OpenTelemetry", "At least one processor must be provided");
                    return u5n.a;
                }
                List listX2 = w52.X(afjVarArr2);
                switch (od5Var.a) {
                    case 0:
                        e0tVar2 = e0t.n;
                        break;
                    default:
                        e0tVar2 = e0t.n;
                        break;
                }
                return new fl5(listX2, e0tVar2);
        }
    }
}
