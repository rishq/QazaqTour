package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wbn extends ybn {
    public final boolean a;

    public wbn(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wbn) && this.a == ((wbn) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a) + (Integer.hashCode(R.string.notification_settings_item_permit_availability) * 31);
    }

    public final String toString() {
        return "PermitAvailabilityItem(descriptionResId=" + R.string.notification_settings_item_permit_availability + ", enabled=" + this.a + ")";
    }
}
