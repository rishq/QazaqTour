package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.e;
import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nbo {
    public final e a;
    public int b = Level.ALL_INT;
    public final Rect c = new Rect();
    public final /* synthetic */ byte d;

    public nbo(e eVar, byte b) {
        this.d = b;
        this.a = eVar;
    }

    public static nbo a(e eVar, int i) {
        if (i == 0) {
            return new nbo(eVar, (byte) 0);
        }
        if (i == 1) {
            return new nbo(eVar, (byte) 1);
        }
        k530.l("invalid orientation");
        return null;
    }

    public final int b(View view) {
        int iL;
        int i;
        byte b = this.d;
        e eVar = this.a;
        switch (b) {
            case 0:
                vjs vjsVar = (vjs) view.getLayoutParams();
                eVar.getClass();
                iL = e.L(view);
                i = ((ViewGroup.MarginLayoutParams) vjsVar).rightMargin;
                break;
            default:
                vjs vjsVar2 = (vjs) view.getLayoutParams();
                eVar.getClass();
                iL = e.J(view);
                i = ((ViewGroup.MarginLayoutParams) vjsVar2).bottomMargin;
                break;
        }
        return iL + i;
    }

    public final int c(View view) {
        int measuredWidth;
        int i;
        byte b = this.d;
        e eVar = this.a;
        switch (b) {
            case 0:
                vjs vjsVar = (vjs) view.getLayoutParams();
                eVar.getClass();
                Rect rect = ((vjs) view.getLayoutParams()).c;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) vjsVar).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) vjsVar).rightMargin;
                break;
            default:
                vjs vjsVar2 = (vjs) view.getLayoutParams();
                eVar.getClass();
                Rect rect2 = ((vjs) view.getLayoutParams()).c;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) vjsVar2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) vjsVar2).bottomMargin;
                break;
        }
        return measuredWidth + i;
    }

    public final int d(View view) {
        int measuredHeight;
        int i;
        byte b = this.d;
        e eVar = this.a;
        switch (b) {
            case 0:
                vjs vjsVar = (vjs) view.getLayoutParams();
                eVar.getClass();
                Rect rect = ((vjs) view.getLayoutParams()).c;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) vjsVar).topMargin;
                i = ((ViewGroup.MarginLayoutParams) vjsVar).bottomMargin;
                break;
            default:
                vjs vjsVar2 = (vjs) view.getLayoutParams();
                eVar.getClass();
                Rect rect2 = ((vjs) view.getLayoutParams()).c;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) vjsVar2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) vjsVar2).rightMargin;
                break;
        }
        return measuredHeight + i;
    }

    public final int e(View view) {
        int iK;
        int i;
        byte b = this.d;
        e eVar = this.a;
        switch (b) {
            case 0:
                vjs vjsVar = (vjs) view.getLayoutParams();
                eVar.getClass();
                iK = e.K(view);
                i = ((ViewGroup.MarginLayoutParams) vjsVar).leftMargin;
                break;
            default:
                vjs vjsVar2 = (vjs) view.getLayoutParams();
                eVar.getClass();
                iK = e.M(view);
                i = ((ViewGroup.MarginLayoutParams) vjsVar2).topMargin;
                break;
        }
        return iK - i;
    }

    public final int f() {
        switch (this.d) {
            case 0:
                return this.a.o;
            default:
                return this.a.p;
        }
    }

    public final int g() {
        int i;
        int paddingRight;
        byte b = this.d;
        e eVar = this.a;
        switch (b) {
            case 0:
                i = eVar.o;
                paddingRight = eVar.getPaddingRight();
                break;
            default:
                i = eVar.p;
                paddingRight = eVar.getPaddingBottom();
                break;
        }
        return i - paddingRight;
    }

    public final int h() {
        switch (this.d) {
            case 0:
                return this.a.getPaddingRight();
            default:
                return this.a.getPaddingBottom();
        }
    }

    public final int i() {
        switch (this.d) {
            case 0:
                return this.a.m;
            default:
                return this.a.n;
        }
    }

    public final int j() {
        switch (this.d) {
            case 0:
                return this.a.getPaddingLeft();
            default:
                return this.a.getPaddingTop();
        }
    }

    public final int k() {
        int paddingLeft;
        int paddingRight;
        byte b = this.d;
        e eVar = this.a;
        switch (b) {
            case 0:
                paddingLeft = eVar.o - eVar.getPaddingLeft();
                paddingRight = eVar.getPaddingRight();
                break;
            default:
                paddingLeft = eVar.p - eVar.getPaddingTop();
                paddingRight = eVar.getPaddingBottom();
                break;
        }
        return paddingLeft - paddingRight;
    }

    public final int l() {
        if (Integer.MIN_VALUE == this.b) {
            return 0;
        }
        return k() - this.b;
    }

    public final int m(View view) {
        byte b = this.d;
        Rect rect = this.c;
        e eVar = this.a;
        switch (b) {
            case 0:
                eVar.R(rect, view);
                return rect.right;
            default:
                eVar.R(rect, view);
                return rect.bottom;
        }
    }

    public final int n(View view) {
        byte b = this.d;
        Rect rect = this.c;
        e eVar = this.a;
        switch (b) {
            case 0:
                eVar.R(rect, view);
                return rect.left;
            default:
                eVar.R(rect, view);
                return rect.top;
        }
    }

    public final void o(int i) {
        switch (this.d) {
            case 0:
                this.a.V(i);
                break;
            default:
                this.a.W(i);
                break;
        }
    }
}
