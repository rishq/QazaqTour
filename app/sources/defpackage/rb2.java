package defpackage;

import android.content.Context;
import android.widget.Toast;
import com.alltrails.alltrails.ui.contentlist.collablists.invite.InviteInformationModalDialog;
import com.alltrails.alltrails.ui.contentlist.collablists.privacy.PrivateContentsInListModalDialog;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$Other;
import com.alltrails.greylock.infra.environment.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rb2 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ rb2(Object obj, Object obj2, boolean z, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                ((ub2) obj2).c.put((String) obj, Boolean.valueOf(z));
                break;
            case 1:
                Function0 function0 = (Function0) obj2;
                uhl uhlVar = (uhl) obj;
                if (!z) {
                    uhlVar.setValue(Boolean.FALSE);
                    function0.invoke();
                }
                break;
            case 2:
                ((Function1) obj2).invoke(new t37(!z, (bge) obj));
                break;
            case 3:
                InviteInformationModalDialog inviteInformationModalDialog = (InviteInformationModalDialog) obj;
                if (((Boolean) ((uhl) obj2).getValue()).booleanValue() && !z) {
                    inviteInformationModalDialog.V(false, false);
                }
                break;
            case 4:
                ((Function2) obj2).invoke((uhs) obj, Boolean.valueOf(z));
                break;
            case 5:
                Function1 function1 = (Function1) obj2;
                a aVar = (a) obj;
                if (!z) {
                    function1.invoke(new jzm(aVar));
                }
                break;
            case 6:
                Function1 function2 = (Function1) obj2;
                d0n d0nVar = (d0n) obj;
                if (!z) {
                    function2.invoke(new jzm(new NetworkEnvironment$Other(d0nVar.a, null, null, null, null, 30, null)));
                }
                break;
            case 7:
                Function1 function3 = (Function1) obj2;
                lxm lxmVar = (lxm) obj;
                if (!z) {
                    function3.invoke(new lzm(lxmVar));
                }
                break;
            case 8:
                ozq ozqVar = (ozq) obj2;
                m1q m1qVar = (m1q) obj;
                if (!z) {
                    ozqVar.f(d2q.b, m1qVar.name(), kzq.Apply);
                }
                break;
            case 9:
                PrivateContentsInListModalDialog privateContentsInListModalDialog = (PrivateContentsInListModalDialog) obj;
                if (((Boolean) ((uhl) obj2).getValue()).booleanValue() && !z) {
                    privateContentsInListModalDialog.V(false, false);
                }
                break;
            case 10:
                vh7 vh7Var = (vh7) obj2;
                uhl uhlVar2 = (uhl) obj;
                if (z) {
                    uhlVar2.setValue(vh7Var);
                }
                break;
            case 11:
                Function1 function4 = (Function1) obj2;
                ykt yktVar = (ykt) obj;
                if (!z) {
                    cot cotVar = yktVar.v;
                    function4.invoke(new glt(cotVar.c, cotVar.d));
                }
                break;
            case 12:
                Context context = (Context) obj2;
                Function1 function5 = (Function1) obj;
                if (z) {
                    Toast.makeText(context, "Mocked upgrades are enabled. Cannot open Purchase Sandbox.", 0).show();
                } else {
                    function5.invoke(jvm.INSTANCE);
                }
                break;
            default:
                Function1 function6 = (Function1) obj2;
                sjx sjxVar = (sjx) obj;
                if (!z) {
                    function6.invoke(sjxVar);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ rb2(Object obj, boolean z, Object obj2, byte b) {
        this.b = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
    }

    public /* synthetic */ rb2(boolean z, Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = z;
        this.d = obj;
        this.e = obj2;
    }
}
