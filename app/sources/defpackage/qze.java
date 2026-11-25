package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.a;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qze implements po00 {
    public final po00 b;

    public qze(po00 po00Var) {
        mcj.I(po00Var, "Argument must not be null");
        this.b = po00Var;
    }

    @Override // defpackage.po00
    public final iat a(Context context, iat iatVar, int i, int i2) {
        oze ozeVar = (oze) iatVar.get();
        yc3 yc3Var = new yc3(a.a(context).c, ((uze) ozeVar.b.b).l);
        po00 po00Var = this.b;
        iat iatVarA = po00Var.a(context, yc3Var, i, i2);
        if (yc3Var != iatVarA) {
            yc3Var.c();
        }
        ((uze) ozeVar.b.b).c(po00Var, (Bitmap) iatVarA.get());
        return iatVar;
    }

    @Override // defpackage.wgh
    public final void b(MessageDigest messageDigest) {
        this.b.b(messageDigest);
    }

    @Override // defpackage.wgh
    public final boolean equals(Object obj) {
        if (obj instanceof qze) {
            return this.b.equals(((qze) obj).b);
        }
        return false;
    }

    @Override // defpackage.wgh
    public final int hashCode() {
        return this.b.hashCode();
    }
}
