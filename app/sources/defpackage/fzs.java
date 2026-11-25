package defpackage;

import com.google.firebase.perf.config.RemoteConfigManager;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class fzs implements l7o, b5o {
    public final /* synthetic */ RemoteConfigManager b;

    public /* synthetic */ fzs(RemoteConfigManager remoteConfigManager) {
        this.b = remoteConfigManager;
    }

    @Override // defpackage.l7o
    public void onSuccess(Object obj) {
        this.b.lambda$triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch$0((Boolean) obj);
    }

    @Override // defpackage.b5o
    public void p(Exception exc) {
        this.b.lambda$triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch$1(exc);
    }
}
