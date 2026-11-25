package defpackage;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class y660 implements a350 {
    public static final y660 d;
    public static final y660 e;
    public static final y660 f;
    public static final y660 g;
    public static final y660 h;
    public final /* synthetic */ byte b;
    public final String c;

    static {
        byte b = 0;
        d = new y660("ENABLED", b);
        e = new y660("DISABLED", b);
        f = new y660("DESTROYED", b);
        byte b2 = 1;
        g = new y660("TINK", b2);
        h = new y660("NO_PREFIX", b2);
    }

    public y660(String str) {
        this.b = (byte) 2;
        str.getClass();
        this.c = str;
    }

    public static CharSequence d(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    public static y660 e(rd50 rd50Var) {
        String str;
        rd50Var.k(2);
        int iT = rd50Var.t();
        int i = iT >> 1;
        int i2 = iT & 1;
        byte b = 3;
        int iT2 = rd50Var.t() >> 3;
        if (i == 4 || i == 5 || i == 7 || i == 8) {
            str = "dvhe";
        } else if (i == 9) {
            str = "dvav";
        } else {
            if (i != 10) {
                return null;
            }
            str = "dav1";
        }
        int i3 = iT2 | (i2 << 5);
        StringBuilder sb = new StringBuilder(str);
        sb.append(i < 10 ? ".0" : ".");
        sb.append(i);
        return new y660(rr4.q(sb, i3 < 10 ? ".0" : ".", i3), b);
    }

    @Override // defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        ((b450) obj).G(this.c);
    }

    public void b(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                sb.append(d(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) this.c);
                    sb.append(d(it.next()));
                }
            }
        } catch (IOException e2) {
            k530.h(e2);
        }
    }

    public String c(List list) {
        Iterator it = list.iterator();
        StringBuilder sb = new StringBuilder();
        b(sb, it);
        return sb.toString();
    }

    public String toString() {
        byte b = this.b;
        String str = this.c;
        switch (b) {
            case 0:
            case 1:
                return str;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ y660(String str, byte b) {
        this.b = b;
        this.c = str;
    }
}
