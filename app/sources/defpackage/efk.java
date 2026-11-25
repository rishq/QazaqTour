package defpackage;

import com.qazaqtour.qazaqtour.track.util.MapTrackUtil;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class efk implements Function0 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ b40 c;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        b40 b40Var = this.c;
        switch (b) {
            case 0:
                return MapTrackUtil.INSTANCE.getFirstTrackInMap(b40Var);
            default:
                return new tru(b40.c.m30constructorimpl(b40Var.getLocalId()), b40.a.m23constructorimpl(b40Var.getRemoteId()));
        }
    }
}
