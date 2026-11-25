package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.recyclerview.widget.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class vjs extends ViewGroup.MarginLayoutParams {
    public h b;
    public final Rect c;
    public boolean d;
    public boolean e;

    public vjs(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new Rect();
        this.d = true;
        this.e = false;
    }

    public vjs(int i, int i2) {
        super(i, i2);
        this.c = new Rect();
        this.d = true;
        this.e = false;
    }

    public vjs(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.c = new Rect();
        this.d = true;
        this.e = false;
    }

    public vjs(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.c = new Rect();
        this.d = true;
        this.e = false;
    }

    public vjs(vjs vjsVar) {
        super((ViewGroup.LayoutParams) vjsVar);
        this.c = new Rect();
        this.d = true;
        this.e = false;
    }
}
