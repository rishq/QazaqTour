package defpackage;

import com.github.scribejava.core.exceptions.OAuthException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gfn {
    public static final Pattern b = Pattern.compile("oauth_token=([^&]+)");
    public static final Pattern c = Pattern.compile("oauth_token_secret=([^&]*)");
    public static final /* synthetic */ int d = 0;
    public static final /* synthetic */ int e = 0;
    public final /* synthetic */ byte a;

    public static String b(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find() || matcher.groupCount() < 1) {
            throw new OAuthException(d6e.B("Response body is incorrect. Can't extract token and secret from this: '", str, "'"), null);
        }
        return qfn.a(matcher.group(1));
    }

    public final kfn a(String str, String str2, String str3) {
        switch (this.a) {
            case 0:
                return new efn(str, str2);
            default:
                return new hfn(str, str2);
        }
    }
}
