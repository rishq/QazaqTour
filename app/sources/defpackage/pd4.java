package defpackage;

import android.view.KeyEvent;
import android.widget.ProgressBar;
import co.datadome.sdk.ChallengeActivity;
import com.qazaqtour.qazaqtour.ui.navigator.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pd4 extends vin {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Illegal instructions before constructor call */
    public pd4(ChallengeActivity challengeActivity, byte b) {
        this.b = b;
        switch (b) {
            case 1:
                Boolean bool = Boolean.TRUE;
                this.c = challengeActivity;
                super(bool);
                break;
            default:
                Boolean bool2 = Boolean.TRUE;
                this.c = challengeActivity;
                super(bool2);
                break;
        }
    }

    @Override // defpackage.vin
    public final void afterChange(dgh dghVar, Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.c;
        dghVar.getClass();
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                ((Boolean) obj).getClass();
                ChallengeActivity challengeActivity = (ChallengeActivity) obj3;
                i94 i94Var = challengeActivity.c;
                if (i94Var != null) {
                    ((ProgressBar) i94Var.d).setVisibility(((Boolean) challengeActivity.m.getValue(challengeActivity, ChallengeActivity.n[1])).booleanValue() & zBooleanValue ? 0 : 8);
                    return;
                } else {
                    Intrinsics.l("binding");
                    throw null;
                }
            case 1:
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                ((Boolean) obj).getClass();
                ChallengeActivity challengeActivity2 = (ChallengeActivity) obj3;
                dgh[] dghVarArr = ChallengeActivity.n;
                challengeActivity2.runOnUiThread(new pd2(!zBooleanValue2, (KeyEvent.Callback) challengeActivity2, (byte) 3));
                return;
            default:
                boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                if (zBooleanValue3 != ((Boolean) obj).booleanValue()) {
                    a aVar = (a) obj3;
                    if (zBooleanValue3) {
                        aVar.L6(jtm.a);
                        return;
                    } else {
                        aVar.L6(ztm.a);
                        return;
                    }
                }
                return;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public pd4(a aVar) {
        this.b = (byte) 2;
        Boolean bool = Boolean.FALSE;
        this.c = aVar;
        super(bool);
    }
}
