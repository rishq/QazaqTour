package defpackage;

import android.view.View;
import com.braze.ui.inappmessage.DefaultInAppMessageViewWrapper;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class vn8 implements View.OnClickListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ DefaultInAppMessageViewWrapper c;

    public /* synthetic */ vn8(DefaultInAppMessageViewWrapper defaultInAppMessageViewWrapper, byte b) {
        this.b = b;
        this.c = defaultInAppMessageViewWrapper;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.b;
        DefaultInAppMessageViewWrapper defaultInAppMessageViewWrapper = this.c;
        switch (b) {
            case 0:
                DefaultInAppMessageViewWrapper.m78createClickListener$lambda2(defaultInAppMessageViewWrapper, view);
                break;
            default:
                DefaultInAppMessageViewWrapper.m77createButtonClickListener$lambda4(defaultInAppMessageViewWrapper, view);
                break;
        }
    }
}
