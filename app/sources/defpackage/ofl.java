package defpackage;

import android.content.Context;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ofl implements po00 {
    public final List b;

    public ofl(po00... po00VarArr) {
        if (po00VarArr.length != 0) {
            this.b = Arrays.asList(po00VarArr);
        } else {
            k530.l("MultiTransformation must contain at least one Transformation");
            throw null;
        }
    }

    @Override // defpackage.po00
    public final iat a(Context context, iat iatVar, int i, int i2) {
        Iterator it = this.b.iterator();
        iat iatVar2 = iatVar;
        while (it.hasNext()) {
            iat iatVarA = ((po00) it.next()).a(context, iatVar2, i, i2);
            if (iatVar2 != null && !iatVar2.equals(iatVar) && !iatVar2.equals(iatVarA)) {
                iatVar2.c();
            }
            iatVar2 = iatVarA;
        }
        return iatVar2;
    }

    @Override // defpackage.wgh
    public final void b(MessageDigest messageDigest) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((po00) it.next()).b(messageDigest);
        }
    }

    @Override // defpackage.wgh
    public final boolean equals(Object obj) {
        if (obj instanceof ofl) {
            return this.b.equals(((ofl) obj).b);
        }
        return false;
    }

    @Override // defpackage.wgh
    public final int hashCode() {
        return this.b.hashCode();
    }
}
