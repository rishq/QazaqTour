package io.netty.handler.codec.http;

import ch.qos.logback.core.CoreConstants;
import defpackage.k530;
import defpackage.rr4;
import io.ktor.http.ContentType;
import io.netty.buffer.ByteBuf;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.ObjectUtil;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public class HttpVersion implements Comparable<HttpVersion> {
    static final String HTTP_1_0_STRING = "HTTP/1.0";
    static final String HTTP_1_1_STRING = "HTTP/1.1";
    private final byte[] bytes;
    private final boolean keepAliveDefault;
    private final int majorVersion;
    private final int minorVersion;
    private final String protocolName;
    private final String text;
    private static final Pattern VERSION_PATTERN = Pattern.compile("(\\S+)/(\\d+)\\.(\\d+)");
    public static final HttpVersion HTTP_1_0 = new HttpVersion("HTTP", 1, 0, false, true);
    public static final HttpVersion HTTP_1_1 = new HttpVersion("HTTP", 1, 1, true, true);

    public HttpVersion(String str, boolean z, boolean z2) {
        int decimal;
        String str2;
        int decimal2;
        String upperCase = ObjectUtil.checkNonEmptyAfterTrim(str, ContentType.Text.TYPE).toUpperCase();
        if (!z) {
            Matcher matcher = VERSION_PATTERN.matcher(upperCase);
            if (!matcher.matches()) {
                k530.l(rr4.l("invalid version format: ", upperCase));
                throw null;
            }
            String strGroup = matcher.group(1);
            this.protocolName = strGroup;
            decimal = Integer.parseInt(matcher.group(2));
            this.majorVersion = decimal;
            int i = Integer.parseInt(matcher.group(3));
            this.minorVersion = i;
            str2 = strGroup;
            decimal2 = i;
        } else {
            if (upperCase.length() != 8 || !upperCase.startsWith("HTTP/") || upperCase.charAt(6) != '.') {
                k530.l("invalid version format: ".concat(upperCase));
                throw null;
            }
            str2 = "HTTP";
            this.protocolName = "HTTP";
            decimal = toDecimal(upperCase.charAt(5));
            this.majorVersion = decimal;
            decimal2 = toDecimal(upperCase.charAt(7));
            this.minorVersion = decimal2;
        }
        this.text = str2 + '/' + decimal + CoreConstants.DOT + decimal2;
        this.keepAliveDefault = z2;
        this.bytes = null;
    }

    private static int toDecimal(int i) {
        if (i >= 48 && i <= 57) {
            return i - 48;
        }
        throw new IllegalArgumentException("Invalid version number, only 0-9 (0x30-0x39) allowed, but received a '" + ((char) i) + "' (0x" + Integer.toHexString(i) + ")");
    }

    public static HttpVersion valueOf(String str, boolean z) {
        ObjectUtil.checkNotNull(str, ContentType.Text.TYPE);
        if (str == HTTP_1_1_STRING) {
            return HTTP_1_1;
        }
        if (str == HTTP_1_0_STRING) {
            return HTTP_1_0;
        }
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            k530.l("text is empty (possibly HTTP/0.9)");
            return null;
        }
        HttpVersion httpVersionVersion0 = version0(strTrim);
        return httpVersionVersion0 == null ? new HttpVersion(strTrim, z, true) : httpVersionVersion0;
    }

    private static HttpVersion version0(String str) {
        if (HTTP_1_1_STRING.equals(str)) {
            return HTTP_1_1;
        }
        if (HTTP_1_0_STRING.equals(str)) {
            return HTTP_1_0;
        }
        return null;
    }

    @Override // java.lang.Comparable
    public int compareTo(HttpVersion httpVersion) {
        int iCompareTo = protocolName().compareTo(httpVersion.protocolName());
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iMajorVersion = majorVersion() - httpVersion.majorVersion();
        return iMajorVersion != 0 ? iMajorVersion : minorVersion() - httpVersion.minorVersion();
    }

    public void encode(ByteBuf byteBuf) {
        byte[] bArr = this.bytes;
        if (bArr == null) {
            byteBuf.writeCharSequence(this.text, CharsetUtil.US_ASCII);
        } else {
            byteBuf.writeBytes(bArr);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof HttpVersion)) {
            return false;
        }
        HttpVersion httpVersion = (HttpVersion) obj;
        return minorVersion() == httpVersion.minorVersion() && majorVersion() == httpVersion.majorVersion() && protocolName().equals(httpVersion.protocolName());
    }

    public int hashCode() {
        return minorVersion() + ((majorVersion() + (protocolName().hashCode() * 31)) * 31);
    }

    public boolean isKeepAliveDefault() {
        return this.keepAliveDefault;
    }

    public int majorVersion() {
        return this.majorVersion;
    }

    public int minorVersion() {
        return this.minorVersion;
    }

    public String protocolName() {
        return this.protocolName;
    }

    public String text() {
        return this.text;
    }

    public String toString() {
        return text();
    }

    public static HttpVersion valueOf(String str) {
        return valueOf(str, false);
    }

    public HttpVersion(String str, boolean z) {
        this(str, false, z);
    }

    public HttpVersion(String str, int i, int i2, boolean z) {
        this(str, i, i2, z, false);
    }

    private HttpVersion(String str, int i, int i2, boolean z, boolean z2) {
        String upperCase = ObjectUtil.checkNonEmptyAfterTrim(str, "protocolName").toUpperCase();
        for (int i3 = 0; i3 < upperCase.length(); i3++) {
            if (Character.isISOControl(upperCase.charAt(i3)) || Character.isWhitespace(upperCase.charAt(i3))) {
                k530.l("invalid character in protocolName");
                throw null;
            }
        }
        ObjectUtil.checkPositiveOrZero(i, "majorVersion");
        ObjectUtil.checkPositiveOrZero(i2, "minorVersion");
        this.protocolName = upperCase;
        this.majorVersion = i;
        this.minorVersion = i2;
        String str2 = upperCase + '/' + i + CoreConstants.DOT + i2;
        this.text = str2;
        this.keepAliveDefault = z;
        if (z2) {
            this.bytes = str2.getBytes(CharsetUtil.US_ASCII);
        } else {
            this.bytes = null;
        }
    }
}
