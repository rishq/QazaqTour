package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import com.canhub.cropper.CropImageActivity;
import com.facebook.login.DeviceAuthDialog;
import com.facebook.login.LoginClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ow6 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ow6(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws Throwable {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ft4 ft4Var = (ft4) obj;
                int i2 = CropImageActivity.j;
                ft4Var.invoke(i == 0 ? pw6.CAMERA : pw6.GALLERY);
                break;
            case 1:
                DeviceAuthDialog deviceAuthDialog = (DeviceAuthDialog) obj;
                View viewD0 = deviceAuthDialog.d0(false);
                Dialog dialog = deviceAuthDialog.m;
                if (dialog != null) {
                    dialog.setContentView(viewD0);
                }
                LoginClient.Request request = deviceAuthDialog.B;
                if (request != null) {
                    deviceAuthDialog.k0(request);
                    break;
                }
                break;
            default:
                ((iyn) ((kyn) obj)).a.invoke();
                dialogInterface.dismiss();
                break;
        }
    }
}
