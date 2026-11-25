package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import defpackage.dwr;
import defpackage.g86;
import defpackage.h86;
import defpackage.knf;
import defpackage.o13;
import defpackage.o76;
import defpackage.w86;
import defpackage.x86;
import defpackage.z86;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class Barrier extends o76 {
    public int i;
    public o13 j;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public boolean getAllowsGoneWidget() {
        return this.j.x0;
    }

    public int getMargin() {
        return this.j.y0;
    }

    public int getType() {
        return this.i;
    }

    @Override // defpackage.o76
    public final void h(AttributeSet attributeSet) {
        super.h(attributeSet);
        this.j = new o13();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, dwr.b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 26) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == 25) {
                    this.j.x0 = typedArrayObtainStyledAttributes.getBoolean(index, true);
                } else if (index == 27) {
                    this.j.y0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.e = this.j;
        l();
    }

    @Override // defpackage.o76
    public final void i(g86 g86Var, knf knfVar, z86 z86Var, SparseArray sparseArray) {
        super.i(g86Var, knfVar, z86Var, sparseArray);
        h86 h86Var = g86Var.e;
        if (knfVar instanceof o13) {
            o13 o13Var = (o13) knfVar;
            m(o13Var, h86Var.g0, ((x86) knfVar.V).z0);
            o13Var.x0 = h86Var.o0;
            o13Var.y0 = h86Var.h0;
        }
    }

    @Override // defpackage.o76
    public final void j(w86 w86Var, boolean z) {
        m(w86Var, this.i, z);
    }

    /* JADX WARN: Code duplicated, block: B:5:0x000a  */
    /* JADX WARN: Code duplicated, block: B:7:0x000e  */
    public final void m(w86 w86Var, int i, boolean z) {
        int i2 = this.i;
        if (z) {
            if (i2 == 5) {
                i = 1;
            } else if (i2 == 6) {
                i = 0;
            }
        } else if (i2 == 5) {
            i = 0;
        } else if (i2 == 6) {
            i = 1;
        }
        if (w86Var instanceof o13) {
            ((o13) w86Var).w0 = i;
        }
    }

    public void setAllowsGoneWidget(boolean z) {
        this.j.x0 = z;
    }

    public void setDpMargin(int i) {
        this.j.y0 = (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i) {
        this.j.y0 = i;
    }

    public void setType(int i) {
        this.i = i;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }
}
