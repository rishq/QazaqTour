package defpackage;

import com.qazaqtour.qazaqtour.ui.user.contentlist.UserContentListActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ks10 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ UserContentListActivity c;

    public /* synthetic */ ks10(UserContentListActivity userContentListActivity, byte b) {
        this.b = b;
        this.c = userContentListActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        UserContentListActivity userContentListActivity = this.c;
        switch (b) {
            case 0:
                return userContentListActivity.getViewModelStore();
            case 1:
                return userContentListActivity.getDefaultViewModelCreationExtras();
            case 2:
                return userContentListActivity.getViewModelStore();
            case 3:
                return userContentListActivity.getDefaultViewModelCreationExtras();
            case 4:
                return userContentListActivity.getViewModelStore();
            default:
                return userContentListActivity.getDefaultViewModelCreationExtras();
        }
    }
}
