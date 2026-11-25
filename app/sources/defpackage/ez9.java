package defpackage;

import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.Toolbar;
import com.alltrails.alltrails.ui.user.editprofile.EditProfileFragment;
import com.google.android.material.textfield.TextInputEditText;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ez9 extends ek20 {
    public static final /* synthetic */ int A = 0;
    public final TextInputEditText s;
    public final TextInputEditText t;
    public final TextInputEditText u;
    public final TextInputEditText v;
    public final ProgressBar w;
    public final Toolbar x;
    public i60 y;
    public EditProfileFragment z;

    public ez9(y68 y68Var, View view, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, TextInputEditText textInputEditText3, TextInputEditText textInputEditText4, ProgressBar progressBar, Toolbar toolbar) {
        super(y68Var, view, 11);
        this.s = textInputEditText;
        this.t = textInputEditText2;
        this.u = textInputEditText3;
        this.v = textInputEditText4;
        this.w = progressBar;
        this.x = toolbar;
    }
}
