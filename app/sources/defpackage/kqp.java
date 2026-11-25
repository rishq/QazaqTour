package defpackage;

import android.text.method.PasswordTransformationMethod;
import android.widget.EditText;
import com.qazaqtour.qazaqtour.R;
import com.google.android.material.textfield.TextInputLayout;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kqp extends kba {
    public final ju9 e;
    public final zo4 f;
    public final ap4 g;

    public kqp(TextInputLayout textInputLayout, int i) {
        super(textInputLayout, i);
        this.e = new ju9(this, (byte) 1);
        this.f = new zo4(this, (byte) 2);
        this.g = new ap4(this, (byte) 2);
    }

    @Override // defpackage.kba
    public final void a() {
        int i = this.d;
        if (i == 0) {
            i = R.drawable.design_password_eye;
        }
        TextInputLayout textInputLayout = this.a;
        textInputLayout.setEndIconDrawable(i);
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R.string.password_toggle_content_description));
        textInputLayout.setEndIconVisible(true);
        textInputLayout.setEndIconCheckable(true);
        textInputLayout.setEndIconOnClickListener(new zb(this, (byte) 10));
        LinkedHashSet linkedHashSet = textInputLayout.z1;
        zo4 zo4Var = this.f;
        linkedHashSet.add(zo4Var);
        if (textInputLayout.f != null) {
            zo4Var.a(textInputLayout);
        }
        textInputLayout.D1.add(this.g);
        EditText editText = textInputLayout.getEditText();
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    public final boolean d() {
        EditText editText = this.a.getEditText();
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }
}
