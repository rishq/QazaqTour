package androidx.preference;

import android.R;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import defpackage.k530;
import defpackage.vd;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class EditTextPreferenceDialogFragmentCompat extends PreferenceDialogFragmentCompat {
    public CharSequence A;
    public final vd B = new vd(this, 6);
    public long C = -1;
    public EditText z;

    @Override // androidx.preference.PreferenceDialogFragmentCompat
    public final void d0(View view) {
        super.d0(view);
        EditText editText = (EditText) view.findViewById(R.id.edit);
        this.z = editText;
        if (editText == null) {
            k530.f("Dialog view must contain an EditText with id @android:id/edit");
            return;
        }
        editText.requestFocus();
        this.z.setText(this.A);
        EditText editText2 = this.z;
        editText2.setSelection(editText2.getText().length());
        ((EditTextPreference) c0()).getClass();
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat
    public final void e0(boolean z) {
        if (z) {
            String string = this.z.getText().toString();
            EditTextPreference editTextPreference = (EditTextPreference) c0();
            editTextPreference.a(string);
            editTextPreference.z(string);
        }
    }

    public final void g0() {
        long j = this.C;
        if (j == -1 || j + 1000 <= SystemClock.currentThreadTimeMillis()) {
            return;
        }
        EditText editText = this.z;
        if (editText == null || !editText.isFocused()) {
            this.C = -1L;
            return;
        }
        if (((InputMethodManager) this.z.getContext().getSystemService("input_method")).showSoftInput(this.z, 0)) {
            this.C = -1L;
            return;
        }
        EditText editText2 = this.z;
        vd vdVar = this.B;
        editText2.removeCallbacks(vdVar);
        this.z.postDelayed(vdVar, 50L);
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            this.A = ((EditTextPreference) c0()).U;
        } else {
            this.A = bundle.getCharSequence("EditTextPreferenceDialogFragment.text");
        }
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putCharSequence("EditTextPreferenceDialogFragment.text", this.A);
    }
}
