package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kf5 implements lf5 {
    public static final kf5 a = new kf5();

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof kf5);
    }

    @Override // defpackage.lf5
    public final int getIcon() {
        return R.drawable.ic_denali_verified_filled;
    }

    @Override // defpackage.lf5
    public final int getText() {
        return R.string.trail_verified_badge_text;
    }

    public final int hashCode() {
        return -974600315;
    }

    public final String toString() {
        return "Verified";
    }
}
