package defpackage;

import java.io.IOException;
import org.jsoup.UncheckedIOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class is3 extends ony {
    @Override // defpackage.ony
    /* JADX INFO: renamed from: A */
    public final ony g() {
        return (is3) super.g();
    }

    @Override // defpackage.ony, defpackage.m4n
    /* JADX INFO: renamed from: clone */
    public final Object g() {
        return (is3) super.g();
    }

    @Override // defpackage.ony, defpackage.m4n
    public final m4n g() {
        return (is3) super.g();
    }

    @Override // defpackage.ony, defpackage.m4n
    public final String o() {
        return "#cdata";
    }

    @Override // defpackage.ony, defpackage.m4n
    public final void q(Appendable appendable, int i, qk9 qk9Var) throws IOException {
        appendable.append("<![CDATA[").append(y());
    }

    @Override // defpackage.ony, defpackage.m4n
    public final void r(Appendable appendable, int i, qk9 qk9Var) {
        try {
            appendable.append("]]>");
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
