package defpackage;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.qazaqtour.qazaqtour.ui.user.editprofile.EditProfilePhotoOptionBottomSheetFragment;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hz9 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ EditProfilePhotoOptionBottomSheetFragment c;

    public /* synthetic */ hz9(EditProfilePhotoOptionBottomSheetFragment editProfilePhotoOptionBottomSheetFragment, byte b) {
        this.b = b;
        this.c = editProfilePhotoOptionBottomSheetFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        EditProfilePhotoOptionBottomSheetFragment editProfilePhotoOptionBottomSheetFragment = this.c;
        switch (b) {
            case 0:
                nv5 nv5Var = EditProfilePhotoOptionBottomSheetFragment.u;
                hz0 hz0Var = editProfilePhotoOptionBottomSheetFragment.r;
                if (hz0Var == null) {
                    Intrinsics.l("analyticsLogger");
                    throw null;
                }
                hz0Var.b(new uln(HttpConstants.CR));
                jx10 jx10Var = (jx10) editProfilePhotoOptionBottomSheetFragment.s.getValue();
                Context contextRequireContext = editProfilePhotoOptionBottomSheetFragment.requireContext();
                contextRequireContext.getClass();
                iv10 iv10Var = jx10Var.d;
                int iCheckSelfPermission = contextRequireContext.checkSelfPermission(uvp.CAMERA.getPermissionString());
                cl20 cl20Var = jx10Var.H;
                if (iCheckSelfPermission == 0) {
                    iv10Var.getClass();
                    cl20Var.b(jv10.d);
                } else {
                    iv10Var.getClass();
                    cl20Var.b(jv10.b);
                }
                editProfilePhotoOptionBottomSheetFragment.T();
                return Unit.a;
            case 1:
                nv5 nv5Var2 = EditProfilePhotoOptionBottomSheetFragment.u;
                hz0 hz0Var2 = editProfilePhotoOptionBottomSheetFragment.r;
                if (hz0Var2 == null) {
                    Intrinsics.l("analyticsLogger");
                    throw null;
                }
                hz0Var2.b(new uln((byte) 12));
                jx10 jx10Var2 = (jx10) editProfilePhotoOptionBottomSheetFragment.s.getValue();
                cl20 cl20Var2 = jx10Var2.H;
                jx10Var2.d.getClass();
                cl20Var2.b(jv10.e);
                editProfilePhotoOptionBottomSheetFragment.T();
                return Unit.a;
            case 2:
                nv5 nv5Var3 = EditProfilePhotoOptionBottomSheetFragment.u;
                ((jx10) editProfilePhotoOptionBottomSheetFragment.s.getValue()).I6();
                editProfilePhotoOptionBottomSheetFragment.T();
                return Unit.a;
            default:
                nv5 nv5Var4 = EditProfilePhotoOptionBottomSheetFragment.u;
                Fragment fragmentRequireParentFragment = editProfilePhotoOptionBottomSheetFragment.requireParentFragment();
                fragmentRequireParentFragment.getClass();
                return fragmentRequireParentFragment;
        }
    }
}
