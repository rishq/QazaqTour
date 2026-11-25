package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lzz implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ tnt c;

    public /* synthetic */ lzz(tnt tntVar, byte b) {
        this.b = b;
        this.c = tntVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        tnt tntVar = this.c;
        fet fetVar = (fet) obj;
        switch (b) {
            case 0:
                fetVar.getClass();
                return hzg.J(Long.valueOf(fetVar.getAssociatedRecordingRemoteId())) ? new qin(((sfk) tntVar.c).f0(fetVar.getAssociatedRecordingRemoteId()).s(new ozz(new nzz(fetVar, tntVar), (byte) 0), Integer.MAX_VALUE), new s3x(new mzz(fetVar, (byte) 0), (byte) 25), (byte) 0) : qgn.u(fetVar);
            default:
                fetVar.getClass();
                return ((vyx) tntVar.d).t(p2y.ReviewUploaded).l(Unit.a);
        }
    }
}
