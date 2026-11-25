package defpackage;

import com.qazaqtour.qazaqtour.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogFragment;
import com.qazaqtour.qazaqtour.ui.map.util.MapPhotoUploadMenuFragment;
import com.qazaqtour.qazaqtour.ui.user.editprofile.EditProfilePhotoOptionBottomSheetFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ez7 implements p61 {
    public final /* synthetic */ byte b;
    public final p28 c;

    public /* synthetic */ ez7(p28 p28Var, byte b) {
        this.b = b;
        this.c = p28Var;
    }

    @Override // defpackage.p61
    public final void t(Object obj) {
        byte b = this.b;
        p28 p28Var = this.c;
        switch (b) {
            case 0:
                ((EditProfilePhotoOptionBottomSheetFragment) obj).r = (hz0) p28Var.T2.get();
                break;
            case 1:
                MapPhotoUploadMenuFragment mapPhotoUploadMenuFragment = (MapPhotoUploadMenuFragment) obj;
                mapPhotoUploadMenuFragment.b = p28Var.N();
                mapPhotoUploadMenuFragment.j = new xp30(p28Var.m0());
                mapPhotoUploadMenuFragment.l = (t8k) p28Var.Z3.get();
                mapPhotoUploadMenuFragment.m = (q43) p28Var.h3.get();
                mapPhotoUploadMenuFragment.n = (hm2) p28Var.U2.get();
                mapPhotoUploadMenuFragment.o = (s0o) p28Var.N3.get();
                mapPhotoUploadMenuFragment.p = (sfk) p28Var.E5.get();
                mapPhotoUploadMenuFragment.q = (hm2) p28Var.U2.get();
                break;
            default:
                CollabListActionModalDialogFragment collabListActionModalDialogFragment = (CollabListActionModalDialogFragment) obj;
                collabListActionModalDialogFragment.s = (hz0) p28Var.T2.get();
                collabListActionModalDialogFragment.t = (s9) p28Var.V2.get();
                break;
        }
    }
}
