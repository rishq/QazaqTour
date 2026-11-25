package defpackage;

import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsConfirmationDialogFragment;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y2k extends v4e implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MapOptionsConfirmationDialogFragment.Parameters parameters = (MapOptionsConfirmationDialogFragment.Parameters) obj;
        parameters.getClass();
        ((j) this.receiver).getClass();
        if ((parameters instanceof MapOptionsConfirmationDialogFragment.Parameters.CancelMapDownload) || (parameters instanceof MapOptionsConfirmationDialogFragment.Parameters.DeleteMapDownload) || (parameters instanceof MapOptionsConfirmationDialogFragment.Parameters.CancelParkDownload) || (parameters instanceof MapOptionsConfirmationDialogFragment.Parameters.DeleteParkDownload) || (parameters instanceof MapOptionsConfirmationDialogFragment.Parameters.CancelAreaDownload) || (parameters instanceof MapOptionsConfirmationDialogFragment.Parameters.DeleteAreaDownload)) {
            return Unit.a;
        }
        k530.a();
        return null;
    }
}
