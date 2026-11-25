package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.alltrails.community.service.privacy.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class upd extends b7r {
    public static final upd e;

    static {
        int i;
        a.b bVar = a.Companion;
        a.C0032a on = bVar.getON();
        on.getClass();
        if (Intrinsics.f(on, bVar.getPUBLIC())) {
            i = R.string.privacy_preference_level_public;
        } else if (Intrinsics.f(on, bVar.getFOLLOWERS_ONLY())) {
            i = R.string.privacy_preference_level_followers_only;
        } else if (Intrinsics.f(on, bVar.getONLY_ME())) {
            i = R.string.privacy_preference_level_private;
        } else if (Intrinsics.f(on, bVar.getOFF())) {
            i = R.string.privacy_preference_level_no;
        } else if (Intrinsics.f(on, bVar.getON())) {
            i = R.string.privacy_preference_level_yes;
        } else {
            i = Intrinsics.f(on, a.d.INSTANCE) ? R.string.privacy_preference_level_unknown : R.string.empty;
        }
        e = new upd(i, R.string.preference_community_follower_request_option_followers_only_description, bVar.getON());
    }
}
