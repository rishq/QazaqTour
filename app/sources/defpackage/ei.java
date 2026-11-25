package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.denali.view.DenaliLinkPrimarySmall;
import com.canhub.cropper.CropImageView;
import com.google.android.material.textfield.TextInputEditText;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ei implements dj20 {
    public final /* synthetic */ byte a;
    public final View b;
    public final View c;

    public ei(ConstraintLayout constraintLayout, DenaliLinkPrimarySmall denaliLinkPrimarySmall, TextInputEditText textInputEditText, DenaliLinkPrimarySmall denaliLinkPrimarySmall2) {
        this.a = (byte) 4;
        this.b = constraintLayout;
        this.c = textInputEditText;
    }

    public static ei a(View view) {
        if (view != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            return new ei(frameLayout, frameLayout, (byte) 0);
        }
        k530.j("rootView");
        return null;
    }

    public static ei c(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.splits_bottom_sheet, viewGroup, false);
        if (viewInflate != null) {
            RecyclerView recyclerView = (RecyclerView) viewInflate;
            return new ei(recyclerView, recyclerView, (byte) 6);
        }
        k530.j("rootView");
        return null;
    }

    public RecyclerView b() {
        return (RecyclerView) this.b;
    }

    @Override // defpackage.dj20
    public final View getRoot() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                return (FrameLayout) view;
            case 1:
                return (CropImageView) view;
            case 2:
                return (FrameLayout) view;
            case 3:
                return (LinearLayout) view;
            case 4:
                return (ConstraintLayout) view;
            case 5:
                return (ImageView) view;
            case 6:
                return (RecyclerView) view;
            default:
                return (Toolbar) view;
        }
    }

    public /* synthetic */ ei(View view, View view2, byte b) {
        this.a = b;
        this.b = view;
        this.c = view2;
    }
}
