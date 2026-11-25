package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.invalid.localponent.ConfirmationDialogFragment;
import com.qazaqtour.denali.view.DenaliButtonFlatMedium;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class vc9 extends ek20 {
    public ConfirmationDialogFragment.a A;
    public final ImageView s;
    public final ConstraintLayout t;
    public final DenaliButtonFlatMedium u;
    public final DenaliButtonFlatMedium v;
    public final DenaliButtonFlatMedium w;
    public final TextView x;
    public final TextView y;
    public ConfirmationDialogFragment z;

    public vc9(y68 y68Var, View view, ImageView imageView, ConstraintLayout constraintLayout, DenaliButtonFlatMedium denaliButtonFlatMedium, DenaliButtonFlatMedium denaliButtonFlatMedium2, DenaliButtonFlatMedium denaliButtonFlatMedium3, TextView textView, TextView textView2) {
        super(y68Var, view, 0);
        this.s = imageView;
        this.t = constraintLayout;
        this.u = denaliButtonFlatMedium;
        this.v = denaliButtonFlatMedium2;
        this.w = denaliButtonFlatMedium3;
        this.x = textView;
        this.y = textView2;
    }

    public abstract void u(ConfirmationDialogFragment confirmationDialogFragment);

    public abstract void v(ConfirmationDialogFragment.a aVar);
}
