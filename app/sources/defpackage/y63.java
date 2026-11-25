package defpackage;

import com.alltrails.alltrails.BaseTrailPhotoUploadFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y63 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ BaseTrailPhotoUploadFragment c;

    public /* synthetic */ y63(BaseTrailPhotoUploadFragment baseTrailPhotoUploadFragment, byte b) {
        this.b = b;
        this.c = baseTrailPhotoUploadFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        BaseTrailPhotoUploadFragment baseTrailPhotoUploadFragment = this.c;
        switch (b) {
            case 0:
                tfj.k(baseTrailPhotoUploadFragment.getTelemetry().a(), "BaseTrailPhotoUploadFragment", "unable to insert trail photo", (Throwable) obj, null, null, 24);
                break;
            default:
                baseTrailPhotoUploadFragment.g0();
                break;
        }
        return Unit.a;
    }
}
