package defpackage;

import android.app.Activity;
import androidx.fragment.app.q;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class izw {
    public final /* synthetic */ jzw a;

    public izw(jzw jzwVar) {
        this.a = jzwVar;
    }

    public final void a(WeakReference weakReference) {
        weakReference.getClass();
        Activity activity = (Activity) weakReference.get();
        boolean z = activity instanceof q;
        jzw jzwVar = this.a;
        tfj tfjVar = jzwVar.d;
        if (z) {
            tfj.i(tfjVar, "SprigPlatformDelegate", "Sprig: Identified active Activity " + activity, null, 12);
            jzwVar.f = new WeakReference(activity);
            return;
        }
        tfj.h(tfjVar, "SprigPlatformDelegate", "Sprig: " + activity + " Activity unusable for Sprig since it is not a FragmentActivity", null, null, null, 28);
    }
}
