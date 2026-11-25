package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pl1 {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;

    public pl1(byte b) {
        this.a = b;
        switch (b) {
            case 4:
                this.c = new cil(new wyg[16]);
                break;
            case 5:
                break;
            default:
                this.c = new Object[2];
                this.d = new double[2];
                break;
        }
    }

    public void a(int i, wyh wyhVar) {
        if (i < 0) {
            jmg.a("size should be >=0");
        }
        if (i == 0) {
            return;
        }
        wyg wygVar = new wyg(this.b, i, wyhVar);
        this.b += i;
        ((cil) this.c).c(wygVar);
    }

    public void b(Object obj) {
        obj.getClass();
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        this.b = i + 1;
        objArr[i] = obj;
    }

    public void c() {
        b51 b51Var;
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            ps9.a(drawable);
        }
        if (drawable == null || (b51Var = (b51) this.d) == null) {
            return;
        }
        int[] drawableState = imageView.getDrawableState();
        PorterDuff.Mode mode = ll1.b;
        yat.i(drawable, b51Var, drawableState);
    }

    public hqs d(boolean z) {
        vfg vfgVar;
        vfg vfgVar2;
        if (z && (vfgVar2 = (vfg) this.d) != null) {
            throw vfgVar2.a();
        }
        hqs hqsVarK = hqs.k(this.b, (Object[]) this.c, this);
        if (!z || (vfgVar = (vfg) this.d) == null) {
            return hqsVarK;
        }
        throw vfgVar.a();
    }

    public wyg e(int i) {
        if (i < 0 || i >= this.b) {
            StringBuilder sbO = fbu.o(i, "Index ", ", size ");
            sbO.append(this.b);
            jmg.e(sbO.toString());
        }
        wyg wygVar = (wyg) this.d;
        if (wygVar != null) {
            int i2 = wygVar.a;
            if (i < wygVar.b + i2 && i2 <= i) {
                return wygVar;
            }
        }
        cil cilVar = (cil) this.c;
        wyg wygVar2 = (wyg) cilVar.b[a930.n(i, cilVar)];
        this.d = wygVar2;
        return wygVar2;
    }

    public void f(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.c;
        Context context = imageView.getContext();
        int[] iArr = kwr.f;
        c9j c9jVarQ = c9j.q(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) c9jVarQ.d;
        tj20.n(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) c9jVarQ.d, i, 0);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = cn1.Q(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                ps9.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(c9jVarQ.l(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(ps9.c(typedArray.getInt(3, -1), null));
            }
        } finally {
            c9jVarQ.u();
        }
    }

    public void g(Object obj, Object obj2) {
        int i = (this.b + 1) * 2;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, ifg.f(objArr.length, i));
        }
        szr.l(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 * 2;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
    }

    public void h(Set set) {
        if (set instanceof Collection) {
            int size = (set.size() + this.b) * 2;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, ifg.f(objArr.length, size));
            }
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            g(entry.getKey(), entry.getValue());
        }
    }

    public void i(int i) {
        ImageView imageView = (ImageView) this.c;
        if (i != 0) {
            Drawable drawableQ = cn1.Q(imageView.getContext(), i);
            if (drawableQ != null) {
                ps9.a(drawableQ);
            }
            imageView.setImageDrawable(drawableQ);
        } else {
            imageView.setImageDrawable(null);
        }
        c();
    }

    public double[] j() {
        Object[] objArr = (Object[]) this.c;
        double[] dArr = (double[]) this.d;
        int length = 0;
        int i = 0;
        while (true) {
            Object obj = objArr[i];
            length += obj != null ? ((double[]) obj).length : 1;
            if (i == 1) {
                break;
            }
            i++;
        }
        double[] dArr2 = new double[length];
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            Object obj2 = objArr[i2];
            if (obj2 != null) {
                if (i3 < i2) {
                    int i5 = i2 - i3;
                    System.arraycopy(dArr, i3, dArr2, i4, i5);
                    i4 += i5;
                }
                int length2 = ((double[]) obj2).length;
                System.arraycopy(obj2, 0, dArr2, i4, length2);
                i4 += length2;
                i3 = i2 + 1;
            }
            if (i2 == 1) {
                break;
            }
            i2++;
        }
        if (i3 < 2) {
            System.arraycopy(dArr, i3, dArr2, i4, 2 - i3);
        }
        return dArr2;
    }

    public String toString() {
        switch (this.a) {
            case 6:
                StringBuilder sb = new StringBuilder();
                if (((aor) this.c) == aor.HTTP_1_0) {
                    sb.append("HTTP/1.0");
                } else {
                    sb.append("HTTP/1.1");
                }
                sb.append(' ');
                sb.append(this.b);
                sb.append(' ');
                sb.append((String) this.d);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public pl1(aor aorVar, int i, String str) {
        this.a = (byte) 6;
        aorVar.getClass();
        this.c = aorVar;
        this.b = i;
        this.d = str;
    }

    public pl1(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public pl1(zj20 zj20Var) {
        this.a = (byte) 1;
        this.c = zj20Var;
    }

    public pl1(int i) {
        this.a = (byte) 3;
        this.c = new Object[i * 2];
        this.b = 0;
    }
}
