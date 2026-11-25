package defpackage;

import android.os.Bundle;
import com.alltrails.alltrails.ui.sharing.MapShareFragment;
import java.io.Serializable;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yak implements ryd, nyq {
    public final /* synthetic */ MapShareFragment b;

    public /* synthetic */ yak(MapShareFragment mapShareFragment) {
        this.b = mapShareFragment;
    }

    @Override // defpackage.ryd
    public void d(Bundle bundle, String str) {
        int i = MapShareFragment.E;
        bundle.getClass();
        Serializable serializable = bundle.getSerializable("privacy_preference_result");
        r6r r6rVar = serializable instanceof r6r ? (r6r) serializable : null;
        MapShareFragment mapShareFragment = this.b;
        if (r6rVar != null) {
            y.a("MapShareFragment", "User updated privacy level for " + tos.a.b(r6rVar.d.getClass()).A() + " to " + r6rVar.c);
            ln1.f0(vbh.B(mapShareFragment.getLifecycle()), null, null, new v3k(mapShareFragment, r6rVar, (Continuation) null, (byte) 15), 3);
        }
        mapShareFragment.l0();
    }

    @Override // defpackage.nyq
    public boolean test(Object obj) {
        kfk kfkVar = (kfk) obj;
        int i = MapShareFragment.E;
        kfkVar.getClass();
        return kfkVar.b == this.b.x;
    }
}
