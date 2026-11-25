package defpackage;

import android.net.Uri;
import ch.qos.logback.core.joran.action.Action;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wp10 implements u6l {
    public static final Set b = Collections.unmodifiableSet(new HashSet(Arrays.asList(Action.FILE_ATTRIBUTE, "content", "android.resource")));
    public final vp10 a;

    public wp10(vp10 vp10Var) {
        this.a = vp10Var;
    }

    @Override // defpackage.u6l
    public final s6l a(Object obj, int i, int i2, bbo bboVar) {
        n78 r62Var;
        Uri uri = (Uri) obj;
        jgn jgnVar = new jgn(uri);
        vp10 vp10Var = this.a;
        switch (vp10Var.a) {
            case 0:
                r62Var = new r62(vp10Var.b, uri, (byte) 0);
                break;
            case 1:
                r62Var = new r62(vp10Var.b, uri, (byte) 1);
                break;
            default:
                r62Var = new dcx((byte) 1, uri, vp10Var.b);
                break;
        }
        return new s6l(jgnVar, r62Var);
    }

    @Override // defpackage.u6l
    public final boolean b(Object obj) {
        return b.contains(((Uri) obj).getScheme());
    }
}
