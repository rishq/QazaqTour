package defpackage;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.service.privacy.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tpd extends b7r {
    public static final tpd e;

    static {
        int i;
        a.b bVar = a.Companion;
        a.C0032a off = bVar.getOFF();
        off.getClass();
        if (Intrinsics.f(off, bVar.getPUBLIC())) {
            i = R.string.privacy_preference_level_public;
        } else if (Intrinsics.f(off, bVar.getFOLLOWERS_ONLY())) {
            i = R.string.privacy_preference_level_followers_only;
        } else if (Intrinsics.f(off, bVar.getONLY_ME())) {
            i = R.string.privacy_preference_level_private;
        } else if (Intrinsics.f(off, bVar.getOFF())) {
            i = R.string.privacy_preference_level_no;
        } else if (Intrinsics.f(off, bVar.getON())) {
            i = R.string.privacy_preference_level_yes;
        } else {
            i = Intrinsics.f(off, a.d.INSTANCE) ? R.string.privacy_preference_level_unknown : R.string.empty;
        }
        e = new tpd(i, R.string.preference_community_follower_request_option_no_description, bVar.getOFF());
    }
}
