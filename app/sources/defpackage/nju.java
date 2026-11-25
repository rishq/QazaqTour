package defpackage;

import com.qazaqtour.qazaqtour.ui.saved.SavedActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nju implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ SavedActivity c;

    public /* synthetic */ nju(SavedActivity savedActivity, byte b) {
        this.b = b;
        this.c = savedActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        SavedActivity savedActivity = this.c;
        switch (b) {
            case 0:
                int i = SavedActivity.y1;
                if (((Boolean) obj).booleanValue()) {
                    gn.g(savedActivity, null, null, null, 126);
                } else {
                    y.c("SavedActivity", "Map follow unsuccessful. Unable to launch navigator from saved activity", true);
                }
                break;
            default:
                nqu nquVar = (nqu) obj;
                int i2 = SavedActivity.y1;
                nquVar.getClass();
                savedActivity.X().E6(nquVar);
                break;
        }
        return Unit.a;
    }
}
