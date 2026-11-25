package defpackage;

import androidx.fragment.app.Fragment;
import com.qazaqtour.infra.permissions.android.PermissionDialog;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lwp {
    public static xh a(mk1 mk1Var, Function0 function0, Function0 function1) {
        return new xh("PermissionDialog", mk1Var, new gsn((byte) 27), new sxn(1, PermissionDialog.v, lwp.class, "newInstance", "newInstance(Lcom/qazaqtour/qazaqtour/permissions/RationaleDialogContent$Text;)Lcom/qazaqtour/infra/permissions/android/PermissionDialog;", 0, (byte) 27), new j6f(function0, function1, (byte) 1));
    }

    public static xh b(Fragment fragment, Function0 function0, Function0 function1) {
        fragment.getClass();
        return new xh("PermissionDialog", fragment, new gsn((byte) 28), new sxn(1, PermissionDialog.v, lwp.class, "newInstance", "newInstance(Lcom/qazaqtour/qazaqtour/permissions/RationaleDialogContent$Text;)Lcom/qazaqtour/infra/permissions/android/PermissionDialog;", 0, (byte) 26), new j6f(function0, function1, (byte) 2));
    }

    public static PermissionDialog c(vyr vyrVar) {
        PermissionDialog permissionDialog = new PermissionDialog();
        permissionDialog.setArguments(ut3.X(new Pair("PermissionDialog.ArgKeys.Title", vyrVar.a), new Pair("PermissionDialog.ArgKeys.Description", vyrVar.b), new Pair("PermissionDialog.ArgKeys.PrimaryButton", vyrVar.c), new Pair("PermissionDialog.ArgKeys.SecondaryButton", vyrVar.d)));
        return permissionDialog;
    }
}
