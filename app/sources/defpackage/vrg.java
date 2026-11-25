package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vrg implements xrg {
    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof vrg);
    }

    public final int hashCode() {
        return Integer.hashCode(R.string.saved_as_new_list_toast_cta_text) + (Integer.hashCode(R.string.saved_as_new_list_toast_text) * 31);
    }

    public final String toString() {
        return fbu.e(R.string.saved_as_new_list_toast_text, R.string.saved_as_new_list_toast_cta_text, "ListInfo(textRes=", ", actionTextRes=", ")");
    }
}
