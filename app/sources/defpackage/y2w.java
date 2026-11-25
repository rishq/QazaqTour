package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y2w {
    public static final List c = iz4.j(Integer.valueOf(R.string.celebration_recap_snackbar_variant_1), Integer.valueOf(R.string.celebration_recap_snackbar_variant_2), Integer.valueOf(R.string.celebration_recap_snackbar_variant_3), Integer.valueOf(R.string.celebration_recap_snackbar_variant_4), Integer.valueOf(R.string.celebration_recap_snackbar_variant_5), Integer.valueOf(R.string.celebration_recap_snackbar_variant_6), Integer.valueOf(R.string.celebration_recap_snackbar_variant_7), Integer.valueOf(R.string.celebration_recap_snackbar_variant_8), Integer.valueOf(R.string.celebration_recap_snackbar_variant_9));
    public final int a = ((Number) CollectionsKt.u0(c, cxr.b)).intValue();
    public final int b = R.string.share_memory_share_button_label;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y2w)) {
            return false;
        }
        y2w y2wVar = (y2w) obj;
        return this.a == y2wVar.a && this.b == y2wVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return fbu.e(this.a, this.b, "ShareToastViewState(message=", ", actionText=", ")");
    }
}
