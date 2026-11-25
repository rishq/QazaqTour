package defpackage;

import com.alltrails.alltrails.ui.dialog.ChoosePhotoTypeDialog;
import com.alltrails.alltrails.ui.photo.TrailPhotoEditFragment;
import com.alltrails.alltrails.ui.util.LocationPromptFragment;
import com.google.gson.Gson;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class py7 implements p61 {
    public final /* synthetic */ byte b;
    public final p28 c;

    public /* synthetic */ py7(p28 p28Var, byte b) {
        this.b = b;
        this.c = p28Var;
    }

    @Override // defpackage.p61
    public final void t(Object obj) {
        byte b = this.b;
        p28 p28Var = this.c;
        switch (b) {
            case 0:
                ((ChoosePhotoTypeDialog) obj).r = p28Var.N();
                break;
            case 1:
                LocationPromptFragment locationPromptFragment = (LocationPromptFragment) obj;
                locationPromptFragment.r = p28Var.N();
                locationPromptFragment.w = p28Var.S();
                locationPromptFragment.x = new rwb((Gson) p28Var.M0.get());
                locationPromptFragment.y = (io6) p28Var.M2.get();
                locationPromptFragment.z = (io6) p28Var.x8.get();
                locationPromptFragment.A = p28Var.m0();
                break;
            default:
                TrailPhotoEditFragment trailPhotoEditFragment = (TrailPhotoEditFragment) obj;
                trailPhotoEditFragment.b = p28Var.N();
                trailPhotoEditFragment.h = (de00) p28Var.z6.get();
                trailPhotoEditFragment.i = (t8k) p28Var.Z3.get();
                trailPhotoEditFragment.j = (pcz) p28Var.Q7.get();
                trailPhotoEditFragment.k = (wd00) p28Var.h3.get();
                break;
        }
    }
}
