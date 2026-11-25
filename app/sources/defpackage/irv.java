package defpackage;

import android.util.Base64;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class irv {
    public static final String a;
    public static final String b;

    static {
        String strEncodeToString = Base64.encodeToString(c.l(q6c.i()), 10);
        a = d6e.B("firebase_session_", strEncodeToString, "_data");
        b = d6e.B("firebase_session_", strEncodeToString, "_settings");
    }
}
