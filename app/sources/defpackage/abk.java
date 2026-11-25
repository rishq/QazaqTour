package defpackage;

import androidx.fragment.app.q;
import com.qazaqtour.invalid.localmunity.service.privacy.a;
import com.qazaqtour.qazaqtour.ui.sharing.MapShareFragment;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class abk extends lwx implements Function2 {
    public final /* synthetic */ s7r h;
    public final /* synthetic */ MapShareFragment i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public abk(s7r s7rVar, MapShareFragment mapShareFragment, Continuation continuation) {
        super(2, continuation);
        this.h = s7rVar;
        this.i = mapShareFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new abk(this.h, this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((abk) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        List<a8k> mapPhotos;
        pd00 trailPhoto;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        s7r s7rVar = this.h;
        a aVar = s7rVar.a;
        a aVar2 = s7rVar.a;
        a.b bVar = a.Companion;
        boolean zF = Intrinsics.f(aVar, bVar.getPUBLIC());
        MapShareFragment mapShareFragment = this.i;
        if (zF || Intrinsics.f(aVar2, bVar.getFOLLOWERS_ONLY())) {
            int i = MapShareFragment.E;
            Long l = mapShareFragment.y;
            if (l == null || l.longValue() == -1) {
                mapShareFragment.v0(-1L);
                mapShareFragment.e0().b(new s2w(mapShareFragment.g0()));
            } else {
                mapShareFragment.p0();
                b40 b40Var = mapShareFragment.B;
                if (b40Var == null || (mapPhotos = b40Var.getMapPhotos()) == null) {
                    mapPhotos = Collections.EMPTY_LIST;
                }
                a8k a8kVar = (a8k) qgn.t(mapPhotos).q(new api(new zak(mapShareFragment, (byte) 2), (byte) 18)).e(null);
                if (a8kVar != null && (trailPhoto = a8kVar.getTrailPhoto()) != null) {
                    if (trailPhoto.getRemoteId() != 0) {
                        mapShareFragment.v0(trailPhoto.getRemoteId());
                        mapShareFragment.e0().b(new a2w(trailPhoto.getRemoteId(), mapShareFragment.g0()));
                        mapShareFragment.l0();
                    } else {
                        t8k t8kVar = mapShareFragment.t;
                        if (t8kVar == null) {
                            Intrinsics.l("mapPhotoWorker");
                            throw null;
                        }
                        vnh vnhVarK0 = cn1.k0(new vf3(new n8k(t8kVar, a8kVar, false, 0 == true ? 1 : 0), (byte) 2).E(tvu.a).w(tvu.e), new zak(mapShareFragment, (byte) 3), null, new zak(mapShareFragment, (byte) 0), 2);
                        al5 al5Var = mapShareFragment.p;
                        al5Var.getClass();
                        al5Var.a(vnhVarK0);
                    }
                }
            }
        } else {
            int i2 = MapShareFragment.E;
            w13 w13Var = new w13(mapShareFragment, aVar2, (byte) 2);
            q activity = mapShareFragment.getActivity();
            if (activity != null && (activity instanceof z13)) {
                z13 z13Var = (z13) activity;
                if (z13Var.g && !z13Var.isFinishing()) {
                    try {
                        w13Var.accept(z13Var);
                    } catch (Exception e) {
                        y.b("BaseFragment", "Unable to accept", e);
                    }
                }
            }
        }
        return Unit.a;
    }
}
