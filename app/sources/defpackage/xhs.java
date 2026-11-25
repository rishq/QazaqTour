package defpackage;

import com.alltrails.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import com.alltrails.invalid.localmunity.service.privacy.a;
import com.alltrails.alltrails.ui.recordingshare.RecordingShareFragment;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xhs implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ RecordingShareFragment c;

    public /* synthetic */ xhs(RecordingShareFragment recordingShareFragment, byte b) {
        this.b = b;
        this.c = recordingShareFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        byte b2 = 2;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        RecordingShareFragment recordingShareFragment = this.c;
        switch (b) {
            case 0:
                obj.getClass();
                y.a("RecordingShareFragment", "successfully regenerated static map for recording with remote id " + recordingShareFragment.a0());
                return Unit.a;
            case 1:
                recordingShareFragment.c0().g.k(((b40) obj).getName());
                return Unit.a;
            case 2:
                kk00 kk00Var = (kk00) obj;
                kk00Var.getClass();
                recordingShareFragment.b0().g(kk00Var);
                return Unit.a;
            case 3:
                Integer num = (Integer) obj;
                num.getClass();
                recordingShareFragment.A.g(num);
                return Unit.a;
            case 4:
                recordingShareFragment.c0().d.k(Boolean.TRUE);
                return Unit.a;
            case 5:
                recordingShareFragment.c0().c.k(Boolean.TRUE);
                return Unit.a;
            case 6:
                a aVar = (a) obj;
                aVar.getClass();
                k8r k8rVar = recordingShareFragment.j;
                if (k8rVar != null) {
                    return k8rVar.j(new PrivacyPreferenceType.Recording(((Number) recordingShareFragment.n.getValue()).longValue()), aVar).l(Unit.a);
                }
                Intrinsics.l("privacyPreferenceWorker");
                throw null;
            case 7:
                ((Unit) obj).getClass();
                sfk sfkVar = recordingShareFragment.g;
                if (sfkVar != null) {
                    return sfkVar.c0(((Number) recordingShareFragment.n.getValue()).longValue());
                }
                Intrinsics.l("mapWorker");
                throw null;
            case 8:
                b40 b40Var = (b40) obj;
                b40Var.getClass();
                sfk sfkVar2 = recordingShareFragment.g;
                if (sfkVar2 != null) {
                    return sfk.r0(sfkVar2, b40Var);
                }
                Intrinsics.l("mapWorker");
                throw null;
            case 9:
                recordingShareFragment.x.g(Boolean.TRUE);
                return Unit.a;
            case 10:
                kk00 kk00Var2 = (kk00) obj;
                kk00Var2.getClass();
                if (!(kk00Var2 instanceof jk00)) {
                    if (kk00Var2 instanceof ik00) {
                        return new zgd(eo1.p((qgn) recordingShareFragment.s.getValue()).H(fz2.ERROR), new g9s(new ais(b2), (byte) 20), b2);
                    }
                    k530.a();
                    return null;
                }
                pd00 pd00Var = ((jk00) kk00Var2).a;
                if (hzg.J(Long.valueOf(pd00Var.getRemoteId()))) {
                    String strC = obq.c(pd00Var, recordingShareFragment.requireContext());
                    dis disVar = new dis(strC != null ? strC : "");
                    int i = egd.b;
                    return new bid(disVar);
                }
                String localPath = pd00Var.getLocalPath();
                eis eisVar = new eis(localPath != null ? localPath : "");
                int i2 = egd.b;
                return new bid(eisVar);
            case 11:
                Integer num2 = (Integer) obj;
                num2.getClass();
                return new qin(qgn.G(((Number) recordingShareFragment.w.getValue()).longValue(), TimeUnit.MILLISECONDS), new g9s(new ucr(num2, (byte) 10), (byte) 21), (byte) 0);
            case 12:
                recordingShareFragment.c0().e.k(Boolean.FALSE);
                return Unit.a;
            case 13:
                recordingShareFragment.c0().e.k(Boolean.FALSE);
                return Unit.a;
            case 14:
                Long l = (Long) obj;
                l.getClass();
                p5w p5wVar = recordingShareFragment.f;
                if (p5wVar != null) {
                    return p5wVar.Y(recordingShareFragment.a0(), l.longValue());
                }
                Intrinsics.l("sharingWorker");
                throw null;
            case 15:
                recordingShareFragment.c0().e.k(Boolean.TRUE);
                return Unit.a;
            default:
                a8k a8kVar = (a8k) obj;
                a8kVar.getClass();
                t8k t8kVar = recordingShareFragment.i;
                if (t8kVar != null) {
                    return new pin(new vf3(new n8k(t8kVar, a8kVar, z, objArr2 == true ? 1 : 0), b2), objArr == true ? 1 : 0);
                }
                Intrinsics.l("mapPhotoWorker");
                throw null;
        }
    }
}
