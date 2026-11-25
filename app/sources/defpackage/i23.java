package defpackage;

import android.content.Context;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.internal.client.zzr;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class i23 extends ViewGroup {
    public final ivf b;

    public i23(Context context) {
        super(context);
        this.b = new ivf(this, null, false);
    }

    public final void a(to toVar) {
        cn1.t("#008 Must be called on the main UI thread.");
        xa40.a(getContext());
        if (((Boolean) ac40.d.e()).booleanValue()) {
            if (((Boolean) qb40.d.c.a(xa40.Oa)).booleanValue()) {
                z740.b.execute(new z250(this, toVar, (byte) 12));
                return;
            }
        }
        this.b.p(toVar.a);
    }

    public ko getAdListener() {
        return (ko) this.b.i;
    }

    public wo getAdSize() {
        zzr zzrVarF;
        ivf ivfVar = this.b;
        ivfVar.getClass();
        try {
            mo40 mo40Var = (mo40) ivfVar.l;
            if (mo40Var != null && (zzrVarF = mo40Var.f()) != null) {
                return new wo(zzrVarF.f, zzrVarF.c, zzrVarF.b);
            }
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
        wo[] woVarArr = (wo[]) ivfVar.j;
        if (woVarArr != null) {
            return woVarArr[0];
        }
        return null;
    }

    public String getAdUnitId() {
        mo40 mo40Var;
        ivf ivfVar = this.b;
        if (ivfVar.b == null && (mo40Var = (mo40) ivfVar.l) != null) {
            try {
                ivfVar.b = mo40Var.E();
            } catch (RemoteException e) {
                zvz.Y("#007 Could not call remote method.", e);
            }
        }
        return ivfVar.b;
    }

    public a6o getOnPaidEventListener() {
        this.b.getClass();
        return null;
    }

    public qbt getResponseInfo() {
        vd50 vd50VarA;
        ivf ivfVar = this.b;
        ivfVar.getClass();
        try {
            mo40 mo40Var = (mo40) ivfVar.l;
            vd50VarA = mo40Var != null ? mo40Var.a() : null;
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
        if (vd50VarA != null) {
            return new qbt(vd50VarA);
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        int measuredHeight = childAt.getMeasuredHeight();
        int i5 = ((i3 - i) - measuredWidth) / 2;
        int i6 = ((i4 - i2) - measuredHeight) / 2;
        childAt.layout(i5, i6, measuredWidth + i5, measuredHeight + i6);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        wo adSize;
        int measuredHeight;
        int iN;
        int iN2;
        int i3;
        int measuredWidth = 0;
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            try {
                adSize = getAdSize();
            } catch (NullPointerException e) {
                zvz.U("Unable to retrieve ad size.", e);
                adSize = null;
            }
            if (adSize != null) {
                Context context = getContext();
                int i4 = adSize.a;
                if (i4 == -3) {
                    iN = -1;
                } else if (i4 != -1) {
                    sp50 sp50Var = ua40.f.a;
                    iN = sp50.n(i4, context);
                } else {
                    DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                    Parcelable.Creator<zzr> creator = zzr.CREATOR;
                    iN = displayMetrics.widthPixels;
                }
                int i5 = adSize.b;
                if (i5 == -4 || i5 == -3) {
                    iN2 = -1;
                } else if (i5 != -2) {
                    sp50 sp50Var2 = ua40.f.a;
                    iN2 = sp50.n(i5, context);
                } else {
                    DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
                    Parcelable.Creator<zzr> creator2 = zzr.CREATOR;
                    float f = displayMetrics2.heightPixels;
                    float f2 = displayMetrics2.density;
                    int i6 = (int) (f / f2);
                    if (i6 <= 400) {
                        i3 = 32;
                    } else {
                        i3 = i6 <= 720 ? 50 : 90;
                    }
                    iN2 = (int) (i3 * f2);
                }
                measuredHeight = iN2;
                measuredWidth = iN;
            } else {
                measuredHeight = 0;
            }
        } else {
            measureChild(childAt, i, i2);
            measuredWidth = childAt.getMeasuredWidth();
            measuredHeight = childAt.getMeasuredHeight();
        }
        setMeasuredDimension(View.resolveSize(Math.max(measuredWidth, getSuggestedMinimumWidth()), i), View.resolveSize(Math.max(measuredHeight, getSuggestedMinimumHeight()), i2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setAdListener(ko koVar) {
        ivf ivfVar = this.b;
        ivfVar.i = koVar;
        io ioVar = (io) ivfVar.g;
        synchronized (ioVar.c) {
            ioVar.d = koVar;
        }
        if (koVar == 0) {
            this.b.q(null);
            return;
        }
        if (koVar instanceof pq30) {
            this.b.q((pq30) koVar);
        }
        if (koVar instanceof dn1) {
            this.b.s((dn1) koVar);
        }
    }

    public void setAdSize(wo woVar) {
        wo[] woVarArr = {woVar};
        ivf ivfVar = this.b;
        if (((wo[]) ivfVar.j) == null) {
            ivfVar.r(woVarArr);
        } else {
            k530.f("The ad size can only be set once on AdView.");
        }
    }

    public void setAdUnitId(String str) {
        ivf ivfVar = this.b;
        if (ivfVar.b == null) {
            ivfVar.b = str;
        } else {
            k530.f("The ad unit ID can only be set once on AdView.");
        }
    }

    public void setOnPaidEventListener(a6o a6oVar) {
        ivf ivfVar = this.b;
        ivfVar.getClass();
        try {
            mo40 mo40Var = (mo40) ivfVar.l;
            if (mo40Var != null) {
                mo40Var.g3(new ix50());
            }
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
    }

    public i23(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new ivf(this, attributeSet, true);
    }
}
