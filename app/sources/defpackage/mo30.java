package defpackage;

import android.content.Intent;
import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mo30 extends so30 {
    public final /* synthetic */ Intent b;
    public final /* synthetic */ Fragment c;
    public final /* synthetic */ int d;

    public mo30(Fragment fragment, Intent intent, int i) {
        this.b = intent;
        this.c = fragment;
        this.d = i;
    }

    @Override // defpackage.so30
    public final void a() {
        Intent intent = this.b;
        if (intent != null) {
            this.c.startActivityForResult(intent, this.d);
        }
    }
}
