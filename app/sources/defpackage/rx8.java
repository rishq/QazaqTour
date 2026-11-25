package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rx8 {
    public final String a;
    public final ColorStateList b;
    public final ColorStateList c;
    public final Drawable d;
    public final Drawable e;
    public final boolean f;
    public final boolean g;
    public final Function1 h;
    public final Function1 i;

    public rx8(String str, ColorStateList colorStateList, ColorStateList colorStateList2, Drawable drawable, Drawable drawable2, boolean z, boolean z2, Function1 function1, Function1 function2) {
        str.getClass();
        this.a = str;
        this.b = colorStateList;
        this.c = colorStateList2;
        this.d = drawable;
        this.e = drawable2;
        this.f = z;
        this.g = z2;
        this.h = function1;
        this.i = function2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rx8)) {
            return false;
        }
        rx8 rx8Var = (rx8) obj;
        return Intrinsics.f(this.a, rx8Var.a) && this.b.equals(rx8Var.b) && this.c.equals(rx8Var.c) && Intrinsics.f(this.d, rx8Var.d) && Intrinsics.f(this.e, rx8Var.e) && this.f == rx8Var.f && this.g == rx8Var.g && this.h.equals(rx8Var.h) && this.i.equals(rx8Var.i);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        Drawable drawable = this.d;
        int iHashCode2 = (iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Drawable drawable2 = this.e;
        return this.i.hashCode() + ((this.h.hashCode() + jg3.b(jg3.b((iHashCode2 + (drawable2 != null ? drawable2.hashCode() : 0)) * 31, 31, this.f), 31, this.g)) * 31);
    }

    public final String toString() {
        return "Props(text=" + this.a + ", colorText=" + this.b + ", colorBackground=" + this.c + ", drawableStart=" + this.d + ", drawableEnd=" + this.e + ", isSelected=" + this.f + ", shouldToggleVisually=" + this.g + ", onClickOn=" + this.h + ", onClickOff=" + this.i + ")";
    }
}
