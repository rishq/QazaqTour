package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import com.google.firebase.perf.FirebasePerfRegistrar;
import com.google.firebase.remoteconfig.RemoteConfigRegistrar;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gn8 implements sg5 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ftr c;

    public /* synthetic */ gn8(ftr ftrVar, byte b) {
        this.b = b;
        this.c = ftrVar;
    }

    @Override // defpackage.sg5
    public final Object j(lxc lxcVar) {
        byte b = this.b;
        ftr ftrVar = this.c;
        switch (b) {
            case 0:
                return new hn8((Context) lxcVar.get(Context.class), ((a3d) lxcVar.get(a3d.class)).d(), lxcVar.d(ftr.a(vlf.class)), lxcVar.e(js8.class), (Executor) lxcVar.c(ftrVar));
            case 1:
                return FirebaseMessagingRegistrar.lambda$getComponents$0(ftrVar, lxcVar);
            case 2:
                return FirebasePerfRegistrar.lambda$getComponents$0(ftrVar, lxcVar);
            default:
                return RemoteConfigRegistrar.lambda$getComponents$0(ftrVar, lxcVar);
        }
    }
}
