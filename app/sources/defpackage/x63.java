package defpackage;

import android.net.Uri;
import com.alltrails.alltrails.BaseTrailPhotoUploadFragment;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x63 implements Callable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ x63(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                BaseTrailPhotoUploadFragment baseTrailPhotoUploadFragment = (BaseTrailPhotoUploadFragment) obj3;
                t60 t60Var = (t60) obj2;
                Uri uri = (Uri) obj;
                xme xmeVar = baseTrailPhotoUploadFragment.t;
                if (xmeVar != null) {
                    return baseTrailPhotoUploadFragment.f0(t60Var, xmeVar.v(uri));
                }
                Intrinsics.l("readExifLocation");
                throw null;
            default:
                return ((ju8) obj3).b.submit(new om8((Callable) obj2, (ox50) obj, (byte) 11));
        }
    }
}
