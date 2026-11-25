package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.StartActivity;
import com.qazaqtour.invalid.localmunity.feed.singlepost.SingleCommunityFeedPostFragment;
import com.qazaqtour.qazaqtour.ui.saved.SavedActivity;
import com.qazaqtour.model.rpc.response.ReviewCollectionResponse;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.maps.CameraChangedCoalesced;
import com.mapbox.maps.CameraChangedCoalescedCallback;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.Projection;
import java.util.List;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bis implements x3e, z3e, t8, dxx, CameraChangedCoalescedCallback, w2t, Expected.Action {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bis(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.z3e
    public Object a(Object obj, Object obj2, Object obj3) {
        pqg pqgVar = (pqg) this.c;
        obj.getClass();
        obj2.getClass();
        obj3.getClass();
        return (List) pqgVar.invoke(obj, obj2, obj3);
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        byte b = this.b;
        whn whnVar = whn.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                obj.getClass();
                return (Pair) ((ucr) obj2).invoke(obj);
            case 1:
            case 2:
            case 3:
            case 12:
            case 14:
            case 15:
            case 24:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            default:
                obj.getClass();
                return (xd5) ((nw1) obj2).invoke(obj);
            case 4:
                obj.getClass();
                return (xd5) ((yyq) obj2).invoke(obj);
            case 5:
                obj.getClass();
                return (lgw) ((wbt) obj2).invoke(obj);
            case 6:
                obj.getClass();
                return (xd5) ((wbt) obj2).invoke(obj);
            case 7:
                obj.getClass();
                return (Pair) ((ucr) obj2).invoke(obj);
            case 8:
                obj.getClass();
                ((ua5) obj2).invoke(obj);
                return whnVar;
            case 9:
                obj.getClass();
                ((lgt) obj2).invoke(obj);
                return whnVar;
            case 10:
                obj.getClass();
                return (ReviewCollectionResponse) ((f9s) obj2).invoke(obj);
            case 11:
                obj.getClass();
                ((w94) obj2).invoke(obj);
                return null;
            case 13:
                int i = SavedActivity.y1;
                obj.getClass();
                return (lgw) ((lgt) obj2).invoke(obj);
            case 16:
                obj.getClass();
                return (qyi) ((gru) obj2).invoke(obj);
            case 17:
                obj.getClass();
                return (qyi) ((gru) obj2).invoke(obj);
            case 18:
                obj.getClass();
                return (pyr) ((kiu) obj2).invoke(obj);
            case 19:
                obj.getClass();
                return (Pair) ((qhv) obj2).invoke(obj);
            case 20:
                obj.getClass();
                return (lgw) ((suu) obj2).invoke(obj);
            case 21:
                obj.getClass();
                return (Bitmap) ((esu) obj2).invoke(obj);
            case 22:
                obj.getClass();
                return (Bitmap) ((esu) obj2).invoke(obj);
            case 23:
                obj.getClass();
                return (lgw) ((ck8) obj2).invoke(obj);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                int i2 = StartActivity.K1;
                obj.getClass();
                return (lgw) ((o0x) obj2).invoke(obj);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                obj.getClass();
                return (xd5) ((tx4) obj2).invoke(obj);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                obj.getClass();
                return (xd5) ((gk) obj2).invoke(obj);
        }
    }

    @Override // defpackage.w2t
    public void c(long j, lop lopVar) {
        hj30.H(j, lopVar, (jbz[]) ((tnt) this.c).c);
    }

    @Override // defpackage.dxx
    public void onRefresh() {
        Object value;
        f45 f45VarB6;
        byte b = this.b;
        Continuation continuation = null;
        Object obj = this.c;
        switch (b) {
            case 3:
                c1t c1tVar = (c1t) ((dl) obj).c;
                c1tVar.getClass();
                ln1.f0(a930.G(c1tVar), null, null, new b1t(c1tVar, continuation, (byte) 0), 3);
                return;
            default:
                SingleCommunityFeedPostFragment singleCommunityFeedPostFragment = (SingleCommunityFeedPostFragment) obj;
                usu usuVar = SingleCommunityFeedPostFragment.D;
                singleCommunityFeedPostFragment.g0().B6();
                la5 la5VarD0 = singleCommunityFeedPostFragment.d0();
                b6x b6xVar = la5VarD0.c;
                b6xVar.getClass();
                e6x e6xVar = b6xVar.c;
                do {
                    value = e6xVar.getValue();
                    ((f45) b6xVar.U4()).getClass();
                    chg chgVar = la5VarD0.e;
                    f45VarB6 = la5VarD0.U4();
                    chgVar.getClass();
                    f45VarB6.getClass();
                } while (!e6xVar.k(value, f45.c(f45VarB6, false, false, false, false, 7)));
                singleCommunityFeedPostFragment.b0().d.g.B();
                b350 b350Var = singleCommunityFeedPostFragment.j;
                if (b350Var != null) {
                    ((x93) b350Var.o).g(Boolean.TRUE);
                    return;
                } else {
                    Intrinsics.l("feedParsingResourcesProvider");
                    throw null;
                }
        }
    }

    @Override // defpackage.t8
    public boolean p(View view) {
        pis pisVar = (pis) this.c;
        view.getClass();
        ((ConstraintLayout) pisVar.a.b).performLongClick();
        return true;
    }

    @Override // com.mapbox.maps.CameraChangedCoalescedCallback
    public void run(CameraChangedCoalesced cameraChangedCoalesced) {
        ztu ztuVar = (ztu) this.c;
        cameraChangedCoalesced.getClass();
        CameraState cameraState = cameraChangedCoalesced.getCameraState();
        cameraState.getClass();
        double metersPerPixelAtLatitude = Projection.getMetersPerPixelAtLatitude(cameraState.getCenter().latitude(), cameraState.getZoom());
        cuu cuuVar = ztuVar.b;
        cuuVar.setDistancePerPixel((float) (metersPerPixelAtLatitude / ((double) cuuVar.getPixelRatio())));
    }

    @Override // com.mapbox.bindgen.Expected.Action
    public void run(Object obj) {
        brw brwVar = (brw) this.c;
        brwVar.getClass();
        ((None) obj).getClass();
        MapboxLogger.logD("SnowStateApplier", "Added snow: " + brwVar);
        brwVar.d = true;
    }
}
