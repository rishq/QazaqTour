package defpackage;

import com.qazaqtour.invalid.localmunity.service.privacy.PrivacyPreferenceType;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mt10 {
    public final bvt a;
    public final we3 b = new we3(4);

    public mt10(bvt bvtVar) {
        this.a = bvtVar;
    }

    public final lt10 a(PrivacyPreferenceType privacyPreferenceType) {
        privacyPreferenceType.getClass();
        return (lt10) khg.x0(this.a, true, false, new tc00(privacyPreferenceType, (byte) 12));
    }

    public final void b(lt10 lt10Var) {
        khg.x0(this.a, false, true, new um2(this, lt10Var, (byte) 25));
    }
}
