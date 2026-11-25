package defpackage;

import android.os.Build;
import androidx.fragment.app.q;
import com.alltrails.trails.gallery.ui.interop.AddTrailPhotoOfflineAlertDialog;
import com.alltrails.trails.gallery.ui.interop.TrailGalleryFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t700 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TrailGalleryFragment c;

    public /* synthetic */ t700(TrailGalleryFragment trailGalleryFragment, byte b) {
        this.b = b;
        this.c = trailGalleryFragment;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        jwp jwpVar;
        byte b = this.b;
        TrailGalleryFragment trailGalleryFragment = this.c;
        switch (b) {
            case 0:
                if (Intrinsics.f((kce) obj, ice.a)) {
                    ((b900) trailGalleryFragment.j.getValue()).P0(true);
                }
                return Unit.a;
            default:
                if (((mbe) obj) == null) {
                    k530.a();
                    return null;
                }
                s0o s0oVar = trailGalleryFragment.e;
                if (s0oVar == null) {
                    Intrinsics.l("offlineController");
                    throw null;
                }
                if (s0oVar.isConnected()) {
                    gwe gweVar = trailGalleryFragment.f;
                    if (gweVar == null) {
                        Intrinsics.l("getShowPhotosPermissionUseCase");
                        throw null;
                    }
                    q qVarRequireActivity = trailGalleryFragment.requireActivity();
                    qVarRequireActivity.getClass();
                    if (gweVar.a(qVarRequireActivity) != w9w.GRANTED) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            jwpVar = trailGalleryFragment.g;
                            if (jwpVar == null) {
                                Intrinsics.l("readMediaImagesPermissionDelegate");
                                throw null;
                            }
                        } else {
                            jwpVar = trailGalleryFragment.h;
                            if (jwpVar == null) {
                                Intrinsics.l("readExternalStoragePermissionDelegate");
                                throw null;
                            }
                        }
                        trailGalleryFragment.i.a(jwpVar.b().getPermissionString(), null);
                        jwpVar.d(true);
                    } else {
                        trailGalleryFragment.m.a(new crh(true), null);
                    }
                } else {
                    new AddTrailPhotoOfflineAlertDialog().b0(trailGalleryFragment.requireActivity().getSupportFragmentManager(), "TrailGalleryFragment");
                }
                return Unit.a;
        }
    }
}
