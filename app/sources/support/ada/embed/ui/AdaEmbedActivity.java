package support.ada.embed.ui;

import android.content.Intent;
import android.os.Bundle;
import defpackage.gp;
import defpackage.k530;
import defpackage.kp;
import defpackage.mk1;
import defpackage.xwc;
import kotlin.jvm.internal.Intrinsics;
import support.ada.embed.widget.AdaEmbedView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class AdaEmbedActivity extends mk1 {
    public AdaEmbedView c;
    public xwc d;

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        xwc xwcVar = this.d;
        if (xwcVar != null) {
            xwcVar.a(i, i2, intent);
        }
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AdaEmbedView.Settings settings = (AdaEmbedView.Settings) getIntent().getParcelableExtra("EXTRA_SETTINGS");
        if (settings == null) {
            k530.l("Settings must not be null!");
            return;
        }
        AdaEmbedView adaEmbedView = new AdaEmbedView(this, null);
        adaEmbedView.b(settings);
        this.c = adaEmbedView;
        setContentView(adaEmbedView);
        AdaEmbedView adaEmbedView2 = this.c;
        if (adaEmbedView2 != null) {
            adaEmbedView2.setFilePickerCallback(new gp(this, (byte) 0));
        } else {
            Intrinsics.l("adaView");
            throw null;
        }
    }

    @Override // defpackage.mk1, androidx.fragment.app.q, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        xwc xwcVar = this.d;
        if (xwcVar != null) {
            kp kpVar = xwcVar.b;
            if (kpVar != null) {
                kpVar.a.onReceiveValue(null);
            }
            xwcVar.b = null;
        }
        this.d = null;
    }
}
