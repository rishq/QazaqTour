package defpackage;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import io.netty.handler.codec.rtsp.RtspHeaders;
import io.netty.handler.ssl.ApplicationProtocolNames;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class c6y implements Cloneable {
    public static final HashMap k = new HashMap();
    public static final String[] l;
    public static final String[] m;
    public static final String[] n;
    public static final String[] o;
    public static final String[] p;
    public static final String[] q;
    public String b;
    public final String c;
    public boolean d = true;
    public boolean e = true;
    public boolean f = false;
    public boolean g = false;
    public boolean h = false;
    public boolean i = false;
    public boolean j = false;

    static {
        String[] strArr = {"html", "head", "body", "frameset", "script", "noscript", "style", "meta", "link", LinkHeader.Parameters.Title, "frame", "noframes", "section", "nav", "aside", "hgroup", "header", "footer", "p", "h1", ApplicationProtocolNames.HTTP_2, "h3", "h4", "h5", "h6", "ul", "ol", "pre", "div", "blockquote", "hr", "address", "figure", "figcaption", "form", "fieldset", "ins", "del", "dl", "dt", "dd", "li", "table", "caption", "thead", "tfoot", "tbody", "colgroup", "col", "tr", "th", "td", ContentType.Video.TYPE, ContentType.Audio.TYPE, "canvas", "details", "menu", "plaintext", "template", "article", "main", "svg", "math", "center", "template", "dir", "applet", "marquee", "listing"};
        l = new String[]{"object", "base", ContentType.Font.TYPE, "tt", IntegerTokenConverter.CONVERTER_KEY, "b", "u", "big", "small", "em", "strong", "dfn", "code", "samp", "kbd", "var", "cite", "abbr", RtspHeaders.Values.TIME, "acronym", "mark", "ruby", "rt", "rp", "a", "img", "br", "wbr", b40.PRESENTATION_TYPE_MAP, "q", "sub", "sup", "bdo", "iframe", "embed", "span", "input", "select", "textarea", onh.MAP_MARKER_TYPE, "button", "optgroup", "option", "legend", "datalist", "keygen", "output", "progress", "meter", "area", "param", "source", "track", "summary", "command", "device", "area", "basefont", "bgsound", "menuitem", "param", "source", "track", "data", "bdi", "s", "strike", "nobr"};
        m = new String[]{"meta", "link", "base", "frame", "img", "br", "wbr", "embed", "hr", "input", "keygen", "col", "command", "device", "area", "basefont", "bgsound", "menuitem", "param", "source", "track"};
        n = new String[]{LinkHeader.Parameters.Title, "a", "p", "h1", ApplicationProtocolNames.HTTP_2, "h3", "h4", "h5", "h6", "pre", "address", "li", "th", "td", "script", "style", "ins", "del", "s"};
        o = new String[]{"pre", "plaintext", LinkHeader.Parameters.Title, "textarea"};
        p = new String[]{"button", "fieldset", "input", "keygen", "object", "output", "select", "textarea"};
        q = new String[]{"input", "keygen", "object", "select", "textarea"};
        for (int i = 0; i < 69; i++) {
            c6y c6yVar = new c6y(strArr[i]);
            k.put(c6yVar.b, c6yVar);
        }
        for (String str : l) {
            c6y c6yVar2 = new c6y(str);
            c6yVar2.d = false;
            c6yVar2.e = false;
            k.put(c6yVar2.b, c6yVar2);
        }
        for (String str2 : m) {
            c6y c6yVar3 = (c6y) k.get(str2);
            tb20.K(c6yVar3);
            c6yVar3.f = true;
        }
        for (String str3 : n) {
            c6y c6yVar4 = (c6y) k.get(str3);
            tb20.K(c6yVar4);
            c6yVar4.e = false;
        }
        for (String str4 : o) {
            c6y c6yVar5 = (c6y) k.get(str4);
            tb20.K(c6yVar5);
            c6yVar5.h = true;
        }
        for (String str5 : p) {
            c6y c6yVar6 = (c6y) k.get(str5);
            tb20.K(c6yVar6);
            c6yVar6.i = true;
        }
        for (String str6 : q) {
            c6y c6yVar7 = (c6y) k.get(str6);
            tb20.K(c6yVar7);
            c6yVar7.j = true;
        }
    }

    public c6y(String str) {
        this.b = str;
        this.c = syi.K(str);
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final c6y clone() {
        try {
            return (c6y) super.clone();
        } catch (CloneNotSupportedException e) {
            i1f.q(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c6y)) {
            return false;
        }
        c6y c6yVar = (c6y) obj;
        return this.b.equals(c6yVar.b) && this.f == c6yVar.f && this.e == c6yVar.e && this.d == c6yVar.d && this.h == c6yVar.h && this.g == c6yVar.g && this.i == c6yVar.i && this.j == c6yVar.j;
    }

    public final int hashCode() {
        return (((((((((((((this.b.hashCode() * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0)) * 31) + (this.j ? 1 : 0);
    }

    public final String toString() {
        return this.b;
    }
}
