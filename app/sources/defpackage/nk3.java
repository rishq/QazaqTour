package defpackage;

import android.view.MotionEvent;
import android.view.View;
import com.alltrails.alltrails.ui.trail.TrailDetailsFragment;
import com.braze.ui.BrazeFeedFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class nk3 implements View.OnTouchListener {
    public final /* synthetic */ byte b;

    public /* synthetic */ nk3(byte b) {
        this.b = b;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.b) {
            case 0:
                return BrazeFeedFragment.lambda$onViewCreated$1(view, motionEvent);
            case 1:
                wtz wtzVar = TrailDetailsFragment.A2;
                return true;
            default:
                if (view.hasFocus()) {
                    return false;
                }
                view.requestFocus();
                return false;
        }
    }
}
