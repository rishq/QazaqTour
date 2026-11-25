package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rjt {
    public static final List c = iz4.j(Integer.valueOf(R.drawable.reviews_avatar_bear), Integer.valueOf(R.drawable.reviews_avatar_bird), Integer.valueOf(R.drawable.reviews_avatar_butterfly), Integer.valueOf(R.drawable.reviews_avatar_eagle), Integer.valueOf(R.drawable.reviews_avatar_frog), Integer.valueOf(R.drawable.reviews_avatar_leaf), Integer.valueOf(R.drawable.reviews_avatar_toad), Integer.valueOf(R.drawable.reviews_avatar_selfie_01), Integer.valueOf(R.drawable.reviews_avatar_selfie_03), Integer.valueOf(R.drawable.reviews_avatar_selfie_04), Integer.valueOf(R.drawable.reviews_avatar_selfie_06), Integer.valueOf(R.drawable.reviews_avatar_selfie_07), Integer.valueOf(R.drawable.reviews_avatar_selfie_11), Integer.valueOf(R.drawable.reviews_avatar_selfie_12));
    public final tfg a;
    public final tfg b;

    public rjt() {
        tfg tfgVarC0 = isg.c0(CollectionsKt.F0(3, a.d(c)));
        this.a = tfgVarC0;
        this.b = tfgVarC0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rjt) && this.a.equals(((rjt) obj).a);
    }

    public final int hashCode() {
        return this.a.b.hashCode();
    }

    public final String toString() {
        return cy3.j(this.a, "Static(drawables=", ")");
    }
}
