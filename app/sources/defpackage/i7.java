package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public enum i7 {
    NONE(false),
    FACEBOOK_APPLICATION_WEB(true),
    FACEBOOK_APPLICATION_NATIVE(true),
    FACEBOOK_APPLICATION_SERVICE(true),
    WEB_VIEW(true),
    CHROME_CUSTOM_TAB(true),
    TEST_USER(true),
    CLIENT_TOKEN(true),
    DEVICE_AUTH(true),
    INSTAGRAM_APPLICATION_WEB(true),
    INSTAGRAM_CUSTOM_CHROME_TAB(true),
    INSTAGRAM_WEB_VIEW(true);

    public final boolean b;

    i7(boolean z) {
        this.b = z;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static i7[] valuesCustom() {
        return (i7[]) Arrays.copyOf(values(), 12);
    }

    public final boolean canExtendToken() {
        return this.b;
    }

    public final boolean fromInstagram() {
        int i = h7.a[ordinal()];
        return i == 1 || i == 2 || i == 3;
    }
}
