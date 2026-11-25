package defpackage;

import com.qazaqtour.qazaqtour.ui.observations.ObservationsActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lvn implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ObservationsActivity c;

    public /* synthetic */ lvn(ObservationsActivity observationsActivity, byte b) {
        this.b = b;
        this.c = observationsActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ObservationsActivity observationsActivity = this.c;
        switch (b) {
            case 0:
                return observationsActivity.getViewModelStore();
            case 1:
                return observationsActivity.getDefaultViewModelCreationExtras();
            case 2:
                return observationsActivity.getViewModelStore();
            case 3:
                return observationsActivity.getDefaultViewModelCreationExtras();
            case 4:
                return observationsActivity.getViewModelStore();
            case 5:
                return observationsActivity.getDefaultViewModelCreationExtras();
            case 6:
                return observationsActivity.getViewModelStore();
            default:
                return observationsActivity.getDefaultViewModelCreationExtras();
        }
    }
}
