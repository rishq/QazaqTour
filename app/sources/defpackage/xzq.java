package defpackage;

import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import com.qazaqtour.qazaqtour.R;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xzq extends vzq implements uzq {
    public final /* synthetic */ byte a;
    public WeakReference b;
    public WeakReference c;
    public final Function0 d;

    public /* synthetic */ xzq(Function0 function0, byte b) {
        this.a = b;
        this.d = function0;
    }

    @Override // defpackage.vzq
    public final void b(PreferenceFragmentCompat preferenceFragmentCompat) {
        switch (this.a) {
            case 0:
                this.b = new WeakReference(preferenceFragmentCompat.T(preferenceFragmentCompat.getString(R.string.settings_delete_account_section_key)));
                WeakReference weakReference = new WeakReference(preferenceFragmentCompat.T(preferenceFragmentCompat.getString(R.string.preference_key_delete_account)));
                this.c = weakReference;
                Preference preference = (Preference) weakReference.get();
                if (preference != null) {
                    preference.g = new wco(this, (byte) 6);
                }
                break;
            case 1:
                this.b = new WeakReference(preferenceFragmentCompat.T(preferenceFragmentCompat.getString(R.string.settings_logout_section_key)));
                WeakReference weakReference2 = new WeakReference(preferenceFragmentCompat.T(preferenceFragmentCompat.getString(R.string.preference_key_logout)));
                this.c = weakReference2;
                Preference preference2 = (Preference) weakReference2.get();
                if (preference2 != null) {
                    preference2.g = new wco(this, (byte) 7);
                }
                break;
            default:
                String string = preferenceFragmentCompat.getString(R.string.open_source_attribution);
                string.getClass();
                t(preferenceFragmentCompat, R.string.settings_section_key_open_source_attribution, R.string.preference_key_open_source_attribution, string);
                break;
        }
    }

    @Override // defpackage.vzq
    public final void c(boolean z) {
        switch (this.a) {
            case 0:
                WeakReference weakReference = this.b;
                if (weakReference == null) {
                    Intrinsics.l("deleteAccountCategory");
                    throw null;
                }
                Preference preference = (Preference) weakReference.get();
                if (preference != null) {
                    preference.w(z);
                }
                WeakReference weakReference2 = this.c;
                if (weakReference2 == null) {
                    Intrinsics.l("deleteAccountPreference");
                    throw null;
                }
                Preference preference2 = (Preference) weakReference2.get();
                if (preference2 != null) {
                    preference2.w(z);
                    return;
                }
                return;
            case 1:
                WeakReference weakReference3 = this.c;
                if (weakReference3 == null) {
                    Intrinsics.l("logoutPreference");
                    throw null;
                }
                Preference preference3 = (Preference) weakReference3.get();
                if (preference3 != null) {
                    preference3.w(z);
                }
                WeakReference weakReference4 = this.b;
                if (weakReference4 == null) {
                    Intrinsics.l("logoutCategory");
                    throw null;
                }
                Preference preference4 = (Preference) weakReference4.get();
                if (preference4 != null) {
                    preference4.w(z);
                    return;
                }
                return;
            default:
                WeakReference weakReference5 = this.b;
                if (weakReference5 == null) {
                    Intrinsics.l("preferenceCategory");
                    throw null;
                }
                Preference preference5 = (Preference) weakReference5.get();
                if (preference5 != null) {
                    preference5.w(z);
                }
                Preference preference6 = (Preference) r().get();
                if (preference6 != null) {
                    preference6.w(z);
                    return;
                }
                return;
        }
    }

    @Override // defpackage.uzq
    public WeakReference r() {
        WeakReference weakReference = this.c;
        if (weakReference != null) {
            return weakReference;
        }
        Intrinsics.l("preference");
        throw null;
    }

    @Override // defpackage.uzq
    public void s(WeakReference weakReference) {
        this.b = weakReference;
    }

    @Override // defpackage.uzq
    public Function0 u() {
        return (zv) this.d;
    }

    @Override // defpackage.uzq
    public void v(WeakReference weakReference) {
        this.c = weakReference;
    }
}
