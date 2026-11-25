package io.netty.handler.codec.http;

import defpackage.coi;
import defpackage.d6e;
import defpackage.k530;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public class QueryStringDecoder {
    private static final int DEFAULT_MAX_PARAMS = 1024;
    private final Charset charset;
    private final boolean htmlQueryDecoding;
    private final int maxParams;
    private Map<String, List<String>> params;
    private String path;
    private int pathEndIdx;
    private final boolean semicolonIsNormalChar;
    private final String uri;

    private QueryStringDecoder(Builder builder, URI uri) {
        String rawPath = uri.getRawPath();
        rawPath = rawPath == null ? "" : rawPath;
        String rawQuery = uri.getRawQuery();
        this.uri = rawQuery == null ? rawPath : d6e.e('?', rawPath, rawQuery);
        this.charset = (Charset) ObjectUtil.checkNotNull(builder.charset, "charset");
        this.maxParams = ObjectUtil.checkPositive(builder.maxParams, "maxParams");
        this.semicolonIsNormalChar = builder.semicolonIsNormalChar;
        this.htmlQueryDecoding = builder.htmlQueryDecoding;
        this.pathEndIdx = rawPath.length();
    }

    private boolean addParam(String str, int i, int i2, int i3, Map<String, List<String>> map, Charset charset) {
        if (i >= i3) {
            return false;
        }
        if (i2 <= i) {
            i2 = i3 + 1;
        }
        String strDecodeComponent = decodeComponent(str, i, i2 - 1, charset, this.htmlQueryDecoding);
        String strDecodeComponent2 = decodeComponent(str, i2, i3, charset, this.htmlQueryDecoding);
        List<String> arrayList = map.get(strDecodeComponent);
        if (arrayList == null) {
            arrayList = new ArrayList<>(1);
            map.put(strDecodeComponent, arrayList);
        }
        arrayList.add(strDecodeComponent2);
        return true;
    }

    public static Builder builder() {
        return new Builder();
    }

    private static String decodeComponent(String str, int i, int i2, Charset charset, boolean z) {
        int i3;
        int i4 = i2 - i;
        if (i4 <= 0) {
            return "";
        }
        int i5 = i;
        while (true) {
            if (i5 >= i2) {
                i5 = -1;
                break;
            }
            char cCharAt = str.charAt(i5);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                break;
            }
            i5++;
        }
        if (i5 == -1) {
            return str.substring(i, i2);
        }
        byte[] bArrAllocateUninitializedArray = PlatformDependent.allocateUninitializedArray((i2 - i5) / 3);
        StringBuilder sb = new StringBuilder(i4);
        sb.append((CharSequence) str, i, i5);
        while (i5 < i2) {
            char cCharAt2 = str.charAt(i5);
            if (cCharAt2 != '%') {
                if (cCharAt2 == '+' && z) {
                    cCharAt2 = ' ';
                }
                sb.append(cCharAt2);
            } else {
                int i6 = 0;
                while (true) {
                    int i7 = i5 + 3;
                    if (i7 > i2) {
                        k530.l(coi.g("unterminated escape sequence at index ", i5, " of: ", str));
                        return null;
                    }
                    i3 = i6 + 1;
                    bArrAllocateUninitializedArray[i6] = StringUtil.decodeHexByte(str, i5 + 1);
                    if (i7 >= i2 || str.charAt(i7) != '%') {
                        break;
                    }
                    i5 = i7;
                    i6 = i3;
                }
                i5 += 2;
                sb.append(new String(bArrAllocateUninitializedArray, 0, i3, charset));
            }
            i5++;
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    private Map<String, List<String>> decodeParams(String str, int i, Charset charset, int i2) {
        Charset charset2;
        int length = str.length();
        if (i >= length) {
            return Collections.EMPTY_MAP;
        }
        if (str.charAt(i) == '?') {
            i++;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i3 = i;
        int i4 = i3;
        int i5 = -1;
        while (i4 < length) {
            char cCharAt = str.charAt(i4);
            if (cCharAt == '#') {
                break;
            }
            if (cCharAt == '&') {
                this = this;
                str = str;
                charset2 = charset;
                if (!this.addParam(str, i3, i5, i4, linkedHashMap, charset2) && (i2 = i2 - 1) == 0) {
                    return linkedHashMap;
                }
                i3 = i4 + 1;
            } else {
                if (cCharAt != ';') {
                    if (cCharAt == '=') {
                        if (i3 == i4) {
                            i3 = i4 + 1;
                        } else if (i5 < i3) {
                            i5 = i4 + 1;
                        }
                    }
                    charset2 = charset;
                } else if (!this.semicolonIsNormalChar) {
                    this = this;
                    str = str;
                    charset2 = charset;
                    if (!this.addParam(str, i3, i5, i4, linkedHashMap, charset2)) {
                    }
                    i3 = i4 + 1;
                }
                charset2 = charset;
            }
            i4++;
            this = this;
            str = str;
            charset = charset2;
        }
        this.addParam(str, i3, i5, i4, linkedHashMap, charset);
        return linkedHashMap;
    }

    private static int findPathEndIndex(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '?' || cCharAt == '#') {
                return i;
            }
        }
        return length;
    }

    private int pathEndIdx() {
        int i = this.pathEndIdx;
        if (i != -1) {
            return i;
        }
        int iFindPathEndIndex = findPathEndIndex(this.uri);
        this.pathEndIdx = iFindPathEndIndex;
        return iFindPathEndIndex;
    }

    public Map<String, List<String>> parameters() {
        Map<String, List<String>> map = this.params;
        if (map != null) {
            return map;
        }
        Map<String, List<String>> mapDecodeParams = decodeParams(this.uri, pathEndIdx(), this.charset, this.maxParams);
        this.params = mapDecodeParams;
        return mapDecodeParams;
    }

    public String path() {
        String str = this.path;
        if (str != null) {
            return str;
        }
        String strDecodeComponent = decodeComponent(this.uri, 0, pathEndIdx(), this.charset, false);
        this.path = strDecodeComponent;
        return strDecodeComponent;
    }

    public String rawPath() {
        return this.uri.substring(0, pathEndIdx());
    }

    public String rawQuery() {
        int iPathEndIdx = pathEndIdx() + 1;
        return iPathEndIdx < this.uri.length() ? this.uri.substring(iPathEndIdx) : "";
    }

    public String toString() {
        return uri();
    }

    public String uri() {
        return this.uri;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class Builder {
        private Charset charset;
        private boolean hasPath;
        private boolean htmlQueryDecoding;
        private int maxParams;
        private boolean semicolonIsNormalChar;

        private Builder() {
            this.hasPath = true;
            this.maxParams = QueryStringDecoder.DEFAULT_MAX_PARAMS;
            this.charset = HttpConstants.DEFAULT_CHARSET;
            this.htmlQueryDecoding = true;
        }

        public QueryStringDecoder build(String str) {
            return new QueryStringDecoder(this, str);
        }

        public Builder charset(Charset charset) {
            this.charset = charset;
            return this;
        }

        public Builder hasPath(boolean z) {
            this.hasPath = z;
            return this;
        }

        public Builder htmlQueryDecoding(boolean z) {
            this.htmlQueryDecoding = z;
            return this;
        }

        public Builder maxParams(int i) {
            this.maxParams = i;
            return this;
        }

        public Builder semicolonIsNormalChar(boolean z) {
            this.semicolonIsNormalChar = z;
            return this;
        }

        public QueryStringDecoder build(URI uri) {
            return new QueryStringDecoder(this, uri);
        }
    }

    public QueryStringDecoder(String str) {
        this(builder(), str);
    }

    public QueryStringDecoder(String str, boolean z) {
        this(builder().hasPath(z), str);
    }

    public QueryStringDecoder(String str, Charset charset) {
        this(builder().charset(charset), str);
    }

    public QueryStringDecoder(String str, Charset charset, boolean z) {
        this(builder().hasPath(z).charset(charset), str);
    }

    public QueryStringDecoder(String str, Charset charset, boolean z, int i) {
        this(builder().hasPath(z).charset(charset).maxParams(i), str);
    }

    public QueryStringDecoder(String str, Charset charset, boolean z, int i, boolean z2) {
        this(builder().hasPath(z).charset(charset).maxParams(i).semicolonIsNormalChar(z2), str);
    }

    public QueryStringDecoder(URI uri) {
        this(builder(), uri);
    }

    public QueryStringDecoder(URI uri, Charset charset) {
        this(builder().charset(charset), uri);
    }

    public QueryStringDecoder(URI uri, Charset charset, int i) {
        this(builder().charset(charset).maxParams(i), uri);
    }

    public QueryStringDecoder(URI uri, Charset charset, int i, boolean z) {
        this(builder().charset(charset).maxParams(i).semicolonIsNormalChar(z), uri);
    }

    private QueryStringDecoder(Builder builder, String str) {
        this.uri = (String) ObjectUtil.checkNotNull(str, "uri");
        this.charset = (Charset) ObjectUtil.checkNotNull(builder.charset, "charset");
        this.maxParams = ObjectUtil.checkPositive(builder.maxParams, "maxParams");
        this.semicolonIsNormalChar = builder.semicolonIsNormalChar;
        this.htmlQueryDecoding = builder.htmlQueryDecoding;
        this.pathEndIdx = builder.hasPath ? -1 : 0;
    }

    public static String decodeComponent(String str, Charset charset) {
        if (str == null) {
            return "";
        }
        return decodeComponent(str, 0, str.length(), charset, true);
    }

    public static String decodeComponent(String str) {
        return decodeComponent(str, HttpConstants.DEFAULT_CHARSET);
    }
}
