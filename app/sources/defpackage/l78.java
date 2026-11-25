package defpackage;

import android.app.Fragment;
import android.app.FragmentManager;
import co.datadome.sdk.DataDomeWebView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class l78 extends FragmentManager.FragmentLifecycleCallbacks {
    public final /* synthetic */ DataDomeWebView a;

    public l78(DataDomeWebView dataDomeWebView) {
        this.a = dataDomeWebView;
    }

    @Override // android.app.FragmentManager.FragmentLifecycleCallbacks
    public final void onFragmentPaused(FragmentManager fragmentManager, Fragment fragment) {
        super.onFragmentPaused(fragmentManager, fragment);
        DataDomeWebView dataDomeWebView = this.a;
        String str = dataDomeWebView.e;
        str.getClass();
        dataDomeWebView.e(str);
    }

    @Override // android.app.FragmentManager.FragmentLifecycleCallbacks
    public final void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
        super.onFragmentResumed(fragmentManager, fragment);
        DataDomeWebView dataDomeWebView = this.a;
        String str = dataDomeWebView.e;
        str.getClass();
        dataDomeWebView.e(str);
    }
}
