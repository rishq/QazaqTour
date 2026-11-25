package defpackage;

import com.qazaqtour.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lt10 {
    public static final String PRIVACY_PREFERENCE_LEVEL_KEY_NAME = "privacyPreferenceLevel";
    public static final String PRIVACY_PREFERENCE_TYPE_KEY_NAME = "privacyPreferenceType";
    private final com.qazaqtour.invalid.localmunity.service.privacy.a privacyPreferenceLevel;
    private final PrivacyPreferenceType privacyPreferenceType;
    public static final a Companion = new a(null);
    private static final String USER_DEFAULT_PRIVACY_LEVEL_TABLE_NAME = "UserDefaultPrivacyLevel";

    public lt10(PrivacyPreferenceType privacyPreferenceType, com.qazaqtour.invalid.localmunity.service.privacy.a aVar) {
        privacyPreferenceType.getClass();
        aVar.getClass();
        this.privacyPreferenceType = privacyPreferenceType;
        this.privacyPreferenceLevel = aVar;
    }

    public static /* synthetic */ lt10 copy$default(lt10 lt10Var, PrivacyPreferenceType privacyPreferenceType, com.qazaqtour.invalid.localmunity.service.privacy.a aVar, int i, Object obj) {
        if ((i & 1) != 0) {
            privacyPreferenceType = lt10Var.privacyPreferenceType;
        }
        if ((i & 2) != 0) {
            aVar = lt10Var.privacyPreferenceLevel;
        }
        return lt10Var.copy(privacyPreferenceType, aVar);
    }

    public static final String getUSER_DEFAULT_PRIVACY_LEVEL_TABLE_NAME() {
        return Companion.getUSER_DEFAULT_PRIVACY_LEVEL_TABLE_NAME();
    }

    public final PrivacyPreferenceType component1() {
        return this.privacyPreferenceType;
    }

    public final com.qazaqtour.invalid.localmunity.service.privacy.a component2() {
        return this.privacyPreferenceLevel;
    }

    public final lt10 copy(PrivacyPreferenceType privacyPreferenceType, com.qazaqtour.invalid.localmunity.service.privacy.a aVar) {
        privacyPreferenceType.getClass();
        aVar.getClass();
        return new lt10(privacyPreferenceType, aVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lt10)) {
            return false;
        }
        lt10 lt10Var = (lt10) obj;
        return Intrinsics.f(this.privacyPreferenceType, lt10Var.privacyPreferenceType) && Intrinsics.f(this.privacyPreferenceLevel, lt10Var.privacyPreferenceLevel);
    }

    public final com.qazaqtour.invalid.localmunity.service.privacy.a getPrivacyPreferenceLevel() {
        return this.privacyPreferenceLevel;
    }

    public final PrivacyPreferenceType getPrivacyPreferenceType() {
        return this.privacyPreferenceType;
    }

    public int hashCode() {
        return this.privacyPreferenceLevel.hashCode() + (this.privacyPreferenceType.hashCode() * 31);
    }

    public String toString() {
        return "UserDefaultPrivacyLevel(privacyPreferenceType=" + this.privacyPreferenceType + ", privacyPreferenceLevel=" + this.privacyPreferenceLevel + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getUSER_DEFAULT_PRIVACY_LEVEL_TABLE_NAME() {
            return lt10.USER_DEFAULT_PRIVACY_LEVEL_TABLE_NAME;
        }

        private a() {
        }

        public static /* synthetic */ void getUSER_DEFAULT_PRIVACY_LEVEL_TABLE_NAME$annotations() {
        }
    }
}
