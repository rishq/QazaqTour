package defpackage;

import com.alltrails.alltrails.community.service.privacy.PrivacyPreferenceType;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class eu6 {
    public static final PrivacyPreferenceType a(tt6 tt6Var, long j) {
        tt6Var.getClass();
        if (tt6Var != null) {
            if (tt6Var instanceof rt6) {
                return new PrivacyPreferenceType.List(j);
            }
            if (tt6Var instanceof st6) {
                return PrivacyPreferenceType.FavoritesList.INSTANCE;
            }
        }
        k530.a();
        return null;
    }
}
