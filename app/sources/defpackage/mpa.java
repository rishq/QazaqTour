package defpackage;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class mpa {
    public static final char[] a = {',', ';'};
    public static final HashMap b = new HashMap();

    static {
        lpa lpaVar = lpa.xhtml;
        Charset charset = ha8.a;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    public static void a(Appendable appendable, lpa lpaVar, int i) throws IOException {
        String str;
        int iBinarySearch = Arrays.binarySearch(lpaVar.d, i);
        if (iBinarySearch >= 0) {
            String[] strArr = lpaVar.e;
            if (iBinarySearch < strArr.length - 1) {
                int i2 = iBinarySearch + 1;
                if (lpaVar.d[i2] == i) {
                    str = strArr[i2];
                } else {
                    str = strArr[iBinarySearch];
                }
            } else {
                str = strArr[iBinarySearch];
            }
        } else {
            str = "";
        }
        if ("".equals(str)) {
            appendable.append("&#x").append(Integer.toHexString(i)).append(';');
        } else {
            appendable.append('&').append(str).append(';');
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0056  */
    /* JADX WARN: Code duplicated, block: B:55:0x0099  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fa  */
    public static void b(Appendable appendable, String str, qk9 qk9Var, boolean z, boolean z2, boolean z3, boolean z4) throws IOException {
        String str2;
        char c;
        lpa lpaVar = qk9Var.b;
        CharsetEncoder charsetEncoderB = (CharsetEncoder) qk9Var.d.get();
        if (charsetEncoderB == null) {
            charsetEncoderB = qk9Var.b();
        }
        kpa kpaVar = qk9Var.e;
        int length = str.length();
        int iCharCount = 0;
        boolean z5 = false;
        boolean zCanEncode = false;
        boolean z6 = false;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            zCanEncode = true;
            if (z2) {
                if (!hdx.e(iCodePointAt)) {
                    if (z5) {
                        appendable.append(' ');
                        z5 = false;
                    }
                    z6 = false;
                    if (iCodePointAt < 65536) {
                        c = (char) iCodePointAt;
                        if (c != '\t') {
                            appendable.append(c);
                        } else {
                            appendable.append(c);
                        }
                    } else {
                        str2 = new String(Character.toChars(iCodePointAt));
                        if (charsetEncoderB.canEncode(str2)) {
                            appendable.append(str2);
                        } else {
                            a(appendable, lpaVar, iCodePointAt);
                        }
                    }
                } else if ((!z3 || zCanEncode) && !z6) {
                    if (z4) {
                        z5 = true;
                    } else {
                        appendable.append(' ');
                        z6 = true;
                    }
                }
            } else if (iCodePointAt < 65536) {
                c = (char) iCodePointAt;
                if (c != '\t' || c == '\n' || c == '\r') {
                    appendable.append(c);
                } else if (c != '\"') {
                    if (c == '&') {
                        appendable.append("&amp;");
                    } else if (c != '<') {
                        if (c != '>') {
                            if (c != 160) {
                                if (c < ' ') {
                                    a(appendable, lpaVar, iCodePointAt);
                                } else {
                                    int i = jpa.a[kpaVar.ordinal()];
                                    if (i != 1) {
                                        if (i != 2) {
                                            zCanEncode = charsetEncoderB.canEncode(c);
                                        }
                                    } else if (c >= 128) {
                                        zCanEncode = false;
                                    }
                                    if (zCanEncode) {
                                        appendable.append(c);
                                    } else {
                                        a(appendable, lpaVar, iCodePointAt);
                                    }
                                }
                            } else if (lpaVar != lpa.xhtml) {
                                appendable.append("&nbsp;");
                            } else {
                                appendable.append("&#xa0;");
                            }
                        } else if (z) {
                            appendable.append(c);
                        } else {
                            appendable.append("&gt;");
                        }
                    } else if (!z || lpaVar == lpa.xhtml || qk9Var.f == pk9.xml) {
                        appendable.append("&lt;");
                    } else {
                        appendable.append(c);
                    }
                } else if (z) {
                    appendable.append("&quot;");
                } else {
                    appendable.append(c);
                }
            } else {
                str2 = new String(Character.toChars(iCodePointAt));
                if (charsetEncoderB.canEncode(str2)) {
                    appendable.append(str2);
                } else {
                    a(appendable, lpaVar, iCodePointAt);
                }
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
    }
}
