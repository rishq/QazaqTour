package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pbl implements View.OnClickListener {
    public final qbl b;
    public final int c;
    public final int d;

    public pbl(Context context, qbl qblVar, XmlResourceParser xmlResourceParser) {
        this.c = -1;
        this.d = 17;
        this.b = qblVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), dwr.o);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 1) {
                this.c = typedArrayObtainStyledAttributes.getResourceId(index, this.c);
            } else if (index == 0) {
                this.d = typedArrayObtainStyledAttributes.getInt(index, this.d);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void b(MotionLayout motionLayout, int i, qbl qblVar) {
        int i2 = this.c;
        View viewFindViewById = motionLayout;
        if (i2 != -1) {
            viewFindViewById = motionLayout.findViewById(i2);
        }
        if (viewFindViewById == null) {
            Log.e("MotionScene", "OnClick could not find id " + i2);
            return;
        }
        int i3 = qblVar.d;
        int i4 = qblVar.c;
        if (i3 == -1) {
            viewFindViewById.setOnClickListener(this);
            return;
        }
        int i5 = this.d;
        int i6 = i5 & 1;
        boolean z = false;
        boolean z2 = (i6 != 0 && i == i3) | (i6 != 0 && i == i3) | ((i5 & 256) != 0 && i == i3) | ((i5 & 16) != 0 && i == i4);
        if ((i5 & 4096) != 0 && i == i4) {
            z = true;
        }
        if (z2 || z) {
            viewFindViewById.setOnClickListener(this);
        }
    }

    public final void c(MotionLayout motionLayout) {
        int i = this.c;
        if (i == -1) {
            return;
        }
        View viewFindViewById = motionLayout.findViewById(i);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(null);
            return;
        }
        Log.e("MotionScene", " (*)  could not find id " + i);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        OnClickBytecodeEntrypoint.onClick(view);
        qbl qblVar = this.b;
        rbl rblVar = qblVar.j;
        MotionLayout motionLayout = rblVar.a;
        if (motionLayout.A) {
            if (qblVar.d == -1) {
                int currentState = motionLayout.getCurrentState();
                if (currentState == -1) {
                    motionLayout.B(qblVar.c);
                    return;
                }
                qbl qblVar2 = new qbl(rblVar, qblVar);
                qblVar2.d = currentState;
                qblVar2.c = qblVar.c;
                motionLayout.setTransition(qblVar2);
                motionLayout.p(1.0f);
                motionLayout.M1 = null;
                return;
            }
            qbl qblVar3 = rblVar.c;
            int i = this.d;
            int i2 = i & 1;
            boolean z = false;
            boolean z2 = true;
            boolean z3 = (i2 == 0 && (i & 256) == 0) ? false : true;
            int i3 = i & 16;
            if (i3 == 0 && (i & 4096) == 0) {
                z2 = false;
            }
            if (z3 && z2) {
                if (qblVar3 != qblVar) {
                    motionLayout.setTransition(qblVar);
                }
                if (motionLayout.getCurrentState() != motionLayout.getEndState() && motionLayout.getProgress() <= 0.5f) {
                    z2 = false;
                    z = z3;
                }
            } else {
                z = z3;
            }
            if (qblVar != qblVar3) {
                int i4 = qblVar.c;
                int i5 = qblVar.d;
                int i6 = motionLayout.w;
                if (i5 == -1) {
                    if (i6 == i4) {
                        return;
                    }
                } else if (i6 != i5 && i6 != i4) {
                    return;
                }
            }
            if (z && i2 != 0) {
                motionLayout.setTransition(qblVar);
                motionLayout.p(1.0f);
                motionLayout.M1 = null;
                return;
            }
            if (z2 && i3 != 0) {
                motionLayout.setTransition(qblVar);
                motionLayout.p(0.0f);
            } else if (z && (i & 256) != 0) {
                motionLayout.setTransition(qblVar);
                motionLayout.setProgress(1.0f);
            } else {
                if (!z2 || (i & 4096) == 0) {
                    return;
                }
                motionLayout.setTransition(qblVar);
                motionLayout.setProgress(0.0f);
            }
        }
    }
}
