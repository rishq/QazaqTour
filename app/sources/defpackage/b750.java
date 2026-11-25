package defpackage;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.client.zzr;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class b750 {
    public final i950 a;
    public final t850 b;
    public a750 c = null;

    public b750(i950 i950Var, t850 t850Var) {
        this.a = i950Var;
        this.b = t850Var;
    }

    public static final int b(Context context, int i, String str) {
        try {
            i = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
        }
        sp50 sp50Var = ua40.f.a;
        return sp50.n(i, context);
    }

    public final View a(FrameLayout frameLayout, WindowManager windowManager) {
        gt40 gt40VarA = this.a.a(zzr.e0(), null, null);
        gt40VarA.K().setVisibility(4);
        gt40VarA.K().setContentDescription("policy_validator");
        gt40VarA.c1("/sendMessageToSdk", new we40(this, (byte) 7));
        gt40VarA.c1("/hideValidatorOverlay", new z650(this, windowManager, frameLayout));
        gt40VarA.c1("/open", new vf40(null, null, null, null, null));
        WeakReference weakReference = new WeakReference(gt40VarA);
        z650 z650Var = new z650(this, frameLayout, windowManager);
        t850 t850Var = this.b;
        t850Var.c("/loadNativeAdPolicyViolations", new s850(t850Var, weakReference, "/loadNativeAdPolicyViolations", z650Var));
        t850Var.c("/showValidatorOverlay", new s850(t850Var, new WeakReference(gt40VarA), "/showValidatorOverlay", new ze40((byte) 28)));
        return gt40VarA.K();
    }
}
