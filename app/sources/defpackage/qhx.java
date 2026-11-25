package defpackage;

import android.content.Context;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.contentlist.collablists.alert.CollabListUiAlertParameters;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qhx {
    public final Context a;
    public final q810 b;

    public qhx(Context context, q810 q810Var) {
        q810Var.getClass();
        this.a = context;
        this.b = q810Var;
    }

    public final void a(ohx ohxVar, boolean z) {
        c810 b810Var;
        int i;
        int i2;
        boolean z2 = ohxVar instanceof mhx;
        Context context = this.a;
        if (z2) {
            mhx mhxVar = (mhx) ohxVar;
            it4 it4Var = mhxVar.b;
            ay ayVar = it4Var.c;
            int[] iArr = phx.a;
            int i3 = iArr[ayVar.ordinal()];
            if (i3 == 1) {
                i = R.drawable.illustration_denali_sign;
            } else if (i3 == 2 || i3 == 3) {
                i = R.drawable.illustration_denali_flower;
            } else {
                if (i3 != 4 && i3 != 5) {
                    k530.a();
                    return;
                }
                i = R.drawable.illustration_denali_binoculars;
            }
            String str = it4Var.a;
            ay ayVar2 = it4Var.c;
            String str2 = it4Var.b;
            int i4 = iArr[ayVar2.ordinal()];
            if (i4 == 1 || i4 == 2) {
                i2 = R.string.collab_list_private_content_dialog_confirm;
            } else if (i4 != 3) {
                if (i4 != 4 && i4 != 5) {
                    k530.a();
                    return;
                }
                i2 = R.string.collab_list_private_content_dialog_confirm;
            } else {
                i2 = R.string.collab_list_alert_dialog_list_joined_cta;
            }
            String string = context.getString(i2);
            string.getClass();
            b810Var = new z710(i, str, str2, string, new CollabListUiAlertParameters(mhxVar.a, ayVar2));
        } else {
            if (!(ohxVar instanceof nhx)) {
                k530.a();
                return;
            }
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.I;
            String string2 = context.getString(R.string.collab_list_list_not_available_toast_text);
            string2.getClass();
            b810Var = new b810(bx8Var, string2, a810.Info, null, null, 242);
        }
        this.b.a(z ? wu4.b : yu4.b, b810Var);
    }
}
