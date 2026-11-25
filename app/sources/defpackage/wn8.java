package defpackage;

import android.view.View;
import com.braze.ui.inappmessage.DefaultInAppMessageViewWrapper;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class wn8 implements View.OnClickListener {
    public final /* synthetic */ byte b = 0;

    public /* synthetic */ wn8() {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.b) {
            case 0:
                DefaultInAppMessageViewWrapper.m79createCloseInAppMessageClickListener$lambda5(view);
                break;
        }
    }

    public /* synthetic */ wn8(br20 br20Var, us20 us20Var) {
    }

    private final void b(View view) {
    }
}
