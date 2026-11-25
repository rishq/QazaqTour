package defpackage;

import com.alltrails.alltrails.ui.navigator.NavigatorActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x1m implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ NavigatorActivity c;

    public /* synthetic */ x1m(NavigatorActivity navigatorActivity, byte b) {
        this.b = b;
        this.c = navigatorActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        NavigatorActivity navigatorActivity = this.c;
        switch (b) {
            case 0:
                return navigatorActivity.getViewModelStore();
            case 1:
                return navigatorActivity.getDefaultViewModelCreationExtras();
            case 2:
                return navigatorActivity.getViewModelStore();
            default:
                return navigatorActivity.getDefaultViewModelCreationExtras();
        }
    }
}
