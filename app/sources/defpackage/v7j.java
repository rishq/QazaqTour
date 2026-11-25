package defpackage;

import android.content.res.Resources;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class v7j {
    public static final List a = iz4.j("da", "de", "es", "fr", "it", "nb", "nl", "pl", "pt", "sv");

    public static final boolean a() {
        Locale locale = Resources.getSystem().getConfiguration().getLocales().get(0);
        locale.getClass();
        return (a.contains(locale.getLanguage()) || (Intrinsics.f(locale.getLanguage(), "en") && Intrinsics.f(locale.getCountry(), "US"))) ? false : true;
    }
}
