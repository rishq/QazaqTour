package defpackage;

import com.qazaqtour.model.filter.Filter;
import com.mapbox.maps.CameraChangedCoalesced;
import com.mapbox.maps.CameraChangedCoalescedCallback;
import com.mapbox.maps.debugoptions.DebugOptionsController;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class au6 implements x3e, CameraChangedCoalescedCallback, as8, g5d, nyq, d5n, qya, vpi {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ au6(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.g5d
    public void a(float f) {
        uh20 uh20Var = ((oh20) this.c).b;
        if (uh20Var.f == f) {
            return;
        }
        uh20Var.f = f;
        uh20Var.c(false);
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                obj.getClass();
                return (lgw) ((lr) obj2).invoke(obj);
            case 1:
                obj.getClass();
                return (njn) ((yt6) obj2).invoke(obj);
            case 2:
                obj.getClass();
                return (lgw) ((lr) obj2).invoke(obj);
            case 3:
                obj.getClass();
                return (qmk) ((ai) obj2).invoke(obj);
            case 4:
                obj.getClass();
                return (qmk) ((z64) obj2).invoke(obj);
            case 5:
                obj.getClass();
                return (ju6) ((ys6) obj2).invoke(obj);
            case 6:
                obj.getClass();
                return (xd5) ((lr) obj2).invoke(obj);
            case 7:
            case 8:
            case 9:
            case 12:
            case 16:
            default:
                obj.getClass();
                return (Filter) ((rjb) obj2).invoke(obj);
            case 10:
                obj.getClass();
                return (xd5) ((bz0) obj2).invoke(obj);
            case 11:
                obj.getClass();
                return (Iterable) ((xb8) obj2).invoke(obj);
            case 13:
                obj.getClass();
                return (xd5) ((x32) obj2).invoke(obj);
            case 14:
                obj.getClass();
                return (qmk) ((ai) obj2).invoke(obj);
            case 15:
                obj.getClass();
                return (lgw) ((oq9) obj2).invoke(obj);
            case 17:
                obj.getClass();
                return (njn) ((oq9) obj2).invoke(obj);
        }
    }

    @Override // defpackage.as8
    public cqs b(int i, gbz gbzVar, int[] iArr) {
        yr8 yr8Var = (yr8) this.c;
        nfg nfgVarS = sfg.s();
        for (int i2 = 0; i2 < gbzVar.a; i2++) {
            nfgVarS.b(new vr8(i, gbzVar, i2, yr8Var, iArr[i2]));
        }
        return nfgVarS.g();
    }

    @Override // defpackage.d5n
    public void i(m4n m4nVar, int i) {
        d0a.z(m4nVar, (StringBuilder) this.c);
    }

    @Override // defpackage.vpi
    public void invoke(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 19:
                ((xhq) obj).G((pqk) obj2);
                break;
            case 20:
                ((xhq) obj).z((yez) obj2);
                break;
            case 21:
                ((xhq) obj).y((pc2) obj2);
                break;
            case 22:
                ((xhq) obj).E((e07) obj2);
                break;
            case 23:
                ((xhq) obj).G(((g2b) obj2).b.R);
                break;
            case 24:
                ((xhq) obj).B((f2l) obj2);
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((xhq) obj).q((List) obj2);
                break;
            default:
                ((xhq) obj).b((pi20) obj2);
                break;
        }
    }

    @Override // com.mapbox.maps.CameraChangedCoalescedCallback
    public void run(CameraChangedCoalesced cameraChangedCoalesced) {
        DebugOptionsController.updateCameraSubscriptionIfNeeded$lambda$1((DebugOptionsController) this.c, cameraChangedCoalesced);
    }

    @Override // defpackage.nyq
    public boolean test(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 12:
                obj.getClass();
                return ((Boolean) ((uk) obj2).invoke(obj)).booleanValue();
            default:
                obj.getClass();
                return ((Boolean) ((b7a) obj2).invoke(obj)).booleanValue();
        }
    }
}
