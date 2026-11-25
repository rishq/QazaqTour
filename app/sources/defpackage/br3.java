package defpackage;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class br3 implements oat {
    public final /* synthetic */ byte a;
    public final dp9 b;

    public /* synthetic */ br3(dp9 dp9Var, byte b) {
        this.a = b;
        this.b = dp9Var;
    }

    @Override // defpackage.oat
    public final boolean a(Object obj, bbo bboVar) {
        switch (this.a) {
            case 0:
                return true;
            default:
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj;
                String str = Build.MANUFACTURER;
                return (!("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912) && !"robolectric".equals(Build.FINGERPRINT);
        }
    }

    @Override // defpackage.oat
    public final iat b(Object obj, int i, int i2, bbo bboVar) {
        switch (this.a) {
            case 0:
                dp9 dp9Var = this.b;
                return dp9Var.a(new tuc((ByteBuffer) obj, dp9Var.d, dp9Var.c), i, i2, bboVar, dp9.k);
            default:
                dp9 dp9Var2 = this.b;
                return dp9Var2.a(new vge((ParcelFileDescriptor) obj, dp9Var2.d, dp9Var2.c), i, i2, bboVar, dp9.k);
        }
    }
}
