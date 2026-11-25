package defpackage;

import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class b4d implements dor {
    public final /* synthetic */ byte a;

    public /* synthetic */ b4d(m930 m930Var, byte b) {
        this.a = b;
    }

    @Override // defpackage.eor
    public final Object get() {
        switch (this.a) {
            case 0:
                ws5 ws5VarE = ws5.e();
                cn3.C(ws5VarE, "Cannot return null from a non-@Nullable @Provides method");
                return ws5VarE;
            case 1:
                RemoteConfigManager remoteConfigManager = RemoteConfigManager.getInstance();
                cn3.C(remoteConfigManager, "Cannot return null from a non-@Nullable @Provides method");
                return remoteConfigManager;
            default:
                SessionManager sessionManager = SessionManager.getInstance();
                cn3.C(sessionManager, "Cannot return null from a non-@Nullable @Provides method");
                return sessionManager;
        }
    }
}
