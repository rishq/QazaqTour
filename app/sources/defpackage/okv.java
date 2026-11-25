package defpackage;

import android.content.Intent;
import androidx.activity.result.ActivityResult;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class okv implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ blv c;

    public /* synthetic */ okv(blv blvVar, byte b) {
        this.b = b;
        this.c = blvVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object value;
        String stringExtra;
        String stringExtra2;
        Object value2;
        byte b = this.b;
        skv skvVar = skv.b;
        switch (b) {
            case 0:
                ActivityResult activityResult = (ActivityResult) obj;
                activityResult.getClass();
                int i = activityResult.b;
                Intent intent = activityResult.c;
                blv blvVar = this.c;
                if (i == -1) {
                    Continuation continuation = null;
                    hfn hfnVar = intent != null ? (hfn) w7.q(intent, "extra:requestToken", hfn.class) : null;
                    String stringExtra3 = intent != null ? intent.getStringExtra("extra:oauthVerifier") : null;
                    blvVar.getClass();
                    ln1.f0(a930.G(blvVar), null, null, new k3v(blvVar, hfnVar, stringExtra3, continuation, (byte) 6), 3);
                } else if (i == 0) {
                    e6x e6xVar = blvVar.m;
                    do {
                        value = e6xVar.getValue();
                        ((clv) value).getClass();
                    } while (!e6xVar.k(value, new clv(skvVar)));
                }
                break;
            case 1:
                ActivityResult activityResult2 = (ActivityResult) obj;
                activityResult2.getClass();
                int i2 = activityResult2.b;
                Intent intent2 = activityResult2.c;
                blv blvVar2 = this.c;
                if (i2 == -1) {
                    Continuation continuation2 = null;
                    String str = (intent2 == null || (stringExtra2 = intent2.getStringExtra("extra:oauth2Code")) == null) ? null : stringExtra2;
                    String str2 = (intent2 == null || (stringExtra = intent2.getStringExtra("extra:callerState")) == null) ? null : stringExtra;
                    blvVar2.getClass();
                    ln1.f0(a930.G(blvVar2), null, null, new k3v(blvVar2, str, str2, continuation2, (byte) 7), 3);
                } else if (i2 == 0) {
                    e6x e6xVar2 = blvVar2.m;
                    do {
                        value2 = e6xVar2.getValue();
                        ((clv) value2).getClass();
                    } while (!e6xVar2.k(value2, new clv(skvVar)));
                }
                break;
            default:
                blv.C6(this.c, "auth token exchange failed", null, 5);
                break;
        }
        return Unit.a;
    }
}
