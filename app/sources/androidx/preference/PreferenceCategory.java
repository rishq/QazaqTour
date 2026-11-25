package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import com.qazaqtour.qazaqtour.R;
import defpackage.b0r;
import defpackage.koy;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class PreferenceCategory extends PreferenceGroup {
    public PreferenceCategory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, koy.a(context, R.attr.preferenceCategoryStyle, android.R.attr.preferenceCategoryStyle), 0);
    }

    @Override // androidx.preference.Preference
    public final boolean g() {
        return false;
    }

    @Override // androidx.preference.Preference
    public final void l(b0r b0rVar) {
        super.l(b0rVar);
        b0rVar.itemView.setAccessibilityHeading(true);
    }

    @Override // androidx.preference.Preference
    public final boolean x() {
        return !super.g();
    }
}
