package defpackage;

import android.graphics.RectF;
import android.util.Rational;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cw1 implements Comparator {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;

    public cw1(Rational rational, Rational rational2) {
        this.b = (byte) 1;
        this.d = rational2 == null ? new Rational(4, 3) : rational2;
        this.c = b(rational);
    }

    public static float a(RectF rectF, RectF rectF2) {
        return (rectF.width() < rectF2.width() ? rectF.width() : rectF2.width()) * (rectF.height() < rectF2.height() ? rectF.height() : rectF2.height());
    }

    public RectF b(Rational rational) {
        float fFloatValue = rational.floatValue();
        Rational rational2 = (Rational) this.d;
        if (fFloatValue == rational2.floatValue()) {
            return new RectF(0.0f, 0.0f, rational2.getNumerator(), rational2.getDenominator());
        }
        return rational.floatValue() > rational2.floatValue() ? new RectF(0.0f, 0.0f, rational2.getNumerator(), (rational.getDenominator() * rational2.getNumerator()) / rational.getNumerator()) : new RectF(0.0f, 0.0f, (rational.getNumerator() * rational2.getDenominator()) / rational.getDenominator(), rational2.getDenominator());
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.b;
        boolean z = false;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ov3 ov3Var = ((dw1) obj4).c;
                vie vieVar = (vie) obj3;
                smq smqVar = ((dra) obj).g;
                Double dValueOf = Double.valueOf(ov3Var.a(vieVar, new vie(smqVar.a, smqVar.b, (n3l) null)));
                smq smqVar2 = ((dra) obj2).g;
                return dValueOf.compareTo(Double.valueOf(ov3Var.a(vieVar, new vie(smqVar2.a, smqVar2.b, (n3l) null))));
            case 1:
                Rational rational = (Rational) obj;
                Rational rational2 = (Rational) obj2;
                RectF rectF = (RectF) obj4;
                if (rational.equals(rational2)) {
                    return 0;
                }
                RectF rectFB = b(rational);
                RectF rectFB2 = b(rational2);
                boolean z2 = rectFB.width() >= rectF.width() && rectFB.height() >= rectF.height();
                if (rectFB2.width() >= rectF.width() && rectFB2.height() >= rectF.height()) {
                    z = true;
                }
                if (z2 && z) {
                    return (int) Math.signum((rectFB.height() * rectFB.width()) - (rectFB2.height() * rectFB2.width()));
                }
                if (z2) {
                    return -1;
                }
                if (z) {
                    return 1;
                }
                return -((int) Math.signum(a(rectFB, rectF) - a(rectFB2, rectF)));
            case 2:
                Set set = (Set) obj3;
                int iCompare = ((qa2) obj4).compare(obj, obj2);
                return iCompare != 0 ? iCompare : Boolean.valueOf(set.contains(Long.valueOf(((oum) obj2).a.b))).compareTo(Boolean.valueOf(set.contains(Long.valueOf(((oum) obj).a.b))));
            default:
                b140 b140Var = (b140) obj;
                b140 b140Var2 = (b140) obj2;
                sy30 sy30Var = (sy30) obj4;
                gi40 gi40Var = (gi40) obj3;
                if (b140Var instanceof g540) {
                    return !(b140Var2 instanceof g540) ? 1 : 0;
                }
                if (b140Var2 instanceof g540) {
                    return -1;
                }
                return sy30Var == null ? b140Var.d().compareTo(b140Var2.d()) : (int) y450.a(sy30Var.a(gi40Var, Arrays.asList(b140Var, b140Var2)).c().doubleValue());
        }
    }

    public /* synthetic */ cw1(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
