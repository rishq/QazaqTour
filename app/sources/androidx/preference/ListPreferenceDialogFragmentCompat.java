package androidx.preference;

import android.os.Bundle;
import defpackage.k530;
import defpackage.rx;
import defpackage.umi;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class ListPreferenceDialogFragmentCompat extends PreferenceDialogFragmentCompat {
    public CharSequence[] A;
    public CharSequence[] B;
    public int z;

    @Override // androidx.preference.PreferenceDialogFragmentCompat
    public final void e0(boolean z) {
        int i;
        if (!z || (i = this.z) < 0) {
            return;
        }
        String string = this.B[i].toString();
        ListPreference listPreference = (ListPreference) c0();
        listPreference.a(string);
        listPreference.setValue(string);
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat
    public final void f0(rx rxVar) {
        rxVar.h(this.A, this.z, new umi(this, (byte) 0));
        rxVar.g(null, null);
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.z = bundle.getInt("ListPreferenceDialogFragment.index", 0);
            this.A = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entries");
            this.B = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entryValues");
            return;
        }
        ListPreference listPreference = (ListPreference) c0();
        CharSequence[] charSequenceArr = listPreference.U;
        CharSequence[] charSequenceArr2 = listPreference.V;
        if (charSequenceArr == null || charSequenceArr2 == null) {
            k530.f("ListPreference requires an entries array and an entryValues array.");
            return;
        }
        this.z = listPreference.z(listPreference.W);
        this.A = listPreference.U;
        this.B = charSequenceArr2;
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("ListPreferenceDialogFragment.index", this.z);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entries", this.A);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entryValues", this.B);
    }
}
