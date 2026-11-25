package defpackage;

import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import com.qazaqtour.qazaqtour.R;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wzq extends vzq {
    public final j00 a;
    public WeakReference b;

    public wzq(j00 j00Var) {
        this.a = j00Var;
    }

    @Override // defpackage.vzq
    public final void b(PreferenceFragmentCompat preferenceFragmentCompat) {
        Preference preferenceT = preferenceFragmentCompat.T(preferenceFragmentCompat.getString(R.string.preference_key_advanced));
        if (preferenceT != null) {
            preferenceT.g = new wco(this, (byte) 5);
        } else {
            preferenceT = null;
        }
        this.b = new WeakReference(preferenceT);
    }

    @Override // defpackage.vzq
    public final void c(boolean z) {
        WeakReference weakReference = this.b;
        if (weakReference == null) {
            Intrinsics.l("advancedPreference");
            throw null;
        }
        Preference preference = (Preference) weakReference.get();
        if (preference != null) {
            preference.w(z);
        }
    }
}
