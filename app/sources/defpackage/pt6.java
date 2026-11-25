package defpackage;

import android.view.View;
import android.widget.LinearLayout;
import com.qazaqtour.denali.view.DenaliButtonFlatMedium;
import com.qazaqtour.denali.view.DenaliButtonPrimaryMedium;
import com.qazaqtour.privacylineitem.PrivacyLineItem;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class pt6 extends ek20 {
    public static final /* synthetic */ int E = 0;
    public final DenaliButtonPrimaryMedium A;
    public final View B;
    public final a1z C;
    public ws6 D;
    public final LinearLayout s;
    public final TextInputEditText t;
    public final TextInputLayout u;
    public final View v;
    public final TextInputEditText w;
    public final TextInputLayout x;
    public final PrivacyLineItem y;
    public final DenaliButtonFlatMedium z;

    public pt6(y68 y68Var, View view, LinearLayout linearLayout, TextInputEditText textInputEditText, TextInputLayout textInputLayout, View view2, TextInputEditText textInputEditText2, TextInputLayout textInputLayout2, PrivacyLineItem privacyLineItem, DenaliButtonFlatMedium denaliButtonFlatMedium, DenaliButtonPrimaryMedium denaliButtonPrimaryMedium, View view3, a1z a1zVar) {
        super(y68Var, view, 7);
        this.s = linearLayout;
        this.t = textInputEditText;
        this.u = textInputLayout;
        this.v = view2;
        this.w = textInputEditText2;
        this.x = textInputLayout2;
        this.y = privacyLineItem;
        this.z = denaliButtonFlatMedium;
        this.A = denaliButtonPrimaryMedium;
        this.B = view3;
        this.C = a1zVar;
    }
}
