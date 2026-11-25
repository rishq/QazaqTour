package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class dwa extends jwa {
    public String a;
    public Pattern b;

    @Override // defpackage.jwa
    public final boolean a(d0a d0aVar, d0a d0aVar2) {
        String str = this.a;
        return d0aVar2.k(str) && this.b.matcher(d0aVar2.c(str)).find();
    }

    public final String toString() {
        return u.k("[", this.a, "~=", this.b.toString(), "]");
    }
}
