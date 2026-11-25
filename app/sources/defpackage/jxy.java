package defpackage;

import org.jsoup.helper.ValidationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class jxy extends x0 {
    public String d;
    public String e;
    public final StringBuilder f;
    public String g;
    public boolean h;
    public final StringBuilder i;
    public String j;
    public boolean k;
    public boolean l;
    public boolean m;
    public ob2 n;

    public jxy() {
        super((byte) 15);
        this.f = new StringBuilder();
        this.h = false;
        this.i = new StringBuilder();
        this.k = false;
        this.l = false;
        this.m = false;
    }

    public final void V1(char c) {
        this.k = true;
        String str = this.j;
        StringBuilder sb = this.i;
        if (str != null) {
            sb.append(str);
            this.j = null;
        }
        sb.append(c);
    }

    public final void W1(String str) {
        this.k = true;
        String str2 = this.j;
        StringBuilder sb = this.i;
        if (str2 != null) {
            sb.append(str2);
            this.j = null;
        }
        if (sb.length() == 0) {
            this.j = str;
        } else {
            sb.append(str);
        }
    }

    public final void X1(int[] iArr) {
        this.k = true;
        String str = this.j;
        StringBuilder sb = this.i;
        if (str != null) {
            sb.append(str);
            this.j = null;
        }
        for (int i : iArr) {
            sb.appendCodePoint(i);
        }
    }

    public final void Y1(String str) {
        String strReplace = str.replace((char) 0, (char) 65533);
        String str2 = this.d;
        if (str2 != null) {
            strReplace = str2.concat(strReplace);
        }
        this.d = strReplace;
        this.e = syi.K(strReplace.trim());
    }

    public final boolean Z1() {
        return this.n != null;
    }

    public final String a2() {
        String str = this.d;
        if (str == null || str.length() == 0) {
            throw new ValidationException("Must be false");
        }
        return this.d;
    }

    public final void b2(String str) {
        this.d = str;
        this.e = syi.K(str.trim());
    }

    public final void c2() {
        String string;
        ob2 ob2Var = this.n;
        if (ob2Var == null) {
            ob2Var = new ob2();
            this.n = ob2Var;
        }
        boolean z = this.h;
        StringBuilder sb = this.i;
        StringBuilder sb2 = this.f;
        if (z && ob2Var.b < 512) {
            String strTrim = (sb2.length() > 0 ? sb2.toString() : this.g).trim();
            if (strTrim.length() > 0) {
                if (this.k) {
                    string = sb.length() > 0 ? sb.toString() : this.j;
                } else {
                    string = this.l ? "" : null;
                }
                this.n.d(strTrim, string);
            }
        }
        x0.y1(sb2);
        this.g = null;
        this.h = false;
        x0.y1(sb);
        this.j = null;
        this.k = false;
        this.l = false;
    }

    @Override // defpackage.x0
    /* JADX INFO: renamed from: d2 */
    public jxy x1() {
        this.d = null;
        this.e = null;
        x0.y1(this.f);
        this.g = null;
        this.h = false;
        x0.y1(this.i);
        this.j = null;
        this.l = false;
        this.k = false;
        this.m = false;
        this.n = null;
        return this;
    }
}
