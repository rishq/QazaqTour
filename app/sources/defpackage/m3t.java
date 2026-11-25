package defpackage;

import com.alltrails.report.conditions.ui.ReportConditionsActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class m3t extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ ReportConditionsActivity i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m3t(ReportConditionsActivity reportConditionsActivity, byte b) {
        super(0);
        this.h = b;
        this.i = reportConditionsActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        ReportConditionsActivity reportConditionsActivity = this.i;
        switch (b) {
            case 0:
                return reportConditionsActivity.getViewModelStore();
            default:
                return reportConditionsActivity.getDefaultViewModelCreationExtras();
        }
    }
}
