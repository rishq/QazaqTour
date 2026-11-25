package defpackage;

import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsConfirmationDialogFragment;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.e;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.f;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.g;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.h;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.i;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.j;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x2k extends v4e implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MapOptionsConfirmationDialogFragment.Parameters parameters = (MapOptionsConfirmationDialogFragment.Parameters) obj;
        parameters.getClass();
        j jVar = (j) this.receiver;
        jVar.getClass();
        if (parameters instanceof MapOptionsConfirmationDialogFragment.Parameters.DeleteMapDownload) {
            ln1.f0(a930.G(jVar), null, null, new e(jVar, parameters, null), 3);
        } else if (parameters instanceof MapOptionsConfirmationDialogFragment.Parameters.CancelMapDownload) {
            ln1.f0(a930.G(jVar), null, null, new f(jVar, parameters, null), 3);
        } else if (parameters instanceof MapOptionsConfirmationDialogFragment.Parameters.CancelParkDownload) {
            ln1.f0(a930.G(jVar), null, null, new g(jVar, parameters, null), 3);
        } else if (parameters instanceof MapOptionsConfirmationDialogFragment.Parameters.DeleteParkDownload) {
            ln1.f0(a930.G(jVar), null, null, new h(jVar, parameters, null), 3);
        } else if (parameters instanceof MapOptionsConfirmationDialogFragment.Parameters.CancelAreaDownload) {
            jVar.B6();
            Unit unit = Unit.a;
        } else {
            if (!(parameters instanceof MapOptionsConfirmationDialogFragment.Parameters.DeleteAreaDownload)) {
                k530.a();
                return null;
            }
            ArrayList arrayList = ((MapOptionsConfirmationDialogFragment.Parameters.DeleteAreaDownload) parameters).b;
            if (arrayList.size() == 1) {
                s4j s4jVar = new s4j(new gv6(CollectionsKt.U(arrayList), (byte) 2), jVar, (byte) 4);
                pi9 pi9Var = pi9.a;
                ln1.f0(a930.G(jVar), null, null, new i(new s4j(p45.G(s4jVar, yn8.b), jVar, (byte) 5), null), 3);
            } else {
                jVar.B6();
                Unit unit2 = Unit.a;
            }
        }
        return Unit.a;
    }
}
