package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Picture;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ec3 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ec3(int i, int i2, fc3 fc3Var) {
        this.b = (byte) 0;
        this.c = i;
        this.d = i2;
        this.e = fc3Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        int i = 0;
        int i2 = this.d;
        int i3 = this.c;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                fc3 fc3Var = (fc3) obj2;
                dvh dvhVar = (dvh) obj;
                dvhVar.getClass();
                Picture picture = new Picture();
                Canvas canvasBeginRecording = picture.beginRecording(i3, i2);
                canvasBeginRecording.getClass();
                Canvas canvas = e31.a;
                d31 d31Var = new d31();
                d31Var.a = canvasBeginRecording;
                huh layoutDirection = dvhVar.getLayoutDirection();
                m74 m74Var = dvhVar.b;
                long jE = m74Var.e();
                j39 j39VarM = m74Var.c.m();
                huh huhVarN = m74Var.c.n();
                k74 k74VarK = m74Var.c.k();
                long jO = m74Var.c.o();
                rt60 rt60Var = m74Var.c;
                m4f m4fVar = (m4f) rt60Var.c;
                rt60Var.I(dvhVar);
                rt60Var.J(layoutDirection);
                rt60Var.G(d31Var);
                rt60Var.K(jE);
                rt60Var.c = null;
                d31Var.q();
                try {
                    dvhVar.a();
                    d31Var.i();
                    rt60 rt60Var2 = m74Var.c;
                    rt60Var2.I(j39VarM);
                    rt60Var2.J(huhVarN);
                    rt60Var2.G(k74VarK);
                    rt60Var2.K(jO);
                    rt60Var2.c = m4fVar;
                    picture.endRecording();
                    if (((Boolean) ((nqw) fc3Var.c).getValue()).booleanValue()) {
                        uhl uhlVar = fc3Var.b;
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(picture);
                        bitmapCreateBitmap.getClass();
                        Bitmap bitmapCopy = bitmapCreateBitmap.copy(Bitmap.Config.ARGB_8888, false);
                        bitmapCreateBitmap.recycle();
                        bitmapCopy.getClass();
                        ((nqw) uhlVar).setValue(bitmapCopy);
                        ((nqw) fc3Var.c).setValue(Boolean.FALSE);
                    }
                    if (fc3Var.a) {
                        dvhVar.a();
                    }
                    return Unit.a;
                } catch (Throwable th) {
                    d31Var.i();
                    rt60 rt60Var3 = m74Var.c;
                    rt60Var3.I(j39VarM);
                    rt60Var3.J(huhVarN);
                    rt60Var3.G(k74VarK);
                    rt60Var3.K(jO);
                    rt60Var3.c = m4fVar;
                    throw th;
                }
            case 1:
                ((joc) obj2).a.b(new jb5(i3, wf0.Feed, i2, Double.valueOf(((ixa) obj).a)));
                return Unit.a;
            case 2:
                ((idq) obj).h((jdq) obj2, i3, i2, 0.0f);
                return Unit.a;
            case 3:
                v71 v71Var = (v71) obj2;
                j2p j2pVar = (j2p) obj;
                q71 q71Var = j2pVar.a;
                int iD = j2pVar.d(i3);
                int iD2 = j2pVar.d(i2);
                CharSequence charSequence = q71Var.e;
                if (iD < 0 || iD > iD2 || iD2 > charSequence.length()) {
                    StringBuilder sbS = d6e.s(iD, iD2, "start(", ") or end(", ") is out of range [0..");
                    sbS.append(charSequence.length());
                    sbS.append("], or start > end!");
                    hmg.a(sbS.toString());
                }
                Path path = new Path();
                bny bnyVar = q71Var.d;
                bnyVar.f.getSelectionPath(iD, iD2, path);
                int i4 = bnyVar.h;
                if (i4 != 0 && !path.isEmpty()) {
                    path.offset(0.0f, i4);
                }
                v71 v71Var2 = new v71(path);
                v71Var2.l((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(j2pVar.f)) & 4294967295L));
                v71.a(v71Var, v71Var2);
                return Unit.a;
            case 4:
                idq idqVar = (idq) obj;
                idqVar.getClass();
                for (jdq jdqVar : (ArrayList) obj2) {
                    idqVar.r(jdqVar, i, (i3 - jdqVar.c) / 2, 0.0f);
                    i += jdqVar.b + i2;
                }
                return Unit.a;
            default:
                sqw sqwVar = (sqw) obj2;
                guh guhVar = (guh) obj;
                guhVar.getClass();
                Integer numValueOf = Integer.valueOf(i3);
                guh guhVarT = guhVar.T();
                sqwVar.put(numValueOf, new ndv(((int) Float.intBitsToFloat((int) ((guhVarT != null ? guhVarT.w(guhVar, 0L) : 0L) >> 32))) - i2, (i2 * 2) + ((int) (guhVar.g() >> 32))));
                return Unit.a;
        }
    }

    public /* synthetic */ ec3(Object obj, int i, int i2, byte b) {
        this.b = b;
        this.e = obj;
        this.c = i;
        this.d = i2;
    }
}
