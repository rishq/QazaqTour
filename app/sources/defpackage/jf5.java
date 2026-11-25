package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jf5 implements lf5 {
    public static final jf5 a = new jf5();

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof jf5);
    }

    @Override // defpackage.lf5
    public final int getIcon() {
        return R.drawable.ic_denali_check_filled;
    }

    @Override // defpackage.lf5
    public final int getText() {
        return R.string.user_completed;
    }

    public final int hashCode() {
        return 291107294;
    }

    public final String toString() {
        return "Unverified";
    }
}
