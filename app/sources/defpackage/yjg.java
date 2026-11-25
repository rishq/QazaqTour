package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.mapbox.maps.IndoorManager;
import com.mapbox.maps.MapView;
import com.mapbox.maps.plugin.indoorselector.generated.IndoorSelectorSettings;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yjg implements mm20, n8i {
    public final Function1 b = zoa.B;
    public ckg c;
    public IndoorManager d;
    public final IndoorSelectorSettings e;
    public final CopyOnWriteArraySet f;
    public List g;
    public String h;
    public final xjg i;
    public final yuf j;

    public yjg() {
        Unit unit = Unit.a;
        this.e = new IndoorSelectorSettings(8.0f, 60.0f, 8.0f, 8.0f, 8388661, true);
        this.f = new CopyOnWriteArraySet();
        this.g = y9a.b;
        this.i = new xjg(this);
        this.j = new yuf(this, (byte) 1);
    }

    public final void a() {
        boolean z = this.e.b && !this.g.isEmpty();
        ckg ckgVar = this.c;
        if (ckgVar != null) {
            ckgVar.setIndoorSelectorVisible(z);
        } else {
            Intrinsics.l("indoorSelectorView");
            throw null;
        }
    }

    @Override // defpackage.mm20
    public final void b(View view) {
        view.getClass();
        ckg ckgVar = view instanceof ckg ? (ckg) view : null;
        if (ckgVar == null) {
            k530.l("The provided view needs to implement IndoorSelectorView");
        } else {
            this.c = ckgVar;
            a();
        }
    }

    @Override // defpackage.d9k
    public final void c() {
        this.f.clear();
        this.g = y9a.b;
        this.h = null;
        this.d = null;
    }

    @Override // defpackage.d9k
    public final void g(xs2 xs2Var) {
        IndoorManager indoorManager = (IndoorManager) xs2Var.k;
        this.d = indoorManager;
        indoorManager.setOnIndoorUpdatedCallback(this.j);
    }

    @Override // defpackage.mm20
    public final View i(MapView mapView, AttributeSet attributeSet, float f) {
        Context context = mapView.getContext();
        context.getClass();
        Object objInvoke = this.b.invoke(context);
        ckg ckgVar = (ckg) objInvoke;
        ckgVar.getClass();
        ckgVar.h = this;
        return (View) objInvoke;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.d9k
    public final void initialize() {
        ckg ckgVar = this.c;
        if (ckgVar == null) {
            Intrinsics.l("indoorSelectorView");
            throw null;
        }
        IndoorSelectorSettings indoorSelectorSettings = this.e;
        ckgVar.setIndoorSelectorVisible(indoorSelectorSettings.b);
        ckgVar.setIndoorGravity(indoorSelectorSettings.c);
        int i = (int) indoorSelectorSettings.d;
        int i2 = (int) indoorSelectorSettings.e;
        int i3 = (int) indoorSelectorSettings.f;
        int i4 = (int) indoorSelectorSettings.g;
        ViewGroup.LayoutParams layoutParams = ckgVar.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.setMargins(i, i2, i3, i4);
            ckgVar.setLayoutParams(layoutParams2);
        }
        if (indoorSelectorSettings.b) {
            this.f.add(this.i);
        }
    }

    @Override // defpackage.n8i
    public final void onStart() {
        a();
    }

    @Override // defpackage.n8i
    public final void onStop() {
    }
}
