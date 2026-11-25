package defpackage;

import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import com.qazaqtour.qazaqtour.R;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yzq extends vzq implements uzq {
    public final zv a;
    public WeakReference b;
    public WeakReference c;

    public yzq(zv zvVar) {
        this.a = zvVar;
    }

    @Override // defpackage.vzq
    public final void b(PreferenceFragmentCompat preferenceFragmentCompat) {
        t(preferenceFragmentCompat, R.string.settings_section_key_identity_service, R.string.preference_key_identity_service, "Identity Service");
    }

    @Override // defpackage.vzq
    public final void c(boolean z) {
        WeakReference weakReference = this.b;
        if (weakReference == null) {
            Intrinsics.l("preferenceCategory");
            throw null;
        }
        Preference preference = (Preference) weakReference.get();
        if (preference != null) {
            preference.w(z);
        }
        Preference preference2 = (Preference) r().get();
        if (preference2 != null) {
            preference2.w(z);
        }
    }

    @Override // defpackage.uzq
    public final WeakReference r() {
        WeakReference weakReference = this.c;
        if (weakReference != null) {
            return weakReference;
        }
        Intrinsics.l("preference");
        throw null;
    }

    @Override // defpackage.uzq
    public final void s(WeakReference weakReference) {
        this.b = weakReference;
    }

    @Override // defpackage.uzq
    public final Function0 u() {
        return this.a;
    }

    @Override // defpackage.uzq
    public final void v(WeakReference weakReference) {
        this.c = weakReference;
    }
}
