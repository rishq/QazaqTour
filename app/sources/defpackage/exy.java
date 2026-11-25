package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class exy extends x0 {
    public final StringBuilder d;
    public String e;

    public exy() {
        super((byte) 15);
        this.d = new StringBuilder();
        this.c = kxy.Comment;
    }

    public final void V1(char c) {
        String str = this.e;
        StringBuilder sb = this.d;
        if (str != null) {
            sb.append(str);
            this.e = null;
        }
        sb.append(c);
    }

    public final void W1(String str) {
        String str2 = this.e;
        StringBuilder sb = this.d;
        if (str2 != null) {
            sb.append(str2);
            this.e = null;
        }
        if (sb.length() == 0) {
            this.e = str;
        } else {
            sb.append(str);
        }
    }

    @Override // defpackage.x0
    public final String toString() {
        StringBuilder sb = new StringBuilder("<!--");
        String string = this.e;
        if (string == null) {
            string = this.d.toString();
        }
        return u.p(sb, string, "-->");
    }

    @Override // defpackage.x0
    public final void x1() {
        x0.y1(this.d);
        this.e = null;
    }
}
