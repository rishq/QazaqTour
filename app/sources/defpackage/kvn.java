package defpackage;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.alltrails.alltrails.BaseTrailPhotoUploadFragment;
import com.alltrails.alltrails.ui.observations.ObservationsActivity;
import com.alltrails.alltrails.ui.user.detail.UserDetailsFragment;
import com.alltrails.trails.gallery.ui.interop.TrailGalleryFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kvn implements uj, i4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kvn(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.uj
    public final void a(Object obj) {
        Unit unit;
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                List list = (List) obj;
                list.getClass();
                ObservationsActivity observationsActivity = (ObservationsActivity) obj2;
                int i = ObservationsActivity.F;
                Uri uri = (Uri) CollectionsKt.firstOrNull(list);
                if (uri != null) {
                    observationsActivity.H(uri);
                    Unit unit2 = Unit.a;
                    return;
                }
                return;
            case 1:
                List list2 = (List) obj;
                Fragment fragmentF = ((TrailGalleryFragment) obj2).getParentFragmentManager().F("TrailDetailsFragment");
                BaseTrailPhotoUploadFragment baseTrailPhotoUploadFragment = fragmentF instanceof BaseTrailPhotoUploadFragment ? (BaseTrailPhotoUploadFragment) fragmentF : null;
                if (list2 != null) {
                    List<Uri> list3 = list2;
                    ArrayList arrayList = new ArrayList(jz4.q(10, list3));
                    for (Uri uri2 : list3) {
                        if (baseTrailPhotoUploadFragment != null) {
                            baseTrailPhotoUploadFragment.c0(uri2);
                            unit = Unit.a;
                        } else {
                            unit = null;
                        }
                        arrayList.add(unit);
                    }
                    return;
                }
                return;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                UserDetailsFragment userDetailsFragment = (UserDetailsFragment) obj2;
                kmu kmuVar = UserDetailsFragment.z;
                awp awpVar = userDetailsFragment.j;
                if (awpVar == null) {
                    Intrinsics.l("cameraPermissionDelegate");
                    throw null;
                }
                String permissionString = awpVar.b.getPermissionString();
                jx10 jx10VarB0 = userDetailsFragment.b0();
                boolean zShouldShowRequestPermissionRationale = userDetailsFragment.shouldShowRequestPermissionRationale(permissionString);
                iv10 iv10Var = jx10VarB0.d;
                cl20 cl20Var = jx10VarB0.H;
                if (zBooleanValue) {
                    iv10Var.getClass();
                    cl20Var.b(jv10.d);
                    return;
                } else {
                    iv10Var.getClass();
                    cl20Var.b(new uv10(!zShouldShowRequestPermissionRationale));
                    return;
                }
        }
    }

    public final boolean equals(Object obj) {
        switch (this.b) {
            case 0:
                if ((obj instanceof uj) && (obj instanceof i4e)) {
                    return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
                }
                return false;
            case 1:
                if ((obj instanceof uj) && (obj instanceof i4e)) {
                    return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
                }
                return false;
            default:
                if ((obj instanceof uj) && (obj instanceof i4e)) {
                    return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
                }
                return false;
        }
    }

    @Override // defpackage.i4e
    public final b4e getFunctionDelegate() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new xp(1, (ObservationsActivity) obj, ObservationsActivity.class, "handlePhotoSelected", "handlePhotoSelected(Ljava/util/List;)Lkotlin/Unit;", 8);
            case 1:
                return new v4e(1, (TrailGalleryFragment) obj, TrailGalleryFragment.class, "handleTrailPhotosSelected", "handleTrailPhotosSelected(Ljava/util/List;)V", 0);
            default:
                return new v4e(1, (UserDetailsFragment) obj, UserDetailsFragment.class, "onCameraPermissionResult", "onCameraPermissionResult(Z)V", 0);
        }
    }

    public final int hashCode() {
        switch (this.b) {
            case 0:
                break;
            case 1:
                break;
        }
        return getFunctionDelegate().hashCode();
    }
}
