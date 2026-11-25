package defpackage;

import android.graphics.Bitmap;
import android.view.ActionMode;
import com.qazaqtour.qazaqtour.R;
import com.mapbox.maps.MapView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ik implements fj9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ik(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.fj9
    public final void dispose() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ek ekVar = ((zj) obj).a;
                if (ekVar == null) {
                    k530.f("Launcher has not been initialized");
                } else {
                    ekVar.b();
                }
                break;
            case 1:
                a5j a5jVar = ((jm) obj).d;
                a5jVar.getClass();
                a5jVar.a = vlc.c.INSTANCE;
                a5jVar.b = false;
                break;
            case 2:
                fe9 fe9Var = (fe9) obj;
                fe9Var.dismiss();
                fe9Var.i.e();
                break;
            case 3:
                bwq bwqVar = (bwq) obj;
                bwqVar.e();
                bwqVar.setTag(R.id.view_tree_lifecycle_owner, null);
                bwqVar.q.removeViewImmediate(bwqVar);
                break;
            case 4:
                r91 r91Var = (r91) obj;
                vqw vqwVar = r91Var.e;
                o6s o6sVar = vqwVar.h;
                if (o6sVar != null) {
                    o6sVar.d();
                }
                vqwVar.a();
                ActionMode actionMode = r91Var.h;
                if (actionMode != null) {
                    actionMode.finish();
                }
                r91Var.h = null;
                break;
            case 5:
                ((wxs) ((uhl) obj).getValue()).e.invoke(sgb.a);
                break;
            case 6:
                ((k83) obj).getClass();
                break;
            case 7:
                m83 m83Var = (m83) ((nqw) ((n83) obj).c).getValue();
                if (m83Var != null) {
                    m83Var.close();
                }
                break;
            case 8:
                ((nj9) obj).c.invoke();
                break;
            case 9:
                ((lly) obj).m();
                break;
            case 10:
                ((fac) obj).B6();
                break;
            case 11:
                ((ofy) obj).c(tmf.ExploreHeatmapUserDwellDuration);
                break;
            case 12:
                ((hzh) obj).d = null;
                break;
            case 13:
                zzh zzhVar = (zzh) obj;
                rc2 rc2Var = zzhVar.c;
                if (rc2Var != null) {
                    rc2Var.b = false;
                }
                zzhVar.c = null;
                break;
            case 14:
                ((uzh) obj).f = true;
                break;
            case 15:
                fbi fbiVar = (fbi) obj;
                if (fbiVar != null) {
                    ((nqw) fbiVar.f).setValue(null);
                    fbiVar.e.a(null);
                }
                break;
            case 16:
                ((obk) obj).a.l(null);
                break;
            case 17:
                MapView mapView = (MapView) obj;
                mapView.onDestroy();
                mapView.removeAllViews();
                break;
            case 18:
                ((fhl) obj).e = null;
                break;
            case 19:
                ((nqw) ((i4m) obj).a).setValue(Boolean.FALSE);
                break;
            case 20:
                ((uhl) ((f000) obj).c).setValue(Boolean.TRUE);
                break;
            case 21:
                ((e000) obj).b.setValue(Boolean.TRUE);
                break;
            case 22:
                ((uz4) obj).getClass();
                break;
            case 23:
                ((ssa) obj).a();
                break;
            case 24:
                xxu xxuVar = (xxu) obj;
                Bitmap bitmap = (Bitmap) ((nqw) xxuVar.b).getValue();
                if (bitmap != null && !bitmap.isRecycled()) {
                    bitmap.recycle();
                }
                ((nqw) xxuVar.b).setValue(null);
                xxuVar.c = null;
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                rgv rgvVar = (rgv) obj;
                rgvVar.k();
                ((nqw) rgvVar.i).setValue(Boolean.FALSE);
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                y.a("TopContent", "Clearing sizeChangedDisposable");
                ((al5) obj).d();
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((gbv) ((df1) obj)).z0(null);
                break;
            default:
                ((Function1) obj).invoke(a0t.m);
                break;
        }
    }
}
