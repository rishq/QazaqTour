package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class eny {
    public final dny a;
    public final tel b;
    public final long c;
    public final float d;
    public final float e;
    public final ArrayList f;

    public eny(dny dnyVar, tel telVar, long j) {
        this.a = dnyVar;
        this.b = telVar;
        this.c = j;
        ArrayList arrayList = telVar.h;
        float fD = 0.0f;
        this.d = arrayList.isEmpty() ? 0.0f : ((j2p) arrayList.get(0)).a.d.d(0);
        if (!arrayList.isEmpty()) {
            j2p j2pVar = (j2p) CollectionsKt.d0(arrayList);
            bny bnyVar = j2pVar.a.d;
            fD = bnyVar.d(bnyVar.g - 1) + j2pVar.f;
        }
        this.e = fD;
        this.f = telVar.g;
    }

    public final fat a(int i) {
        tel telVar = this.b;
        telVar.k(i);
        int length = ((vf1) telVar.a.b).c.length();
        ArrayList arrayList = telVar.h;
        j2p j2pVar = (j2p) arrayList.get(i == length ? arrayList.size() - 1 : vbh.w(i, arrayList));
        return j2pVar.a.d.f.isRtlCharAt(j2pVar.d(i)) ? fat.Rtl : fat.Ltr;
    }

    public final zis b(int i) {
        float fI;
        float fI2;
        float fH;
        float fH2;
        tel telVar = this.b;
        telVar.j(i);
        ArrayList arrayList = telVar.h;
        j2p j2pVar = (j2p) arrayList.get(vbh.w(i, arrayList));
        q71 q71Var = j2pVar.a;
        int iD = j2pVar.d(i);
        CharSequence charSequence = q71Var.e;
        if (iD < 0 || iD >= charSequence.length()) {
            StringBuilder sbO = fbu.o(iD, "offset(", ") is out of bounds [0,");
            sbO.append(charSequence.length());
            sbO.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
            hmg.a(sbO.toString());
        }
        bny bnyVar = q71Var.d;
        Layout layout = bnyVar.f;
        int lineForOffset = layout.getLineForOffset(iD);
        float fG = bnyVar.g(lineForOffset);
        float fE = bnyVar.e(lineForOffset);
        boolean z = layout.getParagraphDirection(lineForOffset) == 1;
        boolean zIsRtlCharAt = layout.isRtlCharAt(iD);
        if (!z || zIsRtlCharAt) {
            if (z && zIsRtlCharAt) {
                fH = bnyVar.i(iD, false);
                fH2 = bnyVar.i(iD + 1, true);
            } else if (zIsRtlCharAt) {
                fH = bnyVar.h(iD, false);
                fH2 = bnyVar.h(iD + 1, true);
            } else {
                fI = bnyVar.i(iD, false);
                fI2 = bnyVar.i(iD + 1, true);
            }
            float f = fH;
            fI = fH2;
            fI2 = f;
        } else {
            fI = bnyVar.h(iD, false);
            fI2 = bnyVar.h(iD + 1, true);
        }
        RectF rectF = new RectF(fI, fG, fI2, fE);
        return j2pVar.a(new zis(rectF.left, rectF.top, rectF.right, rectF.bottom));
    }

    public final zis c(int i) {
        tel telVar = this.b;
        telVar.k(i);
        int length = ((vf1) telVar.a.b).c.length();
        ArrayList arrayList = telVar.h;
        j2p j2pVar = (j2p) arrayList.get(i == length ? arrayList.size() - 1 : vbh.w(i, arrayList));
        q71 q71Var = j2pVar.a;
        int iD = j2pVar.d(i);
        CharSequence charSequence = q71Var.e;
        bny bnyVar = q71Var.d;
        if (iD < 0 || iD > charSequence.length()) {
            StringBuilder sbO = fbu.o(iD, "offset(", ") is out of bounds [0,");
            sbO.append(charSequence.length());
            sbO.append(']');
            hmg.a(sbO.toString());
        }
        float fH = bnyVar.h(iD, false);
        int lineForOffset = bnyVar.f.getLineForOffset(iD);
        return j2pVar.a(new zis(fH, bnyVar.g(lineForOffset), fH, bnyVar.e(lineForOffset)));
    }

    public final boolean d() {
        tel telVar = this.b;
        return telVar.c || ((float) ((int) (this.c & 4294967295L))) < telVar.e;
    }

    public final boolean e() {
        return ((float) ((int) (this.c >> 32))) < this.b.d || d();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof eny) {
            eny enyVar = (eny) obj;
            if (Intrinsics.f(this.a, enyVar.a) && this.b == enyVar.b && uug.a(this.c, enyVar.c) && this.d == enyVar.d && this.e == enyVar.e && this.f.equals(enyVar.f)) {
                return true;
            }
        }
        return false;
    }

    public final float f(int i) {
        tel telVar = this.b;
        telVar.l(i);
        ArrayList arrayList = telVar.h;
        j2p j2pVar = (j2p) arrayList.get(vbh.x(i, arrayList));
        q71 q71Var = j2pVar.a;
        int i2 = i - j2pVar.d;
        bny bnyVar = q71Var.d;
        return bnyVar.f.getLineLeft(i2) + (i2 == bnyVar.g + (-1) ? bnyVar.j : 0.0f);
    }

    public final float g(int i) {
        tel telVar = this.b;
        telVar.l(i);
        ArrayList arrayList = telVar.h;
        j2p j2pVar = (j2p) arrayList.get(vbh.x(i, arrayList));
        q71 q71Var = j2pVar.a;
        int i2 = i - j2pVar.d;
        bny bnyVar = q71Var.d;
        return bnyVar.f.getLineRight(i2) + (i2 == bnyVar.g + (-1) ? bnyVar.k : 0.0f);
    }

    public final int h(int i) {
        tel telVar = this.b;
        telVar.l(i);
        ArrayList arrayList = telVar.h;
        j2p j2pVar = (j2p) arrayList.get(vbh.x(i, arrayList));
        q71 q71Var = j2pVar.a;
        return q71Var.d.f.getLineStart(i - j2pVar.d) + j2pVar.b;
    }

    public final int hashCode() {
        return this.f.hashCode() + h18.b(h18.b(u.b((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), this.d, 31), this.e, 31);
    }

    public final fat i(int i) {
        tel telVar = this.b;
        telVar.k(i);
        int length = ((vf1) telVar.a.b).c.length();
        ArrayList arrayList = telVar.h;
        j2p j2pVar = (j2p) arrayList.get(i == length ? arrayList.size() - 1 : vbh.w(i, arrayList));
        q71 q71Var = j2pVar.a;
        int iD = j2pVar.d(i);
        bny bnyVar = q71Var.d;
        return bnyVar.f.getParagraphDirection(bnyVar.f.getLineForOffset(iD)) == 1 ? fat.Ltr : fat.Rtl;
    }

    public final v71 j(int i, int i2) {
        tel telVar = this.b;
        vf1 vf1Var = (vf1) telVar.a.b;
        if (i < 0 || i > i2 || i2 > vf1Var.c.length()) {
            StringBuilder sbS = d6e.s(i, i2, "Start(", ") or End(", ") is out of range [0..");
            sbS.append(vf1Var.c.length());
            sbS.append("), or start > end!");
            hmg.a(sbS.toString());
        }
        if (i == i2) {
            return z71.a();
        }
        v71 v71VarA = z71.a();
        vbh.z(telVar.h, uny.a(i, i2), new ec3(v71VarA, i, i2, (byte) 3));
        return v71VarA;
    }

    public final long k(int i) {
        tel telVar = this.b;
        telVar.k(i);
        int length = ((vf1) telVar.a.b).c.length();
        ArrayList arrayList = telVar.h;
        j2p j2pVar = (j2p) arrayList.get(i == length ? arrayList.size() - 1 : vbh.w(i, arrayList));
        q71 q71Var = j2pVar.a;
        int iD = j2pVar.d(i);
        bq8 bq8VarJ = q71Var.d.j();
        return j2pVar.b(uny.a(f9j.v(bq8VarJ, iD), f9j.u(bq8VarJ, iD)), false);
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.a + ", multiParagraph=" + this.b + ", size=" + ((Object) uug.b(this.c)) + ", firstBaseline=" + this.d + ", lastBaseline=" + this.e + ", placeholderRects=" + this.f + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
