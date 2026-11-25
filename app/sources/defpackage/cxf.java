package defpackage;

import com.qazaqtour.qazaqtour.ui.homepage.HomepageActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cxf implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ HomepageActivity c;

    public /* synthetic */ cxf(HomepageActivity homepageActivity, byte b) {
        this.b = b;
        this.c = homepageActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        HomepageActivity homepageActivity = this.c;
        switch (b) {
            case 0:
                return homepageActivity.getViewModelStore();
            case 1:
                return homepageActivity.getDefaultViewModelCreationExtras();
            case 2:
                return homepageActivity.getViewModelStore();
            default:
                return homepageActivity.getDefaultViewModelCreationExtras();
        }
    }
}
