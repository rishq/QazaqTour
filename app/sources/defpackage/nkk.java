package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nkk {
    public final String a;
    public final float b;
    public final float c;

    public nkk(String str, float f, float f2) {
        this.a = str;
        this.c = f2;
        this.b = f;
    }

    public final boolean a(String str) {
        String str2 = this.a;
        if (str2.equalsIgnoreCase(str)) {
            return true;
        }
        return str2.endsWith("\r") && str2.substring(0, str2.length() - 1).equalsIgnoreCase(str);
    }
}
