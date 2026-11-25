package defpackage;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.alltrails.alltrails.R;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qk40 extends f000 {
    public final Map f;
    public final Activity g;

    public qk40(gt40 gt40Var, Map map) {
        super(gt40Var, "storePicture", (byte) 12);
        this.f = map;
        this.g = gt40Var.e();
    }

    @Override // defpackage.f000, defpackage.rr30
    public final void g() {
        Activity activity = this.g;
        if (activity == null) {
            O("Activity context is not available");
            return;
        }
        g470 g470Var = g470.A;
        m170 m170Var = g470Var.c;
        if (!((Boolean) zs40.b(activity, new pa40((byte) 0))).booleanValue() || va30.a(activity).a.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            O("Feature is not supported by the device.");
            return;
        }
        String str = (String) this.f.get("iurl");
        if (TextUtils.isEmpty(str)) {
            O("Image url cannot be empty.");
            return;
        }
        if (!URLUtil.isValidUrl(str)) {
            O("Invalid image url: ".concat(String.valueOf(str)));
            return;
        }
        String lastPathSegment = Uri.parse(str).getLastPathSegment();
        if (TextUtils.isEmpty(lastPathSegment) || !lastPathSegment.matches("([^\\s]+(\\.(?i)(jpg|png|gif|bmp|webp))$)")) {
            O("Image type not recognized: ".concat(String.valueOf(lastPathSegment)));
            return;
        }
        Resources resourcesB = g470Var.g.b();
        AlertDialog.Builder builderJ = m170.j(activity);
        builderJ.setTitle(resourcesB != null ? resourcesB.getString(R.string.s1) : "Save image");
        builderJ.setMessage(resourcesB != null ? resourcesB.getString(R.string.s2) : "Allow Ad to store image in Picture gallery?");
        builderJ.setPositiveButton(resourcesB != null ? resourcesB.getString(R.string.s3) : "Accept", new df50(this, str, lastPathSegment));
        builderJ.setNegativeButton(resourcesB != null ? resourcesB.getString(R.string.s4) : "Decline", new umi(this, (byte) 4));
        builderJ.create().show();
    }
}
