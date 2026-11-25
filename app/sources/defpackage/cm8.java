package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.service.privacy.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cm8 extends b7r {
    public static final cm8 e;

    static {
        int i;
        a.b bVar = a.Companion;
        a.c cVar = bVar.getPUBLIC();
        if (jg3.u(cVar, bVar, cVar)) {
            i = R.string.privacy_preference_level_public;
        } else if (Intrinsics.f(cVar, bVar.getFOLLOWERS_ONLY())) {
            i = R.string.privacy_preference_level_followers_only;
        } else if (Intrinsics.f(cVar, bVar.getONLY_ME())) {
            i = R.string.privacy_preference_level_private;
        } else if (Intrinsics.f(cVar, bVar.getOFF())) {
            i = R.string.privacy_preference_level_no;
        } else if (Intrinsics.f(cVar, bVar.getON())) {
            i = R.string.privacy_preference_level_yes;
        } else {
            i = Intrinsics.f(cVar, a.d.INSTANCE) ? R.string.privacy_preference_level_unknown : R.string.empty;
        }
        e = new cm8(i, R.string.preference_community_custom_routes_and_maps_option_public_description, bVar.getPUBLIC());
    }
}
