package com.google.android.gms.common;

import ch.qos.logback.core.net.SyslogConstants;
import defpackage.fbu;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class GooglePlayServicesIncorrectManifestValueException extends GooglePlayServicesManifestException {
    public GooglePlayServicesIncorrectManifestValueException(int i) {
        int i2 = a.GOOGLE_PLAY_SERVICES_VERSION_CODE;
        int length = String.valueOf(i2).length();
        StringBuilder sb = new StringBuilder(length + SyslogConstants.LOG_AUDIT + String.valueOf(i).length() + 194);
        fbu.r(i2, i, "The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected ", " but found ", sb);
        sb.append(".  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />");
        super(sb.toString());
    }
}
