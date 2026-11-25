package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fvd {
    public static final ckl e = ckl.g("<root>");
    public final String a;
    public transient evd b;
    public transient fvd c;
    public transient ckl d;

    static {
        Pattern.compile("\\.").getClass();
    }

    public fvd(evd evdVar, String str) {
        str.getClass();
        this.a = str;
        this.b = evdVar;
    }

    public static final List f(fvd fvdVar) {
        if (fvdVar.c()) {
            return new ArrayList();
        }
        List listF = f(fvdVar.e());
        listF.add(fvdVar.g());
        return listF;
    }

    public final fvd a(ckl cklVar) {
        String strB;
        cklVar.getClass();
        if (c()) {
            strB = cklVar.b();
        } else {
            strB = this.a + CoreConstants.DOT + cklVar.b();
        }
        strB.getClass();
        return new fvd(strB, this, cklVar);
    }

    public final void b() {
        String str = this.a;
        int length = str.length() - 1;
        boolean z = false;
        while (true) {
            if (length >= 0) {
                char cCharAt = str.charAt(length);
                if (cCharAt == '.' && !z) {
                    break;
                }
                if (cCharAt == '`') {
                    z = !z;
                }
                length--;
            } else {
                length = -1;
                break;
            }
        }
        if (length >= 0) {
            this.d = ckl.d(str.substring(length + 1));
            this.c = new fvd(str.substring(0, length));
        } else {
            this.d = ckl.d(str);
            this.c = evd.c.a;
        }
    }

    public final boolean c() {
        return this.a.length() == 0;
    }

    public final boolean d() {
        return this.b != null || StringsKt.Q(this.a, '<', 0, 6) < 0;
    }

    public final fvd e() {
        fvd fvdVar = this.c;
        if (fvdVar != null) {
            return fvdVar;
        }
        if (c()) {
            k530.f("root");
            return null;
        }
        b();
        fvd fvdVar2 = this.c;
        fvdVar2.getClass();
        return fvdVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof fvd) {
            return Intrinsics.f(this.a, ((fvd) obj).a);
        }
        return false;
    }

    public final ckl g() {
        ckl cklVar = this.d;
        if (cklVar != null) {
            return cklVar;
        }
        if (c()) {
            k530.f("root");
            return null;
        }
        b();
        ckl cklVar2 = this.d;
        cklVar2.getClass();
        return cklVar2;
    }

    public final boolean h(ckl cklVar) {
        cklVar.getClass();
        if (!c()) {
            String str = this.a;
            int iQ = StringsKt.Q(str, CoreConstants.DOT, 0, 6);
            if (iQ == -1) {
                iQ = str.length();
            }
            int i = iQ;
            String strB = cklVar.b();
            strB.getClass();
            if (i == strB.length() && c.o(0, 0, i, this.a, strB, false)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final evd i() {
        evd evdVar = this.b;
        if (evdVar != null) {
            return evdVar;
        }
        evd evdVar2 = new evd(this);
        this.b = evdVar2;
        return evdVar2;
    }

    public final String toString() {
        if (!c()) {
            return this.a;
        }
        String strB = e.b();
        strB.getClass();
        return strB;
    }

    public fvd(String str) {
        this.a = str;
    }

    public fvd(String str, fvd fvdVar, ckl cklVar) {
        this.a = str;
        this.c = fvdVar;
        this.d = cklVar;
    }
}
