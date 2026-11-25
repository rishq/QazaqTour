package defpackage;

import android.os.Bundle;
import com.alltrails.infra.permissions.android.PermissionDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kwp implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ PermissionDialog c;

    public /* synthetic */ kwp(PermissionDialog permissionDialog, byte b) {
        this.b = b;
        this.c = permissionDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String string;
        String string2;
        byte b = this.b;
        PermissionDialog permissionDialog = this.c;
        switch (b) {
            case 0:
                Bundle arguments = permissionDialog.getArguments();
                if (arguments == null || (string = arguments.getString("PermissionDialog.ArgKeys.Title")) == null) {
                    k530.f("No title provided");
                } else {
                    Bundle arguments2 = permissionDialog.getArguments();
                    if (arguments2 != null && (string2 = arguments2.getString("PermissionDialog.ArgKeys.Description")) != null) {
                        Bundle arguments3 = permissionDialog.getArguments();
                        String string3 = arguments3 != null ? arguments3.getString("PermissionDialog.ArgKeys.PrimaryButton") : null;
                        Bundle arguments4 = permissionDialog.getArguments();
                        return new vyr(string, string2, string3, arguments4 != null ? arguments4.getString("PermissionDialog.ArgKeys.SecondaryButton") : null);
                    }
                    k530.f("No description provided");
                }
                return null;
            case 1:
                permissionDialog.s.invoke();
                permissionDialog.V(false, false);
                return Unit.a;
            default:
                permissionDialog.t.invoke();
                permissionDialog.V(false, false);
                return Unit.a;
        }
    }
}
