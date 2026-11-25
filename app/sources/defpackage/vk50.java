package defpackage;

import android.os.Build;
import android.os.ext.SdkExtensions;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vk50 implements nm50 {
    public final Integer a;

    public vk50(Integer num) {
        this.a = num;
    }

    public static vk50 b(VersionInfoParcel versionInfoParcel) {
        qa40 qa40Var = xa40.H9;
        qb40 qb40Var = qb40.d;
        wa40 wa40Var = qb40Var.c;
        wa40 wa40Var2 = qb40Var.c;
        if (!((Boolean) wa40Var.a(qa40Var)).booleanValue()) {
            return new vk50(null);
        }
        m170 m170Var = g470.A.c;
        int extensionVersion = 0;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && SdkExtensions.getExtensionVersion(30) > 3) {
                extensionVersion = SdkExtensions.getExtensionVersion(1000000);
            } else if (((Boolean) wa40Var2.a(xa40.K9)).booleanValue() && versionInfoParcel.d >= ((Integer) wa40Var2.a(xa40.J9)).intValue() && i >= 31 && SdkExtensions.getExtensionVersion(31) >= 9) {
                extensionVersion = SdkExtensions.getExtensionVersion(31);
            }
        } catch (Exception e) {
            g470.A.g.h("AdUtil.getAdServicesExtensionVersion", e);
        }
        return new vk50(Integer.valueOf(extensionVersion));
    }

    @Override // defpackage.nm50
    public final /* bridge */ /* synthetic */ void c(Object obj) {
        k050 k050Var = (k050) obj;
        Integer num = this.a;
        if (num != null) {
            k050Var.a.putInt("aos", num.intValue());
        }
    }

    @Override // defpackage.nm50
    public final /* synthetic */ void a(Object obj) {
    }
}
