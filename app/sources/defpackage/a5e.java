package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class a5e {
    public final evd a;
    public final String b;
    public final int c;

    public a5e(evd evdVar, String str, int i) {
        evdVar.getClass();
        this.a = evdVar;
        this.b = str;
        this.c = i;
    }

    public final ckl a(int i) {
        return ckl.e(this.b + i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append(CoreConstants.DOT);
        return u.o(sb, this.b, 'N');
    }
}
