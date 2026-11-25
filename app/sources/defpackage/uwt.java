package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uwt extends ViewOutlineProvider {
    public final Float a;
    public final Float b;
    public final Float c;
    public final Float d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;

    public uwt(Float f, Float f2, Float f3, Float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        boolean z = false;
        this.e = a(f) && Intrinsics.e(f, f2);
        this.f = a(f2) && Intrinsics.e(f2, f4);
        this.g = a(f3) && Intrinsics.e(f3, f4);
        if (a(f) && Intrinsics.e(f, f3)) {
            z = true;
        }
        this.h = z;
        this.i = a(f);
        this.j = a(f2);
        this.k = a(f4);
        this.l = a(f3);
    }

    public static boolean a(Float f) {
        return (f == null || Intrinsics.d(f, 0.0f)) ? false : true;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        view.getClass();
        outline.getClass();
        int width = view.getWidth();
        int height = view.getHeight();
        Float f = this.a;
        float fFloatValue = (f == null && (f = this.b) == null && (f = this.c) == null && (f = this.d) == null) ? 0.0f : f.floatValue();
        if (this.e) {
            outline.setRoundRect(0, 0, width, height + ((int) fFloatValue), fFloatValue);
            return;
        }
        if (this.g) {
            outline.setRoundRect(0, 0 - ((int) fFloatValue), width, height, fFloatValue);
            return;
        }
        if (this.h) {
            outline.setRoundRect(0, 0, width + ((int) fFloatValue), height, fFloatValue);
            return;
        }
        if (this.f) {
            outline.setRoundRect(0 - ((int) fFloatValue), 0, width, height, fFloatValue);
            return;
        }
        if (this.i) {
            int i = (int) fFloatValue;
            outline.setRoundRect(0, 0, width + i, height + i, fFloatValue);
            return;
        }
        if (this.l) {
            int i2 = (int) fFloatValue;
            outline.setRoundRect(0, 0 - i2, width + i2, height, fFloatValue);
        } else if (this.j) {
            int i3 = (int) fFloatValue;
            outline.setRoundRect(0 - i3, 0, width, height + i3, fFloatValue);
        } else if (this.k) {
            int i4 = 0 - ((int) fFloatValue);
            outline.setRoundRect(i4, i4, width, height, fFloatValue);
        }
    }
}
