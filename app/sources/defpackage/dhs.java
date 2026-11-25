package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dhs implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ehs c;

    public /* synthetic */ dhs(ehs ehsVar, byte b) {
        this.b = b;
        this.c = ehsVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        ehs ehsVar = this.c;
        a8k a8kVar = (a8k) obj;
        switch (b) {
            case 0:
                tfj.i(ehsVar.g.a(), "RecordingPhotoProcessor", "batch of photos complete", null, 12);
                return Unit.a;
            default:
                a8kVar.getClass();
                return new rew(new qoi(ehsVar.d, a8kVar, (byte) 8), (byte) 0);
        }
    }
}
