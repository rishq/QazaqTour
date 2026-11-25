package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import io.ktor.utils.io.ByteChannelKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wh3 extends m7 {
    public final /* synthetic */ ai3 e;

    public wh3(ai3 ai3Var) {
        this.e = ai3Var;
    }

    @Override // defpackage.m7
    public final void d(View view, b8 b8Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = b8Var.a;
        this.b.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        if (!this.e.l) {
            accessibilityNodeInfo.setDismissable(false);
        } else {
            b8Var.a(ByteChannelKt.CHANNEL_MAX_SIZE);
            accessibilityNodeInfo.setDismissable(true);
        }
    }

    @Override // defpackage.m7
    public final boolean g(View view, int i, Bundle bundle) {
        if (i == 1048576) {
            ai3 ai3Var = this.e;
            if (ai3Var.l) {
                ai3Var.cancel();
                return true;
            }
        }
        return super.g(view, i, bundle);
    }
}
