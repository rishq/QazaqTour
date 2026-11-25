package defpackage;

import android.view.KeyEvent;
import android.webkit.ValueCallback;
import co.datadome.sdk.ChallengeActivity;
import co.datadome.sdk.DataDomeUtils;
import co.datadome.sdk.DataDomeWebView;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class md4 implements ValueCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ Serializable c;

    public /* synthetic */ md4(KeyEvent.Callback callback, Serializable serializable, byte b) {
        this.a = b;
        this.b = callback;
        this.c = serializable;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        String str;
        nd4 nd4Var;
        byte b = this.a;
        Serializable serializable = this.c;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                ChallengeActivity challengeActivity = (ChallengeActivity) callback;
                ArrayList arrayList = (ArrayList) serializable;
                dgh[] dghVarArr = ChallengeActivity.n;
                if (challengeActivity.h) {
                    str = challengeActivity.i;
                    nd4Var = new nd4(challengeActivity, (byte) 0);
                } else {
                    str = challengeActivity.d;
                    nd4Var = new nd4(challengeActivity, (byte) 1);
                }
                DataDomeUtils.d(str, arrayList, nd4Var);
                break;
            default:
                DataDomeWebView.a((DataDomeWebView) callback, (String) serializable);
                break;
        }
    }
}
