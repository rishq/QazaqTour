package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ic3 implements oat {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public ic3(Resources resources, oat oatVar) {
        this.a = (byte) 0;
        this.c = resources;
        this.b = oatVar;
    }

    @Override // defpackage.oat
    public final boolean a(Object obj, bbo bboVar) {
        switch (this.a) {
            case 0:
                return ((oat) this.b).a(obj, bboVar);
            case 1:
                return "android.resource".equals(((Uri) obj).getScheme());
            default:
                return true;
        }
    }

    @Override // defpackage.oat
    public final iat b(Object obj, int i, int i2, bbo bboVar) {
        boolean z;
        ijs ijsVar;
        kza kzaVar;
        switch (this.a) {
            case 0:
                iat iatVarB = ((oat) this.b).b(obj, i, i2, bboVar);
                Resources resources = (Resources) this.c;
                if (iatVarB == null) {
                    return null;
                }
                return new yc3(resources, iatVarB);
            case 1:
                iat iatVarC = ((qat) this.b).c((Uri) obj, bboVar);
                if (iatVarC == null) {
                    return null;
                }
                return d0f.M((xc3) this.c, (Drawable) ((pze) iatVarC).get(), i, i2);
            default:
                InputStream inputStream = (InputStream) obj;
                if (inputStream instanceof ijs) {
                    ijsVar = (ijs) inputStream;
                    z = false;
                } else {
                    z = true;
                    ijsVar = new ijs(inputStream, (lwh) this.c);
                }
                ArrayDeque arrayDeque = kza.d;
                synchronized (arrayDeque) {
                    kzaVar = (kza) arrayDeque.poll();
                    break;
                }
                if (kzaVar == null) {
                    kzaVar = new kza();
                }
                kza kzaVar2 = kzaVar;
                kzaVar2.b = ijsVar;
                gkk gkkVar = new gkk(kzaVar2);
                phm phmVar = new phm(ijsVar, kzaVar2, (byte) 24);
                try {
                    dp9 dp9Var = (dp9) this.b;
                    ArrayList arrayList = dp9Var.d;
                    lwh lwhVar = dp9Var.c;
                    xme xmeVar = new xme();
                    mcj.I(lwhVar, "Argument must not be null");
                    xmeVar.c = lwhVar;
                    xmeVar.d = arrayList;
                    xmeVar.b = new mpd(gkkVar, lwhVar);
                    yc3 yc3VarA = dp9Var.a(xmeVar, i, i2, bboVar, phmVar);
                    kzaVar2.c = null;
                    kzaVar2.b = null;
                    synchronized (arrayDeque) {
                        arrayDeque.offer(kzaVar2);
                        break;
                    }
                    return yc3VarA;
                } finally {
                    kzaVar2.c = null;
                    kzaVar2.b = null;
                    ArrayDeque arrayDeque2 = kza.d;
                    synchronized (arrayDeque2) {
                        arrayDeque2.offer(kzaVar2);
                        if (z) {
                            ijsVar.b();
                        }
                    }
                }
        }
    }

    public /* synthetic */ ic3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
