package defpackage;

import android.widget.Toast;
import com.alltrails.alltrails.ui.user.editprofile.EditProfileFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dz9 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ EditProfileFragment c;

    public /* synthetic */ dz9(EditProfileFragment editProfileFragment, byte b) {
        this.b = b;
        this.c = editProfileFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object objD;
        Object objD2;
        Object objD3;
        Object objD4;
        Object objD5;
        byte b = this.b;
        EditProfileFragment editProfileFragment = this.c;
        switch (b) {
            case 0:
                gz9 gz9Var = (gz9) obj;
                switch (gz9Var.a) {
                    case 0:
                        ((hz0) gz9Var.b).b(new uln((byte) 16));
                        editProfileFragment.requireActivity().setResult(-1);
                        editProfileFragment.requireActivity().finish();
                        break;
                    default:
                        Toast.makeText(editProfileFragment.requireContext(), (String) gz9Var.b, 1).show();
                        break;
                }
                break;
            case 1:
                String str = null;
                String str2 = (String) obj;
                lz9 lz9VarA0 = editProfileFragment.a0();
                str2.getClass();
                mgl mglVar = lz9VarA0.i;
                mz9 mz9Var = (mz9) mglVar.d();
                if (mz9Var != null) {
                    str = mz9Var.a;
                }
                if (!Intrinsics.f(str, str2) && (objD = mglVar.d()) != null) {
                    mglVar.k(mz9.a((mz9) objD, str2, null, null, null, null, null, null, null, null, null, null, false, 4094));
                }
                break;
            case 2:
                String str3 = (String) obj;
                lz9 lz9VarA1 = editProfileFragment.a0();
                str3.getClass();
                mgl mglVar2 = lz9VarA1.i;
                mz9 mz9Var2 = (mz9) mglVar2.d();
                if (!Intrinsics.f(mz9Var2 != null ? mz9Var2.b : null, str3) && (objD2 = mglVar2.d()) != null) {
                    mglVar2.k(mz9.a((mz9) objD2, null, str3, null, null, null, null, null, null, null, null, null, false, 4093));
                }
                break;
            case 3:
                String str4 = (String) obj;
                lz9 lz9VarA2 = editProfileFragment.a0();
                str4.getClass();
                mgl mglVar3 = lz9VarA2.i;
                mz9 mz9Var3 = (mz9) mglVar3.d();
                if (!Intrinsics.f(mz9Var3 != null ? mz9Var3.c : null, str4) && (objD3 = mglVar3.d()) != null) {
                    mglVar3.k(mz9.a((mz9) objD3, null, null, str4, null, null, null, null, null, null, null, null, false, 4091));
                }
                break;
            case 4:
                String str5 = (String) obj;
                lz9 lz9VarA3 = editProfileFragment.a0();
                str5.getClass();
                mgl mglVar4 = lz9VarA3.i;
                mz9 mz9Var4 = (mz9) mglVar4.d();
                if (!Intrinsics.f(mz9Var4 != null ? mz9Var4.d : null, str5) && (objD4 = mglVar4.d()) != null) {
                    mglVar4.k(mz9.a((mz9) objD4, null, null, null, str5, null, null, null, null, null, null, null, false, 4087));
                }
                break;
            default:
                List list = (List) obj;
                lz9 lz9VarA4 = editProfileFragment.a0();
                list.getClass();
                mgl mglVar5 = lz9VarA4.i;
                mz9 mz9Var5 = (mz9) mglVar5.d();
                if (!Intrinsics.f(mz9Var5 != null ? mz9Var5.e : null, list) && (objD5 = mglVar5.d()) != null) {
                    mglVar5.k(mz9.a((mz9) objD5, null, null, null, null, list, null, null, null, null, null, null, false, 4079));
                }
                break;
        }
        return Unit.a;
    }
}
