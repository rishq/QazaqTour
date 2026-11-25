package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class hxy extends jxy {
    public hxy() {
        this.c = kxy.EndTag;
    }

    @Override // defpackage.x0
    public final String toString() {
        StringBuilder sb = new StringBuilder("</");
        String str = this.d;
        if (str == null) {
            str = "[unset]";
        }
        return u.p(sb, str, ">");
    }
}
