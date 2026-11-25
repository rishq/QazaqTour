package com.qazaqtour.progresstrackerwidget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.compose.runtime.b;
import defpackage.air;
import defpackage.b2;
import defpackage.b3j;
import defpackage.f6s;
import defpackage.f8q;
import defpackage.l7l;
import defpackage.nqw;
import defpackage.rk5;
import defpackage.uhl;
import defpackage.vlf;
import defpackage.wce;
import defpackage.y9a;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ProgressTrackerCompose extends b2 {
    public static final /* synthetic */ int m = 0;
    public final uhl k;
    public final uhl l;

    /* JADX WARN: Illegal instructions before constructor call */
    public ProgressTrackerCompose(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        context.getClass();
        super(context, attributeSet);
        y9a y9aVar = y9a.b;
        vlf vlfVar = vlf.t;
        this.k = b.d(y9aVar, vlfVar);
        this.l = b.d(0, vlfVar);
    }

    private final int getCurrentStepIndex() {
        return ((Number) ((nqw) this.l).getValue()).intValue();
    }

    private final List<air> getTrackerItems() {
        return (List) ((nqw) this.k).getValue();
    }

    private final void setCurrentStepIndex(int i) {
        ((nqw) this.l).setValue(Integer.valueOf(i));
    }

    private final void setTrackerItems(List<? extends air> list) {
        ((nqw) this.k).setValue(list);
    }

    @Override // defpackage.b2
    public final void a(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1432761313);
        int i2 = (wceVar.h(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            b3j.g(getCurrentStepIndex(), 6, wceVar, l7l.b, getTrackerItems());
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new f8q(this, i, (byte) 15);
        }
    }

    public final void setProgressTrackerItems(List<? extends air> list) {
        list.getClass();
        setTrackerItems(list);
    }

    public final void setSelectedIndex(int i) {
        setCurrentStepIndex(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProgressTrackerCompose(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProgressTrackerCompose(Context context) {
        this(context, null, 6);
        context.getClass();
    }
}
