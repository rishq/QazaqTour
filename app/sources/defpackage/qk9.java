package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class qk9 implements Cloneable {
    public kpa e;
    public lpa b = lpa.base;
    public Charset c = ha8.a;
    public final ThreadLocal d = new ThreadLocal();
    public final pk9 f = pk9.html;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final qk9 clone() {
        try {
            qk9 qk9Var = (qk9) super.clone();
            String strName = this.c.name();
            qk9Var.getClass();
            qk9Var.c = Charset.forName(strName);
            qk9Var.b = lpa.valueOf(this.b.name());
            return qk9Var;
        } catch (CloneNotSupportedException e) {
            i1f.q(e);
            return null;
        }
    }

    public final CharsetEncoder b() {
        kpa kpaVar;
        CharsetEncoder charsetEncoderNewEncoder = this.c.newEncoder();
        this.d.set(charsetEncoderNewEncoder);
        String strName = charsetEncoderNewEncoder.charset().name();
        if (strName.equals("US-ASCII")) {
            kpaVar = kpa.ascii;
        } else {
            kpaVar = strName.startsWith("UTF-") ? kpa.utf : kpa.fallback;
        }
        this.e = kpaVar;
        return charsetEncoderNewEncoder;
    }
}
