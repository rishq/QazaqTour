package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.e;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tjs {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ tjs(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    public final int a(View view) {
        int iL;
        int i;
        switch (this.a) {
            case 0:
                vjs vjsVar = (vjs) view.getLayoutParams();
                iL = e.L(view);
                i = ((ViewGroup.MarginLayoutParams) vjsVar).rightMargin;
                break;
            default:
                vjs vjsVar2 = (vjs) view.getLayoutParams();
                iL = e.J(view);
                i = ((ViewGroup.MarginLayoutParams) vjsVar2).bottomMargin;
                break;
        }
        return iL + i;
    }

    public final int b(View view) {
        int iK;
        int i;
        switch (this.a) {
            case 0:
                vjs vjsVar = (vjs) view.getLayoutParams();
                iK = e.K(view);
                i = ((ViewGroup.MarginLayoutParams) vjsVar).leftMargin;
                break;
            default:
                vjs vjsVar2 = (vjs) view.getLayoutParams();
                iK = e.M(view);
                i = ((ViewGroup.MarginLayoutParams) vjsVar2).topMargin;
                break;
        }
        return iK - i;
    }

    public final int c() {
        int i;
        int paddingRight;
        byte b = this.a;
        e eVar = this.b;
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

    public final int d() {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                return eVar.getPaddingLeft();
            default:
                return eVar.getPaddingTop();
        }
    }
}
