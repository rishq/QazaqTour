package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s530 implements r530 {
    public final String b;
    public final tmg c;
    public final tmg d;

    public s530(String str) {
        this.b = str;
        this.c = new tmg(str);
        this.d = new tmg(str.concat(" maximum"));
    }

    public final String toString() {
        return this.b;
    }
}
