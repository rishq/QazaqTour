package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.File;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class u62 implements bvc {
    public final /* synthetic */ byte a;

    public /* synthetic */ u62(byte b) {
        this.a = b;
    }

    @Override // defpackage.bvc
    public final cvc a(Object obj, dbo dboVar) {
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                Uri uri = (Uri) obj;
                if (i.c(uri)) {
                    return new v62(uri, dboVar, b);
                }
                return null;
            case 1:
                return new rc3((Bitmap) obj, dboVar, b);
            case 2:
                return new rc3((ByteBuffer) obj, dboVar, b2);
            case 3:
                Uri uri2 = (Uri) obj;
                if (Intrinsics.f(uri2.getScheme(), "content")) {
                    return new ni6(uri2, dboVar);
                }
                return null;
            case 4:
                return new rc3((Drawable) obj, dboVar, (byte) 2);
            case 5:
                return new kwc((File) obj);
            default:
                Uri uri3 = (Uri) obj;
                if (Intrinsics.f(uri3.getScheme(), "android.resource")) {
                    return new v62(uri3, dboVar, b2);
                }
                return null;
        }
    }
}
