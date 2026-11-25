package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.a;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ks9 implements po00 {
    public final po00 b;
    public final boolean c;

    public ks9(po00 po00Var, boolean z) {
        this.b = po00Var;
        this.c = z;
    }

    @Override // defpackage.po00
    public final iat a(Context context, iat iatVar, int i, int i2) {
        xc3 xc3Var = a.a(context).c;
        Drawable drawable = (Drawable) iatVar.get();
        yc3 yc3VarM = d0f.M(xc3Var, drawable, i, i2);
        if (yc3VarM == null) {
            if (!this.c) {
                return iatVar;
            }
            i1f.w("Unable to convert ", drawable, " to a Bitmap");
            return null;
        }
        iat iatVarA = this.b.a(context, yc3VarM, i, i2);
        if (!iatVarA.equals(yc3VarM)) {
            return new yc3(context.getResources(), iatVarA);
        }
        iatVarA.c();
        return iatVar;
    }

    @Override // defpackage.wgh
    public final void b(MessageDigest messageDigest) {
        this.b.b(messageDigest);
    }

    @Override // defpackage.wgh
    public final boolean equals(Object obj) {
        if (obj instanceof ks9) {
            return this.b.equals(((ks9) obj).b);
        }
        return false;
    }

    @Override // defpackage.wgh
    public final int hashCode() {
        return this.b.hashCode();
    }
}
