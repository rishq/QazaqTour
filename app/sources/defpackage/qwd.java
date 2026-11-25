package defpackage;

import android.os.Bundle;
import android.util.Log;
import androidx.fragment.app.y;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qwd implements f8i {
    public final /* synthetic */ ryd b;
    public final /* synthetic */ m7i c;
    public final /* synthetic */ y d;

    public qwd(y yVar, ryd rydVar, m7i m7iVar) {
        this.d = yVar;
        this.b = rydVar;
        this.c = m7iVar;
    }

    @Override // defpackage.f8i
    public final void z4(l8i l8iVar, j7i j7iVar) {
        Bundle bundle;
        y yVar = this.d;
        Map map = yVar.m;
        if (j7iVar == j7i.ON_START && (bundle = (Bundle) map.get("privacy_preference_request")) != null) {
            this.b.d(bundle, "privacy_preference_request");
            map.remove("privacy_preference_request");
            if (y.P(2)) {
                Log.v("FragmentManager", "Clearing fragment result with key privacy_preference_request");
            }
        }
        if (j7iVar == j7i.ON_DESTROY) {
            this.c.c(this);
            yVar.n.remove("privacy_preference_request");
        }
    }
}
