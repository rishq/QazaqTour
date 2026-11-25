package defpackage;

import android.webkit.ValueCallback;
import co.datadome.sdk.ChallengeActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nd4 implements ValueCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nd4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                dgh[] dghVarArr = ChallengeActivity.n;
                ((ChallengeActivity) obj2).s();
                break;
            case 1:
                dgh[] dghVarArr2 = ChallengeActivity.n;
                ((ChallengeActivity) obj2).s();
                break;
            default:
                ((md4) obj2).onReceiveValue(Boolean.TRUE);
                break;
        }
    }
}
