package defpackage;

import android.content.DialogInterface;
import androidx.preference.MultiSelectListPreferenceDialogFragmentCompat;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cfl implements DialogInterface.OnMultiChoiceClickListener {
    public final /* synthetic */ MultiSelectListPreferenceDialogFragmentCompat a;

    public cfl(MultiSelectListPreferenceDialogFragmentCompat multiSelectListPreferenceDialogFragmentCompat) {
        this.a = multiSelectListPreferenceDialogFragmentCompat;
    }

    @Override // android.content.DialogInterface.OnMultiChoiceClickListener
    public final void onClick(DialogInterface dialogInterface, int i, boolean z) {
        MultiSelectListPreferenceDialogFragmentCompat multiSelectListPreferenceDialogFragmentCompat = this.a;
        HashSet hashSet = multiSelectListPreferenceDialogFragmentCompat.z;
        boolean z2 = multiSelectListPreferenceDialogFragmentCompat.A;
        if (z) {
            multiSelectListPreferenceDialogFragmentCompat.A = hashSet.add(multiSelectListPreferenceDialogFragmentCompat.C[i].toString()) | z2;
        } else {
            multiSelectListPreferenceDialogFragmentCompat.A = hashSet.remove(multiSelectListPreferenceDialogFragmentCompat.C[i].toString()) | z2;
        }
    }
}
