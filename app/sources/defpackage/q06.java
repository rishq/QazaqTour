package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.y;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localponent.ConfirmationDialogFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q06 {
    public final y a;
    public final Context b;

    public q06(Context context, y yVar) {
        yVar.getClass();
        context.getClass();
        this.a = yVar;
        this.b = context;
    }

    public static void a(q06 q06Var, String str, String str2, String str3) {
        q06Var.getClass();
        str2.getClass();
        str3.getClass();
        ConfirmationDialogFragment confirmationDialogFragment = new ConfirmationDialogFragment();
        Bundle bundle = new Bundle(5);
        bundle.putInt("KEY_CONFIRMATION_ACTION_CODE", Level.TRACE_INT);
        confirmationDialogFragment.setArguments(bundle);
        confirmationDialogFragment.g0(str2);
        confirmationDialogFragment.c0(str3);
        confirmationDialogFragment.f0(q06Var.b.getString(R.string.button_ok));
        try {
            confirmationDialogFragment.b0(q06Var.a, "ConfirmationDialogFragment");
        } catch (IllegalStateException e) {
            y.i(str, "Unable to display error: ".concat(str3), e);
        }
    }
}
