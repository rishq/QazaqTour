package defpackage;

import com.github.scribejava.core.exceptions.OAuthException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class qfn {
    public static final Map a;

    static {
        HashMap map = new HashMap();
        map.put("*", "%2A");
        map.put(Marker.ANY_NON_NULL_MARKER, "%20");
        map.put("%7E", "~");
        a = Collections.unmodifiableMap(map);
    }

    public static String a(String str) {
        scj.u(str, "Cannot decode null object");
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new OAuthException("Charset not found while decoding string: UTF-8", e);
        }
    }

    public static String b(String str) {
        scj.u(str, "Cannot encode null object");
        try {
            String strEncode = URLEncoder.encode(str, "UTF-8");
            for (Map.Entry entry : a.entrySet()) {
                String str2 = (String) entry.getKey();
                strEncode = strEncode.replaceAll(Pattern.quote(str2), (String) entry.getValue());
            }
            return strEncode;
        } catch (UnsupportedEncodingException e) {
            throw new OAuthException("Charset not found while encoding string: UTF-8", e);
        }
    }
}
