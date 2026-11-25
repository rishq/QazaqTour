package defpackage;

import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.data.a;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fr3 implements w88 {
    public final /* synthetic */ byte a;

    public /* synthetic */ fr3(byte b) {
        this.a = b;
    }

    @Override // defpackage.w88
    public final Class a() {
        switch (this.a) {
            case 0:
                return ByteBuffer.class;
            case 1:
                throw new UnsupportedOperationException("Not implemented");
            default:
                return ParcelFileDescriptor.class;
        }
    }

    @Override // defpackage.w88
    public final x88 b(Object obj) {
        switch (this.a) {
            case 0:
                return new pxm((ByteBuffer) obj);
            case 1:
                y88 y88Var = new y88();
                y88Var.b = obj;
                return y88Var;
            default:
                return new a((ParcelFileDescriptor) obj);
        }
    }
}
