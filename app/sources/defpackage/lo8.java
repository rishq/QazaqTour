package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.service.privacy.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lo8 extends b7r {
    public static final lo8 e;

    static {
        int i;
        a.b bVar = a.Companion;
        a.c only_me = bVar.getONLY_ME();
        if (jg3.u(only_me, bVar, only_me)) {
            i = R.string.privacy_preference_level_public;
        } else if (Intrinsics.f(only_me, bVar.getFOLLOWERS_ONLY())) {
            i = R.string.privacy_preference_level_followers_only;
        } else if (Intrinsics.f(only_me, bVar.getONLY_ME())) {
            i = R.string.privacy_preference_level_private;
        } else if (Intrinsics.f(only_me, bVar.getOFF())) {
            i = R.string.privacy_preference_level_no;
        } else if (Intrinsics.f(only_me, bVar.getON())) {
            i = R.string.privacy_preference_level_yes;
        } else {
            i = Intrinsics.f(only_me, a.d.INSTANCE) ? R.string.privacy_preference_level_unknown : R.string.empty;
        }
        e = new lo8(i, R.string.preference_community_lists_default_option_collab_lists_only_me_description, bVar.getONLY_ME());
    }
}
