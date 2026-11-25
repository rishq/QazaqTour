package defpackage;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class bdx extends m3 {
    public final String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bdx(String str, b9h b9hVar) {
        super(b9hVar);
        str.getClass();
        this.f = str;
    }

    @Override // defpackage.m3
    public boolean c() {
        int i = this.b;
        if (i == -1) {
            return false;
        }
        while (true) {
            String str = this.f;
            if (i >= str.length()) {
                this.b = i;
                return false;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.b = i;
                return m3.t(cCharAt);
            }
            i++;
        }
    }

    @Override // defpackage.m3
    public final String e() {
        h('\"');
        int i = this.b;
        String str = this.f;
        int iQ = StringsKt.Q(str, '\"', i, 4);
        if (iQ == -1) {
            l();
            int i2 = this.b;
            m3.q(this, d6e.B("Expected quotation mark '\"', but had '", (i2 == str.length() || i2 < 0) ? "EOF" : String.valueOf(str.charAt(i2)), "' instead"), i2, null, 4);
            throw null;
        }
        for (int i3 = i; i3 < iQ; i3++) {
            if (str.charAt(i3) == '\\') {
                return k(this.b, i3, str);
            }
        }
        this.b = iQ + 1;
        return str.substring(i, iQ);
    }

    @Override // defpackage.m3
    public byte f() {
        String str;
        int i = this.b;
        while (true) {
            str = this.f;
            if (i == -1 || i >= str.length()) {
                break;
            }
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.b = i2;
                return e78.k(cCharAt);
            }
            i = i2;
        }
        this.b = str.length();
        return (byte) 10;
    }

    @Override // defpackage.m3
    public void h(char c) {
        int i = this.b;
        if (i == -1) {
            C(c);
            throw null;
        }
        while (true) {
            String str = this.f;
            if (i >= str.length()) {
                this.b = -1;
                C(c);
                throw null;
            }
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.b = i2;
                if (cCharAt == c) {
                    return;
                }
                C(c);
                throw null;
            }
            i = i2;
        }
    }

    @Override // defpackage.m3
    public final CharSequence s() {
        return this.f;
    }

    @Override // defpackage.m3
    public final String u(String str, boolean z) {
        str.getClass();
        int i = this.b;
        try {
            if (f() == 6 && Intrinsics.f(w(z), str)) {
                this.d = null;
                if (f() == 5) {
                    return w(z);
                }
            }
            return null;
        } finally {
            this.b = i;
            this.d = null;
        }
    }

    @Override // defpackage.m3
    public final int x(int i) {
        if (i < this.f.length()) {
            return i;
        }
        return -1;
    }

    @Override // defpackage.m3
    public int y() {
        char cCharAt;
        int i = this.b;
        if (i == -1) {
            return i;
        }
        while (true) {
            String str = this.f;
            if (i >= str.length() || !((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
                break;
            }
            i++;
        }
        this.b = i;
        return i;
    }
}
