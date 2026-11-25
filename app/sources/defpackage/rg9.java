package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rg9 implements v6l {
    public final /* synthetic */ byte a;
    public final Context b;

    public /* synthetic */ rg9(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // defpackage.v6l
    public final u6l a(pl40 pl40Var) {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return new x62(context, this);
            case 1:
                return new x62(context, this);
            case 2:
                return new x62(context, this);
            case 3:
                return new qrk(context, (byte) 0);
            case 4:
                return new qrk(context, (byte) 1);
            case 5:
                return new qrk(context, (byte) 2);
            case 6:
                return new x62(context, pl40Var.b(Integer.class, AssetFileDescriptor.class));
            default:
                return new x62(context, pl40Var.b(Integer.class, InputStream.class));
        }
    }
}
