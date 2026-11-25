package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.h;
import com.alltrails.alltrails.R;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wx8 extends c {
    public final boolean b;
    public List c = y9a.b;

    public wx8(boolean z) {
        this.b = z;
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.c.size();
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(h hVar, int i) {
        vx8 vx8Var = (vx8) hVar;
        vx8Var.getClass();
        ux8 ux8Var = (ux8) this.c.get(i);
        ux8Var.getClass();
        sx8 sx8Var = vx8Var.a;
        sx8Var.getClass();
        rx8 rx8Var = sx8Var.b;
        rx8Var.getClass();
        String str = ux8Var.b;
        boolean z = ux8Var.c;
        p6c p6cVar = ux8Var.d;
        p6c p6cVar2 = ux8Var.e;
        Drawable drawable = vx8Var.b ? vx8Var.c : null;
        ColorStateList colorStateList = rx8Var.b;
        ColorStateList colorStateList2 = rx8Var.c;
        Drawable drawable2 = rx8Var.e;
        boolean z2 = rx8Var.g;
        str.getClass();
        sx8Var.b = new rx8(str, colorStateList, colorStateList2, drawable, drawable2, z, z2, p6cVar, p6cVar2);
        Context context = sx8Var.getContext();
        context.getClass();
        sx8Var.a(context);
        sx8Var.invalidate();
    }

    @Override // androidx.recyclerview.widget.c
    public final h onCreateViewHolder(ViewGroup viewGroup, int i) {
        viewGroup.getClass();
        Context context = viewGroup.getContext();
        context.getClass();
        final byte b = 0;
        final sx8 sx8Var = new sx8(context, null, 0);
        byte b2 = 20;
        yb8 yb8Var = new yb8(new Function1() { // from class: qx8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b3 = b;
                sx8 sx8Var2 = sx8Var;
                View view = (View) obj;
                switch (b3) {
                    case 0:
                        view.getClass();
                        sx8Var2.performClick();
                        break;
                    default:
                        view.getClass();
                        sx8Var2.performClick();
                        break;
                }
                return Unit.a;
            }
        }, sx8Var, b2);
        final byte b3 = 1;
        yb8 yb8Var2 = new yb8(new Function1() { // from class: qx8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b4 = b3;
                sx8 sx8Var2 = sx8Var;
                View view = (View) obj;
                switch (b4) {
                    case 0:
                        view.getClass();
                        sx8Var2.performClick();
                        break;
                    default:
                        view.getClass();
                        sx8Var2.performClick();
                        break;
                }
                return Unit.a;
            }
        }, sx8Var, b2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, gvr.a);
        typedArrayObtainStyledAttributes.getClass();
        try {
            String strValueOf = String.valueOf(typedArrayObtainStyledAttributes.getString(4));
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(2, 0);
            Integer numValueOf = Integer.valueOf(resourceId);
            if (resourceId == 0) {
                numValueOf = null;
            }
            Drawable drawableQ = numValueOf != null ? cn1.Q(context, numValueOf.intValue()) : null;
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            Integer numValueOf2 = Integer.valueOf(resourceId2);
            if (resourceId2 == 0) {
                numValueOf2 = null;
            }
            Drawable drawableQ2 = numValueOf2 != null ? cn1.Q(context, numValueOf2.intValue()) : null;
            ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(5);
            if (colorStateList == null) {
                colorStateList = szr.v(R.color.denali_pill_color_text, context);
            }
            ColorStateList colorStateList2 = colorStateList;
            colorStateList2.getClass();
            ColorStateList colorStateList3 = typedArrayObtainStyledAttributes.getColorStateList(0);
            if (colorStateList3 == null) {
                colorStateList3 = szr.v(R.color.denali_pill_color_background, context);
            }
            ColorStateList colorStateList4 = colorStateList3;
            colorStateList4.getClass();
            rx8 rx8Var = new rx8(strValueOf, colorStateList2, colorStateList4, drawableQ, drawableQ2, typedArrayObtainStyledAttributes.getBoolean(3, false), false, yb8Var, yb8Var2);
            typedArrayObtainStyledAttributes.recycle();
            sx8Var.b = rx8Var;
            new zp4(sx8Var);
            View viewInflate = View.inflate(sx8Var.getContext(), R.layout.denali_pill, sx8Var);
            viewInflate.getClass();
            sx8Var.c = viewInflate;
            sx8Var.a(context);
            return new vx8(sx8Var, this.b);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
