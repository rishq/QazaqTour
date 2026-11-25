package defpackage;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wat implements v6l {
    public final /* synthetic */ byte a;
    public final Resources b;

    public /* synthetic */ wat(Resources resources, byte b) {
        this.a = b;
        this.b = resources;
    }

    @Override // defpackage.v6l
    public final u6l a(pl40 pl40Var) {
        byte b = this.a;
        Resources resources = this.b;
        switch (b) {
            case 0:
                return new x62(resources, pl40Var.b(Uri.class, AssetFileDescriptor.class));
            case 1:
                return new x62(resources, pl40Var.b(Uri.class, InputStream.class));
            default:
                return new x62(resources, ob10.b);
        }
    }
}
