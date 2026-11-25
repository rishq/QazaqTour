package defpackage;

import com.qazaqtour.outdoor.lens.ui.OutdoorLensActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jdo extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ OutdoorLensActivity i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jdo(OutdoorLensActivity outdoorLensActivity, byte b) {
        super(0);
        this.h = b;
        this.i = outdoorLensActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        OutdoorLensActivity outdoorLensActivity = this.i;
        switch (b) {
            case 0:
                return outdoorLensActivity.getViewModelStore();
            case 1:
                return outdoorLensActivity.getDefaultViewModelCreationExtras();
            case 2:
                return outdoorLensActivity.getViewModelStore();
            case 3:
                return outdoorLensActivity.getDefaultViewModelCreationExtras();
            case 4:
                return outdoorLensActivity.getViewModelStore();
            case 5:
                return outdoorLensActivity.getDefaultViewModelCreationExtras();
            case 6:
                return outdoorLensActivity.getViewModelStore();
            case 7:
                return outdoorLensActivity.getDefaultViewModelCreationExtras();
            case 8:
                return outdoorLensActivity.getViewModelStore();
            case 9:
                return outdoorLensActivity.getDefaultViewModelCreationExtras();
            case 10:
                return outdoorLensActivity.getViewModelStore();
            case 11:
                return outdoorLensActivity.getDefaultViewModelCreationExtras();
            case 12:
                return outdoorLensActivity.getViewModelStore();
            default:
                return outdoorLensActivity.getDefaultViewModelCreationExtras();
        }
    }
}
