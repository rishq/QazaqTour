package defpackage;

import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class q0n {
    public static final Pattern a = Pattern.compile("^((25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.){3}(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$|(([a-fA-F0-9]{1,4}|):){1,7}([a-fA-F0-9]{1,4}|:)");
    public static final Pattern b = Pattern.compile("localhost|([a-zA-Z0-9]([a-zA-Z0-9\\-]{0,63}[a-zA-Z0-9])?)(\\.[a-zA-Z]{1,63})(\\.[a-zA-Z]{1,2})?$|^((25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.){3}(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$|(([a-fA-F0-9]{1,4}|):){1,7}([a-fA-F0-9]{1,4}|:)");

    public static String a(String str) {
        Matcher matcher;
        Pattern pattern = b;
        str.getClass();
        if (!c.t(str, "http", false)) {
            str = "http://".concat(str);
        }
        try {
            matcher = pattern.matcher(new URL(str).getHost());
        } catch (MalformedURLException unused) {
            matcher = pattern.matcher(str);
        }
        if (matcher.find()) {
            return matcher.group(0);
        }
        return null;
    }

    public static String b(String str) {
        if (str != null && Charset.forName("US-ASCII").newEncoder().canEncode(str)) {
            return str.length() > 64 ? str.substring(0, 64) : str;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x001f  */
    public static String c(String str) {
        str.getClass();
        int length = str.length();
        int i = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '?' || cCharAt == '#') {
                if (i < 0) {
                    return str;
                }
                return str.substring(0, i);
            }
            i++;
        }
        i = -1;
        if (i < 0) {
            return str;
        }
        return str.substring(0, i);
    }
}
