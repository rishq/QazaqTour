package defpackage;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import androidx.compose.ui.node.Owner;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ik20 extends ra1 {
    public final View B;
    public final qvm C;
    public hju D;
    public Function1 E;
    public Function1 F;
    public Function1 G;

    public ik20(Context context, Function1 function1, wl5 wl5Var, iju ijuVar, int i, Owner owner) {
        View view = (View) function1.invoke(context);
        qvm qvmVar = new qvm();
        super(context, wl5Var, i, qvmVar, view, owner);
        this.B = view;
        this.C = qvmVar;
        setClipChildren(false);
        String strValueOf = String.valueOf(i);
        Object objF = ijuVar != null ? ijuVar.f(strValueOf) : null;
        SparseArray<Parcelable> sparseArray = objF instanceof SparseArray ? (SparseArray) objF : null;
        if (sparseArray != null) {
            view.restoreHierarchyState(sparseArray);
        }
        if (ijuVar != null) {
            setSavableRegistryEntry(ijuVar.a(strValueOf, new qa1(this, (byte) 2)));
        }
        ja1 ja1Var = ja1.k;
        this.E = ja1Var;
        this.F = ja1Var;
        this.G = ja1Var;
    }

    private final void setSavableRegistryEntry(hju hjuVar) {
        hju hjuVar2 = this.D;
        if (hjuVar2 != null) {
            ((c9j) hjuVar2).y();
        }
        this.D = hjuVar;
    }

    public final qvm getDispatcher() {
        return this.C;
    }

    public final Function1<View, Unit> getReleaseBlock() {
        return this.G;
    }

    public final Function1<View, Unit> getResetBlock() {
        return this.F;
    }

    public /* bridge */ /* synthetic */ b2 getSubCompositionView() {
        return null;
    }

    public final Function1<View, Unit> getUpdateBlock() {
        return this.E;
    }

    public final void n() {
        setSavableRegistryEntry(null);
    }

    public final void setReleaseBlock(Function1<View, Unit> function1) {
        this.G = function1;
        setRelease(new qa1(this, (byte) 3));
    }

    public final void setResetBlock(Function1<View, Unit> function1) {
        this.F = function1;
        setReset(new zb10(this, (byte) 5));
    }

    public final void setUpdateBlock(Function1<View, Unit> function1) {
        this.E = function1;
        setUpdate(new qa1(this, (byte) 4));
    }

    public View getViewRoot() {
        return this;
    }
}
