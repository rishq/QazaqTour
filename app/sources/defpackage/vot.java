package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vot implements xot {
    public final int a;

    public vot(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vot) && this.a == ((vot) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a) + (Integer.hashCode(R.plurals.nb_reviews) * 31);
    }

    public final String toString() {
        return fbu.e(R.plurals.nb_reviews, this.a, "PluralResource(pluralResource=", ", count=", ")");
    }
}
