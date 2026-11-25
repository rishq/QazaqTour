package defpackage;

import android.content.Context;
import android.content.Intent;
import com.qazaqtour.qazaqtour.ui.authentication.AuthActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class of2 implements q9w {
    public final Intent a(Context context, ol2 ol2Var) {
        context.getClass();
        ol2Var.getClass();
        Intent intent = new Intent(context, (Class<?>) AuthActivity.class);
        t8h t8hVar = u8h.d;
        try {
            t8hVar.getClass();
            intent.putExtra("AuthenticationTriggerKey", t8hVar.c(ol2.Companion.serializer(), ol2Var)).getClass();
        } catch (Exception unused) {
        }
        intent.setFlags(268468224);
        return intent;
    }

    public final void b(Context context, ol2 ol2Var) {
        context.getClass();
        ol2Var.getClass();
        context.startActivity(a(context, ol2Var));
    }
}
