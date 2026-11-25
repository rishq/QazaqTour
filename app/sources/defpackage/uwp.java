package defpackage;

import android.os.Bundle;
import com.qazaqtour.infra.permissions.android.PermissionPrePromptDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class uwp implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ PermissionPrePromptDialog c;

    public /* synthetic */ uwp(PermissionPrePromptDialog permissionPrePromptDialog, byte b) {
        this.b = b;
        this.c = permissionPrePromptDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        PermissionPrePromptDialog permissionPrePromptDialog = this.c;
        switch (b) {
            case 0:
                permissionPrePromptDialog.s.invoke(Boolean.TRUE);
                permissionPrePromptDialog.V(false, false);
                return Unit.a;
            case 1:
                permissionPrePromptDialog.V(false, false);
                permissionPrePromptDialog.s.invoke(Boolean.FALSE);
                return Unit.a;
            default:
                Bundle arguments = permissionPrePromptDialog.getArguments();
                if (arguments != null) {
                    int i = arguments.getInt("PermissionPrePromptDialog.ArgKeys.Title");
                    Bundle arguments2 = permissionPrePromptDialog.getArguments();
                    if (arguments2 != null) {
                        int i2 = arguments2.getInt("PermissionPrePromptDialog.ArgKeys.Description");
                        Bundle arguments3 = permissionPrePromptDialog.getArguments();
                        if (arguments3 != null) {
                            int i3 = arguments3.getInt("PermissionPrePromptDialog.ArgKeys.Icon");
                            Bundle arguments4 = permissionPrePromptDialog.getArguments();
                            if (arguments4 != null) {
                                int i4 = arguments4.getInt("PermissionPrePromptDialog.ArgKeys.PrimaryButtonText");
                                Bundle arguments5 = permissionPrePromptDialog.getArguments();
                                if (arguments5 != null) {
                                    return new uyr(i, i2, i3, i4, arguments5.getInt("PermissionPrePromptDialog.ArgKeys.SecondaryButtonText"));
                                }
                                k530.f("No Secondary button text provided");
                            } else {
                                k530.f("No prompt primary button text provided");
                            }
                        } else {
                            k530.f("No prompt icon provided");
                        }
                    } else {
                        k530.f("No prompt description provided");
                    }
                } else {
                    k530.f("No prompt title provided");
                }
                return null;
        }
    }
}
