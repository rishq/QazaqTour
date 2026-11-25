package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n5g {
    public static final char[] k = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final ArrayList f;
    public final List g;
    public final String h;
    public final String i;
    public final boolean j;

    public n5g(String str, String str2, String str3, String str4, int i, ArrayList arrayList, ArrayList arrayList2, String str5, String str6) {
        str.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = arrayList;
        this.g = arrayList2;
        this.h = str5;
        this.i = str6;
        this.j = str.equals("https");
    }

    public final String a() {
        if (this.c.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.i;
        return str.substring(StringsKt.Q(str, CoreConstants.COLON_CHAR, length, 4) + 1, StringsKt.Q(str, '@', 0, 6));
    }

    public final String b() {
        int length = this.a.length() + 3;
        String str = this.i;
        int iQ = StringsKt.Q(str, '/', length, 4);
        return str.substring(iQ, ua20.g(str, iQ, str.length(), "?#"));
    }

    public final ArrayList c() {
        int length = this.a.length() + 3;
        String str = this.i;
        int iQ = StringsKt.Q(str, '/', length, 4);
        int iG = ua20.g(str, iQ, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iQ < iG) {
            int i = iQ + 1;
            int iF = ua20.f(str, i, iG, '/');
            arrayList.add(str.substring(i, iF));
            iQ = iF;
        }
        return arrayList;
    }

    public final String d() {
        if (this.g == null) {
            return null;
        }
        String str = this.i;
        int iQ = StringsKt.Q(str, '?', 0, 6) + 1;
        return str.substring(iQ, ua20.f(str, iQ, str.length(), '#'));
    }

    public final String e() {
        if (this.b.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.i;
        return str.substring(length, ua20.g(str, length, str.length(), ":@"));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof n5g) && ((n5g) obj).i.equals(this.i);
    }

    public final m5g f() {
        int i;
        m5g m5gVar = new m5g();
        String str = this.a;
        m5gVar.d = str;
        m5gVar.e = e();
        m5gVar.f = a();
        m5gVar.g = this.d;
        str.getClass();
        if (str.equals("http")) {
            i = 80;
        } else {
            i = str.equals("https") ? 443 : -1;
        }
        int i2 = this.e;
        m5gVar.b = i2 != i ? i2 : -1;
        ArrayList arrayList = m5gVar.c;
        arrayList.clear();
        arrayList.addAll(c());
        String strD = d();
        String strSubstring = null;
        m5gVar.i = strD != null ? pk5.J(pk5.A(0, 0, 211, strD, " \"'<>#", true)) : null;
        if (this.h != null) {
            String str2 = this.i;
            strSubstring = str2.substring(StringsKt.Q(str2, '#', 0, 6) + 1);
        }
        m5gVar.h = strSubstring;
        return m5gVar;
    }

    public final String g() {
        List list = this.g;
        if (list == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        pk5.K(sb, list);
        return sb.toString();
    }

    public final String h() {
        m5g m5gVar;
        try {
            m5gVar = new m5g();
            m5gVar.f(this, "/...");
        } catch (IllegalArgumentException unused) {
            m5gVar = null;
        }
        m5gVar.getClass();
        m5gVar.e = pk5.A(0, 0, 251, "", " \"':;<=>@[]^`{}|/\\?#", false);
        m5gVar.f = pk5.A(0, 0, 251, "", " \"':;<=>@[]^`{}|/\\?#", false);
        return m5gVar.c().i;
    }

    public final int hashCode() {
        return this.i.hashCode();
    }

    public final URI i() {
        m5g m5gVarF = f();
        ArrayList arrayList = m5gVarF.c;
        String str = (String) m5gVarF.g;
        m5gVarF.g = str != null ? new Regex("[\"<>^`{|}]").replace(str, "") : null;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.set(i, pk5.A(0, 0, 227, (String) arrayList.get(i), "[]", true));
        }
        ArrayList arrayList2 = (ArrayList) m5gVarF.i;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                String str2 = (String) arrayList2.get(i2);
                arrayList2.set(i2, str2 != null ? pk5.A(0, 0, 195, str2, "\\^`{|}", true) : null);
            }
        }
        String str3 = (String) m5gVarF.h;
        m5gVarF.h = str3 != null ? pk5.A(0, 0, 163, str3, " \"#<>\\^`{|}", true) : null;
        String string = m5gVarF.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                URI uriCreate = URI.create(new Regex("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").replace(string, ""));
                uriCreate.getClass();
                return uriCreate;
            } catch (Exception unused) {
                i1f.q(e);
                return null;
            }
        }
    }

    public final URL j() {
        try {
            return new URL(this.i);
        } catch (MalformedURLException e) {
            i1f.q(e);
            return null;
        }
    }

    public final String toString() {
        return this.i;
    }
}
