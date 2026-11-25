package defpackage;

import com.qazaqtour.qazaqtour.ui.trail.TrailDetailsFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class juz implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TrailDetailsFragment c;
    public final /* synthetic */ TrailDetailsFragment d;

    public /* synthetic */ juz(TrailDetailsFragment trailDetailsFragment, TrailDetailsFragment trailDetailsFragment2, byte b) {
        this.b = b;
        this.c = trailDetailsFragment;
        this.d = trailDetailsFragment2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        TrailDetailsFragment trailDetailsFragment = this.d;
        TrailDetailsFragment trailDetailsFragment2 = this.c;
        switch (b) {
            case 0:
                return new iuz(trailDetailsFragment2, trailDetailsFragment, (byte) 0);
            default:
                return new iuz(trailDetailsFragment2, trailDetailsFragment, (byte) 1);
        }
    }
}
