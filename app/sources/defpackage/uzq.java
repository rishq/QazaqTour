package defpackage;

import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public interface uzq {
    WeakReference r();

    void s(WeakReference weakReference);

    default void t(PreferenceFragmentCompat preferenceFragmentCompat, int i, int i2, String str) {
        str.getClass();
        s(new WeakReference(preferenceFragmentCompat.T(preferenceFragmentCompat.getString(i))));
        v(new WeakReference(preferenceFragmentCompat.T(preferenceFragmentCompat.getString(i2))));
        Preference preference = (Preference) r().get();
        if (preference != null) {
            preference.g = new qoi(str, this, (byte) 17);
        }
    }

    Function0 u();

    void v(WeakReference weakReference);
}
