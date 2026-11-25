package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public enum opr {
    HEADING("heading"),
    COURSE("course");

    public final String b;

    opr(String str) {
        this.b = str;
    }

    public final String getValue() {
        return this.b;
    }
}
